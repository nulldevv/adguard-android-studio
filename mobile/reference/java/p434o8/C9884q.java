package p434o8;

import ch.qos.logback.core.CoreConstants;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes2;
import p009A8.TypeProjection;
import p009A8.TypeProjectionImpl;
import p009A8.Variance;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p068G7.StandardNames;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.ModuleDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.findClassInModule;
import p323e7.NoWhenBranchMatchedException;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p368i8.ClassId;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.q */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9884q extends AbstractC9874g<b> {

    /* JADX INFO: renamed from: b */
    public static final a f38864b = new a(null);

    /* JADX INFO: renamed from: o8.q$a */
    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC9874g<?> m36828a(KotlinType2 argumentType) {
            Intrinsics3.m34267g(argumentType, "argumentType");
            if (KotlinType3.m314a(argumentType)) {
                return null;
            }
            KotlinType2 type = argumentType;
            int i10 = 0;
            while (KotlinBuiltIns.m3933c0(type)) {
                type = ((TypeProjection) _Collections.m28179M0(type.mo251H0())).getType();
                Intrinsics3.m34266f(type, "getType(...)");
                i10++;
            }
            ClassifierDescriptor classifierDescriptorMo290r = type.mo253J0().mo290r();
            if (classifierDescriptorMo290r instanceof ClassDescriptor) {
                ClassId classIdM37638k = DescriptorUtils2.m37638k(classifierDescriptorMo290r);
                return classIdM37638k == null ? new C9884q(new b.a(argumentType)) : new C9884q(classIdM37638k, i10);
            }
            if (!(classifierDescriptorMo290r instanceof TypeParameterDescriptor)) {
                return null;
            }
            ClassId classIdM29853m = ClassId.m29853m(StandardNames.a.f2794b.m29886l());
            Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
            return new C9884q(classIdM29853m, 0);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: o8.q$b */
    /* JADX INFO: compiled from: constantValues.kt */
    public static abstract class b {

        /* JADX INFO: renamed from: o8.q$b$a */
        /* JADX INFO: compiled from: constantValues.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            public final KotlinType2 f38865a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(KotlinType2 type) {
                super(null);
                Intrinsics3.m34267g(type, "type");
                this.f38865a = type;
            }

            /* JADX INFO: renamed from: a */
            public final KotlinType2 m36829a() {
                return this.f38865a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics3.m34262b(this.f38865a, ((a) obj).f38865a);
            }

            public int hashCode() {
                return this.f38865a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f38865a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }

        /* JADX INFO: renamed from: o8.q$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: constantValues.kt */
        public static final class C11671b extends b {

            /* JADX INFO: renamed from: a */
            public final ClassLiteralValue f38866a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11671b(ClassLiteralValue value) {
                super(null);
                Intrinsics3.m34267g(value, "value");
                this.f38866a = value;
            }

            /* JADX INFO: renamed from: a */
            public final int m36830a() {
                return this.f38866a.m36797c();
            }

            /* JADX INFO: renamed from: b */
            public final ClassId m36831b() {
                return this.f38866a.m36798d();
            }

            /* JADX INFO: renamed from: c */
            public final ClassLiteralValue m36832c() {
                return this.f38866a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C11671b) && Intrinsics3.m34262b(this.f38866a, ((C11671b) obj).f38866a);
            }

            public int hashCode() {
                return this.f38866a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f38866a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            }
        }

        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9884q(b value) {
        super(value);
        Intrinsics3.m34267g(value, "value");
    }

    @Override // p434o8.AbstractC9874g
    /* JADX INFO: renamed from: a */
    public KotlinType2 mo36789a(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        TypeAttributes2 typeAttributes2M411i = TypeAttributes2.f335i.m411i();
        ClassDescriptor classDescriptorM3962E = module.mo1431o().m3962E();
        Intrinsics3.m34266f(classDescriptorM3962E, "getKClass(...)");
        return KotlinTypeFactory.m301g(typeAttributes2M411i, classDescriptorM3962E, CollectionsJVM.m28616e(new TypeProjectionImpl(m36827c(module))));
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType2 m36827c(ModuleDescriptor module) {
        Intrinsics3.m34267g(module, "module");
        b bVarMo36799b = mo36799b();
        if (bVarMo36799b instanceof b.a) {
            return ((b.a) mo36799b()).m36829a();
        }
        if (!(bVarMo36799b instanceof b.C11671b)) {
            throw new NoWhenBranchMatchedException();
        }
        ClassLiteralValue classLiteralValueM36832c = ((b.C11671b) mo36799b()).m36832c();
        ClassId classIdM36795a = classLiteralValueM36832c.m36795a();
        int iM36796b = classLiteralValueM36832c.m36796b();
        ClassDescriptor classDescriptorM6987a = findClassInModule.m6987a(module, classIdM36795a);
        if (classDescriptorM6987a == null) {
            ErrorTypeKind errorTypeKind = ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE;
            String string = classIdM36795a.toString();
            Intrinsics3.m34266f(string, "toString(...)");
            return ErrorUtils.m1470d(errorTypeKind, string, String.valueOf(iM36796b));
        }
        KotlinType4 kotlinType4Mo6912r = classDescriptorM6987a.mo6912r();
        Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
        KotlinType2 kotlinType2M3318y = TypeUtils2.m3318y(kotlinType4Mo6912r);
        for (int i10 = 0; i10 < iM36796b; i10++) {
            kotlinType2M3318y = module.mo1431o().m3988l(Variance.INVARIANT, kotlinType2M3318y);
            Intrinsics3.m34266f(kotlinType2M3318y, "getArrayType(...)");
        }
        return kotlinType2M3318y;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9884q(ClassLiteralValue value) {
        this(new b.C11671b(value));
        Intrinsics3.m34267g(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C9884q(ClassId classId, int i10) {
        this(new ClassLiteralValue(classId, i10));
        Intrinsics3.m34267g(classId, "classId");
    }
}
