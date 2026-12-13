package p151Q6;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p133O6.CompanionObjectMapping;
import p133O6.PrimitiveType;
import p133O6.StandardNames;
import p142P6.FunctionTypeKind;
import p197V7.StringNumberConversions;
import p197V7.Strings2;
import p386n6.Collections5;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.FqNamesUtil;
import p417q7.Name2;
import p417q7.SpecialNames;
import p417q7.StandardClassIds;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q6.c, reason: use source file name */
/* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JavaToKotlinClassMap {

    /* JADX INFO: renamed from: a */
    public static final JavaToKotlinClassMap f4881a;

    /* JADX INFO: renamed from: b */
    public static final String f4882b;

    /* JADX INFO: renamed from: c */
    public static final String f4883c;

    /* JADX INFO: renamed from: d */
    public static final String f4884d;

    /* JADX INFO: renamed from: e */
    public static final String f4885e;

    /* JADX INFO: renamed from: f */
    public static final ClassId f4886f;

    /* JADX INFO: renamed from: g */
    public static final FqName f4887g;

    /* JADX INFO: renamed from: h */
    public static final ClassId f4888h;

    /* JADX INFO: renamed from: i */
    public static final ClassId f4889i;

    /* JADX INFO: renamed from: j */
    public static final ClassId f4890j;

    /* JADX INFO: renamed from: k */
    public static final HashMap<FqNameUnsafe, ClassId> f4891k;

    /* JADX INFO: renamed from: l */
    public static final HashMap<FqNameUnsafe, ClassId> f4892l;

    /* JADX INFO: renamed from: m */
    public static final HashMap<FqNameUnsafe, FqName> f4893m;

    /* JADX INFO: renamed from: n */
    public static final HashMap<FqNameUnsafe, FqName> f4894n;

    /* JADX INFO: renamed from: o */
    public static final HashMap<ClassId, ClassId> f4895o;

    /* JADX INFO: renamed from: p */
    public static final HashMap<ClassId, ClassId> f4896p;

    /* JADX INFO: renamed from: q */
    public static final List<a> f4897q;

    /* JADX INFO: renamed from: Q6.c$a */
    /* JADX INFO: compiled from: JavaToKotlinClassMap.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ClassId f4898a;

        /* JADX INFO: renamed from: b */
        public final ClassId f4899b;

        /* JADX INFO: renamed from: c */
        public final ClassId f4900c;

        public a(ClassId javaClass, ClassId kotlinReadOnly, ClassId kotlinMutable) {
            Intrinsics.m19859f(javaClass, "javaClass");
            Intrinsics.m19859f(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.m19859f(kotlinMutable, "kotlinMutable");
            this.f4898a = javaClass;
            this.f4899b = kotlinReadOnly;
            this.f4900c = kotlinMutable;
        }

        /* JADX INFO: renamed from: a */
        public final ClassId m5544a() {
            return this.f4898a;
        }

        /* JADX INFO: renamed from: b */
        public final ClassId m5545b() {
            return this.f4899b;
        }

        /* JADX INFO: renamed from: c */
        public final ClassId m5546c() {
            return this.f4900c;
        }

        /* JADX INFO: renamed from: d */
        public final ClassId m5547d() {
            return this.f4898a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m19854a(this.f4898a, aVar.f4898a) && Intrinsics.m19854a(this.f4899b, aVar.f4899b) && Intrinsics.m19854a(this.f4900c, aVar.f4900c);
        }

        public int hashCode() {
            return (((this.f4898a.hashCode() * 31) + this.f4899b.hashCode()) * 31) + this.f4900c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f4898a + ", kotlinReadOnly=" + this.f4899b + ", kotlinMutable=" + this.f4900c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }
    }

    static {
        JavaToKotlinClassMap javaToKotlinClassMap = new JavaToKotlinClassMap();
        f4881a = javaToKotlinClassMap;
        StringBuilder sb = new StringBuilder();
        FunctionTypeKind.a aVar = FunctionTypeKind.a.f4467e;
        sb.append(aVar.m5249b().toString());
        sb.append(CoreConstants.DOT);
        sb.append(aVar.m5248a());
        f4882b = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        FunctionTypeKind.b bVar = FunctionTypeKind.b.f4468e;
        sb2.append(bVar.m5249b().toString());
        sb2.append(CoreConstants.DOT);
        sb2.append(bVar.m5248a());
        f4883c = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        FunctionTypeKind.d dVar = FunctionTypeKind.d.f4470e;
        sb3.append(dVar.m5249b().toString());
        sb3.append(CoreConstants.DOT);
        sb3.append(dVar.m5248a());
        f4884d = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        FunctionTypeKind.c cVar = FunctionTypeKind.c.f4469e;
        sb4.append(cVar.m5249b().toString());
        sb4.append(CoreConstants.DOT);
        sb4.append(cVar.m5248a());
        f4885e = sb4.toString();
        ClassId classIdM23550m = ClassId.m23550m(new FqName("kotlin.jvm.functions.FunctionN"));
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        f4886f = classIdM23550m;
        FqName fqNameM23551b = classIdM23550m.m23551b();
        Intrinsics.m19858e(fqNameM23551b, "asSingleFqName(...)");
        f4887g = fqNameM23551b;
        StandardClassIds standardClassIds = StandardClassIds.f19963a;
        f4888h = standardClassIds.m23615k();
        f4889i = standardClassIds.m23614j();
        f4890j = javaToKotlinClassMap.m5534g(Class.class);
        f4891k = new HashMap<>();
        f4892l = new HashMap<>();
        f4893m = new HashMap<>();
        f4894n = new HashMap<>();
        f4895o = new HashMap<>();
        f4896p = new HashMap<>();
        ClassId classIdM23550m2 = ClassId.m23550m(StandardNames.a.f4120U);
        Intrinsics.m19858e(classIdM23550m2, "topLevel(...)");
        FqName fqName = StandardNames.a.f4131c0;
        FqName fqNameM23555h = classIdM23550m2.m23555h();
        FqName fqNameM23555h2 = classIdM23550m2.m23555h();
        Intrinsics.m19858e(fqNameM23555h2, "getPackageFqName(...)");
        a aVar2 = new a(javaToKotlinClassMap.m5534g(Iterable.class), classIdM23550m2, new ClassId(fqNameM23555h, FqNamesUtil.m23591g(fqName, fqNameM23555h2), false));
        ClassId classIdM23550m3 = ClassId.m23550m(StandardNames.a.f4119T);
        Intrinsics.m19858e(classIdM23550m3, "topLevel(...)");
        FqName fqName2 = StandardNames.a.f4129b0;
        FqName fqNameM23555h3 = classIdM23550m3.m23555h();
        FqName fqNameM23555h4 = classIdM23550m3.m23555h();
        Intrinsics.m19858e(fqNameM23555h4, "getPackageFqName(...)");
        a aVar3 = new a(javaToKotlinClassMap.m5534g(Iterator.class), classIdM23550m3, new ClassId(fqNameM23555h3, FqNamesUtil.m23591g(fqName2, fqNameM23555h4), false));
        ClassId classIdM23550m4 = ClassId.m23550m(StandardNames.a.f4121V);
        Intrinsics.m19858e(classIdM23550m4, "topLevel(...)");
        FqName fqName3 = StandardNames.a.f4133d0;
        FqName fqNameM23555h5 = classIdM23550m4.m23555h();
        FqName fqNameM23555h6 = classIdM23550m4.m23555h();
        Intrinsics.m19858e(fqNameM23555h6, "getPackageFqName(...)");
        a aVar4 = new a(javaToKotlinClassMap.m5534g(Collection.class), classIdM23550m4, new ClassId(fqNameM23555h5, FqNamesUtil.m23591g(fqName3, fqNameM23555h6), false));
        ClassId classIdM23550m5 = ClassId.m23550m(StandardNames.a.f4122W);
        Intrinsics.m19858e(classIdM23550m5, "topLevel(...)");
        FqName fqName4 = StandardNames.a.f4135e0;
        FqName fqNameM23555h7 = classIdM23550m5.m23555h();
        FqName fqNameM23555h8 = classIdM23550m5.m23555h();
        Intrinsics.m19858e(fqNameM23555h8, "getPackageFqName(...)");
        a aVar5 = new a(javaToKotlinClassMap.m5534g(List.class), classIdM23550m5, new ClassId(fqNameM23555h7, FqNamesUtil.m23591g(fqName4, fqNameM23555h8), false));
        ClassId classIdM23550m6 = ClassId.m23550m(StandardNames.a.f4124Y);
        Intrinsics.m19858e(classIdM23550m6, "topLevel(...)");
        FqName fqName5 = StandardNames.a.f4139g0;
        FqName fqNameM23555h9 = classIdM23550m6.m23555h();
        FqName fqNameM23555h10 = classIdM23550m6.m23555h();
        Intrinsics.m19858e(fqNameM23555h10, "getPackageFqName(...)");
        a aVar6 = new a(javaToKotlinClassMap.m5534g(Set.class), classIdM23550m6, new ClassId(fqNameM23555h9, FqNamesUtil.m23591g(fqName5, fqNameM23555h10), false));
        ClassId classIdM23550m7 = ClassId.m23550m(StandardNames.a.f4123X);
        Intrinsics.m19858e(classIdM23550m7, "topLevel(...)");
        FqName fqName6 = StandardNames.a.f4137f0;
        FqName fqNameM23555h11 = classIdM23550m7.m23555h();
        FqName fqNameM23555h12 = classIdM23550m7.m23555h();
        Intrinsics.m19858e(fqNameM23555h12, "getPackageFqName(...)");
        a aVar7 = new a(javaToKotlinClassMap.m5534g(ListIterator.class), classIdM23550m7, new ClassId(fqNameM23555h11, FqNamesUtil.m23591g(fqName6, fqNameM23555h12), false));
        FqName fqName7 = StandardNames.a.f4125Z;
        ClassId classIdM23550m8 = ClassId.m23550m(fqName7);
        Intrinsics.m19858e(classIdM23550m8, "topLevel(...)");
        FqName fqName8 = StandardNames.a.f4141h0;
        FqName fqNameM23555h13 = classIdM23550m8.m23555h();
        FqName fqNameM23555h14 = classIdM23550m8.m23555h();
        Intrinsics.m19858e(fqNameM23555h14, "getPackageFqName(...)");
        a aVar8 = new a(javaToKotlinClassMap.m5534g(Map.class), classIdM23550m8, new ClassId(fqNameM23555h13, FqNamesUtil.m23591g(fqName8, fqNameM23555h14), false));
        ClassId classIdM23553d = ClassId.m23550m(fqName7).m23553d(StandardNames.a.f4127a0.m23567g());
        Intrinsics.m19858e(classIdM23553d, "createNestedClassId(...)");
        FqName fqName9 = StandardNames.a.f4143i0;
        FqName fqNameM23555h15 = classIdM23553d.m23555h();
        FqName fqNameM23555h16 = classIdM23553d.m23555h();
        Intrinsics.m19858e(fqNameM23555h16, "getPackageFqName(...)");
        FqName fqNameM23591g = FqNamesUtil.m23591g(fqName9, fqNameM23555h16);
        List<a> listM22328p = Collections5.m22328p(aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, new a(javaToKotlinClassMap.m5534g(Map.Entry.class), classIdM23553d, new ClassId(fqNameM23555h15, fqNameM23591g, false)));
        f4897q = listM22328p;
        javaToKotlinClassMap.m5533f(Object.class, StandardNames.a.f4128b);
        javaToKotlinClassMap.m5533f(String.class, StandardNames.a.f4140h);
        javaToKotlinClassMap.m5533f(CharSequence.class, StandardNames.a.f4138g);
        javaToKotlinClassMap.m5532e(Throwable.class, StandardNames.a.f4166u);
        javaToKotlinClassMap.m5533f(Cloneable.class, StandardNames.a.f4132d);
        javaToKotlinClassMap.m5533f(Number.class, StandardNames.a.f4160r);
        javaToKotlinClassMap.m5532e(Comparable.class, StandardNames.a.f4168v);
        javaToKotlinClassMap.m5533f(Enum.class, StandardNames.a.f4162s);
        javaToKotlinClassMap.m5532e(Annotation.class, StandardNames.a.f4100G);
        Iterator<a> it = listM22328p.iterator();
        while (it.hasNext()) {
            f4881a.m5531d(it.next());
        }
        for (JvmPrimitiveType jvmPrimitiveType : JvmPrimitiveType.values()) {
            JavaToKotlinClassMap javaToKotlinClassMap2 = f4881a;
            ClassId classIdM23550m9 = ClassId.m23550m(jvmPrimitiveType.getWrapperFqName());
            Intrinsics.m19858e(classIdM23550m9, "topLevel(...)");
            PrimitiveType primitiveType = jvmPrimitiveType.getPrimitiveType();
            Intrinsics.m19858e(primitiveType, "getPrimitiveType(...)");
            ClassId classIdM23550m10 = ClassId.m23550m(StandardNames.m4960c(primitiveType));
            Intrinsics.m19858e(classIdM23550m10, "topLevel(...)");
            javaToKotlinClassMap2.m5528a(classIdM23550m9, classIdM23550m10);
        }
        for (ClassId classId : CompanionObjectMapping.f4020a.m4834a()) {
            JavaToKotlinClassMap javaToKotlinClassMap3 = f4881a;
            ClassId classIdM23550m11 = ClassId.m23550m(new FqName("kotlin.jvm.internal." + classId.m23557j().m23597e() + "CompanionObject"));
            Intrinsics.m19858e(classIdM23550m11, "topLevel(...)");
            ClassId classIdM23553d2 = classId.m23553d(SpecialNames.f19915d);
            Intrinsics.m19858e(classIdM23553d2, "createNestedClassId(...)");
            javaToKotlinClassMap3.m5528a(classIdM23550m11, classIdM23553d2);
        }
        for (int i9 = 0; i9 < 23; i9++) {
            JavaToKotlinClassMap javaToKotlinClassMap4 = f4881a;
            ClassId classIdM23550m12 = ClassId.m23550m(new FqName("kotlin.jvm.functions.Function" + i9));
            Intrinsics.m19858e(classIdM23550m12, "topLevel(...)");
            javaToKotlinClassMap4.m5528a(classIdM23550m12, StandardNames.m4958a(i9));
            javaToKotlinClassMap4.m5530c(new FqName(f4883c + i9), f4888h);
        }
        for (int i10 = 0; i10 < 22; i10++) {
            FunctionTypeKind.c cVar2 = FunctionTypeKind.c.f4469e;
            f4881a.m5530c(new FqName((cVar2.m5249b().toString() + CoreConstants.DOT + cVar2.m5248a()) + i10), f4888h);
        }
        JavaToKotlinClassMap javaToKotlinClassMap5 = f4881a;
        FqName fqNameM23583l = StandardNames.a.f4130c.m23583l();
        Intrinsics.m19858e(fqNameM23583l, "toSafe(...)");
        javaToKotlinClassMap5.m5530c(fqNameM23583l, javaToKotlinClassMap5.m5534g(Void.class));
    }

    /* JADX INFO: renamed from: a */
    public final void m5528a(ClassId classId, ClassId classId2) {
        m5529b(classId, classId2);
        FqName fqNameM23551b = classId2.m23551b();
        Intrinsics.m19858e(fqNameM23551b, "asSingleFqName(...)");
        m5530c(fqNameM23551b, classId);
    }

    /* JADX INFO: renamed from: b */
    public final void m5529b(ClassId classId, ClassId classId2) {
        HashMap<FqNameUnsafe, ClassId> map = f4891k;
        FqNameUnsafe fqNameUnsafeM23570j = classId.m23551b().m23570j();
        Intrinsics.m19858e(fqNameUnsafeM23570j, "toUnsafe(...)");
        map.put(fqNameUnsafeM23570j, classId2);
    }

    /* JADX INFO: renamed from: c */
    public final void m5530c(FqName fqName, ClassId classId) {
        HashMap<FqNameUnsafe, ClassId> map = f4892l;
        FqNameUnsafe fqNameUnsafeM23570j = fqName.m23570j();
        Intrinsics.m19858e(fqNameUnsafeM23570j, "toUnsafe(...)");
        map.put(fqNameUnsafeM23570j, classId);
    }

    /* JADX INFO: renamed from: d */
    public final void m5531d(a aVar) {
        ClassId classIdM5544a = aVar.m5544a();
        ClassId classIdM5545b = aVar.m5545b();
        ClassId classIdM5546c = aVar.m5546c();
        m5528a(classIdM5544a, classIdM5545b);
        FqName fqNameM23551b = classIdM5546c.m23551b();
        Intrinsics.m19858e(fqNameM23551b, "asSingleFqName(...)");
        m5530c(fqNameM23551b, classIdM5544a);
        f4895o.put(classIdM5546c, classIdM5545b);
        f4896p.put(classIdM5545b, classIdM5546c);
        FqName fqNameM23551b2 = classIdM5545b.m23551b();
        Intrinsics.m19858e(fqNameM23551b2, "asSingleFqName(...)");
        FqName fqNameM23551b3 = classIdM5546c.m23551b();
        Intrinsics.m19858e(fqNameM23551b3, "asSingleFqName(...)");
        HashMap<FqNameUnsafe, FqName> map = f4893m;
        FqNameUnsafe fqNameUnsafeM23570j = classIdM5546c.m23551b().m23570j();
        Intrinsics.m19858e(fqNameUnsafeM23570j, "toUnsafe(...)");
        map.put(fqNameUnsafeM23570j, fqNameM23551b2);
        HashMap<FqNameUnsafe, FqName> map2 = f4894n;
        FqNameUnsafe fqNameUnsafeM23570j2 = fqNameM23551b2.m23570j();
        Intrinsics.m19858e(fqNameUnsafeM23570j2, "toUnsafe(...)");
        map2.put(fqNameUnsafeM23570j2, fqNameM23551b3);
    }

    /* JADX INFO: renamed from: e */
    public final void m5532e(Class<?> cls, FqName fqName) {
        ClassId classIdM5534g = m5534g(cls);
        ClassId classIdM23550m = ClassId.m23550m(fqName);
        Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
        m5528a(classIdM5534g, classIdM23550m);
    }

    /* JADX INFO: renamed from: f */
    public final void m5533f(Class<?> cls, FqNameUnsafe fqNameUnsafe) {
        FqName fqNameM23583l = fqNameUnsafe.m23583l();
        Intrinsics.m19858e(fqNameM23583l, "toSafe(...)");
        m5532e(cls, fqNameM23583l);
    }

    /* JADX INFO: renamed from: g */
    public final ClassId m5534g(Class<?> cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            ClassId classIdM23550m = ClassId.m23550m(new FqName(cls.getCanonicalName()));
            Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
            return classIdM23550m;
        }
        ClassId classIdM23553d = m5534g(declaringClass).m23553d(Name2.m23594j(cls.getSimpleName()));
        Intrinsics.m19858e(classIdM23553d, "createNestedClassId(...)");
        return classIdM23553d;
    }

    /* JADX INFO: renamed from: h */
    public final FqName m5535h() {
        return f4887g;
    }

    /* JADX INFO: renamed from: i */
    public final List<a> m5536i() {
        return f4897q;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m5537j(FqNameUnsafe fqNameUnsafe, String str) {
        Integer numM7120m;
        String strM23573b = fqNameUnsafe.m23573b();
        Intrinsics.m19858e(strM23573b, "asString(...)");
        String strM7163O0 = Strings2.m7163O0(strM23573b, str, "");
        return strM7163O0.length() > 0 && !Strings2.m7154J0(strM7163O0, '0', false, 2, null) && (numM7120m = StringNumberConversions.m7120m(strM7163O0)) != null && numM7120m.intValue() >= 23;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m5538k(FqNameUnsafe fqNameUnsafe) {
        return f4893m.containsKey(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m5539l(FqNameUnsafe fqNameUnsafe) {
        return f4894n.containsKey(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: m */
    public final ClassId m5540m(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return f4891k.get(fqName.m23570j());
    }

    /* JADX INFO: renamed from: n */
    public final ClassId m5541n(FqNameUnsafe kotlinFqName) {
        Intrinsics.m19859f(kotlinFqName, "kotlinFqName");
        if (m5537j(kotlinFqName, f4882b)) {
            return f4886f;
        }
        if (m5537j(kotlinFqName, f4884d)) {
            return f4886f;
        }
        if (m5537j(kotlinFqName, f4883c)) {
            return f4888h;
        }
        return m5537j(kotlinFqName, f4885e) ? f4888h : f4892l.get(kotlinFqName);
    }

    /* JADX INFO: renamed from: o */
    public final FqName m5542o(FqNameUnsafe fqNameUnsafe) {
        return f4893m.get(fqNameUnsafe);
    }

    /* JADX INFO: renamed from: p */
    public final FqName m5543p(FqNameUnsafe fqNameUnsafe) {
        return f4894n.get(fqNameUnsafe);
    }
}
