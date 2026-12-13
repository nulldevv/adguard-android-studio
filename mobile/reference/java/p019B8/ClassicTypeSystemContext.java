package p019B8;

import java.util.Collection;
import java.util.List;
import p009A8.AbstractTypeChecker3;
import p009A8.IntersectionTypeConstructor;
import p009A8.KotlinType;
import p009A8.KotlinType2;
import p009A8.KotlinType3;
import p009A8.KotlinType4;
import p009A8.KotlinType5;
import p009A8.KotlinTypeFactory;
import p009A8.RawType;
import p009A8.SpecialTypes4;
import p009A8.TypeCapabilities;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p009A8.TypeSubstitution2;
import p009A8.TypeSubstitutor;
import p009A8.TypeSystemCommonBackendContext;
import p009A8.TypeUtils;
import p009A8.TypeWithEnhancement2;
import p009A8.Variance;
import p009A8.dynamicTypes;
import p049E8.C0518p;
import p049E8.EnumC0504b;
import p049E8.EnumC0522t;
import p049E8.InterfaceC0505c;
import p049E8.InterfaceC0506d;
import p049E8.InterfaceC0507e;
import p049E8.InterfaceC0508f;
import p049E8.InterfaceC0509g;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0512j;
import p049E8.InterfaceC0513k;
import p049E8.InterfaceC0514l;
import p049E8.InterfaceC0515m;
import p049E8.InterfaceC0516n;
import p049E8.InterfaceC0519q;
import p049E8.InterfaceC0521s;
import p059F8.TypeUtils2;
import p068G7.KotlinBuiltIns;
import p068G7.PrimitiveType;
import p068G7.StandardNames;
import p098J7.ClassDescriptor;
import p098J7.ClassKind;
import p098J7.ClassifierDescriptor;
import p098J7.InlineClassRepresentation;
import p098J7.ModalityUtils;
import p098J7.TypeAliasDescriptor;
import p098J7.TypeParameterDescriptor;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p412m8.inlineClassesUtils;
import p423n8.CapturedTypeConstructor;
import p434o8.IntegerLiteralTypeConstructor;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B8.b, reason: use source file name */
/* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ClassicTypeSystemContext extends TypeSystemCommonBackendContext, InterfaceC0519q {

    /* JADX INFO: renamed from: B8.b$a */
    /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
    public static final class a {

        /* JADX INFO: renamed from: B8.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
        public static final class C10839a extends AbstractTypeChecker3.c.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ ClassicTypeSystemContext f558a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ TypeSubstitutor f559b;

            public C10839a(ClassicTypeSystemContext classicTypeSystemContext, TypeSubstitutor typeSubstitutor) {
                this.f558a = classicTypeSystemContext;
                this.f559b = typeSubstitutor;
            }

            @Override // p009A8.AbstractTypeChecker3.c
            /* JADX INFO: renamed from: a */
            public InterfaceC0512j mo483a(AbstractTypeChecker3 state, InterfaceC0511i type) {
                Intrinsics3.m34267g(state, "state");
                Intrinsics3.m34267g(type, "type");
                ClassicTypeSystemContext classicTypeSystemContext = this.f558a;
                TypeSubstitutor typeSubstitutor = this.f559b;
                Object objMo911I = classicTypeSystemContext.mo911I(type);
                Intrinsics3.m34265e(objMo911I, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                KotlinType2 kotlinType2M548n = typeSubstitutor.m548n((KotlinType2) objMo911I, Variance.INVARIANT);
                Intrinsics3.m34266f(kotlinType2M548n, "safeSubstitute(...)");
                InterfaceC0512j interfaceC0512jMo783f = classicTypeSystemContext.mo783f(kotlinType2M548n);
                Intrinsics3.m34264d(interfaceC0512jMo783f);
                return interfaceC0512jMo783f;
            }
        }

        /* JADX INFO: renamed from: A */
        public static EnumC0522t m786A(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0516n receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                Variance varianceMo6911n = ((TypeParameterDescriptor) receiver).mo6911n();
                Intrinsics3.m34266f(varianceMo6911n, "getVariance(...)");
                return C0518p.m3060a(varianceMo6911n);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: B */
        public static boolean m787B(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver, FqName fqName) {
            Intrinsics3.m34267g(receiver, "$receiver");
            Intrinsics3.m34267g(fqName, "fqName");
            if (receiver instanceof KotlinType2) {
                return ((KotlinType2) receiver).getAnnotations().mo7215E0(fqName);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: C */
        public static boolean m788C(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0516n receiver, InterfaceC0515m interfaceC0515m) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (!(receiver instanceof TypeParameterDescriptor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
            }
            if (interfaceC0515m == null || (interfaceC0515m instanceof TypeConstructor)) {
                return TypeUtils2.m3306m((TypeParameterDescriptor) receiver, (TypeConstructor) interfaceC0515m, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: D */
        public static boolean m789D(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j a10, InterfaceC0512j b10) {
            Intrinsics3.m34267g(a10, "a");
            Intrinsics3.m34267g(b10, "b");
            if (!(a10 instanceof KotlinType4)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + a10 + ", " + Reflection.m34216b(a10.getClass())).toString());
            }
            if (b10 instanceof KotlinType4) {
                return ((KotlinType4) a10).mo251H0() == ((KotlinType4) b10).mo251H0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + b10 + ", " + Reflection.m34216b(b10.getClass())).toString());
        }

        /* JADX INFO: renamed from: E */
        public static InterfaceC0511i m790E(ClassicTypeSystemContext classicTypeSystemContext, List<? extends InterfaceC0511i> types) {
            Intrinsics3.m34267g(types, "types");
            return IntersectionType.m857a(types);
        }

        /* JADX INFO: renamed from: F */
        public static boolean m791F(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return KotlinBuiltIns.m3955w0((TypeConstructor) receiver, StandardNames.a.f2794b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: G */
        public static boolean m792G(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).mo290r() instanceof ClassDescriptor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: H */
        public static boolean m793H(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo290r = ((TypeConstructor) receiver).mo290r();
                ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
                return (classDescriptor == null || !ModalityUtils.m6863a(classDescriptor) || classDescriptor.mo4438j() == ClassKind.ENUM_ENTRY || classDescriptor.mo4438j() == ClassKind.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: I */
        public static boolean m794I(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).mo291s();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: J */
        public static boolean m795J(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return KotlinType3.m314a((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: K */
        public static boolean m796K(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo290r = ((TypeConstructor) receiver).mo290r();
                ClassDescriptor classDescriptor = classifierDescriptorMo290r instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo290r : null;
                return (classDescriptor != null ? classDescriptor.mo4441t0() : null) instanceof InlineClassRepresentation;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: L */
        public static boolean m797L(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return receiver instanceof IntegerLiteralTypeConstructor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: M */
        public static boolean m798M(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return receiver instanceof IntersectionTypeConstructor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: N */
        public static boolean m799N(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return ((KotlinType4) receiver).mo254K0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: O */
        public static boolean m800O(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            return receiver instanceof TypeCapabilities;
        }

        /* JADX INFO: renamed from: P */
        public static boolean m801P(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return KotlinBuiltIns.m3955w0((TypeConstructor) receiver, StandardNames.a.f2796c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: Q */
        public static boolean m802Q(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return TypeUtils.m580l((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: R */
        public static boolean m803R(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0506d receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            return receiver instanceof CapturedTypeConstructor;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: S */
        public static boolean m804S(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return KotlinBuiltIns.m3951s0((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: T */
        public static boolean m805T(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0506d receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m877V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: U */
        public static boolean m806U(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return receiver instanceof RawType;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: V */
        public static boolean m807V(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (!(receiver instanceof KotlinType4)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
            }
            if (!KotlinType3.m314a((KotlinType2) receiver)) {
                KotlinType4 kotlinType4 = (KotlinType4) receiver;
                if (!(kotlinType4.mo253J0().mo290r() instanceof TypeAliasDescriptor) && (kotlinType4.mo253J0().mo290r() != null || (receiver instanceof CapturedTypeConstructor) || (receiver instanceof NewCapturedType) || (receiver instanceof SpecialTypes4) || (kotlinType4.mo253J0() instanceof IntegerLiteralTypeConstructor) || m808W(classicTypeSystemContext, receiver))) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: W */
        public static boolean m808W(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j interfaceC0512j) {
            return (interfaceC0512j instanceof TypeWithEnhancement2) && classicTypeSystemContext.mo781d(((TypeWithEnhancement2) interfaceC0512j).getOrigin());
        }

        /* JADX INFO: renamed from: X */
        public static boolean m809X(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0514l receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                return ((TypeProjection) receiver).mo345b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: Y */
        public static boolean m810Y(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return TypeUtils2.m3309p((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: Z */
        public static boolean m811Z(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return TypeUtils2.m3310q((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: a */
        public static boolean m812a(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m c10, InterfaceC0515m c11) {
            Intrinsics3.m34267g(c10, "c1");
            Intrinsics3.m34267g(c11, "c2");
            if (!(c10 instanceof TypeConstructor)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c10 + ", " + Reflection.m34216b(c10.getClass())).toString());
            }
            if (c11 instanceof TypeConstructor) {
                return Intrinsics3.m34262b(c10, c11);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + c11 + ", " + Reflection.m34216b(c11.getClass())).toString());
        }

        /* JADX INFO: renamed from: a0 */
        public static boolean m813a0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            return (receiver instanceof KotlinType5) && (((KotlinType5) receiver).mo253J0() instanceof utils);
        }

        /* JADX INFO: renamed from: b */
        public static int m814b(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return ((KotlinType2) receiver).mo251H0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: b0 */
        public static boolean m815b0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo290r = ((TypeConstructor) receiver).mo290r();
                return classifierDescriptorMo290r != null && KotlinBuiltIns.m3922B0(classifierDescriptorMo290r);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC0513k m816c(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return (InterfaceC0513k) receiver;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: c0 */
        public static InterfaceC0512j m817c0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0509g receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return ((KotlinType) receiver).m256R0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC0506d m818d(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                if (receiver instanceof TypeWithEnhancement2) {
                    return classicTypeSystemContext.mo778a(((TypeWithEnhancement2) receiver).getOrigin());
                }
                if (receiver instanceof NewCapturedType) {
                    return (NewCapturedType) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: d0 */
        public static InterfaceC0511i m819d0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0506d receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m876U0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: e */
        public static InterfaceC0507e m820e(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                if (receiver instanceof SpecialTypes4) {
                    return (SpecialTypes4) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: e0 */
        public static InterfaceC0511i m821e0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType5) {
                return ClassicTypeSystemContext2.m856b((KotlinType5) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: f */
        public static InterfaceC0508f m822f(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0509g receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                if (receiver instanceof dynamicTypes) {
                    return (dynamicTypes) receiver;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: f0 */
        public static AbstractTypeChecker3 m823f0(ClassicTypeSystemContext classicTypeSystemContext, boolean z9, boolean z10) {
            return ClassicTypeCheckerState.m777b(z9, z10, classicTypeSystemContext, null, null, 24, null);
        }

        /* JADX INFO: renamed from: g */
        public static InterfaceC0509g m824g(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                KotlinType5 kotlinType5Mo296M0 = ((KotlinType2) receiver).mo296M0();
                if (kotlinType5Mo296M0 instanceof KotlinType) {
                    return (KotlinType) kotlinType5Mo296M0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: g0 */
        public static InterfaceC0512j m825g0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0507e receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof SpecialTypes4) {
                return ((SpecialTypes4) receiver).m522V0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: h */
        public static InterfaceC0512j m826h(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                KotlinType5 kotlinType5Mo296M0 = ((KotlinType2) receiver).mo296M0();
                if (kotlinType5Mo296M0 instanceof KotlinType4) {
                    return (KotlinType4) kotlinType5Mo296M0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: h0 */
        public static int m827h0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                return ((TypeConstructor) receiver).getParameters().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: i */
        public static InterfaceC0514l m828i(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return TypeUtils2.m3294a((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: i0 */
        public static Collection<InterfaceC0511i> m829i0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            InterfaceC0515m interfaceC0515mMo780c = classicTypeSystemContext.mo780c(receiver);
            if (interfaceC0515mMo780c instanceof IntegerLiteralTypeConstructor) {
                return ((IntegerLiteralTypeConstructor) interfaceC0515mMo780c).m36817g();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: j */
        public static InterfaceC0512j m830j(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j type, EnumC0504b status) {
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(status, "status");
            if (type instanceof KotlinType4) {
                return NewCapturedType3.m887b((KotlinType4) type, status);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.m34216b(type.getClass())).toString());
        }

        /* JADX INFO: renamed from: j0 */
        public static InterfaceC0514l m831j0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0505c receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof NewCapturedType2) {
                return ((NewCapturedType2) receiver).mo881b();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: k */
        public static EnumC0504b m832k(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0506d receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).m874S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: k0 */
        public static AbstractTypeChecker3.c m833k0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j type) {
            Intrinsics3.m34267g(type, "type");
            if (type instanceof KotlinType4) {
                return new C10839a(classicTypeSystemContext, TypeSubstitution2.f383c.m490a((KotlinType2) type).m517c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + type + ", " + Reflection.m34216b(type.getClass())).toString());
        }

        /* JADX INFO: renamed from: l */
        public static InterfaceC0511i m834l(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j lowerBound, InterfaceC0512j upperBound) {
            Intrinsics3.m34267g(lowerBound, "lowerBound");
            Intrinsics3.m34267g(upperBound, "upperBound");
            if (!(lowerBound instanceof KotlinType4)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + classicTypeSystemContext + ", " + Reflection.m34216b(classicTypeSystemContext.getClass())).toString());
            }
            if (upperBound instanceof KotlinType4) {
                return KotlinTypeFactory.m299d((KotlinType4) lowerBound, (KotlinType4) upperBound);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + classicTypeSystemContext + ", " + Reflection.m34216b(classicTypeSystemContext.getClass())).toString());
        }

        /* JADX INFO: renamed from: l0 */
        public static Collection<InterfaceC0511i> m835l0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                Collection<KotlinType2> collectionMo288p = ((TypeConstructor) receiver).mo288p();
                Intrinsics3.m34266f(collectionMo288p, "getSupertypes(...)");
                return collectionMo288p;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: m */
        public static InterfaceC0514l m836m(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver, int i10) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return ((KotlinType2) receiver).mo251H0().get(i10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: m0 */
        public static InterfaceC0505c m837m0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0506d receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof NewCapturedType) {
                return ((NewCapturedType) receiver).mo253J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: n */
        public static List<InterfaceC0514l> m838n(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return ((KotlinType2) receiver).mo251H0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: n0 */
        public static InterfaceC0515m m839n0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return ((KotlinType4) receiver).mo253J0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: o */
        public static FqNameUnsafe m840o(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo290r = ((TypeConstructor) receiver).mo290r();
                Intrinsics3.m34265e(classifierDescriptorMo290r, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return DescriptorUtils2.m37640m((ClassDescriptor) classifierDescriptorMo290r);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: o0 */
        public static InterfaceC0512j m841o0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0509g receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType) {
                return ((KotlinType) receiver).m257S0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: p */
        public static InterfaceC0516n m842p(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver, int i10) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                TypeParameterDescriptor typeParameterDescriptor = ((TypeConstructor) receiver).getParameters().get(i10);
                Intrinsics3.m34266f(typeParameterDescriptor, "get(...)");
                return typeParameterDescriptor;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: p0 */
        public static InterfaceC0511i m843p0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver, boolean z9) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof InterfaceC0512j) {
                return classicTypeSystemContext.mo782e((InterfaceC0512j) receiver, z9);
            }
            if (!(receiver instanceof InterfaceC0509g)) {
                throw new IllegalStateException("sealed".toString());
            }
            InterfaceC0509g interfaceC0509g = (InterfaceC0509g) receiver;
            return classicTypeSystemContext.mo785l(classicTypeSystemContext.mo782e(classicTypeSystemContext.mo784g(interfaceC0509g), z9), classicTypeSystemContext.mo782e(classicTypeSystemContext.mo779b(interfaceC0509g), z9));
        }

        /* JADX INFO: renamed from: q */
        public static List<InterfaceC0516n> m844q(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                List<TypeParameterDescriptor> parameters = ((TypeConstructor) receiver).getParameters();
                Intrinsics3.m34266f(parameters, "getParameters(...)");
                return parameters;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: q0 */
        public static InterfaceC0512j m845q0(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0512j receiver, boolean z9) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType4) {
                return ((KotlinType4) receiver).mo262N0(z9);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: r */
        public static PrimitiveType m846r(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo290r = ((TypeConstructor) receiver).mo290r();
                Intrinsics3.m34265e(classifierDescriptorMo290r, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return KotlinBuiltIns.m3926P((ClassDescriptor) classifierDescriptorMo290r);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: s */
        public static PrimitiveType m847s(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo290r = ((TypeConstructor) receiver).mo290r();
                Intrinsics3.m34265e(classifierDescriptorMo290r, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return KotlinBuiltIns.m3927S((ClassDescriptor) classifierDescriptorMo290r);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: t */
        public static InterfaceC0511i m848t(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0516n receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                return TypeUtils2.m3303j((TypeParameterDescriptor) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: u */
        public static InterfaceC0511i m849u(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0514l receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                return ((TypeProjection) receiver).getType().mo296M0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: v */
        public static InterfaceC0516n m850v(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0521s receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof utils) {
                return ((utils) receiver).m895a();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: w */
        public static InterfaceC0516n m851w(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0515m receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeConstructor) {
                ClassifierDescriptor classifierDescriptorMo290r = ((TypeConstructor) receiver).mo290r();
                if (classifierDescriptorMo290r instanceof TypeParameterDescriptor) {
                    return (TypeParameterDescriptor) classifierDescriptorMo290r;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: x */
        public static InterfaceC0511i m852x(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0511i receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof KotlinType2) {
                return inlineClassesUtils.m35215k((KotlinType2) receiver);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: y */
        public static List<InterfaceC0511i> m853y(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0516n receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeParameterDescriptor) {
                List<KotlinType2> upperBounds = ((TypeParameterDescriptor) receiver).getUpperBounds();
                Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }

        /* JADX INFO: renamed from: z */
        public static EnumC0522t m854z(ClassicTypeSystemContext classicTypeSystemContext, InterfaceC0514l receiver) {
            Intrinsics3.m34267g(receiver, "$receiver");
            if (receiver instanceof TypeProjection) {
                Variance varianceMo344a = ((TypeProjection) receiver).mo344a();
                Intrinsics3.m34266f(varianceMo344a, "getProjectionKind(...)");
                return C0518p.m3060a(varianceMo344a);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + receiver + ", " + Reflection.m34216b(receiver.getClass())).toString());
        }
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: a */
    InterfaceC0506d mo778a(InterfaceC0512j interfaceC0512j);

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: b */
    InterfaceC0512j mo779b(InterfaceC0509g interfaceC0509g);

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: c */
    InterfaceC0515m mo780c(InterfaceC0512j interfaceC0512j);

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: d */
    boolean mo781d(InterfaceC0512j interfaceC0512j);

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: e */
    InterfaceC0512j mo782e(InterfaceC0512j interfaceC0512j, boolean z9);

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: f */
    InterfaceC0512j mo783f(InterfaceC0511i interfaceC0511i);

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: g */
    InterfaceC0512j mo784g(InterfaceC0509g interfaceC0509g);

    /* JADX INFO: renamed from: l */
    InterfaceC0511i mo785l(InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2);
}
