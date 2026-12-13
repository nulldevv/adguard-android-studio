package p522kotlin.jvm.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p007A6.JvmClassMapping;
import p007A6.KotlinReflectionNotSupportedError;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0108b;
import p016B6.InterfaceC0109c;
import p016B6.InterfaceC0110d;
import p016B6.InterfaceC0111e;
import p016B6.InterfaceC0112f;
import p016B6.InterfaceC0113g;
import p016B6.InterfaceC0114h;
import p016B6.InterfaceC0115i;
import p016B6.InterfaceC0116j;
import p016B6.InterfaceC0117k;
import p016B6.InterfaceC0118l;
import p016B6.InterfaceC0119m;
import p016B6.InterfaceC0120n;
import p016B6.InterfaceC0121o;
import p016B6.InterfaceC0122p;
import p016B6.InterfaceC0123q;
import p016B6.InterfaceC0124r;
import p016B6.InterfaceC0125s;
import p016B6.InterfaceC0126t;
import p016B6.InterfaceC0127u;
import p079I6.KCallable;
import p079I6.KFunction;
import p197V7.Strings2;
import p376m6.ExceptionsH;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: kotlin.jvm.internal.f, reason: use source file name */
/* JADX INFO: compiled from: ClassReference.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\r\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB\u0013\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u001e\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\"0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010 R\u001e\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010 R\u0016\u0010)\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R(\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010*8VX\u0097\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b+\u0010,R\u001a\u00103\u001a\u00020\f8VX\u0097\u0004¢\u0006\f\u0012\u0004\b2\u0010.\u001a\u0004\b0\u00101R\u001a\u00106\u001a\u00020\f8VX\u0097\u0004¢\u0006\f\u0012\u0004\b5\u0010.\u001a\u0004\b4\u00101¨\u00067"}, m19802d2 = {"Lkotlin/jvm/internal/f;", "Lkotlin/reflect/KClass;", "", "Lkotlin/jvm/internal/e;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "", "u", "()Ljava/lang/Void;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "Ljava/lang/Class;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/Class;", "o", "simpleName", "b", "qualifiedName", "", "LI6/c;", "a", "()Ljava/util/Collection;", "members", "LI6/f;", "g", "constructors", DateTokenConverter.CONVERTER_KEY, "nestedClasses", "p", "()Ljava/lang/Object;", "objectInstance", "", "l", "()Ljava/util/List;", "getSealedSubclasses$annotations", "()V", "sealedSubclasses", "c", "()Z", "isSealed$annotations", "isSealed", "r", "isCompanion$annotations", "isCompanion", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ClassReference implements KClass<Object>, ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    public static final Map<Class<? extends Function<?>>, Integer> f16763j;

    /* JADX INFO: renamed from: k */
    public static final HashMap<String, String> f16764k;

    /* JADX INFO: renamed from: l */
    public static final HashMap<String, String> f16765l;

    /* JADX INFO: renamed from: m */
    public static final HashMap<String, String> f16766m;

    /* JADX INFO: renamed from: n */
    public static final Map<String, String> f16767n;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Class<?> jClass;

    /* JADX INFO: renamed from: kotlin.jvm.internal.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ClassReference.kt */
    @Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\t\u0010\bR,\u0010\r\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0004\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R0\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R0\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, m19802d2 = {"Lkotlin/jvm/internal/f$a;", "", "<init>", "()V", "Ljava/lang/Class;", "jClass", "", "b", "(Ljava/lang/Class;)Ljava/lang/String;", "a", "", "Lkotlin/Function;", "", "FUNCTION_CLASSES", "Ljava/util/Map;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "classFqNames", "Ljava/util/HashMap;", "primitiveFqNames", "primitiveWrapperFqNames", "simpleNames", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m19847a(Class<?> jClass) {
            String str;
            Intrinsics.m19859f(jClass, "jClass");
            String str2 = null;
            if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
                return null;
            }
            if (!jClass.isArray()) {
                String str3 = (String) ClassReference.f16766m.get(jClass.getName());
                return str3 == null ? jClass.getCanonicalName() : str3;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) ClassReference.f16766m.get(componentType.getName())) != null) {
                str2 = str + "Array";
            }
            return str2 == null ? "kotlin.Array" : str2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        
            if (r2 == null) goto L13;
         */
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String m19848b(java.lang.Class<?> r7) {
            /*
                r6 = this;
                java.lang.String r0 = "jClass"
                p522kotlin.jvm.internal.Intrinsics.m19859f(r7, r0)
                boolean r0 = r7.isAnonymousClass()
                r1 = 0
                if (r0 == 0) goto Le
                goto Lb3
            Le:
                boolean r0 = r7.isLocalClass()
                if (r0 == 0) goto L6a
                java.lang.String r0 = r7.getSimpleName()
                java.lang.reflect.Method r2 = r7.getEnclosingMethod()
                r3 = 2
                r4 = 36
                if (r2 == 0) goto L41
                p522kotlin.jvm.internal.Intrinsics.m19856c(r0)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r2 = r2.getName()
                r5.append(r2)
                r5.append(r4)
                java.lang.String r2 = r5.toString()
                java.lang.String r2 = p197V7.C1621o.m7056Q0(r0, r2, r1, r3, r1)
                if (r2 != 0) goto L3e
                goto L41
            L3e:
                r1 = r2
                goto Lb3
            L41:
                java.lang.reflect.Constructor r7 = r7.getEnclosingConstructor()
                if (r7 == 0) goto L62
                p522kotlin.jvm.internal.Intrinsics.m19856c(r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r7 = r7.getName()
                r2.append(r7)
                r2.append(r4)
                java.lang.String r7 = r2.toString()
                java.lang.String r1 = p197V7.C1621o.m7056Q0(r0, r7, r1, r3, r1)
                goto Lb3
            L62:
                p522kotlin.jvm.internal.Intrinsics.m19856c(r0)
                java.lang.String r1 = p197V7.C1621o.m7055P0(r0, r4, r1, r3, r1)
                goto Lb3
            L6a:
                boolean r0 = r7.isArray()
                if (r0 == 0) goto L9e
                java.lang.Class r7 = r7.getComponentType()
                boolean r0 = r7.isPrimitive()
                java.lang.String r2 = "Array"
                if (r0 == 0) goto L9b
                java.util.Map r0 = p522kotlin.jvm.internal.ClassReference.m19845t()
                java.lang.String r7 = r7.getName()
                java.lang.Object r7 = r0.get(r7)
                java.lang.String r7 = (java.lang.String) r7
                if (r7 == 0) goto L9b
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                r0.append(r7)
                r0.append(r2)
                java.lang.String r1 = r0.toString()
            L9b:
                if (r1 != 0) goto Lb3
                goto L3e
            L9e:
                java.util.Map r0 = p522kotlin.jvm.internal.ClassReference.m19845t()
                java.lang.String r1 = r7.getName()
                java.lang.Object r0 = r0.get(r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto Lb3
                java.lang.String r1 = r7.getSimpleName()
            Lb3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p522kotlin.jvm.internal.ClassReference.Companion.m19848b(java.lang.Class):java.lang.String");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List listM22328p = Collections5.m22328p(InterfaceC0107a.class, Function1.class, Function2.class, InterfaceC0121o.class, InterfaceC0122p.class, InterfaceC0123q.class, InterfaceC0124r.class, InterfaceC0125s.class, InterfaceC0126t.class, InterfaceC0127u.class, InterfaceC0108b.class, InterfaceC0109c.class, InterfaceC0110d.class, InterfaceC0111e.class, InterfaceC0112f.class, InterfaceC0113g.class, InterfaceC0114h.class, InterfaceC0115i.class, InterfaceC0116j.class, InterfaceC0117k.class, InterfaceC0118l.class, InterfaceC0119m.class, InterfaceC0120n.class);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM22328p, 10));
        int i9 = 0;
        for (Object obj : listM22328p) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                Collections5.m22335w();
            }
            arrayList.add(Tuples3.m21624a((Class) obj, Integer.valueOf(i9)));
            i9 = i10;
        }
        f16763j = Maps2.m21997s(arrayList);
        HashMap<String, String> map = new HashMap<>();
        map.put(TypedValues.Custom.S_BOOLEAN, "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put(TypedValues.Custom.S_FLOAT, "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f16764k = map;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f16765l = map2;
        HashMap<String, String> map3 = new HashMap<>();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        Intrinsics.m19858e(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            Intrinsics.m19856c(str);
            sb.append(Strings2.m7173T0(str, CoreConstants.DOT, null, 2, null));
            sb.append("CompanionObject");
            Tuples tuplesM21624a = Tuples3.m21624a(sb.toString(), str + ".Companion");
            map3.put(tuplesM21624a.m21610c(), tuplesM21624a.m21611d());
        }
        for (Map.Entry<Class<? extends Function<?>>, Integer> entry : f16763j.entrySet()) {
            map3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        f16766m = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), Strings2.m7173T0((String) entry2.getValue(), CoreConstants.DOT, null, 2, null));
        }
        f16767n = linkedHashMap;
    }

    public ClassReference(Class<?> jClass) {
        Intrinsics.m19859f(jClass, "jClass");
        this.jClass = jClass;
    }

    @Override // p522kotlin.reflect.KClass, p079I6.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    public Collection<KCallable<?>> mo2454a() {
        m19846u();
        throw new ExceptionsH();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: b */
    public String mo3858b() {
        return INSTANCE.m19847a(mo3804i());
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: c */
    public boolean mo3859c() {
        m19846u();
        throw new ExceptionsH();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: d */
    public Collection<KClass<?>> mo3860d() {
        m19846u();
        throw new ExceptionsH();
    }

    public boolean equals(Object other) {
        return (other instanceof ClassReference) && Intrinsics.m19854a(JvmClassMapping.m220c(this), JvmClassMapping.m220c((KClass) other));
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: g */
    public Collection<KFunction<Object>> mo3861g() {
        m19846u();
        throw new ExceptionsH();
    }

    public int hashCode() {
        return JvmClassMapping.m220c(this).hashCode();
    }

    @Override // p522kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: i */
    public Class<?> mo3804i() {
        return this.jClass;
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: l */
    public List<KClass<? extends Object>> mo3862l() {
        m19846u();
        throw new ExceptionsH();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: o */
    public String mo3863o() {
        return INSTANCE.m19848b(mo3804i());
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: p */
    public Object mo3864p() {
        m19846u();
        throw new ExceptionsH();
    }

    @Override // p522kotlin.reflect.KClass
    /* JADX INFO: renamed from: r */
    public boolean mo3865r() {
        m19846u();
        throw new ExceptionsH();
    }

    public String toString() {
        return mo3804i().toString() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: renamed from: u */
    public final Void m19846u() {
        throw new KotlinReflectionNotSupportedError();
    }
}
