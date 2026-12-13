package p477w7;

import ch.qos.logback.core.CoreConstants;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes2;
import p080I7.TypeProjection;
import p080I7.TypeProjectionImpl;
import p080I7.Variance;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p133O6.StandardNames;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.ModuleDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.findClassInModule;
import p376m6.NoWhenBranchMatchedException;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p417q7.ClassId;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.q */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7394q extends AbstractC7384g<b> {

    /* JADX INFO: renamed from: b */
    public static final a f21312b = new a(null);

    /* JADX INFO: renamed from: w7.q$a */
    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC7384g<?> m25685a(KotlinType2 argumentType) {
            Intrinsics.m19859f(argumentType, "argumentType");
            if (KotlinType3.m2544a(argumentType)) {
                return null;
            }
            KotlinType2 type = argumentType;
            int i9 = 0;
            while (KotlinBuiltIns.m4874c0(type)) {
                type = ((TypeProjection) _Collections.m21887M0(type.mo2483H0())).getType();
                Intrinsics.m19858e(type, "getType(...)");
                i9++;
            }
            ClassifierDescriptor classifierDescriptorMo1839w = type.mo2485J0().mo1839w();
            if (classifierDescriptorMo1839w instanceof ClassDescriptor) {
                ClassId classIdM26263k = DescriptorUtils2.m26263k(classifierDescriptorMo1839w);
                return classIdM26263k == null ? new C7394q(new b.a(argumentType)) : new C7394q(classIdM26263k, i9);
            }
            if (!(classifierDescriptorMo1839w instanceof TypeParameterDescriptor)) {
                return null;
            }
            ClassId classIdM23550m = ClassId.m23550m(StandardNames.a.f4128b.m23583l());
            Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
            return new C7394q(classIdM23550m, 0);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: w7.q$b */
    /* JADX INFO: compiled from: constantValues.kt */
    public static abstract class b {

        /* JADX INFO: renamed from: w7.q$b$a */
        /* JADX INFO: compiled from: constantValues.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final KotlinType2 f21313a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(KotlinType2 type) {
                super(null);
                Intrinsics.m19859f(type, "type");
                this.f21313a = type;
            }

            /* JADX INFO: renamed from: a */
            public final KotlinType2 m25686a() {
                return this.f21313a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.m19854a(this.f21313a, ((a) obj).f21313a);
            }

            public int hashCode() {
                return this.f21313a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f21313a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }

        /* JADX INFO: renamed from: w7.q$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: constantValues.kt */
        public static final class C7906b extends b {

            /* JADX INFO: renamed from: a */
            public final ClassLiteralValue f21314a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7906b(ClassLiteralValue value) {
                super(null);
                Intrinsics.m19859f(value, "value");
                this.f21314a = value;
            }

            /* JADX INFO: renamed from: a */
            public final int m25687a() {
                return this.f21314a.m25654c();
            }

            /* JADX INFO: renamed from: b */
            public final ClassId m25688b() {
                return this.f21314a.m25655d();
            }

            /* JADX INFO: renamed from: c */
            public final ClassLiteralValue m25689c() {
                return this.f21314a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C7906b) && Intrinsics.m19854a(this.f21314a, ((C7906b) obj).f21314a);
            }

            public int hashCode() {
                return this.f21314a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f21314a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7394q(b value) {
        super(value);
        Intrinsics.m19859f(value, "value");
    }

    @Override // p477w7.AbstractC7384g
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo25646a(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        TypeAttributes2 typeAttributes2M2640i = TypeAttributes2.f2252i.m2640i();
        ClassDescriptor classDescriptorM4903E = module.mo3424n().m4903E();
        Intrinsics.m19858e(classDescriptorM4903E, "getKClass(...)");
        return KotlinTypeFactory.m2531g(typeAttributes2M2640i, classDescriptorM4903E, CollectionsJVM.m22317e(new TypeProjectionImpl(m25684c(module))));
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType2 m25684c(ModuleDescriptor module) {
        Intrinsics.m19859f(module, "module");
        b bVarMo25656b = mo25656b();
        if (bVarMo25656b instanceof b.a) {
            return ((b.a) mo25656b()).m25686a();
        }
        if (!(bVarMo25656b instanceof b.C7906b)) {
            throw new NoWhenBranchMatchedException();
        }
        ClassLiteralValue classLiteralValueM25689c = ((b.C7906b) mo25656b()).m25689c();
        ClassId classIdM25652a = classLiteralValueM25689c.m25652a();
        int iM25653b = classLiteralValueM25689c.m25653b();
        ClassDescriptor classDescriptorM5866a = findClassInModule.m5866a(module, classIdM25652a);
        if (classDescriptorM5866a == null) {
            ErrorTypeKind errorTypeKind = ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE;
            String string = classIdM25652a.toString();
            Intrinsics.m19858e(string, "toString(...)");
            return ErrorUtils.m3455d(errorTypeKind, string, String.valueOf(iM25653b));
        }
        KotlinType4 kotlinType4Mo1936r = classDescriptorM5866a.mo1936r();
        Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
        KotlinType2 kotlinType2M4689y = TypeUtils2.m4689y(kotlinType4Mo1936r);
        for (int i9 = 0; i9 < iM25653b; i9++) {
            kotlinType2M4689y = module.mo3424n().m4929l(Variance.INVARIANT, kotlinType2M4689y);
            Intrinsics.m19858e(kotlinType2M4689y, "getArrayType(...)");
        }
        return kotlinType2M4689y;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7394q(ClassLiteralValue value) {
        this(new b.C7906b(value));
        Intrinsics.m19859f(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7394q(ClassId classId, int i9) {
        this(new ClassLiteralValue(classId, i9));
        Intrinsics.m19859f(classId, "classId");
    }
}
