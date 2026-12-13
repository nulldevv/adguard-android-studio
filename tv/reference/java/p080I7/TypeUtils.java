package p080I7;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p017B7.MemberScope3;
import p089J7.KotlinTypeRefiner;
import p089J7.utils;
import p098K7.ErrorType;
import p098K7.ErrorTypeKind;
import p098K7.ErrorUtils;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p170S7.SmartSet;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: I7.t0, reason: use source file name */
/* JADX INFO: compiled from: TypeUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeUtils {

    /* JADX INFO: renamed from: a */
    public static final KotlinType4 f2336a = ErrorUtils.m3455d(ErrorTypeKind.DONT_CARE, new String[0]);

    /* JADX INFO: renamed from: b */
    public static final KotlinType4 f2337b = ErrorUtils.m3455d(ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* JADX INFO: renamed from: c */
    public static final KotlinType4 f2338c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d */
    public static final KotlinType4 f2339d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: renamed from: I7.t0$a */
    /* JADX INFO: compiled from: TypeUtils.java */
    public static class a extends SpecialTypes5 {

        /* JADX INFO: renamed from: i */
        public final String f2340i;

        public a(String str) {
            this.f2340i = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        /* JADX INFO: renamed from: V0 */
        private static /* synthetic */ void m2819V0(int i9) {
            String str = (i9 == 1 || i9 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i9 == 1 || i9 == 4) ? 2 : 3];
            if (i9 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i9 == 2) {
                objArr[0] = "delegate";
            } else if (i9 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i9 != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i9 == 1) {
                objArr[1] = "toString";
            } else if (i9 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i9 != 1) {
                if (i9 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i9 == 3) {
                    objArr[2] = "refine";
                } else if (i9 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i9 != 1 && i9 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p080I7.KotlinType5
        /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
        public KotlinType4 mo2493N0(boolean z9) {
            throw new IllegalStateException(this.f2340i);
        }

        @Override // p080I7.KotlinType5
        /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
        public KotlinType4 mo2495P0(TypeAttributes2 typeAttributes2) {
            if (typeAttributes2 == null) {
                m2819V0(0);
            }
            throw new IllegalStateException(this.f2340i);
        }

        @Override // p080I7.SpecialTypes5
        /* JADX INFO: renamed from: S0 */
        public KotlinType4 mo2558S0() {
            throw new IllegalStateException(this.f2340i);
        }

        @Override // p080I7.SpecialTypes5
        /* JADX INFO: renamed from: U0 */
        public SpecialTypes5 mo2551U0(KotlinType4 kotlinType4) {
            if (kotlinType4 == null) {
                m2819V0(2);
            }
            throw new IllegalStateException(this.f2340i);
        }

        @Override // p080I7.SpecialTypes5
        /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
            if (kotlinTypeRefiner == null) {
                m2819V0(3);
            }
            return this;
        }

        @Override // p080I7.KotlinType4
        public String toString() {
            String str = this.f2340i;
            if (str == null) {
                m2819V0(1);
            }
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m2796a(int i9) {
        String str;
        int i10;
        if (i9 != 4 && i9 != 9 && i9 != 11 && i9 != 15 && i9 != 17 && i9 != 19 && i9 != 26 && i9 != 35 && i9 != 48 && i9 != 53 && i9 != 6 && i9 != 7) {
            switch (i9) {
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i9 != 4 && i9 != 9 && i9 != 11 && i9 != 15 && i9 != 17 && i9 != 19 && i9 != 26 && i9 != 35 && i9 != 48 && i9 != 53 && i9 != 6 && i9 != 7) {
            switch (i9) {
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
                    i10 = 2;
                    break;
                default:
                    i10 = 3;
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case 10:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case 30:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
                objArr[0] = "supertypes";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                objArr[0] = "expectedType";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i9 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i9 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i9 == 11 || i9 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i9 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i9 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i9 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i9 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i9 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i9 != 53) {
            if (i9 != 6 && i9 != 7) {
                switch (i9) {
                    case SyslogConstants.LOG_NEWS /* 56 */:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i9) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case 10:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30:
                objArr[2] = "getClassDescriptor";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_MARGIN_BASELINE /* 54 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE /* 55 */:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case HtmlCompat.FROM_HTML_MODE_COMPACT /* 63 */:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 4 && i9 != 9 && i9 != 11 && i9 != 15 && i9 != 17 && i9 != 19 && i9 != 26 && i9 != 35 && i9 != 48 && i9 != 53 && i9 != 6 && i9 != 7) {
            switch (i9) {
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2797b(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(28);
        }
        if (kotlinType2.mo2486K0()) {
            return true;
        }
        return flexibleTypes2.m2504b(kotlinType2) && m2797b(flexibleTypes2.m2503a(kotlinType2).m2489S0());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2798c(KotlinType2 kotlinType2, Function1<KotlinType5, Boolean> function1) {
        if (function1 == null) {
            m2796a(43);
        }
        return m2799d(kotlinType2, function1, null);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m2799d(KotlinType2 kotlinType2, Function1<KotlinType5, Boolean> function1, SmartSet<KotlinType2> smartSet) {
        if (function1 == null) {
            m2796a(44);
        }
        if (kotlinType2 == null) {
            return false;
        }
        KotlinType5 kotlinType5Mo2526M0 = kotlinType2.mo2526M0();
        if (m2818w(kotlinType2)) {
            return function1.invoke(kotlinType5Mo2526M0).booleanValue();
        }
        if (smartSet != null && smartSet.contains(kotlinType2)) {
            return false;
        }
        if (function1.invoke(kotlinType5Mo2526M0).booleanValue()) {
            return true;
        }
        if (smartSet == null) {
            smartSet = SmartSet.m6187a();
        }
        smartSet.add(kotlinType2);
        KotlinType kotlinType = kotlinType5Mo2526M0 instanceof KotlinType ? (KotlinType) kotlinType5Mo2526M0 : null;
        if (kotlinType != null && (m2799d(kotlinType.m2488R0(), function1, smartSet) || m2799d(kotlinType.m2489S0(), function1, smartSet))) {
            return true;
        }
        if ((kotlinType5Mo2526M0 instanceof SpecialTypes4) && m2799d(((SpecialTypes4) kotlinType5Mo2526M0).m2749V0(), function1, smartSet)) {
            return true;
        }
        TypeConstructor typeConstructorMo2485J0 = kotlinType2.mo2485J0();
        if (typeConstructorMo2485J0 instanceof IntersectionTypeConstructor) {
            Iterator<KotlinType2> it = ((IntersectionTypeConstructor) typeConstructorMo2485J0).mo2520o().iterator();
            while (it.hasNext()) {
                if (m2799d(it.next(), function1, smartSet)) {
                    return true;
                }
            }
            return false;
        }
        for (TypeProjection typeProjection : kotlinType2.mo2483H0()) {
            if (!typeProjection.mo2575b() && m2799d(typeProjection.getType(), function1, smartSet)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static KotlinType2 m2800e(KotlinType2 kotlinType2, KotlinType2 kotlinType3, TypeSubstitutor typeSubstitutor) {
        if (kotlinType2 == null) {
            m2796a(20);
        }
        if (kotlinType3 == null) {
            m2796a(21);
        }
        if (typeSubstitutor == null) {
            m2796a(22);
        }
        KotlinType2 kotlinType2M2776p = typeSubstitutor.m2776p(kotlinType3, Variance.INVARIANT);
        if (kotlinType2M2776p != null) {
            return m2812q(kotlinType2M2776p, kotlinType2.mo2486K0());
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static ClassDescriptor m2801f(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(30);
        }
        ClassifierDescriptor classifierDescriptorMo1837q = kotlinType2.mo2485J0().mo1837q();
        if (classifierDescriptorMo1837q instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo1837q;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static List<TypeProjection> m2802g(List<TypeParameterDescriptor> list) {
        if (list == null) {
            m2796a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<TypeParameterDescriptor> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TypeProjectionImpl(it.next().mo1936r()));
        }
        List<TypeProjection> listM21902Z0 = _Collections.m21902Z0(arrayList);
        if (listM21902Z0 == null) {
            m2796a(17);
        }
        return listM21902Z0;
    }

    /* JADX INFO: renamed from: h */
    public static List<KotlinType2> m2803h(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(18);
        }
        TypeSubstitutor typeSubstitutorM2766f = TypeSubstitutor.m2766f(kotlinType2);
        Collection<KotlinType2> collectionMo2520o = kotlinType2.mo2485J0().mo2520o();
        ArrayList arrayList = new ArrayList(collectionMo2520o.size());
        Iterator<KotlinType2> it = collectionMo2520o.iterator();
        while (it.hasNext()) {
            KotlinType2 kotlinType2M2800e = m2800e(kotlinType2, it.next(), typeSubstitutorM2766f);
            if (kotlinType2M2800e != null) {
                arrayList.add(kotlinType2M2800e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static TypeParameterDescriptor m2804i(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(63);
        }
        if (kotlinType2.mo2485J0().mo1837q() instanceof TypeParameterDescriptor) {
            return (TypeParameterDescriptor) kotlinType2.mo2485J0().mo1837q();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m2805j(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(29);
        }
        if (kotlinType2.mo2485J0().mo1837q() instanceof ClassDescriptor) {
            return false;
        }
        Iterator<KotlinType2> it = m2803h(kotlinType2).iterator();
        while (it.hasNext()) {
            if (m2807l(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m2806k(KotlinType2 kotlinType2) {
        return kotlinType2 != null && kotlinType2.mo2485J0() == f2336a.mo2485J0();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m2807l(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(27);
        }
        if (kotlinType2.mo2486K0()) {
            return true;
        }
        if (flexibleTypes2.m2504b(kotlinType2) && m2807l(flexibleTypes2.m2503a(kotlinType2).m2489S0())) {
            return true;
        }
        if (SpecialTypes2.m2565c(kotlinType2)) {
            return false;
        }
        if (m2808m(kotlinType2)) {
            return m2805j(kotlinType2);
        }
        if (kotlinType2 instanceof StubTypes2) {
            TypeParameterDescriptor typeParameterDescriptorM3081a = ((StubTypes2) kotlinType2).m2641S0().m3081a();
            return typeParameterDescriptorM3081a == null || m2805j(typeParameterDescriptorM3081a.mo1936r());
        }
        TypeConstructor typeConstructorMo2485J0 = kotlinType2.mo2485J0();
        if (typeConstructorMo2485J0 instanceof IntersectionTypeConstructor) {
            Iterator<KotlinType2> it = typeConstructorMo2485J0.mo2520o().iterator();
            while (it.hasNext()) {
                if (m2807l(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m2808m(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(60);
        }
        return m2804i(kotlinType2) != null || (kotlinType2.mo2485J0() instanceof utils);
    }

    /* JADX INFO: renamed from: n */
    public static KotlinType2 m2809n(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(2);
        }
        return m2811p(kotlinType2, false);
    }

    /* JADX INFO: renamed from: o */
    public static KotlinType2 m2810o(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(1);
        }
        return m2811p(kotlinType2, true);
    }

    /* JADX INFO: renamed from: p */
    public static KotlinType2 m2811p(KotlinType2 kotlinType2, boolean z9) {
        if (kotlinType2 == null) {
            m2796a(3);
        }
        KotlinType5 kotlinType5Mo2493N0 = kotlinType2.mo2526M0().mo2493N0(z9);
        if (kotlinType5Mo2493N0 == null) {
            m2796a(4);
        }
        return kotlinType5Mo2493N0;
    }

    /* JADX INFO: renamed from: q */
    public static KotlinType2 m2812q(KotlinType2 kotlinType2, boolean z9) {
        if (kotlinType2 == null) {
            m2796a(8);
        }
        if (z9) {
            return m2810o(kotlinType2);
        }
        if (kotlinType2 == null) {
            m2796a(9);
        }
        return kotlinType2;
    }

    /* JADX INFO: renamed from: r */
    public static KotlinType4 m2813r(KotlinType4 kotlinType4, boolean z9) {
        if (kotlinType4 == null) {
            m2796a(5);
        }
        if (!z9) {
            if (kotlinType4 == null) {
                m2796a(7);
            }
            return kotlinType4;
        }
        KotlinType4 kotlinType4Mo2493N0 = kotlinType4.mo2493N0(true);
        if (kotlinType4Mo2493N0 == null) {
            m2796a(6);
        }
        return kotlinType4Mo2493N0;
    }

    /* JADX INFO: renamed from: s */
    public static TypeProjection m2814s(TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null) {
            m2796a(45);
        }
        return new StarProjectionImpl2(typeParameterDescriptor);
    }

    /* JADX INFO: renamed from: t */
    public static TypeProjection m2815t(TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        if (typeParameterDescriptor == null) {
            m2796a(46);
        }
        return erasureTypeAttributes.mo2834b() == TypeUsage.SUPERTYPE ? new TypeProjectionImpl(StarProjectionImpl3.m2581b(typeParameterDescriptor)) : new StarProjectionImpl2(typeParameterDescriptor);
    }

    /* JADX INFO: renamed from: u */
    public static KotlinType4 m2816u(TypeConstructor typeConstructor, MemberScope3 memberScope3, Function1<KotlinTypeRefiner, KotlinType4> function1) {
        if (typeConstructor == null) {
            m2796a(12);
        }
        if (memberScope3 == null) {
            m2796a(13);
        }
        if (function1 == null) {
            m2796a(14);
        }
        KotlinType4 kotlinType4M2536l = KotlinTypeFactory.m2536l(TypeAttributes2.f2252i.m2640i(), typeConstructor, m2802g(typeConstructor.getParameters()), false, memberScope3, function1);
        if (kotlinType4M2536l == null) {
            m2796a(15);
        }
        return kotlinType4M2536l;
    }

    /* JADX INFO: renamed from: v */
    public static KotlinType4 m2817v(ClassifierDescriptor classifierDescriptor, MemberScope3 memberScope3, Function1<KotlinTypeRefiner, KotlinType4> function1) {
        if (!ErrorUtils.m3456m(classifierDescriptor)) {
            return m2816u(classifierDescriptor.mo1811h(), memberScope3, function1);
        }
        ErrorType errorTypeM3455d = ErrorUtils.m3455d(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, classifierDescriptor.toString());
        if (errorTypeM3455d == null) {
            m2796a(11);
        }
        return errorTypeM3455d;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m2818w(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m2796a(0);
        }
        return kotlinType2 == f2338c || kotlinType2 == f2339d;
    }
}
