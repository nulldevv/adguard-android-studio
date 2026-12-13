package p238X7;

import java.util.ArrayList;
import java.util.List;
import p009A8.ErasureProjectionComputer;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes2;
import p009A8.TypeConstructor;
import p009A8.TypeParameterUpperBoundEraser;
import p009A8.TypeProjection;
import p009A8.TypeProjectionImpl;
import p009A8.TypeSubstitution3;
import p009A8.TypeUsage;
import p009A8.Variance;
import p009A8.flexibleTypes2;
import p019B8.KotlinTypeRefiner;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p068G7.KotlinBuiltIns;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p368i8.ClassId;
import p456q8.DescriptorUtils2;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: X7.g, reason: use source file name */
/* JADX INFO: compiled from: RawSubstitution.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RawSubstitution extends TypeSubstitution3 {

    /* JADX INFO: renamed from: e */
    public static final a f12239e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final JavaTypeAttributes f12240f;

    /* JADX INFO: renamed from: g */
    public static final JavaTypeAttributes f12241g;

    /* JADX INFO: renamed from: c */
    public final RawProjectionComputer f12242c;

    /* JADX INFO: renamed from: d */
    public final TypeParameterUpperBoundEraser f12243d;

    /* JADX INFO: renamed from: X7.g$a */
    /* JADX INFO: compiled from: RawSubstitution.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: X7.g$b */
    /* JADX INFO: compiled from: RawSubstitution.kt */
    public static final class b extends Lambda implements Function1<KotlinTypeRefiner, KotlinType4> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ClassDescriptor f12244e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RawSubstitution f12245i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ KotlinType4 f12246j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ JavaTypeAttributes f12247k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ClassDescriptor classDescriptor, RawSubstitution rawSubstitution, KotlinType4 kotlinType4, JavaTypeAttributes javaTypeAttributes) {
            super(1);
            this.f12244e = classDescriptor;
            this.f12245i = rawSubstitution;
            this.f12246j = kotlinType4;
            this.f12247k = javaTypeAttributes;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType4 invoke(KotlinTypeRefiner kotlinTypeRefiner) {
            ClassId classIdM37638k;
            ClassDescriptor classDescriptorMo864b;
            Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
            ClassDescriptor classDescriptor = this.f12244e;
            if (!(classDescriptor instanceof ClassDescriptor)) {
                classDescriptor = null;
            }
            if (classDescriptor == null || (classIdM37638k = DescriptorUtils2.m37638k(classDescriptor)) == null || (classDescriptorMo864b = kotlinTypeRefiner.mo864b(classIdM37638k)) == null || Intrinsics3.m34262b(classDescriptorMo864b, this.f12244e)) {
                return null;
            }
            return (KotlinType4) this.f12245i.m13606j(this.f12246j, classDescriptorMo864b, this.f12247k).m27666c();
        }
    }

    static {
        TypeUsage typeUsage = TypeUsage.COMMON;
        f12240f = JavaTypeAttributes2.m13585b(typeUsage, false, true, null, 5, null).m13582l(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
        f12241g = JavaTypeAttributes2.m13585b(typeUsage, false, true, null, 5, null).m13582l(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RawSubstitution() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ KotlinType2 m13605l(RawSubstitution rawSubstitution, KotlinType2 kotlinType2, JavaTypeAttributes javaTypeAttributes, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            javaTypeAttributes = new JavaTypeAttributes(TypeUsage.COMMON, null, false, false, null, null, 62, null);
        }
        return rawSubstitution.m13607k(kotlinType2, javaTypeAttributes);
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: f */
    public boolean mo277f() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final Tuples<KotlinType4, Boolean> m13606j(KotlinType4 kotlinType4, ClassDescriptor classDescriptor, JavaTypeAttributes javaTypeAttributes) {
        if (kotlinType4.mo253J0().getParameters().isEmpty()) {
            return Tuples3.m27680a(kotlinType4, Boolean.FALSE);
        }
        if (KotlinBuiltIns.m3933c0(kotlinType4)) {
            TypeProjection typeProjection = kotlinType4.mo251H0().get(0);
            Variance varianceMo344a = typeProjection.mo344a();
            KotlinType2 type = typeProjection.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            return Tuples3.m27680a(KotlinTypeFactory.m304j(kotlinType4.mo252I0(), kotlinType4.mo253J0(), CollectionsJVM.m28616e(new TypeProjectionImpl(varianceMo344a, m13607k(type, javaTypeAttributes))), kotlinType4.mo254K0(), null, 16, null), Boolean.FALSE);
        }
        if (KotlinType3.m314a(kotlinType4)) {
            return Tuples3.m27680a(ErrorUtils.m1470d(ErrorTypeKind.ERROR_RAW_TYPE, kotlinType4.mo253J0().toString()), Boolean.FALSE);
        }
        MemberScope3 memberScope3Mo6916x = classDescriptor.mo6916x(this);
        Intrinsics3.m34266f(memberScope3Mo6916x, "getMemberScope(...)");
        TypeAttributes2 typeAttributes2Mo252I0 = kotlinType4.mo252I0();
        TypeConstructor typeConstructorMo4437h = classDescriptor.mo4437h();
        Intrinsics3.m34266f(typeConstructorMo4437h, "getTypeConstructor(...)");
        List<TypeParameterDescriptor> parameters = classDescriptor.mo4437h().getParameters();
        Intrinsics3.m34266f(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(parameters, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : parameters) {
            RawProjectionComputer rawProjectionComputer = this.f12242c;
            Intrinsics3.m34264d(typeParameterDescriptor);
            arrayList.add(ErasureProjectionComputer.m604b(rawProjectionComputer, typeParameterDescriptor, javaTypeAttributes, this.f12243d, null, 8, null));
        }
        return Tuples3.m27680a(KotlinTypeFactory.m306l(typeAttributes2Mo252I0, typeConstructorMo4437h, arrayList, kotlinType4.mo254K0(), memberScope3Mo6916x, new b(classDescriptor, this, kotlinType4, javaTypeAttributes)), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: k */
    public final KotlinType2 m13607k(KotlinType2 kotlinType2, JavaTypeAttributes javaTypeAttributes) {
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
            return m13607k(this.f12243d.m504c((TypeParameterDescriptor) classifierDescriptorMo290r, javaTypeAttributes.m13580j(true)), javaTypeAttributes);
        }
        if (!(classifierDescriptorMo290r instanceof ClassDescriptor)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + classifierDescriptorMo290r).toString());
        }
        ClassifierDescriptor classifierDescriptorMo290r2 = flexibleTypes2.m274d(kotlinType2).mo253J0().mo290r();
        if (classifierDescriptorMo290r2 instanceof ClassDescriptor) {
            Tuples<KotlinType4, Boolean> tuplesM13606j = m13606j(flexibleTypes2.m273c(kotlinType2), (ClassDescriptor) classifierDescriptorMo290r, f12240f);
            KotlinType4 kotlinType4M27664a = tuplesM13606j.m27664a();
            boolean zBooleanValue = tuplesM13606j.m27665b().booleanValue();
            Tuples<KotlinType4, Boolean> tuplesM13606j2 = m13606j(flexibleTypes2.m274d(kotlinType2), (ClassDescriptor) classifierDescriptorMo290r2, f12241g);
            KotlinType4 kotlinType4M27664a2 = tuplesM13606j2.m27664a();
            return (zBooleanValue || tuplesM13606j2.m27665b().booleanValue()) ? new RawType2(kotlinType4M27664a, kotlinType4M27664a2) : KotlinTypeFactory.m299d(kotlinType4M27664a, kotlinType4M27664a2);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + classifierDescriptorMo290r2 + "\" while for lower it's \"" + classifierDescriptorMo290r + '\"').toString());
    }

    @Override // p009A8.TypeSubstitution3
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public TypeProjectionImpl mo276e(KotlinType2 key) {
        Intrinsics3.m34267g(key, "key");
        return new TypeProjectionImpl(m13605l(this, key, null, 2, null));
    }

    public RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        RawProjectionComputer rawProjectionComputer = new RawProjectionComputer();
        this.f12242c = rawProjectionComputer;
        this.f12243d = typeParameterUpperBoundEraser == null ? new TypeParameterUpperBoundEraser(rawProjectionComputer, null, 2, null) : typeParameterUpperBoundEraser;
    }

    public /* synthetic */ RawSubstitution(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : typeParameterUpperBoundEraser);
    }
}
