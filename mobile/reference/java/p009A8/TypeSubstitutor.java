package p009A8;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.List;
import p019B8.NewCapturedType2;
import p029C8.ErrorType;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p068G7.StandardNames;
import p069G8.CapturedTypeApproximation2;
import p098J7.TypeParameterDescriptor;
import p108K7.Annotations3;
import p108K7.Annotations5;
import p108K7.Annotations6;
import p109K8.exceptionUtils;
import p368i8.FqName;
import p423n8.CapturedTypeConstructor4;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: A8.q0, reason: use source file name */
/* JADX INFO: compiled from: TypeSubstitutor.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeSubstitutor {

    /* JADX INFO: renamed from: b */
    public static final TypeSubstitutor f415b = m540g(TypeSubstitution3.f409b);

    /* JADX INFO: renamed from: a */
    public final TypeSubstitution3 f416a;

    /* JADX INFO: renamed from: A8.q0$a */
    /* JADX INFO: compiled from: TypeSubstitutor.java */
    public static class a implements Function1<FqName, Boolean> {
        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m555a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Action.NAME_ATTRIBUTE, "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(FqName fqName) {
            if (fqName == null) {
                m555a(0);
            }
            return Boolean.valueOf(!fqName.equals(StandardNames.a.f2782Q));
        }
    }

    /* JADX INFO: renamed from: A8.q0$b */
    /* JADX INFO: compiled from: TypeSubstitutor.java */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f417a;

        static {
            int[] iArr = new int[d.values().length];
            f417a = iArr;
            try {
                iArr[d.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f417a[d.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f417a[d.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: A8.q0$c */
    /* JADX INFO: compiled from: TypeSubstitutor.java */
    public static final class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: A8.q0$d */
    /* JADX INFO: compiled from: TypeSubstitutor.java */
    public enum d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    public TypeSubstitutor(TypeSubstitution3 typeSubstitution3) {
        if (typeSubstitution3 == null) {
            m534a(7);
        }
        this.f416a = typeSubstitution3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m534a(int i10) {
        String str;
        int i11;
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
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
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    i11 = 2;
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i11 = 2;
                            break;
                        default:
                            switch (i10) {
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                case 30:
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                case 32:
                                    i11 = 2;
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            i11 = 2;
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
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
        if (i10 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i10 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i10 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i10 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i10) {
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
                            switch (i10) {
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                case 30:
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i10) {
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
        switch (i10) {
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
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case 11:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                                case 30:
                                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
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
    public static void m535b(int i10, TypeProjection typeProjection, TypeSubstitution3 typeSubstitution3) {
        if (i10 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + m544o(typeProjection) + "; substitution: " + m544o(typeSubstitution3));
    }

    /* JADX INFO: renamed from: c */
    public static Variance m536c(Variance variance, TypeProjection typeProjection) {
        if (variance == null) {
            m534a(35);
        }
        if (typeProjection == null) {
            m534a(36);
        }
        if (!typeProjection.mo345b()) {
            return m537d(variance, typeProjection.mo344a());
        }
        Variance variance2 = Variance.OUT_VARIANCE;
        if (variance2 == null) {
            m534a(37);
        }
        return variance2;
    }

    /* JADX INFO: renamed from: d */
    public static Variance m537d(Variance variance, Variance variance2) {
        if (variance == null) {
            m534a(38);
        }
        if (variance2 == null) {
            m534a(39);
        }
        Variance variance3 = Variance.INVARIANT;
        if (variance == variance3) {
            if (variance2 == null) {
                m534a(40);
            }
            return variance2;
        }
        if (variance2 == variance3) {
            if (variance == null) {
                m534a(41);
            }
            return variance;
        }
        if (variance == variance2) {
            if (variance2 == null) {
                m534a(42);
            }
            return variance2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + variance + "' and projection kind '" + variance2 + "' cannot be combined");
    }

    /* JADX INFO: renamed from: e */
    public static d m538e(Variance variance, Variance variance2) {
        Variance variance3 = Variance.IN_VARIANCE;
        if (variance == variance3 && variance2 == Variance.OUT_VARIANCE) {
            return d.OUT_IN_IN_POSITION;
        }
        return (variance == Variance.OUT_VARIANCE && variance2 == variance3) ? d.IN_IN_OUT_POSITION : d.NO_CONFLICT;
    }

    /* JADX INFO: renamed from: f */
    public static TypeSubstitutor m539f(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m534a(6);
        }
        return m540g(TypeSubstitution2.m487i(kotlinType2.mo253J0(), kotlinType2.mo251H0()));
    }

    /* JADX INFO: renamed from: g */
    public static TypeSubstitutor m540g(TypeSubstitution3 typeSubstitution3) {
        if (typeSubstitution3 == null) {
            m534a(0);
        }
        return new TypeSubstitutor(typeSubstitution3);
    }

    /* JADX INFO: renamed from: h */
    public static TypeSubstitutor m541h(TypeSubstitution3 typeSubstitution3, TypeSubstitution3 typeSubstitution4) {
        if (typeSubstitution3 == null) {
            m534a(3);
        }
        if (typeSubstitution4 == null) {
            m534a(4);
        }
        return m540g(DisjointKeysUnionTypeSubstitution.m594i(typeSubstitution3, typeSubstitution4));
    }

    /* JADX INFO: renamed from: i */
    public static Annotations3 m542i(Annotations3 annotations3) {
        if (annotations3 == null) {
            m534a(33);
        }
        return !annotations3.mo7215E0(StandardNames.a.f2782Q) ? annotations3 : new Annotations6(annotations3, new a());
    }

    /* JADX INFO: renamed from: l */
    public static TypeProjection m543l(KotlinType2 kotlinType2, TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, TypeProjection typeProjection2) {
        if (kotlinType2 == null) {
            m534a(26);
        }
        if (typeProjection == null) {
            m534a(27);
        }
        if (typeProjection2 == null) {
            m534a(28);
        }
        if (!kotlinType2.getAnnotations().mo7215E0(StandardNames.a.f2782Q)) {
            if (typeProjection == null) {
                m534a(29);
            }
            return typeProjection;
        }
        TypeConstructor typeConstructorMo253J0 = typeProjection.getType().mo253J0();
        if (!(typeConstructorMo253J0 instanceof NewCapturedType2)) {
            return typeProjection;
        }
        TypeProjection typeProjectionMo881b = ((NewCapturedType2) typeConstructorMo253J0).mo881b();
        Variance varianceMo344a = typeProjectionMo881b.mo344a();
        d dVarM538e = m538e(typeProjection2.mo344a(), varianceMo344a);
        d dVar = d.OUT_IN_IN_POSITION;
        if (dVarM538e == dVar) {
            return new TypeProjectionImpl(typeProjectionMo881b.getType());
        }
        return (typeParameterDescriptor != null && m538e(typeParameterDescriptor.mo6911n(), varianceMo344a) == dVar) ? new TypeProjectionImpl(typeProjectionMo881b.getType()) : typeProjection;
    }

    /* JADX INFO: renamed from: o */
    public static String m544o(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (exceptionUtils.m7245a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    /* JADX INFO: renamed from: j */
    public TypeSubstitution3 m545j() {
        TypeSubstitution3 typeSubstitution3 = this.f416a;
        if (typeSubstitution3 == null) {
            m534a(8);
        }
        return typeSubstitution3;
    }

    /* JADX INFO: renamed from: k */
    public boolean m546k() {
        return this.f416a.mo277f();
    }

    /* JADX INFO: renamed from: m */
    public TypeSubstitutor m547m() {
        TypeSubstitution3 typeSubstitution3 = this.f416a;
        return ((typeSubstitution3 instanceof TypeSubstitution) && typeSubstitution3.mo275b()) ? new TypeSubstitutor(new TypeSubstitution(((TypeSubstitution) this.f416a).m279j(), ((TypeSubstitution) this.f416a).m278i(), false)) : this;
    }

    /* JADX INFO: renamed from: n */
    public KotlinType2 m548n(KotlinType2 kotlinType2, Variance variance) {
        if (kotlinType2 == null) {
            m534a(9);
        }
        if (variance == null) {
            m534a(10);
        }
        if (m546k()) {
            if (kotlinType2 == null) {
                m534a(11);
            }
            return kotlinType2;
        }
        try {
            KotlinType2 type = m554u(new TypeProjectionImpl(variance, kotlinType2), null, 0).getType();
            if (type == null) {
                m534a(12);
            }
            return type;
        } catch (c e10) {
            ErrorType errorTypeM1470d = ErrorUtils.m1470d(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, e10.getMessage());
            if (errorTypeM1470d == null) {
                m534a(13);
            }
            return errorTypeM1470d;
        }
    }

    /* JADX INFO: renamed from: p */
    public KotlinType2 m549p(KotlinType2 kotlinType2, Variance variance) {
        if (kotlinType2 == null) {
            m534a(14);
        }
        if (variance == null) {
            m534a(15);
        }
        TypeProjection typeProjectionM550q = m550q(new TypeProjectionImpl(variance, m545j().mo519g(kotlinType2, variance)));
        if (typeProjectionM550q == null) {
            return null;
        }
        return typeProjectionM550q.getType();
    }

    /* JADX INFO: renamed from: q */
    public TypeProjection m550q(TypeProjection typeProjection) {
        if (typeProjection == null) {
            m534a(16);
        }
        TypeProjection typeProjectionM553t = m553t(typeProjection);
        return (this.f416a.mo494a() || this.f416a.mo275b()) ? CapturedTypeApproximation2.m4040c(typeProjectionM553t, this.f416a.mo275b()) : typeProjectionM553t;
    }

    /* JADX INFO: renamed from: r */
    public final TypeProjection m551r(TypeProjection typeProjection, int i10) {
        KotlinType2 type = typeProjection.getType();
        Variance varianceMo344a = typeProjection.mo344a();
        if (type.mo253J0().mo290r() instanceof TypeParameterDescriptor) {
            return typeProjection;
        }
        KotlinType4 kotlinType4M334b = SpecialTypes2.m334b(type);
        KotlinType2 kotlinType2M549p = kotlinType4M334b != null ? m547m().m549p(kotlinType4M334b, Variance.INVARIANT) : null;
        KotlinType2 kotlinType2M529b = TypeSubstitution4.m529b(type, m552s(type.mo253J0().getParameters(), type.mo251H0(), i10), this.f416a.mo518d(type.getAnnotations()));
        if ((kotlinType2M529b instanceof KotlinType4) && (kotlinType2M549p instanceof KotlinType4)) {
            kotlinType2M529b = SpecialTypes2.m342j((KotlinType4) kotlinType2M529b, (KotlinType4) kotlinType2M549p);
        }
        return new TypeProjectionImpl(varianceMo344a, kotlinType2M529b);
    }

    /* JADX INFO: renamed from: s */
    public final List<TypeProjection> m552s(List<TypeParameterDescriptor> list, List<TypeProjection> list2, int i10) throws c {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z9 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            TypeParameterDescriptor typeParameterDescriptor = list.get(i11);
            TypeProjection typeProjection = list2.get(i11);
            TypeProjection typeProjectionM554u = m554u(typeProjection, typeParameterDescriptor, i10 + 1);
            int i12 = b.f417a[m538e(typeParameterDescriptor.mo6911n(), typeProjectionM554u.mo344a()).ordinal()];
            if (i12 == 1 || i12 == 2) {
                typeProjectionM554u = TypeUtils.m587s(typeParameterDescriptor);
            } else if (i12 == 3) {
                Variance varianceMo6911n = typeParameterDescriptor.mo6911n();
                Variance variance = Variance.INVARIANT;
                if (varianceMo6911n != variance && !typeProjectionM554u.mo345b()) {
                    typeProjectionM554u = new TypeProjectionImpl(variance, typeProjectionM554u.getType());
                }
            }
            if (typeProjectionM554u != typeProjection) {
                z9 = true;
            }
            arrayList.add(typeProjectionM554u);
        }
        return !z9 ? list2 : arrayList;
    }

    /* JADX INFO: renamed from: t */
    public TypeProjection m553t(TypeProjection typeProjection) {
        if (typeProjection == null) {
            m534a(17);
        }
        if (m546k()) {
            return typeProjection;
        }
        try {
            return m554u(typeProjection, null, 0);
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
    public final TypeProjection m554u(TypeProjection typeProjection, TypeParameterDescriptor typeParameterDescriptor, int i10) throws c {
        if (typeProjection == null) {
            m534a(18);
        }
        m535b(i10, typeProjection, this.f416a);
        if (typeProjection.mo345b()) {
            return typeProjection;
        }
        KotlinType2 type = typeProjection.getType();
        if (type instanceof TypeWithEnhancement3) {
            TypeWithEnhancement3 typeWithEnhancement3 = (TypeWithEnhancement3) type;
            KotlinType5 origin = typeWithEnhancement3.getOrigin();
            KotlinType2 kotlinType2Mo268G = typeWithEnhancement3.mo268G();
            TypeProjection typeProjectionM554u = m554u(new TypeProjectionImpl(typeProjection.mo344a(), origin), typeParameterDescriptor, i10 + 1);
            return typeProjectionM554u.mo345b() ? typeProjectionM554u : new TypeProjectionImpl(typeProjectionM554u.mo344a(), TypeWithEnhancement4.m602d(typeProjectionM554u.getType().mo296M0(), m549p(kotlinType2Mo268G, typeProjection.mo344a())));
        }
        if (!dynamicTypes2.m603a(type) && !(type.mo296M0() instanceof RawType)) {
            TypeProjection typeProjectionMo276e = this.f416a.mo276e(type);
            TypeProjection typeProjectionM543l = typeProjectionMo276e != null ? m543l(type, typeProjectionMo276e, typeParameterDescriptor, typeProjection) : null;
            Variance varianceMo344a = typeProjection.mo344a();
            if (typeProjectionM543l == null && flexibleTypes2.m272b(type) && !TypeCapabilities2.m441b(type)) {
                KotlinType kotlinTypeM271a = flexibleTypes2.m271a(type);
                int i11 = i10 + 1;
                TypeProjection typeProjectionM554u2 = m554u(new TypeProjectionImpl(varianceMo344a, kotlinTypeM271a.m256R0()), typeParameterDescriptor, i11);
                TypeProjection typeProjectionM554u3 = m554u(new TypeProjectionImpl(varianceMo344a, kotlinTypeM271a.m257S0()), typeParameterDescriptor, i11);
                return (typeProjectionM554u2.getType() == kotlinTypeM271a.m256R0() && typeProjectionM554u3.getType() == kotlinTypeM271a.m257S0()) ? typeProjection : new TypeProjectionImpl(typeProjectionM554u2.mo344a(), KotlinTypeFactory.m299d(TypeSubstitution4.m528a(typeProjectionM554u2.getType()), TypeSubstitution4.m528a(typeProjectionM554u3.getType())));
            }
            if (!KotlinBuiltIns.m3946n0(type) && !KotlinType3.m314a(type)) {
                if (typeProjectionM543l != null) {
                    d dVarM538e = m538e(varianceMo344a, typeProjectionM543l.mo344a());
                    if (!CapturedTypeConstructor4.m35453d(type)) {
                        int i12 = b.f417a[dVarM538e.ordinal()];
                        if (i12 == 1) {
                            throw new c("Out-projection in in-position");
                        }
                        if (i12 == 2) {
                            return new TypeProjectionImpl(Variance.OUT_VARIANCE, type.mo253J0().mo287o().m3967I());
                        }
                    }
                    TypeCapabilities3 typeCapabilities3M440a = TypeCapabilities2.m440a(type);
                    if (typeProjectionM543l.mo345b()) {
                        return typeProjectionM543l;
                    }
                    KotlinType2 kotlinType2Mo260A0 = typeCapabilities3M440a != null ? typeCapabilities3M440a.mo260A0(typeProjectionM543l.getType()) : TypeUtils.m585q(typeProjectionM543l.getType(), type.mo254K0());
                    if (!type.getAnnotations().isEmpty()) {
                        kotlinType2Mo260A0 = TypeUtils2.m3317x(kotlinType2Mo260A0, new Annotations5(kotlinType2Mo260A0.getAnnotations(), m542i(this.f416a.mo518d(type.getAnnotations()))));
                    }
                    if (dVarM538e == d.NO_CONFLICT) {
                        varianceMo344a = m537d(varianceMo344a, typeProjectionM543l.mo344a());
                    }
                    return new TypeProjectionImpl(varianceMo344a, kotlinType2Mo260A0);
                }
                typeProjection = m551r(typeProjection, i10);
                if (typeProjection == null) {
                    m534a(25);
                }
            }
        }
        return typeProjection;
    }
}
