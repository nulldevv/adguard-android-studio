package p088I7;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p068G7.CompanionObjectMapping;
import p068G7.PrimitiveType;
import p068G7.StandardNames;
import p078H7.FunctionTypeKind;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p334f7.Collections4;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.FqNamesUtil;
import p368i8.Name2;
import p368i8.SpecialNames;
import p368i8.StandardClassIds;
import p467r8.JvmPrimitiveType;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I7.c, reason: use source file name */
/* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaToKotlinClassMap {

    /* JADX INFO: renamed from: a */
    public static final JavaToKotlinClassMap f5450a;

    /* JADX INFO: renamed from: b */
    public static final String f5451b;

    /* JADX INFO: renamed from: c */
    public static final String f5452c;

    /* JADX INFO: renamed from: d */
    public static final String f5453d;

    /* JADX INFO: renamed from: e */
    public static final String f5454e;

    /* JADX INFO: renamed from: f */
    public static final ClassId f5455f;

    /* JADX INFO: renamed from: g */
    public static final FqName f5456g;

    /* JADX INFO: renamed from: h */
    public static final ClassId f5457h;

    /* JADX INFO: renamed from: i */
    public static final ClassId f5458i;

    /* JADX INFO: renamed from: j */
    public static final ClassId f5459j;

    /* JADX INFO: renamed from: k */
    public static final HashMap<FqNameUnsafe, ClassId> f5460k;

    /* JADX INFO: renamed from: l */
    public static final HashMap<FqNameUnsafe, ClassId> f5461l;

    /* JADX INFO: renamed from: m */
    public static final HashMap<FqNameUnsafe, FqName> f5462m;

    /* JADX INFO: renamed from: n */
    public static final HashMap<FqNameUnsafe, FqName> f5463n;

    /* JADX INFO: renamed from: o */
    public static final HashMap<ClassId, ClassId> f5464o;

    /* JADX INFO: renamed from: p */
    public static final HashMap<ClassId, ClassId> f5465p;

    /* JADX INFO: renamed from: q */
    public static final List<a> f5466q;

    /* JADX INFO: renamed from: I7.c$a */
    /* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ClassId f5467a;

        /* JADX INFO: renamed from: b */
        public final ClassId f5468b;

        /* JADX INFO: renamed from: c */
        public final ClassId f5469c;

        public a(ClassId javaClass, ClassId kotlinReadOnly, ClassId kotlinMutable) {
            Intrinsics3.m34267g(javaClass, "javaClass");
            Intrinsics3.m34267g(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics3.m34267g(kotlinMutable, "kotlinMutable");
            this.f5467a = javaClass;
            this.f5468b = kotlinReadOnly;
            this.f5469c = kotlinMutable;
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m6393a() {
            return this.f5467a;
        }

        /* JADX INFO: renamed from: b */
        public final ClassId m6394b() {
            return this.f5468b;
        }

        /* JADX INFO: renamed from: c */
        public final ClassId m6395c() {
            return this.f5469c;
        }

        /* JADX INFO: renamed from: d */
        public final ClassId m6396d() {
            return this.f5467a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics3.m34262b(this.f5467a, aVar.f5467a) && Intrinsics3.m34262b(this.f5468b, aVar.f5468b) && Intrinsics3.m34262b(this.f5469c, aVar.f5469c);
        }

        public int hashCode() {
            return (((this.f5467a.hashCode() * 31) + this.f5468b.hashCode()) * 31) + this.f5469c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f5467a + ", kotlinReadOnly=" + this.f5468b + ", kotlinMutable=" + this.f5469c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    static {
        JavaToKotlinClassMap javaToKotlinClassMap = new JavaToKotlinClassMap();
        f5450a = javaToKotlinClassMap;
        StringBuilder sb = new StringBuilder();
        FunctionTypeKind.a aVar = FunctionTypeKind.a.f3269e;
        sb.append(aVar.m4452b().toString());
        sb.append(CoreConstants.DOT);
        sb.append(aVar.m4451a());
        f5451b = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        FunctionTypeKind.b bVar = FunctionTypeKind.b.f3270e;
        sb2.append(bVar.m4452b().toString());
        sb2.append(CoreConstants.DOT);
        sb2.append(bVar.m4451a());
        f5452c = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        FunctionTypeKind.d dVar = FunctionTypeKind.d.f3272e;
        sb3.append(dVar.m4452b().toString());
        sb3.append(CoreConstants.DOT);
        sb3.append(dVar.m4451a());
        f5453d = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        FunctionTypeKind.c cVar = FunctionTypeKind.c.f3271e;
        sb4.append(cVar.m4452b().toString());
        sb4.append(CoreConstants.DOT);
        sb4.append(cVar.m4451a());
        f5454e = sb4.toString();
        ClassId classIdM29853m = ClassId.m29853m(new FqName("kotlin.jvm.functions.FunctionN"));
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        f5455f = classIdM29853m;
        FqName fqNameM29854b = classIdM29853m.m29854b();
        Intrinsics3.m34266f(fqNameM29854b, "asSingleFqName(...)");
        f5456g = fqNameM29854b;
        StandardClassIds standardClassIds = StandardClassIds.f33825a;
        f5457h = standardClassIds.m29918k();
        f5458i = standardClassIds.m29917j();
        f5459j = javaToKotlinClassMap.m6383g(Class.class);
        f5460k = new HashMap<>();
        f5461l = new HashMap<>();
        f5462m = new HashMap<>();
        f5463n = new HashMap<>();
        f5464o = new HashMap<>();
        f5465p = new HashMap<>();
        ClassId classIdM29853m2 = ClassId.m29853m(StandardNames.a.f2786U);
        Intrinsics3.m34266f(classIdM29853m2, "topLevel(...)");
        FqName fqName = StandardNames.a.f2797c0;
        FqName fqNameM29858h = classIdM29853m2.m29858h();
        FqName fqNameM29858h2 = classIdM29853m2.m29858h();
        Intrinsics3.m34266f(fqNameM29858h2, "getPackageFqName(...)");
        a aVar2 = new a(javaToKotlinClassMap.m6383g(Iterable.class), classIdM29853m2, new ClassId(fqNameM29858h, FqNamesUtil.m29894g(fqName, fqNameM29858h2), false));
        ClassId classIdM29853m3 = ClassId.m29853m(StandardNames.a.f2785T);
        Intrinsics3.m34266f(classIdM29853m3, "topLevel(...)");
        FqName fqName2 = StandardNames.a.f2795b0;
        FqName fqNameM29858h3 = classIdM29853m3.m29858h();
        FqName fqNameM29858h4 = classIdM29853m3.m29858h();
        Intrinsics3.m34266f(fqNameM29858h4, "getPackageFqName(...)");
        a aVar3 = new a(javaToKotlinClassMap.m6383g(Iterator.class), classIdM29853m3, new ClassId(fqNameM29858h3, FqNamesUtil.m29894g(fqName2, fqNameM29858h4), false));
        ClassId classIdM29853m4 = ClassId.m29853m(StandardNames.a.f2787V);
        Intrinsics3.m34266f(classIdM29853m4, "topLevel(...)");
        FqName fqName3 = StandardNames.a.f2799d0;
        FqName fqNameM29858h5 = classIdM29853m4.m29858h();
        FqName fqNameM29858h6 = classIdM29853m4.m29858h();
        Intrinsics3.m34266f(fqNameM29858h6, "getPackageFqName(...)");
        a aVar4 = new a(javaToKotlinClassMap.m6383g(Collection.class), classIdM29853m4, new ClassId(fqNameM29858h5, FqNamesUtil.m29894g(fqName3, fqNameM29858h6), false));
        ClassId classIdM29853m5 = ClassId.m29853m(StandardNames.a.f2788W);
        Intrinsics3.m34266f(classIdM29853m5, "topLevel(...)");
        FqName fqName4 = StandardNames.a.f2801e0;
        FqName fqNameM29858h7 = classIdM29853m5.m29858h();
        FqName fqNameM29858h8 = classIdM29853m5.m29858h();
        Intrinsics3.m34266f(fqNameM29858h8, "getPackageFqName(...)");
        a aVar5 = new a(javaToKotlinClassMap.m6383g(List.class), classIdM29853m5, new ClassId(fqNameM29858h7, FqNamesUtil.m29894g(fqName4, fqNameM29858h8), false));
        ClassId classIdM29853m6 = ClassId.m29853m(StandardNames.a.f2790Y);
        Intrinsics3.m34266f(classIdM29853m6, "topLevel(...)");
        FqName fqName5 = StandardNames.a.f2805g0;
        FqName fqNameM29858h9 = classIdM29853m6.m29858h();
        FqName fqNameM29858h10 = classIdM29853m6.m29858h();
        Intrinsics3.m34266f(fqNameM29858h10, "getPackageFqName(...)");
        a aVar6 = new a(javaToKotlinClassMap.m6383g(Set.class), classIdM29853m6, new ClassId(fqNameM29858h9, FqNamesUtil.m29894g(fqName5, fqNameM29858h10), false));
        ClassId classIdM29853m7 = ClassId.m29853m(StandardNames.a.f2789X);
        Intrinsics3.m34266f(classIdM29853m7, "topLevel(...)");
        FqName fqName6 = StandardNames.a.f2803f0;
        FqName fqNameM29858h11 = classIdM29853m7.m29858h();
        FqName fqNameM29858h12 = classIdM29853m7.m29858h();
        Intrinsics3.m34266f(fqNameM29858h12, "getPackageFqName(...)");
        a aVar7 = new a(javaToKotlinClassMap.m6383g(ListIterator.class), classIdM29853m7, new ClassId(fqNameM29858h11, FqNamesUtil.m29894g(fqName6, fqNameM29858h12), false));
        FqName fqName7 = StandardNames.a.f2791Z;
        ClassId classIdM29853m8 = ClassId.m29853m(fqName7);
        Intrinsics3.m34266f(classIdM29853m8, "topLevel(...)");
        FqName fqName8 = StandardNames.a.f2807h0;
        FqName fqNameM29858h13 = classIdM29853m8.m29858h();
        FqName fqNameM29858h14 = classIdM29853m8.m29858h();
        Intrinsics3.m34266f(fqNameM29858h14, "getPackageFqName(...)");
        a aVar8 = new a(javaToKotlinClassMap.m6383g(Map.class), classIdM29853m8, new ClassId(fqNameM29858h13, FqNamesUtil.m29894g(fqName8, fqNameM29858h14), false));
        ClassId classIdM29856d = ClassId.m29853m(fqName7).m29856d(StandardNames.a.f2793a0.m29870g());
        Intrinsics3.m34266f(classIdM29856d, "createNestedClassId(...)");
        FqName fqName9 = StandardNames.a.f2809i0;
        FqName fqNameM29858h15 = classIdM29856d.m29858h();
        FqName fqNameM29858h16 = classIdM29856d.m29858h();
        Intrinsics3.m34266f(fqNameM29858h16, "getPackageFqName(...)");
        FqName fqNameM29894g = FqNamesUtil.m29894g(fqName9, fqNameM29858h16);
        List<a> listM28627p = Collections4.m28627p(aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, new a(javaToKotlinClassMap.m6383g(Map.Entry.class), classIdM29856d, new ClassId(fqNameM29858h15, fqNameM29894g, false)));
        f5466q = listM28627p;
        javaToKotlinClassMap.m6382f(Object.class, StandardNames.a.f2794b);
        javaToKotlinClassMap.m6382f(String.class, StandardNames.a.f2806h);
        javaToKotlinClassMap.m6382f(CharSequence.class, StandardNames.a.f2804g);
        javaToKotlinClassMap.m6381e(Throwable.class, StandardNames.a.f2832u);
        javaToKotlinClassMap.m6382f(Cloneable.class, StandardNames.a.f2798d);
        javaToKotlinClassMap.m6382f(Number.class, StandardNames.a.f2826r);
        javaToKotlinClassMap.m6381e(Comparable.class, StandardNames.a.f2834v);
        javaToKotlinClassMap.m6382f(Enum.class, StandardNames.a.f2828s);
        javaToKotlinClassMap.m6381e(Annotation.class, StandardNames.a.f2766G);
        Iterator<a> it = listM28627p.iterator();
        while (it.hasNext()) {
            f5450a.m6380d(it.next());
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            JavaToKotlinClassMap javaToKotlinClassMap2 = f5450a;
            ClassId classIdM29853m9 = ClassId.m29853m(jvmPrimitiveType.getWrapperFqName());
            Intrinsics3.m34266f(classIdM29853m9, "topLevel(...)");
            PrimitiveType primitiveType = jvmPrimitiveType.getPrimitiveType();
            Intrinsics3.m34266f(primitiveType, "getPrimitiveType(...)");
            ClassId classIdM29853m10 = ClassId.m29853m(StandardNames.m4019c(primitiveType));
            Intrinsics3.m34266f(classIdM29853m10, "topLevel(...)");
            javaToKotlinClassMap2.m6377a(classIdM29853m9, classIdM29853m10);
        }
        for (ClassId classId : CompanionObjectMapping.f2686a.m3893a()) {
            JavaToKotlinClassMap javaToKotlinClassMap3 = f5450a;
            ClassId classIdM29853m11 = ClassId.m29853m(new FqName("kotlin.jvm.internal." + classId.m29860j().m29900d() + "CompanionObject"));
            Intrinsics3.m34266f(classIdM29853m11, "topLevel(...)");
            ClassId classIdM29856d2 = classId.m29856d(SpecialNames.f33777d);
            Intrinsics3.m34266f(classIdM29856d2, "createNestedClassId(...)");
            javaToKotlinClassMap3.m6377a(classIdM29853m11, classIdM29856d2);
        }
        for (int i10 = 0; i10 < 23; i10++) {
            JavaToKotlinClassMap javaToKotlinClassMap4 = f5450a;
            ClassId classIdM29853m12 = ClassId.m29853m(new FqName("kotlin.jvm.functions.Function" + i10));
            Intrinsics3.m34266f(classIdM29853m12, "topLevel(...)");
            javaToKotlinClassMap4.m6377a(classIdM29853m12, StandardNames.m4017a(i10));
            javaToKotlinClassMap4.m6379c(new FqName(f5452c + i10), f5457h);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            FunctionTypeKind.c cVar2 = FunctionTypeKind.c.f3271e;
            f5450a.m6379c(new FqName((cVar2.m4452b().toString() + CoreConstants.DOT + cVar2.m4451a()) + i11), f5457h);
        }
        JavaToKotlinClassMap javaToKotlinClassMap5 = f5450a;
        FqName fqNameM29886l = StandardNames.a.f2796c.m29886l();
        Intrinsics3.m34266f(fqNameM29886l, "toSafe(...)");
        javaToKotlinClassMap5.m6379c(fqNameM29886l, javaToKotlinClassMap5.m6383g(Void.class));
    }

    /* JADX INFO: renamed from: a */
    public final void m6377a(ClassId classId, ClassId classId2) {
        m6378b(classId, classId2);
        FqName fqNameM29854b = classId2.m29854b();
        Intrinsics3.m34266f(fqNameM29854b, "asSingleFqName(...)");
        m6379c(fqNameM29854b, classId);
    }

    /* JADX INFO: renamed from: b */
    public final void m6378b(ClassId classId, ClassId classId2) {
        HashMap<FqNameUnsafe, ClassId> map = f5460k;
        FqNameUnsafe fqNameUnsafeM29873j = classId.m29854b().m29873j();
        Intrinsics3.m34266f(fqNameUnsafeM29873j, "toUnsafe(...)");
        map.put(fqNameUnsafeM29873j, classId2);
    }

    /* JADX INFO: renamed from: c */
    public final void m6379c(FqName fqName, ClassId classId) {
        HashMap<FqNameUnsafe, ClassId> map = f5461l;
        FqNameUnsafe fqNameUnsafeM29873j = fqName.m29873j();
        Intrinsics3.m34266f(fqNameUnsafeM29873j, "toUnsafe(...)");
        map.put(fqNameUnsafeM29873j, classId);
    }

    /* JADX INFO: renamed from: d */
    public final void m6380d(a aVar) {
        ClassId classIdM6393a = aVar.m6393a();
        ClassId classIdM6394b = aVar.m6394b();
        ClassId classIdM6395c = aVar.m6395c();
        m6377a(classIdM6393a, classIdM6394b);
        FqName fqNameM29854b = classIdM6395c.m29854b();
        Intrinsics3.m34266f(fqNameM29854b, "asSingleFqName(...)");
        m6379c(fqNameM29854b, classIdM6393a);
        f5464o.put(classIdM6395c, classIdM6394b);
        f5465p.put(classIdM6394b, classIdM6395c);
        FqName fqNameM29854b2 = classIdM6394b.m29854b();
        Intrinsics3.m34266f(fqNameM29854b2, "asSingleFqName(...)");
        FqName fqNameM29854b3 = classIdM6395c.m29854b();
        Intrinsics3.m34266f(fqNameM29854b3, "asSingleFqName(...)");
        HashMap<FqNameUnsafe, FqName> map = f5462m;
        FqNameUnsafe fqNameUnsafeM29873j = classIdM6395c.m29854b().m29873j();
        Intrinsics3.m34266f(fqNameUnsafeM29873j, "toUnsafe(...)");
        map.put(fqNameUnsafeM29873j, fqNameM29854b2);
        HashMap<FqNameUnsafe, FqName> map2 = f5463n;
        FqNameUnsafe fqNameUnsafeM29873j2 = fqNameM29854b2.m29873j();
        Intrinsics3.m34266f(fqNameUnsafeM29873j2, "toUnsafe(...)");
        map2.put(fqNameUnsafeM29873j2, fqNameM29854b3);
    }

    /* JADX INFO: renamed from: e */
    public final void m6381e(Class<?> cls, FqName fqName) {
        ClassId classIdM6383g = m6383g(cls);
        ClassId classIdM29853m = ClassId.m29853m(fqName);
        Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
        m6377a(classIdM6383g, classIdM29853m);
    }

    /* JADX INFO: renamed from: f */
    public final void m6382f(Class<?> cls, FqNameUnsafe fqNameUnsafe) {
        FqName fqNameM29886l = fqNameUnsafe.m29886l();
        Intrinsics3.m34266f(fqNameM29886l, "toSafe(...)");
        m6381e(cls, fqNameM29886l);
    }

    /* JADX INFO: renamed from: g */
    public final ClassId m6383g(Class<?> cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ClassId classIdM29853m = ClassId.m29853m(new FqName(cls.getCanonicalName()));
            Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
            return classIdM29853m;
        }
        ClassId classIdM29856d = m6383g(declaringClass).m29856d(Name2.m29897j(cls.getSimpleName()));
        Intrinsics3.m34266f(classIdM29856d, "createNestedClassId(...)");
        return classIdM29856d;
    }

    /* JADX INFO: renamed from: h */
    public final FqName m6384h() {
        return f5456g;
    }

    /* JADX INFO: renamed from: i */
    public final List<a> m6385i() {
        return f5466q;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m6386j(FqNameUnsafe fqNameUnsafe, String str) {
        Integer numM8974m;
        String strM29876b = fqNameUnsafe.m29876b();
        Intrinsics3.m34266f(strM29876b, "asString(...)");
        String strM9017O0 = Strings2.m9017O0(strM29876b, str, "");
        return strM9017O0.length() > 0 && !Strings2.m9008J0(strM9017O0, '0', false, 2, null) && (numM8974m = StringNumberConversions.m8974m(strM9017O0)) != null && numM8974m.intValue() >= 23;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m6387k(FqNameUnsafe fqNameUnsafe) {
        return f5462m.containsKey(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m6388l(FqNameUnsafe fqNameUnsafe) {
        return f5463n.containsKey(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: m */
    public final ClassId m6389m(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return f5460k.get(fqName.m29873j());
    }

    /* JADX INFO: renamed from: n */
    public final ClassId m6390n(FqNameUnsafe kotlinFqName) {
        Intrinsics3.m34267g(kotlinFqName, "kotlinFqName");
        if (m6386j(kotlinFqName, f5451b)) {
            return f5455f;
        }
        if (m6386j(kotlinFqName, f5453d)) {
            return f5455f;
        }
        if (m6386j(kotlinFqName, f5452c)) {
            return f5457h;
        }
        return m6386j(kotlinFqName, f5454e) ? f5457h : f5461l.get(kotlinFqName);
    }

    /* JADX INFO: renamed from: o */
    public final FqName m6391o(FqNameUnsafe fqNameUnsafe) {
        return f5462m.get(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: p */
    public final FqName m6392p(FqNameUnsafe fqNameUnsafe) {
        return f5463n.get(fqNameUnsafe);
    }
}
