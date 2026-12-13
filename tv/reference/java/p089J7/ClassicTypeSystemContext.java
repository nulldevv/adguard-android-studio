package p089J7;

import java.util.Collection;
import java.util.List;
import p080I7.AbstractTypeChecker3;
import p080I7.IntersectionTypeConstructor;
import p080I7.KotlinType;
import p080I7.KotlinType2;
import p080I7.KotlinType3;
import p080I7.KotlinType4;
import p080I7.KotlinType5;
import p080I7.KotlinTypeFactory;
import p080I7.RawType;
import p080I7.SpecialTypes4;
import p080I7.TypeCapabilities;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p080I7.TypeSubstitution2;
import p080I7.TypeSubstitutor;
import p080I7.TypeSystemCommonBackendContext;
import p080I7.TypeUtils;
import p080I7.TypeWithEnhancement2;
import p080I7.Variance;
import p080I7.dynamicTypes;
import p116M7.C1007p;
import p116M7.EnumC0993b;
import p116M7.EnumC1011t;
import p116M7.InterfaceC0994c;
import p116M7.InterfaceC0995d;
import p116M7.InterfaceC0996e;
import p116M7.InterfaceC0997f;
import p116M7.InterfaceC0998g;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1001j;
import p116M7.InterfaceC1002k;
import p116M7.InterfaceC1003l;
import p116M7.InterfaceC1004m;
import p116M7.InterfaceC1005n;
import p116M7.InterfaceC1008q;
import p116M7.InterfaceC1010s;
import p125N7.TypeUtils2;
import p133O6.KotlinBuiltIns;
import p133O6.PrimitiveType;
import p133O6.StandardNames;
import p160R6.ClassDescriptor;
import p160R6.ClassKind;
import p160R6.ClassifierDescriptor;
import p160R6.InlineClassRepresentation;
import p160R6.ModalityUtils;
import p160R6.TypeAliasDescriptor;
import p160R6.TypeParameterDescriptor;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p457u7.inlineClassesUtils;
import p467v7.CapturedTypeConstructor;
import p477w7.IntegerLiteralTypeConstructor;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J7.b, reason: use source file name */
/* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ClassicTypeSystemContext extends TypeSystemCommonBackendContext, InterfaceC1008q {

    /* JADX INFO: renamed from: J7.b$a */
    /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
    public static final class a {

        /* JADX INFO: renamed from: J7.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
        public static final class C7687a extends AbstractTypeChecker3.c.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ClassicTypeSystemContext f2456a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TypeSubstitutor f2457b;

            public C7687a(ClassicTypeSystemContext classicTypeSystemContext, TypeSubstitutor typeSubstitutor) {
                this.f2456a = classicTypeSystemContext;
                this.f2457b = typeSubstitutor;
            }

            @Override // p080I7.AbstractTypeChecker3.c
            /* JADX INFO: renamed from: a */
            public InterfaceC1001j mo2710a(AbstractTypeChecker3 state, InterfaceC1000i type) {
                Intrinsics.m19859f(state, "state");
                Intrinsics.m19859f(type, "type");
                ClassicTypeSystemContext classicTypeSystemContext = this.f2456a;
                TypeSubstitutor typeSubstitutor = this.f2457b;
                InterfaceC1000i interfaceC1000iMo3130o = classicTypeSystemContext.mo3130o(type);
                Intrinsics.m19857d(interfaceC1000iMo3130o, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                KotlinType2 kotlinType2M2775n = typeSubstitutor.m2775n((KotlinType2) interfaceC1000iMo3130o, Variance.INVARIANT);
                Intrinsics.m19858e(kotlinType2M2775n, "safeSubstitute(...)");
                InterfaceC1001j interfaceC1001jMo2967c = classicTypeSystemContext.mo2967c(kotlinType2M2775n);
                Intrinsics.m19856c(interfaceC1001jMo2967c);
                return interfaceC1001jMo2967c;
            }
        }

        /* JADX INFO: renamed from: A */
        public static EnumC1011t m2972A(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1005n receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                Variance varianceMo5795m = ((TypeParameterDescriptor) receiver).mo5795m();
                Intrinsics.m19858e(varianceMo5795m, "getVariance(...)");
                return C1007p.m4261a(varianceMo5795m);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: B */
        public static boolean m2973B(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver, FqName fqName) {
            Intrinsics.m19859f(receiver, "$receiver");
            Intrinsics.m19859f(fqName, "fqName");
            if (receiver instanceof KotlinType2) {
                return ((KotlinType2) receiver).getAnnotations().mo1765T(fqName);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: C */
        public static boolean m2974C(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1005n receiver, InterfaceC1004m interfaceC1004m) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (!(receiver instanceof TypeParameterDescriptor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
            }
            if (interfaceC1004m == null || (interfaceC1004m instanceof TypeConstructor)) {
                return TypeUtils2.m4677m((TypeParameterDescriptor) receiver, (TypeConstructor) interfaceC1004m, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: D */
        public static boolean m2975D(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j a9, InterfaceC1001j b9) {
            Intrinsics.m19859f(a9, "a");
            Intrinsics.m19859f(b9, "b");
            if (!(a9 instanceof KotlinType4)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a9 + ", " + Reflection.m19809b(a9.getClass())).toString());
            }
            if (b9 instanceof KotlinType4) {
                return ((KotlinType4) a9).mo2483H0() == ((KotlinType4) b9).mo2483H0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b9 + ", " + Reflection.m19809b(b9.getClass())).toString());
        }

        /* JADX INFO: renamed from: E */
        public static InterfaceC1000i m2976E(ClassicTypeSystemContext classicTypeSystemContext, List<? extends InterfaceC1000i> types) {
            Intrinsics.m19859f(types, "types");
            return IntersectionType.m3043a(types);
        }

        /* JADX INFO: renamed from: F */
        public static boolean m2977F(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return KotlinBuiltIns.m4896w0((TypeConstructor) receiver, StandardNames.a.f4128b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: G */
        public static boolean m2978G(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).mo1839w() instanceof ClassDescriptor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: H */
        public static boolean m2979H(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo1837q = ((TypeConstructor) receiver).mo1839w();
                ClassDescriptor classDescriptor = classifierDescriptorMo1837q instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1837q : null;
                return (classDescriptor == null || !ModalityUtils.m5751a(classDescriptor) || classDescriptor.mo1812j() == ClassKind.ENUM_ENTRY || classDescriptor.mo1812j() == ClassKind.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: I */
        public static boolean m2980I(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).mo1838r();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: J */
        public static boolean m2981J(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return KotlinType3.m2544a((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: K */
        public static boolean m2982K(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo1837q = ((TypeConstructor) receiver).mo1839w();
                ClassDescriptor classDescriptor = classifierDescriptorMo1837q instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo1837q : null;
                return (classDescriptor != null ? classDescriptor.mo1818x0() : null) instanceof InlineClassRepresentation;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: L */
        public static boolean m2983L(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return receiver instanceof IntegerLiteralTypeConstructor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: M */
        public static boolean m2984M(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return receiver instanceof IntersectionTypeConstructor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: N */
        public static boolean m2985N(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return ((KotlinType4) receiver).mo2486K0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: O */
        public static boolean m2986O(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            return receiver instanceof TypeCapabilities;
        }

        /* JADX INFO: renamed from: P */
        public static boolean m2987P(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return KotlinBuiltIns.m4896w0((TypeConstructor) receiver, StandardNames.a.f4130c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: Q */
        public static boolean m2988Q(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return TypeUtils.m2807l((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: R */
        public static boolean m2989R(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0995d receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            return receiver instanceof CapturedTypeConstructor;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: S */
        public static boolean m2990S(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return KotlinBuiltIns.m4892s0((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: T */
        public static boolean m2991T(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0995d receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m3063V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: U */
        public static boolean m2992U(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return receiver instanceof RawType;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: V */
        public static boolean m2993V(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (!(receiver instanceof KotlinType4)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
            }
            if (!KotlinType3.m2544a((KotlinType2) receiver)) {
                KotlinType4 kotlinType4 = (KotlinType4) receiver;
                if (!(kotlinType4.mo2485J0().mo1839w() instanceof TypeAliasDescriptor) && (kotlinType4.mo2485J0().mo1839w() != null || (receiver instanceof CapturedTypeConstructor) || (receiver instanceof NewCapturedType) || (receiver instanceof SpecialTypes4) || (kotlinType4.mo2485J0() instanceof IntegerLiteralTypeConstructor) || m2994W(classicTypeSystemContext, receiver))) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: W */
        public static boolean m2994W(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j interfaceC1001j) {
            return (interfaceC1001j instanceof TypeWithEnhancement2) && classicTypeSystemContext.mo2969e(((TypeWithEnhancement2) interfaceC1001j).getOrigin());
        }

        /* JADX INFO: renamed from: X */
        public static boolean m2995X(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1003l receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                return ((TypeProjection) receiver).mo2575b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: Y */
        public static boolean m2996Y(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return TypeUtils2.m4680p((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: Z */
        public static boolean m2997Z(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return TypeUtils2.m4681q((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: a */
        public static boolean m2998a(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m c9, InterfaceC1004m c10) {
            Intrinsics.m19859f(c9, "c1");
            Intrinsics.m19859f(c10, "c2");
            if (!(c9 instanceof TypeConstructor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c9 + ", " + Reflection.m19809b(c9.getClass())).toString());
            }
            if (c10 instanceof TypeConstructor) {
                return Intrinsics.m19854a(c9, c10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c10 + ", " + Reflection.m19809b(c10.getClass())).toString());
        }

        /* JADX INFO: renamed from: a0 */
        public static boolean m2999a0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            return (receiver instanceof KotlinType5) && (((KotlinType5) receiver).mo2485J0() instanceof utils);
        }

        /* JADX INFO: renamed from: b */
        public static int m3000b(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return ((KotlinType2) receiver).mo2483H0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: b0 */
        public static boolean m3001b0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo1837q = ((TypeConstructor) receiver).mo1839w();
                return classifierDescriptorMo1837q != null && KotlinBuiltIns.m4863B0(classifierDescriptorMo1837q);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC1002k m3002c(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return (InterfaceC1002k) receiver;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: c0 */
        public static InterfaceC1001j m3003c0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0998g receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return ((KotlinType) receiver).m2488R0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC0995d m3004d(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                if (receiver instanceof TypeWithEnhancement2) {
                    return classicTypeSystemContext.mo2968d(((TypeWithEnhancement2) receiver).getOrigin());
                }
                if (receiver instanceof NewCapturedType) {
                    return (NewCapturedType) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: d0 */
        public static InterfaceC1000i m3005d0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0995d receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m3062U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: e */
        public static InterfaceC0996e m3006e(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                if (receiver instanceof SpecialTypes4) {
                    return (SpecialTypes4) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: e0 */
        public static InterfaceC1000i m3007e0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType5) {
                return ClassicTypeSystemContext2.m3042b((KotlinType5) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: f */
        public static InterfaceC0997f m3008f(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0998g receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                if (receiver instanceof dynamicTypes) {
                    return (dynamicTypes) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: f0 */
        public static AbstractTypeChecker3 m3009f0(ClassicTypeSystemContext classicTypeSystemContext, boolean z9, boolean z10) {
            return ClassicTypeCheckerState.m2963b(z9, z10, classicTypeSystemContext, null, null, 24, null);
        }

        /* JADX INFO: renamed from: g */
        public static InterfaceC0998g m3010g(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                KotlinType5 kotlinType5Mo2526M0 = ((KotlinType2) receiver).mo2526M0();
                if (kotlinType5Mo2526M0 instanceof KotlinType) {
                    return (KotlinType) kotlinType5Mo2526M0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: g0 */
        public static InterfaceC1001j m3011g0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0996e receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof SpecialTypes4) {
                return ((SpecialTypes4) receiver).m2749V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: h */
        public static InterfaceC1001j m3012h(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                KotlinType5 kotlinType5Mo2526M0 = ((KotlinType2) receiver).mo2526M0();
                if (kotlinType5Mo2526M0 instanceof KotlinType4) {
                    return (KotlinType4) kotlinType5Mo2526M0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: h0 */
        public static int m3013h0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).getParameters().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: i */
        public static InterfaceC1003l m3014i(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return TypeUtils2.m4665a((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: i0 */
        public static Collection<InterfaceC1000i> m3015i0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            InterfaceC1004m interfaceC1004mMo2970f = classicTypeSystemContext.mo2970f(receiver);
            if (interfaceC1004mMo2970f instanceof IntegerLiteralTypeConstructor) {
                return ((IntegerLiteralTypeConstructor) interfaceC1004mMo2970f).m25674g();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: j */
        public static InterfaceC1001j m3016j(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j type, EnumC0993b status) {
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(status, "status");
            if (type instanceof KotlinType4) {
                return NewCapturedType3.m3073b((KotlinType4) type, status);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.m19809b(type.getClass())).toString());
        }

        /* JADX INFO: renamed from: j0 */
        public static InterfaceC1003l m3017j0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0994c receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof NewCapturedType2) {
                return ((NewCapturedType2) receiver).mo3067b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: k */
        public static EnumC0993b m3018k(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0995d receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m3060S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: k0 */
        public static AbstractTypeChecker3.c m3019k0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j type) {
            Intrinsics.m19859f(type, "type");
            if (type instanceof KotlinType4) {
                return new C7687a(classicTypeSystemContext, TypeSubstitution2.f2300c.m2717a((KotlinType2) type).m2744c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.m19809b(type.getClass())).toString());
        }

        /* JADX INFO: renamed from: l */
        public static InterfaceC1000i m3020l(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j lowerBound, InterfaceC1001j upperBound) {
            Intrinsics.m19859f(lowerBound, "lowerBound");
            Intrinsics.m19859f(upperBound, "upperBound");
            if (!(lowerBound instanceof KotlinType4)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + classicTypeSystemContext + ", " + Reflection.m19809b(classicTypeSystemContext.getClass())).toString());
            }
            if (upperBound instanceof KotlinType4) {
                return KotlinTypeFactory.m2529d((KotlinType4) lowerBound, (KotlinType4) upperBound);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + classicTypeSystemContext + ", " + Reflection.m19809b(classicTypeSystemContext.getClass())).toString());
        }

        /* JADX INFO: renamed from: l0 */
        public static Collection<InterfaceC1000i> m3021l0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                Collection<KotlinType2> collectionMo2520o = ((TypeConstructor) receiver).mo2520o();
                Intrinsics.m19858e(collectionMo2520o, "getSupertypes(...)");
                return collectionMo2520o;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: m */
        public static InterfaceC1003l m3022m(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver, int i9) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return ((KotlinType2) receiver).mo2483H0().get(i9);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: m0 */
        public static InterfaceC0994c m3023m0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0995d receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).mo2485J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: n */
        public static List<InterfaceC1003l> m3024n(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return ((KotlinType2) receiver).mo2483H0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: n0 */
        public static InterfaceC1004m m3025n0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return ((KotlinType4) receiver).mo2485J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: o */
        public static FqNameUnsafe m3026o(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo1837q = ((TypeConstructor) receiver).mo1839w();
                Intrinsics.m19857d(classifierDescriptorMo1837q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return DescriptorUtils2.m26265m((ClassDescriptor) classifierDescriptorMo1837q);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: o0 */
        public static InterfaceC1001j m3027o0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0998g receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return ((KotlinType) receiver).m2489S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: p */
        public static InterfaceC1005n m3028p(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver, int i9) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                TypeParameterDescriptor typeParameterDescriptor = ((TypeConstructor) receiver).getParameters().get(i9);
                Intrinsics.m19858e(typeParameterDescriptor, "get(...)");
                return typeParameterDescriptor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: p0 */
        public static InterfaceC1000i m3029p0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver, boolean z9) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof InterfaceC1001j) {
                return classicTypeSystemContext.mo2971g((InterfaceC1001j) receiver, z9);
            }
            if (!(receiver instanceof InterfaceC0998g)) {
                throw new IllegalStateException("sealed".toString());
            }
            InterfaceC0998g interfaceC0998g = (InterfaceC0998g) receiver;
            return classicTypeSystemContext.mo2964Z(classicTypeSystemContext.mo2971g(classicTypeSystemContext.mo2966b(interfaceC0998g), z9), classicTypeSystemContext.mo2971g(classicTypeSystemContext.mo2965a(interfaceC0998g), z9));
        }

        /* JADX INFO: renamed from: q */
        public static List<InterfaceC1005n> m3030q(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                List<TypeParameterDescriptor> parameters = ((TypeConstructor) receiver).getParameters();
                Intrinsics.m19858e(parameters, "getParameters(...)");
                return parameters;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: q0 */
        public static InterfaceC1001j m3031q0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1001j receiver, boolean z9) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return ((KotlinType4) receiver).mo2493N0(z9);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: r */
        public static PrimitiveType m3032r(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo1837q = ((TypeConstructor) receiver).mo1839w();
                Intrinsics.m19857d(classifierDescriptorMo1837q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return KotlinBuiltIns.m4867P((ClassDescriptor) classifierDescriptorMo1837q);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: s */
        public static PrimitiveType m3033s(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo1837q = ((TypeConstructor) receiver).mo1839w();
                Intrinsics.m19857d(classifierDescriptorMo1837q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return KotlinBuiltIns.m4868S((ClassDescriptor) classifierDescriptorMo1837q);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: t */
        public static InterfaceC1000i m3034t(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1005n receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                return TypeUtils2.m4674j((TypeParameterDescriptor) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: u */
        public static InterfaceC1000i m3035u(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1003l receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                return ((TypeProjection) receiver).getType().mo2526M0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: v */
        public static InterfaceC1005n m3036v(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1010s receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof utils) {
                return ((utils) receiver).m3081a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: w */
        public static InterfaceC1005n m3037w(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1004m receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo1837q = ((TypeConstructor) receiver).mo1839w();
                if (classifierDescriptorMo1837q instanceof TypeParameterDescriptor) {
                    return (TypeParameterDescriptor) classifierDescriptorMo1837q;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: x */
        public static InterfaceC1000i m3038x(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1000i receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return inlineClassesUtils.m25342k((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: y */
        public static List<InterfaceC1000i> m3039y(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1005n receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                List<KotlinType2> upperBounds = ((TypeParameterDescriptor) receiver).getUpperBounds();
                Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: z */
        public static EnumC1011t m3040z(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC1003l receiver) {
            Intrinsics.m19859f(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                Variance varianceMo2574a = ((TypeProjection) receiver).mo2574a();
                Intrinsics.m19858e(varianceMo2574a, "getProjectionKind(...)");
                return C1007p.m4261a(varianceMo2574a);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m19809b(receiver.getClass())).toString());
        }
    }

    /* JADX INFO: renamed from: Z */
    InterfaceC1000i mo2964Z(InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2);

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: a */
    InterfaceC1001j mo2965a(InterfaceC0998g interfaceC0998g);

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: b */
    InterfaceC1001j mo2966b(InterfaceC0998g interfaceC0998g);

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: c */
    InterfaceC1001j mo2967c(InterfaceC1000i interfaceC1000i);

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: d */
    InterfaceC0995d mo2968d(InterfaceC1001j interfaceC1001j);

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: e */
    boolean mo2969e(InterfaceC1001j interfaceC1001j);

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: f */
    InterfaceC1004m mo2970f(InterfaceC1001j interfaceC1001j);

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: g */
    InterfaceC1001j mo2971g(InterfaceC1001j interfaceC1001j, boolean z9);
}
