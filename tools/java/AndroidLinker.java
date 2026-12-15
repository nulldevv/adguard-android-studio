import com.google.gson.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;
import java.util.*;
import java.util.jar.*;
import java.io.*;
import java.nio.file.*;

/** Link the actual javac output against the original Android binary names. */
public final class AndroidLinker {
    final Map<String,Views.View> views;
    final Map<String,Views.Member> symbols = new HashMap<>();
    final Map<String,String[]> classes = new HashMap<>();

    AndroidLinker(Path module) throws IOException {
        views = Views.read(module.resolve("bindings.tsv"));
        for (var entry : views.entrySet()) {
            for (var member : entry.getValue().members) {
                String id = entry.getKey() + "." + member.id();
                if (symbols.put(id, member) != null) throw new IOException("Duplicate symbol " + id);
            }
        }
        try (var rows = Files.newBufferedReader(module.resolve("functions.tsv"))) {
            String row;
            while ((row = rows.readLine()) != null) {
                var parts = row.split("\t");
                classes.put("L"+parts[0].replace('.','/')+";", parts);
            }
        }
    }

    static String internal(String type) { return Type.getType(type).getInternalName(); }
    String resolve(String type) {
        if (type.startsWith("[")) {
            int i = type.indexOf('L');
            if (i == -1) return type;
            return type.substring(0,i+1)+resolve(type.substring(i+1,type.length()-1))+";";
        }
        var view = views.get(type);
        return view == null ? type : internal(view.type);
    }
    static String str(JsonArray a, int n) { return a.get(n).getAsString(); }
    static String signature(JsonArray m) {
        var b = new StringBuilder(str(m,0)).append('(');
        for (var p : m.get(3).getAsJsonArray()) b.append(str(p.getAsJsonArray(),0));
        return b.append(')').append(str(m,1)).toString();
    }

    // The state switch in Java expresses non-structured control flow. Every
    // assignment to block is a constant followed by a continue. Replace it
    // with an edge to that case, preserving javac's condition and catch tables.
    // In particular an uninitialised object must not join unrelated CFG paths.
    static void directBranches(MethodNode method) {
        int slot = -1;
        for (var v : method.localVariables) if (v.name.equals("block")) slot = v.index;
        if (slot < 0) return;
        var body = method.instructions;
        var cases = new HashMap<Integer,LabelNode>();
        for (var insn : body.toArray()) {
            if (!(insn instanceof VarInsnNode v) || v.var != slot || v.getOpcode() != ILOAD) continue;
            var dispatch = v.getNext();
            if (dispatch instanceof TableSwitchInsnNode s) {
                for (int i=0;i<s.labels.size();i++) cases.put(i+s.min,s.labels.get(i));
            } else if (dispatch instanceof LookupSwitchInsnNode s) {
                for (int i=0;i<s.labels.size();i++) cases.put(s.keys.get(i),s.labels.get(i));
            } else throw new IllegalStateException("Expected basic block switch");
            body.remove(v);
            body.set(dispatch,new JumpInsnNode(GOTO,cases.get(0)));
        }
        for (var insn : body.toArray()) {
            if (!(insn instanceof VarInsnNode v) || v.var != slot || v.getOpcode() != ISTORE) continue;
            var c = v.getPrevious();
            int id = c instanceof IntInsnNode i ? i.operand :
                     c instanceof LdcInsnNode l ? (Integer)l.cst : c.getOpcode() - ICONST_0;
            if (!cases.containsKey(id)) throw new IllegalStateException("Unknown block " + id);
            body.remove(c);
            body.set(v,new JumpInsnNode(GOTO,cases.get(id)));
        }
    }

    void intrinsic(InsnList body, MethodInsnNode call) {
        if (call.name.equals("cast")) {
            var c = (LdcInsnNode)call.getPrevious();
            String type = ((Type)c.cst).getInternalName();
            body.remove(c);
            body.set(call, new TypeInsnNode(CHECKCAST,type));
            return;
        }
        int op = switch (call.name) {
            case "lock" -> MONITORENTER;
            case "unlock" -> MONITOREXIT;
            case "cmpl" -> call.desc.startsWith("(F") ? FCMPL : DCMPL;
            case "cmpg" -> call.desc.startsWith("(F") ? FCMPG : DCMPG;
            default -> throw new IllegalArgumentException(call.name);
        };
        body.set(call, new InsnNode(op));
    }

    void linkBody(MethodNode method) {
        directBranches(method);
        method.localVariables = null;
        method.exceptions.clear();
        for (var entry : method.tryCatchBlocks)
            if (entry.type != null) entry.type = resolve(entry.type);
        var body = method.instructions;
        for (var insn : body.toArray()) {
            if (insn instanceof LdcInsnNode ldc && ldc.cst instanceof Type literal) {
                ldc.cst = Type.getObjectType(resolve(literal.getInternalName()));
            } else if (insn instanceof TypeInsnNode t) {
                // Erasure casts in the compile-only API are not runtime type
                // tests. An explicit runtime cast uses Runtime.cast above.
                if (t.getOpcode() == CHECKCAST) body.remove(t);
                else t.desc = resolve(t.desc);
            } else if (insn instanceof FieldInsnNode f && views.containsKey(f.owner)) {
                var binding = Objects.requireNonNull(symbols.get(f.owner+"."+f.name+f.desc));
                String sig = binding.original();
                int sep = sig.indexOf(':');
                f.name = sig.substring(0,sep);
                f.desc = sig.substring(sep+1);
                f.owner = resolve(f.owner);
            } else if (insn instanceof MethodInsnNode call) {
                if (call.owner.equals("bridge/Runtime")) {
                    intrinsic(body,call);
                } else if (call.owner.equals("java/lang/reflect/Array") && call.name.equals("getLength")) {
                    body.set(call,new InsnNode(ARRAYLENGTH));
                } else if (call.owner.equals("java/lang/Long") && call.name.equals("compare")) {
                    body.set(call,new InsnNode(LCMP));
                } else if (views.containsKey(call.owner)) {
                    String key = call.owner+"."+call.name+call.desc;
                    var m = Objects.requireNonNull(symbols.get(key),key);
                    String owner = resolve(call.owner);
                    if (m.mode().equals("new")) {
                        body.set(call,new TypeInsnNode(NEW,owner));
                        continue;
                    }
                    int opcode = switch (m.mode()) {
                        case "static" -> INVOKESTATIC;
                        case "virtual" -> INVOKEVIRTUAL;
                        case "interface" -> INVOKEINTERFACE;
                        case "super","direct" -> INVOKESPECIAL;
                        default -> throw new IllegalArgumentException(key);
                    };
                    String sig = m.original();
                    int sep = sig.indexOf('(');
                    body.set(call,new MethodInsnNode(opcode,owner,sig.substring(0,sep),
                                                     sig.substring(sep),opcode == INVOKEINTERFACE));
                }
            }
        }
    }

    static String[] interfaces(JsonObject def) {
        var names = new ArrayList<String>();
        for (var e : def.getAsJsonArray("interfaces")) names.add(internal(e.getAsString()));
        return names.toArray(String[]::new);
    }
    byte[] link(JsonObject def, JarFile jar, boolean header) throws IOException {
        String type = def.get("type").getAsString();
        String parent = def.has("parent") ? internal(def.get("parent").getAsString()) : null;
        String owner = internal(type);
        String[] parts = classes.get(type);
        var methods = new HashMap<String,MethodNode>();
        var declarations = new HashMap<String,FieldNode>();
        if (!header) {
            var node = new ClassNode();
            try (var input = jar.getInputStream(jar.getEntry(parts[1]+".class"))) {
                new ClassReader(input).accept(node, ClassReader.SKIP_FRAMES);
            }
            for (var field : node.fields) declarations.put(field.name,field);
            var byName = new HashMap<String,String>();
            for (int i=2;i<parts.length;i++) {
                int sep = parts[i].indexOf('=');
                byName.put(parts[i].substring(0,sep), parts[i].substring(sep+1));
            }
            for (var m : node.methods) {
                if (m.name.equals("<init>")) continue;
                String name = Objects.requireNonNull(byName.get(m.name),m.name);
                methods.put(name,m);
            }
        }
        var w = new ClassWriter(0);
        String[] ifaces = interfaces(def);
        String generic = null;
        if (header && "java/lang/Enum".equals(parent)) {
            var b = new StringBuilder("Ljava/lang/Enum<L").append(owner).append(";>;");
            for (var itf : ifaces) b.append('L').append(itf).append(';');
            generic = b.toString();
        }
        int flags = def.get("flags").getAsInt() & 0xffff;
        w.visit(header ? V1_8 : V1_6, header ? (flags & ~ACC_SYNTHETIC) : flags,owner,generic,parent,ifaces);
        for (var field : def.getAsJsonArray("fields")) {
            var f = field.getAsJsonArray();
            int access = f.get(2).getAsInt();
            if (header) access &= ~ACC_SYNTHETIC;
            Object value = null;
            if (!header) {
                String alias = str(f,5);
                var actual = Objects.requireNonNull(declarations.remove(alias),owner+"."+alias);
                if (f.size()>6 && f.get(6).getAsBoolean())
                    value = Objects.requireNonNull(actual.value,owner+"."+alias);
            }
            w.visitField(access,str(f,0),str(f,1),null,value).visitEnd();
        }
        for (var meth : def.getAsJsonArray("methods")) {
            var m = meth.getAsJsonArray();
            String sig = signature(m);
            String name = str(m,0);
            String desc = sig.substring(name.length());
            int access = m.get(2).getAsInt() & 0xffff;
            if (header || (access & (ACC_NATIVE|ACC_ABSTRACT)) != 0) {
                if (!header) Objects.requireNonNull(methods.remove(sig),sig);
                if (header && name.equals("<clinit>")) continue;
                if (header) access &= ~(ACC_BRIDGE | ACC_SYNTHETIC);
                w.visitMethod(access,name,desc,null,null).visitEnd();
            } else {
                var code = Objects.requireNonNull(methods.remove(sig),sig);
                code.name = name;
                code.desc = desc;
                code.access = access;
                try {
                    linkBody(code);
                    code.accept(w);
                } catch (Exception ex) { throw new IOException(owner+"."+sig,ex); }
            }
        }
        if (!declarations.isEmpty()) throw new IOException("Unbound fields in "+owner+": "+declarations.keySet());
        if (!methods.isEmpty()) throw new IOException("Unbound methods in "+owner+": "+methods.keySet());
        w.visitEnd();
        return w.toByteArray();
    }
    void run(Path defs, Path input, Path output, boolean header) throws Exception {
        Files.createDirectories(output.getParent());
        try (var reader = Files.newBufferedReader(defs);
             var jar = header ? null : new JarFile(input.toFile());
             var out = new JarOutputStream(new BufferedOutputStream(Files.newOutputStream(output)))) {
            int count=0;
            String row;
            while ((row = reader.readLine()) != null) {
                var def = JsonParser.parseString(row).getAsJsonObject();
                String key = internal(def.get("type").getAsString());
                Views.put(out,key,link(def,jar,header));
                count++;
            }
            // Forward declarations for the first javac pass only.
            if (header) {
                try (var api = Files.newBufferedReader(defs.resolveSibling("compile-api.jsonl"))) {
                    while ((row = api.readLine()) != null) {
                        var def = JsonParser.parseString(row).getAsJsonObject();
                        Views.put(out, internal(def.get("type").getAsString()), link(def, null, true));
                    }
                }
            }
            System.out.println((header ? "Declarations " : "Linked Java classes ") + count);
        }
    }
    public static void main(String[] args) throws Exception {
        var p = Path.of(args[0]);
        new AndroidLinker(p).run(p.resolve("definitions.jsonl"), Path.of(args[1]),Path.of(args[2]),args.length>3);
    }
}
