package p307f7;

import java.util.ArrayList;
import java.util.List;
import p017B7.MemberScope3;
import p080I7.ErasureProjectionComputer;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes2;
import p080I7.TypeConstructor;
import p080I7.TypeParameterUpperBoundEraser;
import p080I7.TypeProjection;
import p080I7.TypeProjectionImpl;
import p080I7.TypeSubstitution3;
import p080I7.TypeUsage;
import p080I7.Variance;
import p080I7.flexibleTypes2;
import p089J7.KotlinTypeRefiner;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p133O6.KotlinBuiltIns;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p417q7.ClassId;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: f7.g, reason: use source file name */
/* JADX INFO: compiled from: RawSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RawSubstitution extends TypeSubstitution3 {

    /* JADX INFO: renamed from: e */
    public static final a f13247e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final JavaTypeAttributes f13248f;

    /* JADX INFO: renamed from: g */
    public static final JavaTypeAttributes f13249g;

    /* JADX INFO: renamed from: c */
    public final RawProjectionComputer f13250c;

    /* JADX INFO: renamed from: d */
    public final TypeParameterUpperBoundEraser f13251d;

    /* JADX INFO: renamed from: f7.g$a */
    /* JADX INFO: compiled from: RawSubstitution.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: f7.g$b */
    /* JADX INFO: compiled from: RawSubstitution.kt */
    public static final class b extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ClassDescriptor f13252e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RawSubstitution f13253i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ KotlinType4 f13254j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ JavaTypeAttributes f13255k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ClassDescriptor classDescriptor, RawSubstitution rawSubstitution, KotlinType4 kotlinType4, JavaTypeAttributes javaTypeAttributes) {
            super(1);
            this.f13252e = classDescriptor;
            this.f13253i = rawSubstitution;
            this.f13254j = kotlinType4;
            this.f13255k = javaTypeAttributes;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            ClassId classIdM26263k;
            ClassDescriptor classDescriptorMo3050b;
            Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
            ClassDescriptor classDescriptor = this.f13252e;
            if (!(classDescriptor instanceof ClassDescriptor)) {
                classDescriptor = null;
            }
            if (classDescriptor == null || (classIdM26263k = DescriptorUtils2.m26263k(classDescriptor)) == null || (classDescriptorMo3050b = kotlinTypeRefiner.mo3050b(classIdM26263k)) == null || Intrinsics.m19854a(classDescriptorMo3050b, this.f13252e)) {
                return null;
            }
            return (KotlinType4) this.f13253i.m14965j(this.f13254j, classDescriptorMo3050b, this.f13255k).m21610c();
        }
    }

    static {
        TypeUsage typeUsage = TypeUsage.COMMON;
        f13248f = JavaTypeAttributes2.m14944b(typeUsage, false, true, null, 5, null).m14941l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        f13249g = JavaTypeAttributes2.m14944b(typeUsage, false, true, null, 5, null).m14941l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawSubstitution() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ KotlinType2 m14964l(RawSubstitution rawSubstitution, KotlinType2 kotlinType2, JavaTypeAttributes javaTypeAttributes, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            javaTypeAttributes = new JavaTypeAttributes(TypeUsage.COMMON, null, false, false, null, null, 62, null);
        }
        return rawSubstitution.m14966k(kotlinType2, javaTypeAttributes);
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: f */
    public boolean mo2509f() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final Tuples<KotlinType4, Boolean> m14965j(KotlinType4 kotlinType4, ClassDescriptor classDescriptor, JavaTypeAttributes javaTypeAttributes) {
        if (kotlinType4.mo2485J0().getParameters().isEmpty()) {
            return Tuples3.m21624a(kotlinType4, Boolean.FALSE);
        }
        if (KotlinBuiltIns.m4874c0(kotlinType4)) {
            TypeProjection typeProjection = kotlinType4.mo2483H0().get(0);
            Variance varianceMo2574a = typeProjection.mo2574a();
            KotlinType2 type = typeProjection.getType();
            Intrinsics.m19858e(type, "getType(...)");
            return Tuples3.m21624a(KotlinTypeFactory.m2534j(kotlinType4.mo2484I0(), kotlinType4.mo2485J0(), CollectionsJVM.m22317e(new TypeProjectionImpl(varianceMo2574a, m14966k(type, javaTypeAttributes))), kotlinType4.mo2486K0(), null, 16, null), Boolean.FALSE);
        }
        if (KotlinType3.m2544a(kotlinType4)) {
            return Tuples3.m21624a(ErrorUtils.m3455d(ErrorTypeKind.ERROR_RAW_TYPE, kotlinType4.mo2485J0().toString()), Boolean.FALSE);
        }
        MemberScope3 memberScope3Mo5797D = classDescriptor.mo5797D(this);
        Intrinsics.m19858e(memberScope3Mo5797D, "getMemberScope(...)");
        TypeAttributes2 typeAttributes2Mo2484I0 = kotlinType4.mo2484I0();
        TypeConstructor typeConstructorMo1811h = classDescriptor.mo1811h();
        Intrinsics.m19858e(typeConstructorMo1811h, "getTypeConstructor(...)");
        List<TypeParameterDescriptor> parameters = classDescriptor.mo1811h().getParameters();
        Intrinsics.m19858e(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(parameters, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
            RawProjectionComputer rawProjectionComputer = this.f13250c;
            Intrinsics.m19856c(typeParameterDescriptor);
            arrayList.add(ErasureProjectionComputer.m2831b(rawProjectionComputer, typeParameterDescriptor, javaTypeAttributes, this.f13251d, null, 8, null));
        }
        return Tuples3.m21624a(KotlinTypeFactory.m2536l(typeAttributes2Mo2484I0, typeConstructorMo1811h, arrayList, kotlinType4.mo2486K0(), memberScope3Mo5797D, new b(classDescriptor, this, kotlinType4, javaTypeAttributes)), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType2 m14966k(KotlinType2 kotlinType2, JavaTypeAttributes javaTypeAttributes) {
        ClassifierDescriptor classifierDescriptorMo1839w = kotlinType2.mo2485J0().mo1839w();
        if (classifierDescriptorMo1839w instanceof TypeParameterDescriptor) {
            return m14966k(this.f13251d.m2731c((TypeParameterDescriptor) classifierDescriptorMo1839w, javaTypeAttributes.m14939j(true)), javaTypeAttributes);
        }
        if (!(classifierDescriptorMo1839w instanceof ClassDescriptor)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + classifierDescriptorMo1839w).toString());
        }
        ClassifierDescriptor classifierDescriptorMo1839w2 = flexibleTypes2.m2506d(kotlinType2).mo2485J0().mo1839w();
        if (classifierDescriptorMo1839w2 instanceof ClassDescriptor) {
            Tuples<KotlinType4, Boolean> tuplesM14965j = m14965j(flexibleTypes2.m2505c(kotlinType2), (ClassDescriptor) classifierDescriptorMo1839w, f13248f);
            KotlinType4 kotlinType4M21608a = tuplesM14965j.m21608a();
            boolean zBooleanValue = tuplesM14965j.m21609b().booleanValue();
            Tuples<KotlinType4, Boolean> tuplesM14965j2 = m14965j(flexibleTypes2.m2506d(kotlinType2), (ClassDescriptor) classifierDescriptorMo1839w2, f13249g);
            KotlinType4 kotlinType4M21608a2 = tuplesM14965j2.m21608a();
            return (zBooleanValue || tuplesM14965j2.m21609b().booleanValue()) ? new RawType2(kotlinType4M21608a, kotlinType4M21608a2) : KotlinTypeFactory.m2529d(kotlinType4M21608a, kotlinType4M21608a2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + classifierDescriptorMo1839w2 + "\" while for lower it's \"" + classifierDescriptorMo1839w + '\"').toString());
    }

    @Override // p080I7.TypeSubstitution3
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public TypeProjectionImpl mo2508e(KotlinType2 key) {
        Intrinsics.m19859f(key, "key");
        return new TypeProjectionImpl(m14964l(this, key, null, 2, null));
    }

    public RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f13250c = rawProjectionComputer;
        this.f13251d = typeParameterUpperBoundEraser == null ? new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, null) : typeParameterUpperBoundEraser;
    }

    public /* synthetic */ RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? null : typeParameterUpperBoundEraser);
    }
}
