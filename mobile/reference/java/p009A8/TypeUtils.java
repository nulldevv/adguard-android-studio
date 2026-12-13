package p009A8;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p019B8.KotlinTypeRefiner;
import p019B8.utils;
import p029C8.ErrorType;
import p029C8.ErrorTypeKind;
import p029C8.ErrorUtils;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p109K8.SmartSet;
import p334f7._Collections;
import p489t8.MemberScope3;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: A8.t0, reason: use source file name */
/* JADX INFO: compiled from: TypeUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeUtils {

    /* JADX INFO: renamed from: a */
    public static final KotlinType4 f419a = ErrorUtils.m1470d(ErrorTypeKind.DONT_CARE, new String[0]);

    /* JADX INFO: renamed from: b */
    public static final KotlinType4 f420b = ErrorUtils.m1470d(ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE, new String[0]);

    /* JADX INFO: renamed from: c */
    public static final KotlinType4 f421c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d */
    public static final KotlinType4 f422d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: renamed from: A8.t0$a */
    /* JADX INFO: compiled from: TypeUtils.java */
    public static class a extends SpecialTypes5 {

        /* JADX INFO: renamed from: i */
        public final String f423i;

        public a(String str) {
            this.f423i = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        /* JADX INFO: renamed from: V0 */
        private static /* synthetic */ void m592V0(int i10) {
            String str = (i10 == 1 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i10 == 2) {
                objArr[0] = "delegate";
            } else if (i10 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i10 != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i10 == 1) {
                objArr[1] = "toString";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i10 == 3) {
                    objArr[2] = "refine";
                } else if (i10 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // p009A8.KotlinType5
        /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
        public KotlinType4 mo262N0(boolean z9) {
            throw new IllegalStateException(this.f423i);
        }

        @Override // p009A8.KotlinType5
        /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
        public KotlinType4 mo264P0(TypeAttributes2 typeAttributes2) {
            if (typeAttributes2 == null) {
                m592V0(0);
            }
            throw new IllegalStateException(this.f423i);
        }

        @Override // p009A8.SpecialTypes5
        /* JADX INFO: renamed from: S0 */
        public KotlinType4 mo328S0() {
            throw new IllegalStateException(this.f423i);
        }

        @Override // p009A8.SpecialTypes5
        /* JADX INFO: renamed from: U0 */
        public SpecialTypes5 mo321U0(KotlinType4 kotlinType4) {
            if (kotlinType4 == null) {
                m592V0(2);
            }
            throw new IllegalStateException(this.f423i);
        }

        @Override // p009A8.SpecialTypes5
        /* JADX INFO: renamed from: W0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
            if (kotlinTypeRefiner == null) {
                m592V0(3);
            }
            return this;
        }

        @Override // p009A8.KotlinType4
        public String toString() {
            String str = this.f423i;
            if (str == null) {
                m592V0(1);
            }
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m569a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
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
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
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
        if (i10 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i10 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i10 == 11 || i10 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i10 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i10 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i10 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i10 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i10 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i10 != 53) {
            if (i10 != 6 && i10 != 7) {
                switch (i10) {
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
        switch (i10) {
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
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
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
    public static boolean m570b(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(28);
        }
        if (kotlinType2.mo254K0()) {
            return true;
        }
        return flexibleTypes2.m272b(kotlinType2) && m570b(flexibleTypes2.m271a(kotlinType2).m257S0());
    }

    /* JADX INFO: renamed from: c */
    public static boolean m571c(KotlinType2 kotlinType2, Function1<KotlinType5, Boolean> function1) {
        if (function1 == null) {
            m569a(43);
        }
        return m572d(kotlinType2, function1, null);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m572d(KotlinType2 kotlinType2, Function1<KotlinType5, Boolean> function1, SmartSet<KotlinType2> smartSet) {
        if (function1 == null) {
            m569a(44);
        }
        if (kotlinType2 == null) {
            return false;
        }
        KotlinType5 kotlinType5Mo296M0 = kotlinType2.mo296M0();
        if (m591w(kotlinType2)) {
            return function1.invoke(kotlinType5Mo296M0).booleanValue();
        }
        if (smartSet != null && smartSet.contains(kotlinType2)) {
            return false;
        }
        if (function1.invoke(kotlinType5Mo296M0).booleanValue()) {
            return true;
        }
        if (smartSet == null) {
            smartSet = SmartSet.m7261a();
        }
        smartSet.add(kotlinType2);
        KotlinType kotlinType = kotlinType5Mo296M0 instanceof KotlinType ? (KotlinType) kotlinType5Mo296M0 : null;
        if (kotlinType != null && (m572d(kotlinType.m256R0(), function1, smartSet) || m572d(kotlinType.m257S0(), function1, smartSet))) {
            return true;
        }
        if ((kotlinType5Mo296M0 instanceof SpecialTypes4) && m572d(((SpecialTypes4) kotlinType5Mo296M0).m522V0(), function1, smartSet)) {
            return true;
        }
        TypeConstructor typeConstructorMo253J0 = kotlinType2.mo253J0();
        if (typeConstructorMo253J0 instanceof IntersectionTypeConstructor) {
            Iterator<KotlinType2> it = ((IntersectionTypeConstructor) typeConstructorMo253J0).mo288p().iterator();
            while (it.hasNext()) {
                if (m572d(it.next(), function1, smartSet)) {
                    return true;
                }
            }
            return false;
        }
        for (TypeProjection typeProjection : kotlinType2.mo251H0()) {
            if (!typeProjection.mo345b() && m572d(typeProjection.getType(), function1, smartSet)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static KotlinType2 m573e(KotlinType2 kotlinType2, KotlinType2 kotlinType3, TypeSubstitutor typeSubstitutor) {
        if (kotlinType2 == null) {
            m569a(20);
        }
        if (kotlinType3 == null) {
            m569a(21);
        }
        if (typeSubstitutor == null) {
            m569a(22);
        }
        KotlinType2 kotlinType2M549p = typeSubstitutor.m549p(kotlinType3, Variance.INVARIANT);
        if (kotlinType2M549p != null) {
            return m585q(kotlinType2M549p, kotlinType2.mo254K0());
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static ClassDescriptor m574f(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(30);
        }
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        if (classifierDescriptorMo290r instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo290r;
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static List<TypeProjection> m575g(List<TypeParameterDescriptor> list) {
        if (list == null) {
            m569a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<TypeParameterDescriptor> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TypeProjectionImpl(it.next().mo6912r()));
        }
        List<TypeProjection> listM28194Z0 = _Collections.m28194Z0(arrayList);
        if (listM28194Z0 == null) {
            m569a(17);
        }
        return listM28194Z0;
    }

    /* JADX INFO: renamed from: h */
    public static List<KotlinType2> m576h(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(18);
        }
        TypeSubstitutor typeSubstitutorM539f = TypeSubstitutor.m539f(kotlinType2);
        Collection<KotlinType2> collectionMo288p = kotlinType2.mo253J0().mo288p();
        ArrayList arrayList = new ArrayList(collectionMo288p.size());
        Iterator<KotlinType2> it = collectionMo288p.iterator();
        while (it.hasNext()) {
            KotlinType2 kotlinType2M573e = m573e(kotlinType2, it.next(), typeSubstitutorM539f);
            if (kotlinType2M573e != null) {
                arrayList.add(kotlinType2M573e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static TypeParameterDescriptor m577i(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(63);
        }
        if (kotlinType2.mo253J0().mo290r() instanceof TypeParameterDescriptor) {
            return (TypeParameterDescriptor) kotlinType2.mo253J0().mo290r();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m578j(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(29);
        }
        if (kotlinType2.mo253J0().mo290r() instanceof ClassDescriptor) {
            return false;
        }
        Iterator<KotlinType2> it = m576h(kotlinType2).iterator();
        while (it.hasNext()) {
            if (m580l(it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m579k(KotlinType2 kotlinType2) {
        return kotlinType2 != null && kotlinType2.mo253J0() == f419a.mo253J0();
    }

    /* JADX INFO: renamed from: l */
    public static boolean m580l(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(27);
        }
        if (kotlinType2.mo254K0()) {
            return true;
        }
        if (flexibleTypes2.m272b(kotlinType2) && m580l(flexibleTypes2.m271a(kotlinType2).m257S0())) {
            return true;
        }
        if (SpecialTypes2.m335c(kotlinType2)) {
            return false;
        }
        if (m581m(kotlinType2)) {
            return m578j(kotlinType2);
        }
        if (kotlinType2 instanceof StubTypes2) {
            TypeParameterDescriptor typeParameterDescriptorM895a = ((StubTypes2) kotlinType2).m412S0().m895a();
            return typeParameterDescriptorM895a == null || m578j(typeParameterDescriptorM895a.mo6912r());
        }
        TypeConstructor typeConstructorMo253J0 = kotlinType2.mo253J0();
        if (typeConstructorMo253J0 instanceof IntersectionTypeConstructor) {
            Iterator<KotlinType2> it = typeConstructorMo253J0.mo288p().iterator();
            while (it.hasNext()) {
                if (m580l(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m581m(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(60);
        }
        return m577i(kotlinType2) != null || (kotlinType2.mo253J0() instanceof utils);
    }

    /* JADX INFO: renamed from: n */
    public static KotlinType2 m582n(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(2);
        }
        return m584p(kotlinType2, false);
    }

    /* JADX INFO: renamed from: o */
    public static KotlinType2 m583o(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(1);
        }
        return m584p(kotlinType2, true);
    }

    /* JADX INFO: renamed from: p */
    public static KotlinType2 m584p(KotlinType2 kotlinType2, boolean z9) {
        if (kotlinType2 == null) {
            m569a(3);
        }
        KotlinType5 kotlinType5Mo262N0 = kotlinType2.mo296M0().mo262N0(z9);
        if (kotlinType5Mo262N0 == null) {
            m569a(4);
        }
        return kotlinType5Mo262N0;
    }

    /* JADX INFO: renamed from: q */
    public static KotlinType2 m585q(KotlinType2 kotlinType2, boolean z9) {
        if (kotlinType2 == null) {
            m569a(8);
        }
        if (z9) {
            return m583o(kotlinType2);
        }
        if (kotlinType2 == null) {
            m569a(9);
        }
        return kotlinType2;
    }

    /* JADX INFO: renamed from: r */
    public static KotlinType4 m586r(KotlinType4 kotlinType4, boolean z9) {
        if (kotlinType4 == null) {
            m569a(5);
        }
        if (!z9) {
            if (kotlinType4 == null) {
                m569a(7);
            }
            return kotlinType4;
        }
        KotlinType4 kotlinType4Mo262N0 = kotlinType4.mo262N0(true);
        if (kotlinType4Mo262N0 == null) {
            m569a(6);
        }
        return kotlinType4Mo262N0;
    }

    /* JADX INFO: renamed from: s */
    public static TypeProjection m587s(TypeParameterDescriptor typeParameterDescriptor) {
        if (typeParameterDescriptor == null) {
            m569a(45);
        }
        return new StarProjectionImpl2(typeParameterDescriptor);
    }

    /* JADX INFO: renamed from: t */
    public static TypeProjection m588t(TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        if (typeParameterDescriptor == null) {
            m569a(46);
        }
        return erasureTypeAttributes.mo607b() == TypeUsage.SUPERTYPE ? new TypeProjectionImpl(StarProjectionImpl3.m351b(typeParameterDescriptor)) : new StarProjectionImpl2(typeParameterDescriptor);
    }

    /* JADX INFO: renamed from: u */
    public static KotlinType4 m589u(TypeConstructor typeConstructor, MemberScope3 memberScope3, Function1<KotlinTypeRefiner, KotlinType4> function1) {
        if (typeConstructor == null) {
            m569a(12);
        }
        if (memberScope3 == null) {
            m569a(13);
        }
        if (function1 == null) {
            m569a(14);
        }
        KotlinType4 kotlinType4M306l = KotlinTypeFactory.m306l(TypeAttributes2.f335i.m411i(), typeConstructor, m575g(typeConstructor.getParameters()), false, memberScope3, function1);
        if (kotlinType4M306l == null) {
            m569a(15);
        }
        return kotlinType4M306l;
    }

    /* JADX INFO: renamed from: v */
    public static KotlinType4 m590v(ClassifierDescriptor classifierDescriptor, MemberScope3 memberScope3, Function1<KotlinTypeRefiner, KotlinType4> function1) {
        if (!ErrorUtils.m1471m(classifierDescriptor)) {
            return m589u(classifierDescriptor.mo4437h(), memberScope3, function1);
        }
        ErrorType errorTypeM1470d = ErrorUtils.m1470d(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, classifierDescriptor.toString());
        if (errorTypeM1470d == null) {
            m569a(11);
        }
        return errorTypeM1470d;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m591w(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m569a(0);
        }
        return kotlinType2 == f421c || kotlinType2 == f422d;
    }
}
