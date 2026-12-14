import com.google.gson.*;
import java.util.*;
import java.nio.file.*;
import java.io.*;
import org.jf.dexlib2.*;
import org.jf.dexlib2.iface.*;
import org.jf.dexlib2.iface.value.EncodedValue;
import org.jf.dexlib2.immutable.*;
import org.jf.dexlib2.immutable.value.*;
import org.jf.dexlib2.immutable.reference.*;
import org.jf.dexlib2.writer.pool.DexPool;
import org.jf.dexlib2.writer.io.FileDataStore;

/**
 * Attach the original class and member metadata to D8's compiled methods.
 * No instruction, exception handler or executable payload is read from JSON.
 */
public final class DexMetadata {
    static final Opcodes API = Opcodes.forApi(28);

    static String str(JsonArray a, int n) {
        return a.get(n).isJsonNull() ? null : a.get(n).getAsString();
    }
    static List<String> strings(JsonElement list) {
        var result = new ArrayList<String>();
        for (var value : list.getAsJsonArray()) result.add(value.getAsString());
        return result;
    }
    static Set<ImmutableAnnotationElement> elements(JsonElement list) {
        var result = new LinkedHashSet<ImmutableAnnotationElement>();
        for (var value : list.getAsJsonArray()) {
            var a = value.getAsJsonArray();
            result.add(new ImmutableAnnotationElement(str(a,0), constant(a.get(1))));
        }
        return result;
    }
    static Set<ImmutableAnnotation> annotations(JsonElement list) {
        var result = new LinkedHashSet<ImmutableAnnotation>();
        for (var value : list.getAsJsonArray()) {
            var a = value.getAsJsonArray();
            result.add(new ImmutableAnnotation(a.get(0).getAsInt(),str(a,1),elements(a.get(2))));
        }
        return result;
    }
    static EncodedValue constant(JsonElement element) {
        if (element.isJsonNull()) return null;
        var pair = element.getAsJsonArray();
        int tag = pair.get(0).getAsInt();
        var v = pair.get(1);
        return switch (tag) {
            case ValueType.NULL -> ImmutableNullEncodedValue.INSTANCE;
            case ValueType.BOOLEAN -> ImmutableBooleanEncodedValue.forBoolean(v.getAsBoolean());
            case ValueType.BYTE -> new ImmutableByteEncodedValue(v.getAsByte());
            case ValueType.CHAR -> new ImmutableCharEncodedValue((char)v.getAsInt());
            case ValueType.SHORT -> new ImmutableShortEncodedValue(v.getAsShort());
            case ValueType.INT -> new ImmutableIntEncodedValue(v.getAsInt());
            case ValueType.LONG -> new ImmutableLongEncodedValue(v.getAsLong());
            case ValueType.FLOAT -> new ImmutableFloatEncodedValue(Float.intBitsToFloat(v.getAsInt()));
            case ValueType.DOUBLE -> new ImmutableDoubleEncodedValue(Double.longBitsToDouble(v.getAsLong()));
            case ValueType.STRING -> new ImmutableStringEncodedValue(v.getAsString());
            case ValueType.TYPE -> new ImmutableTypeEncodedValue(v.getAsString());
            case ValueType.ENUM, ValueType.FIELD -> {
                var a = v.getAsJsonArray();
                var field = new ImmutableFieldReference(str(a,0),str(a,1),str(a,2));
                yield tag==ValueType.ENUM ? new ImmutableEnumEncodedValue(field) : new ImmutableFieldEncodedValue(field);
            }
            case ValueType.METHOD -> {
                var a = v.getAsJsonArray();
                yield new ImmutableMethodEncodedValue(new ImmutableMethodReference(str(a,0),str(a,1),strings(a.get(2)),str(a,3)));
            }
            case ValueType.ARRAY -> {
                var items = new ArrayList<EncodedValue>();
                for (var item : v.getAsJsonArray()) items.add(constant(item));
                yield new ImmutableArrayEncodedValue(items);
            }
            case ValueType.ANNOTATION -> {
                var a = v.getAsJsonArray();
                yield new ImmutableAnnotationEncodedValue(str(a,0),elements(a.get(1)));
            }
            default -> throw new IllegalArgumentException("Invalid constant tag " + tag);
        };
    }

    static ImmutableClassDef restore(JsonObject def, ClassDef compiled) {
        String type = def.get("type").getAsString();
        String parent = def.has("parent") ? def.get("parent").getAsString() : null;
        String source = def.has("source") ? def.get("source").getAsString() : null;
        var interfaces = strings(def.get("interfaces"));
        if (!compiled.getType().equals(type) || !Objects.equals(compiled.getSuperclass(),parent)
                || !compiled.getInterfaces().equals(interfaces))
            throw new IllegalStateException("Hierarchy mismatch " + type);

        var fieldValues = new HashMap<String,EncodedValue>();
        for (var f : compiled.getFields()) fieldValues.put(f.getName()+":"+f.getType(),f.getInitialValue());
        var fields = new ArrayList<ImmutableField>();
        for (var entry : def.getAsJsonArray("fields")) {
            var f = entry.getAsJsonArray();
            String key = str(f,0)+":"+str(f,1);
            if (!fieldValues.containsKey(key)) throw new IllegalStateException("Missing field "+type+"."+key);
            var value = f.size()>6 && f.get(6).getAsBoolean() ? fieldValues.get(key) : constant(f.get(3));
            fields.add(new ImmutableField(type,str(f,0),str(f,1),f.get(2).getAsInt(),
                    value,annotations(f.get(4)),Set.of()));
        }

        var bodies = new HashMap<String,Method>();
        for (var method : compiled.getMethods()) {
            String id = method.getName()+"("+String.join("",method.getParameterTypes())+")"+method.getReturnType();
            if (bodies.put(id,method) != null) throw new IllegalStateException("Duplicate method "+type+"."+id);
        }
        var methods = new ArrayList<ImmutableMethod>();
        for (var entry : def.getAsJsonArray("methods")) {
            var m = entry.getAsJsonArray();
            String id = AndroidLinker.signature(m);
            Method actual = Objects.requireNonNull(bodies.remove(id),type+"."+id);
            int flags = m.get(2).getAsInt();
            var code = actual.getImplementation();
            if ((code == null) != ((flags & (0x100|0x400)) != 0))
                throw new IllegalStateException("Method body mismatch "+type+"."+id);
            var params = new ArrayList<ImmutableMethodParameter>();
            for (var param : m.get(3).getAsJsonArray()) {
                var a = param.getAsJsonArray();
                params.add(new ImmutableMethodParameter(str(a,0),annotations(a.get(2)),str(a,1)));
            }
            methods.add(new ImmutableMethod(type,str(m,0),params,str(m,1),flags,
                    annotations(m.get(4)),Set.of(),code));
        }
        // D8 creates private dispatch bridges for calls to interface defaults.
        for (var extra : bodies.values()) {
            if (!extra.getName().startsWith("$invoke$special$") || extra.getImplementation() == null)
                throw new IllegalStateException("Unrecognised D8 method " + extra);
            methods.add(ImmutableMethod.of(extra));
        }
        return new ImmutableClassDef(type,def.get("flags").getAsInt(),parent,interfaces,source,
                annotations(def.get("annotations")),fields,methods);
    }

    static void write(DexPool pool, Path dir, int index) throws IOException {
        var file = dir.resolve("classes"+(index==1?"":index)+".dex");
        var data = new FileDataStore(file.toFile());
        try { pool.writeTo(data); }
        finally { data.close(); }
    }

    public static void main(String[] args) throws Exception {
        Path input = Path.of(args[0]);
        Path output = Path.of(args[1]);
        var classes = new HashMap<String,ClassDef>();
        try (var files = Files.newDirectoryStream(input,"classes*.dex")) {
            for (var file : files) {
                for (var c : DexFileFactory.loadDexFile(file.toFile(),API).getClasses()) {
                    if (classes.put(c.getType(),c)!=null) throw new IllegalStateException("Duplicate "+c.getType());
                }
            }
        }
        Files.createDirectories(output);
        int part=1, count=0;
        var pool = new DexPool(API);
        try (var reader = Files.newBufferedReader(Path.of(args[2]))) {
            String line;
            while ((line = reader.readLine()) != null) {
                var def = JsonParser.parseString(line).getAsJsonObject();
                String key = def.get("type").getAsString();
                pool.internClass(restore(def,Objects.requireNonNull(classes.remove(key),key)));
                count++;
                if (pool.hasOverflowed(50000)) {
                    write(pool,output,part++);
                    pool = new DexPool(API);
                }
            }
        }
        if (!classes.isEmpty()) throw new IllegalStateException("Extra classes " + classes.keySet());
        write(pool,output,part);
        System.out.println("Restored metadata for "+count+" Java classes in "+part+" DEX partitions");
    }
}
