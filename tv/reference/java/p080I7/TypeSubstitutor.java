package p080I7;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.List;
import p089J7.NewCapturedType2;
import p098K7.ErrorType;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p133O6.StandardNames;
import p134O7.CapturedTypeApproximation2;
import p160R6.TypeParameterDescriptor;
import p169S6.Annotations3;
import p169S6.Annotations5;
import p169S6.Annotations6;
import p170S7.exceptionUtils;
import p417q7.FqName;
import p467v7.CapturedTypeConstructor4;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: I7.q0, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeSubstitutor {

    /* JADX INFO: renamed from: b */
    public static final TypeSubstitutor f2332b = m2767g(TypeSubstitution3.f2326b);

    /* JADX INFO: renamed from: a */
    public final TypeSubstitution3 f2333a;

    /* JADX INFO: renamed from: I7.q0$a */
    /* JADX INFO: compiled from: TypeSubstitutor.java */
    public static class a implements Function1<FqName, Boolean> {
        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m2782a(int i9) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Action.NAME_ATTRIBUTE, "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(FqName fqName) {
            if (fqName == null) {
                m2782a(0);
            }
            return Boolean.valueOf(!fqName.equals(StandardNames.a.f4116Q));
        }
    }

    /* JADX INFO: renamed from: I7.q0$b */
    /* JADX INFO: compiled from: TypeSubstitutor.java */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2334a;

        static {
            int[] iArr = new int[d.values().length];
            f2334a = iArr;
            try {
                iArr[d.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2334a[d.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2334a[d.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: I7.q0$c */
    /* JADX INFO: compiled from: TypeSubstitutor.java */
    public static final class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: I7.q0$d */
    /* JADX INFO: compiled from: TypeSubstitutor.java */
    public enum d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    public TypeSubstitutor(TypeSubstitution3 typeSubstitution3) {
        if (typeSubstitution3 == null) {
            m2761a(7);
        }
        this.f2333a = typeSubstitution3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m2761a(int i9) {
        String str;
        int i10;
        if (i9 != 1 && i9 != 2 && i9 != 8 && i9 != 34 && i9 != 37) {
            switch (i9) {
                default:
                    switch (i9) {
                        default:
                            switch (i9) {
                                default:
                                    switch (i9) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                case 30:
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 11:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i9 != 1 && i9 != 2 && i9 != 8 && i9 != 34 && i9 != 37) {
            switch (i9) {
                case 11:
                case 12:
                case 13:
                    i10 = 2;
                    break;
                default:
                    switch (i9) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i10 = 2;
                            break;
                        default:
                            switch (i9) {
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                case 30:
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                case 32:
                                    i10 = 2;
                                    break;
                                default:
                                    switch (i9) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            i10 = 2;
                                            break;
                                        default:
                                            i10 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = CoreConstants.CONTEXT_SCOPE_VALUE;
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case 9:
            case 14:
                objArr[0] = "type";
                break;
            case 10:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i9 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i9 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i9 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i9 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i9 != 37) {
            switch (i9) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i9) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i9) {
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                case 30:
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i9) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i9) {
            case 1:
            case 2:
            case 8:
            case 11:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case 9:
            case 10:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 1 && i9 != 2 && i9 != 8 && i9 != 34 && i9 != 37) {
            switch (i9) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i9) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i9) {
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                case 30:
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                case 32:
                                    break;
                                default:
                                    switch (i9) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static void m2762b(int i9, TypeProjection typeProjection, TypeSubstitution3 typeSubstitution3) {
        if (i9 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + m2771o(typeProjection) + "; substitution: " + m2771o(typeSubstitution3));
    }

    /* JADX INFO: renamed from: c */
    public static Variance m2763c(Variance variance, TypeProjection typeProjection) {
        if (variance == null) {
            m2761a(35);
        }
        if (typeProjection == null) {
            m2761a(36);
        }
        if (!typeProjection.mo2575b()) {
            return m2764d(variance, typeProjection.mo2574a());
        }
        Variance variance2 = Variance.OUT_VARIANCE;
        if (variance2 == null) {
            m2761a(37);
        }
        return variance2;
    }

    /* JADX INFO: renamed from: d */
    public static Variance m2764d(Variance variance, Variance variance2) {
        if (variance == null) {
            m2761a(38);
        }
        if (variance2 == null) {
            m2761a(39);
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 == null) {
                m2761a(40);
            }
            return variance2;
        }
        if (variance2 == variance3) {
            if (variance == null) {
                m2761a(41);
            }
            return variance;
        }
        if (variance == variance2) {
            if (variance2 == null) {
                m2761a(42);
            }
            return variance2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    /* JADX INFO: renamed from: e */
    public static d m2765e(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        if (variance == variance3 && variance2 == Variance.OUT_VARIANCE) {
            return d.OUT_IN_IN_POSITION;
        }
        return (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? d.IN_IN_OUT_POSITION : d.NO_CONFLICT;
    }

    /* JADX INFO: renamed from: f */
    public static TypeSubstitutor m2766f(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2761a(6);
        }
        return m2767g(TypeSubstitution2.m2714i(kotlinType2.mo2485J0(), kotlinType2.mo2483H0()));
    }

    /* JADX INFO: renamed from: g */
    public static TypeSubstitutor m2767g(TypeSubstitution3 typeSubstitution3) {
        if (typeSubstitution3 == null) {
            m2761a(0);
        }
        return new TypeSubstitutor(typeSubstitution3);
    }

    /* JADX INFO: renamed from: h */
    public static TypeSubstitutor m2768h(TypeSubstitution3 typeSubstitution3, TypeSubstitution3 typeSubstitution4) {
        if (typeSubstitution3 == null) {
            m2761a(3);
        }
        if (typeSubstitution4 == null) {
            m2761a(4);
        }
        return m2767g(DisjointKeysUnionTypeSubstitution.m2821i(typeSubstitution3, typeSubstitution4));
    }

    /* JADX INFO: renamed from: i */
    public static Annotations3 m2769i(Annotations3 annotations3) {
        if (annotations3 == null) {
            m2761a(33);
        }
        return !annotations3.mo1765T(StandardNames.a.f4116Q) ? annotations3 : new Annotations6(annotations3, new a());
    }

    /* JADX INFO: renamed from: l */
    public static TypeProjection m2770l(KotlinType2 kotlinType2, TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, TypeProjection typeProjection2) {
        if (kotlinType2 == null) {
            m2761a(26);
        }
        if (typeProjection == null) {
            m2761a(27);
        }
        if (typeProjection2 == null) {
            m2761a(28);
        }
        if (!kotlinType2.getAnnotations().mo1765T(StandardNames.a.f4116Q)) {
            if (typeProjection == null) {
                m2761a(29);
            }
            return typeProjection;
        }
        TypeConstructor typeConstructorMo2485J0 = typeProjection.getType().mo2485J0();
        if (!(typeConstructorMo2485J0 instanceof NewCapturedType2)) {
            return typeProjection;
        }
        TypeProjection typeProjectionMo3067b = ((NewCapturedType2) typeConstructorMo2485J0).mo3067b();
        Variance varianceMo2574a = typeProjectionMo3067b.mo2574a();
        d dVarM2765e = m2765e(typeProjection2.mo2574a(), varianceMo2574a);
        d dVar = d.OUT_IN_IN_POSITION;
        if (dVarM2765e == dVar) {
            return new TypeProjectionImpl(typeProjectionMo3067b.getType());
        }
        return (typeParameterDescriptor != null && m2765e(typeParameterDescriptor.mo5795m(), varianceMo2574a) == dVar) ? new TypeProjectionImpl(typeProjectionMo3067b.getType()) : typeProjection;
    }

    /* JADX INFO: renamed from: o */
    public static String m2771o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (exceptionUtils.m6171a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    /* JADX INFO: renamed from: j */
    public TypeSubstitution3 m2772j() {
        TypeSubstitution3 typeSubstitution3 = this.f2333a;
        if (typeSubstitution3 == null) {
            m2761a(8);
        }
        return typeSubstitution3;
    }

    /* JADX INFO: renamed from: k */
    public boolean m2773k() {
        return this.f2333a.mo2509f();
    }

    /* JADX INFO: renamed from: m */
    public TypeSubstitutor m2774m() {
        TypeSubstitution3 typeSubstitution3 = this.f2333a;
        return ((typeSubstitution3 instanceof TypeSubstitution) && typeSubstitution3.mo2507b()) ? new TypeSubstitutor(new TypeSubstitution(((TypeSubstitution) this.f2333a).m2511j(), ((TypeSubstitution) this.f2333a).m2510i(), false)) : this;
    }

    /* JADX INFO: renamed from: n */
    public KotlinType2 m2775n(KotlinType2 kotlinType2, Variance variance) {
        if (kotlinType2 == null) {
            m2761a(9);
        }
        if (variance == null) {
            m2761a(10);
        }
        if (m2773k()) {
            if (kotlinType2 == null) {
                m2761a(11);
            }
            return kotlinType2;
        }
        try {
            KotlinType2 type = m2781u(new TypeProjectionImpl(variance, kotlinType2), null, 0).getType();
            if (type == null) {
                m2761a(12);
            }
            return type;
        } catch (c e9) {
            ErrorType errorTypeM3455d = ErrorUtils.m3455d(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e9.getMessage());
            if (errorTypeM3455d == null) {
                m2761a(13);
            }
            return errorTypeM3455d;
        }
    }

    /* JADX INFO: renamed from: p */
    public KotlinType2 m2776p(KotlinType2 kotlinType2, Variance variance) {
        if (kotlinType2 == null) {
            m2761a(14);
        }
        if (variance == null) {
            m2761a(15);
        }
        TypeProjection typeProjectionM2777q = m2777q(new TypeProjectionImpl(variance, m2772j().mo2746g(kotlinType2, variance)));
        if (typeProjectionM2777q == null) {
            return null;
        }
        return typeProjectionM2777q.getType();
    }

    /* JADX INFO: renamed from: q */
    public TypeProjection m2777q(TypeProjection typeProjection) {
        if (typeProjection == null) {
            m2761a(16);
        }
        TypeProjection typeProjectionM2780t = m2780t(typeProjection);
        return (this.f2333a.mo2721a() || this.f2333a.mo2507b()) ? CapturedTypeApproximation2.m4981c(typeProjectionM2780t, this.f2333a.mo2507b()) : typeProjectionM2780t;
    }

    /* JADX INFO: renamed from: r */
    public final TypeProjection m2778r(TypeProjection typeProjection, int i9) {
        KotlinType2 type = typeProjection.getType();
        Variance varianceMo2574a = typeProjection.mo2574a();
        if (type.mo2485J0().mo1837q() instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        KotlinType4 kotlinType4M2564b = SpecialTypes2.m2564b(type);
        KotlinType2 kotlinType2M2776p = kotlinType4M2564b != null ? m2774m().m2776p(kotlinType4M2564b, Variance.INVARIANT) : null;
        KotlinType2 kotlinType2M2756b = TypeSubstitution4.m2756b(type, m2779s(type.mo2485J0().getParameters(), type.mo2483H0(), i9), this.f2333a.mo2745d(type.getAnnotations()));
        if ((kotlinType2M2756b instanceof KotlinType4) && (kotlinType2M2776p instanceof KotlinType4)) {
            kotlinType2M2756b = SpecialTypes2.m2572j((KotlinType4) kotlinType2M2756b, (KotlinType4) kotlinType2M2776p);
        }
        return new TypeProjectionImpl(varianceMo2574a, kotlinType2M2756b);
    }

    /* JADX INFO: renamed from: s */
    public final List<TypeProjection> m2779s(List<TypeParameterDescriptor> list, List<TypeProjection> list2, int i9) throws c {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z9 = false;
        for (int i10 = 0; i10 < list.size(); i10++) {
            TypeParameterDescriptor typeParameterDescriptor = list.get(i10);
            TypeProjection typeProjection = list2.get(i10);
            TypeProjection typeProjectionM2781u = m2781u(typeProjection, typeParameterDescriptor, i9 + 1);
            int i11 = b.f2334a[m2765e(typeParameterDescriptor.mo5795m(), typeProjectionM2781u.mo2574a()).ordinal()];
            if (i11 == 1 || i11 == 2) {
                typeProjectionM2781u = TypeUtils.m2814s(typeParameterDescriptor);
            } else if (i11 == 3) {
                Variance varianceMo5795m = typeParameterDescriptor.mo5795m();
                Variance variance = Variance.INVARIANT;
                if (varianceMo5795m != variance && !typeProjectionM2781u.mo2575b()) {
                    typeProjectionM2781u = new TypeProjectionImpl(variance, typeProjectionM2781u.getType());
                }
            }
            if (typeProjectionM2781u != typeProjection) {
                z9 = true;
            }
            arrayList.add(typeProjectionM2781u);
        }
        return !z9 ? list2 : arrayList;
    }

    /* JADX INFO: renamed from: t */
    public TypeProjection m2780t(TypeProjection typeProjection) {
        if (typeProjection == null) {
            m2761a(17);
        }
        if (m2773k()) {
            return typeProjection;
        }
        try {
            return m2781u(typeProjection, null, 0);
        } catch (c unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: u */
    public final TypeProjection m2781u(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, int i9) throws c {
        if (typeProjection == null) {
            m2761a(18);
        }
        m2762b(i9, typeProjection, this.f2333a);
        if (typeProjection.mo2575b()) {
            return typeProjection;
        }
        KotlinType2 type = typeProjection.getType();
        if (type instanceof TypeWithEnhancement3) {
            TypeWithEnhancement3 typeWithEnhancement3 = (TypeWithEnhancement3) type;
            KotlinType5 origin = typeWithEnhancement3.getOrigin();
            KotlinType2 kotlinType2Mo2500E = typeWithEnhancement3.mo2500E();
            TypeProjection typeProjectionM2781u = m2781u(new TypeProjectionImpl(typeProjection.mo2574a(), origin), typeParameterDescriptor, i9 + 1);
            return typeProjectionM2781u.mo2575b() ? typeProjectionM2781u : new TypeProjectionImpl(typeProjectionM2781u.mo2574a(), TypeWithEnhancement4.m2829d(typeProjectionM2781u.getType().mo2526M0(), m2776p(kotlinType2Mo2500E, typeProjection.mo2574a())));
        }
        if (!dynamicTypes2.m2830a(type) && !(type.mo2526M0() instanceof RawType)) {
            TypeProjection typeProjectionMo2508e = this.f2333a.mo2508e(type);
            TypeProjection typeProjectionM2770l = typeProjectionMo2508e != null ? m2770l(type, typeProjectionMo2508e, typeParameterDescriptor, typeProjection) : null;
            Variance varianceMo2574a = typeProjection.mo2574a();
            if (typeProjectionM2770l == null && flexibleTypes2.m2504b(type) && !TypeCapabilities2.m2670b(type)) {
                KotlinType kotlinTypeM2503a = flexibleTypes2.m2503a(type);
                int i10 = i9 + 1;
                TypeProjection typeProjectionM2781u2 = m2781u(new TypeProjectionImpl(varianceMo2574a, kotlinTypeM2503a.m2488R0()), typeParameterDescriptor, i10);
                TypeProjection typeProjectionM2781u3 = m2781u(new TypeProjectionImpl(varianceMo2574a, kotlinTypeM2503a.m2489S0()), typeParameterDescriptor, i10);
                return (typeProjectionM2781u2.getType() == kotlinTypeM2503a.m2488R0() && typeProjectionM2781u3.getType() == kotlinTypeM2503a.m2489S0()) ? typeProjection : new TypeProjectionImpl(typeProjectionM2781u2.mo2574a(), KotlinTypeFactory.m2529d(TypeSubstitution4.m2755a(typeProjectionM2781u2.getType()), TypeSubstitution4.m2755a(typeProjectionM2781u3.getType())));
            }
            if (!KotlinBuiltIns.m4887n0(type) && !KotlinType3.m2544a(type)) {
                if (typeProjectionM2770l != null) {
                    d dVarM2765e = m2765e(varianceMo2574a, typeProjectionM2770l.mo2574a());
                    if (!CapturedTypeConstructor4.m25478d(type)) {
                        int i11 = b.f2334a[dVarM2765e.ordinal()];
                        if (i11 == 1) {
                            throw new c("Out-projection in in-position");
                        }
                        if (i11 == 2) {
                            return new TypeProjectionImpl(Variance.OUT_VARIANCE, type.mo2485J0().mo2519n().m4908I());
                        }
                    }
                    TypeCapabilities3 typeCapabilities3M2669a = TypeCapabilities2.m2669a(type);
                    if (typeProjectionM2770l.mo2575b()) {
                        return typeProjectionM2770l;
                    }
                    KotlinType2 kotlinType2Mo2498n0 = typeCapabilities3M2669a != null ? typeCapabilities3M2669a.mo2498n0(typeProjectionM2770l.getType()) : TypeUtils.m2812q(typeProjectionM2770l.getType(), type.mo2486K0());
                    if (!type.getAnnotations().isEmpty()) {
                        kotlinType2Mo2498n0 = TypeUtils2.m4688x(kotlinType2Mo2498n0, new Annotations5(kotlinType2Mo2498n0.getAnnotations(), m2769i(this.f2333a.mo2745d(type.getAnnotations()))));
                    }
                    if (dVarM2765e == d.NO_CONFLICT) {
                        varianceMo2574a = m2764d(varianceMo2574a, typeProjectionM2770l.mo2574a());
                    }
                    return new TypeProjectionImpl(varianceMo2574a, kotlinType2Mo2498n0);
                }
                typeProjection = m2778r(typeProjection, i9);
                if (typeProjection == null) {
                    m2761a(25);
                }
            }
        }
        return typeProjection;
    }
}
