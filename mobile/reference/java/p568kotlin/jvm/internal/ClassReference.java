package p568kotlin.jvm.internal;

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
import p008A7.KCallable;
import p008A7.KFunction;
import p139N8.Strings2;
import p323e7.ExceptionsH;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p477s7.JvmClassMapping;
import p477s7.KotlinReflectionNotSupportedError;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10178b;
import p488t7.InterfaceC10179c;
import p488t7.InterfaceC10180d;
import p488t7.InterfaceC10181e;
import p488t7.InterfaceC10182f;
import p488t7.InterfaceC10183g;
import p488t7.InterfaceC10184h;
import p488t7.InterfaceC10185i;
import p488t7.InterfaceC10186j;
import p488t7.InterfaceC10187k;
import p488t7.InterfaceC10188l;
import p488t7.InterfaceC10189m;
import p488t7.InterfaceC10190n;
import p488t7.InterfaceC10191o;
import p488t7.InterfaceC10192p;
import p488t7.InterfaceC10193q;
import p488t7.InterfaceC10194r;
import p488t7.InterfaceC10195s;
import p488t7.InterfaceC10196t;
import p488t7.InterfaceC10197u;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: kotlin.jvm.internal.f, reason: use source file name */
/* JADX INFO: compiled from: ClassReference.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\r\u0018\u0000 %2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB\u0013\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0014R\u001e\u0010!\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001e0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R \u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\"0\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010 R\u001e\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010 R\u0016\u0010)\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R(\u0010/\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010*8VX\u0097\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b+\u0010,R\u001a\u00103\u001a\u00020\f8VX\u0097\u0004¢\u0006\f\u0012\u0004\b2\u0010.\u001a\u0004\b0\u00101R\u001a\u00106\u001a\u00020\f8VX\u0097\u0004¢\u0006\f\u0012\u0004\b5\u0010.\u001a\u0004\b4\u00101¨\u00067"}, m34209d2 = {"Lkotlin/jvm/internal/f;", "Lkotlin/reflect/KClass;", "", "Lkotlin/jvm/internal/e;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "", "u", "()Ljava/lang/Void;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "Ljava/lang/Class;", "k", "()Ljava/lang/Class;", "o", "simpleName", DateTokenConverter.CONVERTER_KEY, "qualifiedName", "", "LA7/c;", "a", "()Ljava/util/Collection;", "members", "LA7/f;", "g", "constructors", IntegerTokenConverter.CONVERTER_KEY, "nestedClasses", "p", "()Ljava/lang/Object;", "objectInstance", "", "m", "()Ljava/util/List;", "getSealedSubclasses$annotations", "()V", "sealedSubclasses", "c", "()Z", "isSealed$annotations", "isSealed", "r", "isCompanion$annotations", "isCompanion", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ClassReference implements KClass<Object>, ClassBasedDeclarationContainer {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j */
    public static final Map<Class<? extends Function<?>>, Integer> f36725j;

    /* JADX INFO: renamed from: k */
    public static final HashMap<String, String> f36726k;

    /* JADX INFO: renamed from: l */
    public static final HashMap<String, String> f36727l;

    /* JADX INFO: renamed from: m */
    public static final HashMap<String, String> f36728m;

    /* JADX INFO: renamed from: n */
    public static final Map<String, String> f36729n;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Class<?> jClass;

    /* JADX INFO: renamed from: kotlin.jvm.internal.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ClassReference.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\t\u0010\bR,\u0010\r\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000b0\u0004\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R0\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R0\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000fj\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, m34209d2 = {"Lkotlin/jvm/internal/f$a;", "", "<init>", "()V", "Ljava/lang/Class;", "jClass", "", "b", "(Ljava/lang/Class;)Ljava/lang/String;", "a", "", "Lkotlin/Function;", "", "FUNCTION_CLASSES", "Ljava/util/Map;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "classFqNames", "Ljava/util/HashMap;", "primitiveFqNames", "primitiveWrapperFqNames", "simpleNames", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m34254a(Class<?> jClass) {
            String str;
            Intrinsics3.m34267g(jClass, "jClass");
            String str2 = null;
            if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
                return null;
            }
            if (!jClass.isArray()) {
                String str3 = (String) ClassReference.f36728m.get(jClass.getName());
                return str3 == null ? jClass.getCanonicalName() : str3;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (str = (String) ClassReference.f36728m.get(componentType.getName())) != null) {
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
        public final java.lang.String m34255b(java.lang.Class<?> r7) {
            /*
                r6 = this;
                java.lang.String r0 = "jClass"
                p568kotlin.jvm.internal.Intrinsics3.m34267g(r7, r0)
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
                p568kotlin.jvm.internal.Intrinsics3.m34264d(r0)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r2 = r2.getName()
                r5.append(r2)
                r5.append(r4)
                java.lang.String r2 = r5.toString()
                java.lang.String r2 = p139N8.C1411o.m8906Q0(r0, r2, r1, r3, r1)
                if (r2 != 0) goto L3e
                goto L41
            L3e:
                r1 = r2
                goto Lb3
            L41:
                java.lang.reflect.Constructor r7 = r7.getEnclosingConstructor()
                if (r7 == 0) goto L62
                p568kotlin.jvm.internal.Intrinsics3.m34264d(r0)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r7 = r7.getName()
                r2.append(r7)
                r2.append(r4)
                java.lang.String r7 = r2.toString()
                java.lang.String r1 = p139N8.C1411o.m8906Q0(r0, r7, r1, r3, r1)
                goto Lb3
            L62:
                p568kotlin.jvm.internal.Intrinsics3.m34264d(r0)
                java.lang.String r1 = p139N8.C1411o.m8905P0(r0, r4, r1, r3, r1)
                goto Lb3
            L6a:
                boolean r0 = r7.isArray()
                if (r0 == 0) goto L9e
                java.lang.Class r7 = r7.getComponentType()
                boolean r0 = r7.isPrimitive()
                java.lang.String r2 = "Array"
                if (r0 == 0) goto L9b
                java.util.Map r0 = p568kotlin.jvm.internal.ClassReference.m34252s()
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
                java.util.Map r0 = p568kotlin.jvm.internal.ClassReference.m34252s()
                java.lang.String r1 = r7.getName()
                java.lang.Object r0 = r0.get(r1)
                r1 = r0
                java.lang.String r1 = (java.lang.String) r1
                if (r1 != 0) goto Lb3
                java.lang.String r1 = r7.getSimpleName()
            Lb3:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p568kotlin.jvm.internal.ClassReference.Companion.m34255b(java.lang.Class):java.lang.String");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        List listM28627p = Collections4.m28627p(InterfaceC10177a.class, Function1.class, Function2.class, InterfaceC10191o.class, InterfaceC10192p.class, InterfaceC10193q.class, InterfaceC10194r.class, InterfaceC10195s.class, InterfaceC10196t.class, InterfaceC10197u.class, InterfaceC10178b.class, InterfaceC10179c.class, InterfaceC10180d.class, InterfaceC10181e.class, InterfaceC10182f.class, InterfaceC10183g.class, InterfaceC10184h.class, InterfaceC10185i.class, InterfaceC10186j.class, InterfaceC10187k.class, InterfaceC10188l.class, InterfaceC10189m.class, InterfaceC10190n.class);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28627p, 10));
        int i10 = 0;
        for (Object obj : listM28627p) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            arrayList.add(Tuples3.m27680a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f36725j = Maps2.m28289s(arrayList);
        HashMap<String, String> map = new HashMap<>();
        map.put(TypedValues.Custom.S_BOOLEAN, "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put(TypedValues.Custom.S_FLOAT, "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f36726k = map;
        HashMap<String, String> map2 = new HashMap<>();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f36727l = map2;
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
        Intrinsics3.m34266f(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            Intrinsics3.m34264d(str);
            sb.append(Strings2.m9027T0(str, CoreConstants.DOT, null, 2, null));
            sb.append("CompanionObject");
            Tuples tuplesM27680a = Tuples3.m27680a(sb.toString(), str + ".Companion");
            map3.put(tuplesM27680a.m27666c(), tuplesM27680a.m27667d());
        }
        for (Map.Entry<Class<? extends Function<?>>, Integer> entry : f36725j.entrySet()) {
            map3.put(entry.getKey().getName(), "kotlin.Function" + entry.getValue().intValue());
        }
        f36728m = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), Strings2.m9027T0((String) entry2.getValue(), CoreConstants.DOT, null, 2, null));
        }
        f36729n = linkedHashMap;
    }

    public ClassReference(Class<?> jClass) {
        Intrinsics3.m34267g(jClass, "jClass");
        this.jClass = jClass;
    }

    @Override // p568kotlin.reflect.KClass, p008A7.KDeclarationContainer
    /* JADX INFO: renamed from: a */
    public Collection<KCallable<?>> mo222a() {
        m34253u();
        throw new ExceptionsH();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: c */
    public boolean mo2014c() {
        m34253u();
        throw new ExceptionsH();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: d */
    public String mo2015d() {
        return INSTANCE.m34254a(mo1960k());
    }

    public boolean equals(Object other) {
        return (other instanceof ClassReference) && Intrinsics3.m34262b(JvmClassMapping.m37984c(this), JvmClassMapping.m37984c((KClass) other));
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: g */
    public Collection<KFunction<Object>> mo2016g() {
        m34253u();
        throw new ExceptionsH();
    }

    public int hashCode() {
        return JvmClassMapping.m37984c(this).hashCode();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: i */
    public Collection<KClass<?>> mo2017i() {
        m34253u();
        throw new ExceptionsH();
    }

    @Override // p568kotlin.jvm.internal.ClassBasedDeclarationContainer
    /* JADX INFO: renamed from: k */
    public Class<?> mo1960k() {
        return this.jClass;
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: m */
    public List<KClass<? extends Object>> mo2018m() {
        m34253u();
        throw new ExceptionsH();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: o */
    public String mo2019o() {
        return INSTANCE.m34255b(mo1960k());
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: p */
    public Object mo2020p() {
        m34253u();
        throw new ExceptionsH();
    }

    @Override // p568kotlin.reflect.KClass
    /* JADX INFO: renamed from: r */
    public boolean mo2021r() {
        m34253u();
        throw new ExceptionsH();
    }

    public String toString() {
        return mo1960k().toString() + " (Kotlin reflection is not available)";
    }

    /* JADX INFO: renamed from: u */
    public final Void m34253u() {
        throw new KotlinReflectionNotSupportedError();
    }
}
