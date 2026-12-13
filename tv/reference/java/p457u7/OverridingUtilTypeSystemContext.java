package p457u7;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import p080I7.AbstractTypeChecker3;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p089J7.ClassicTypeCheckerState;
import p089J7.ClassicTypeSystemContext;
import p089J7.KotlinTypeChecker;
import p089J7.KotlinTypePreparator;
import p089J7.KotlinTypeRefiner;
import p116M7.C0992a;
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
import p116M7.InterfaceC1010s;
import p133O6.PrimitiveType;
import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: u7.m, reason: use source file name */
/* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class OverridingUtilTypeSystemContext implements ClassicTypeSystemContext {

    /* JADX INFO: renamed from: a */
    public final Map<TypeConstructor, TypeConstructor> f21040a;

    /* JADX INFO: renamed from: b */
    public final KotlinTypeChecker.a f21041b;

    /* JADX INFO: renamed from: c */
    public final KotlinTypeRefiner f21042c;

    /* JADX INFO: renamed from: d */
    public final KotlinTypePreparator f21043d;

    /* JADX INFO: renamed from: e */
    public final Function2<KotlinType2, KotlinType2, Boolean> f21044e;

    /* JADX INFO: renamed from: u7.m$a */
    /* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
    public static final class a extends AbstractTypeChecker3 {

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ OverridingUtilTypeSystemContext f21045k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z9, boolean z10, OverridingUtilTypeSystemContext overridingUtilTypeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner) {
            super(z9, z10, true, overridingUtilTypeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
            this.f21045k = overridingUtilTypeSystemContext;
        }

        @Override // p080I7.AbstractTypeChecker3
        /* JADX INFO: renamed from: f */
        public boolean mo2696f(InterfaceC1000i subType, InterfaceC1000i superType) {
            Intrinsics.m19859f(subType, "subType");
            Intrinsics.m19859f(superType, "superType");
            if (!(subType instanceof KotlinType2)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (superType instanceof KotlinType2) {
                return ((Boolean) this.f21045k.f21044e.mo26418invoke(subType, superType)).booleanValue();
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OverridingUtilTypeSystemContext(Map<TypeConstructor, ? extends TypeConstructor> map, KotlinTypeChecker.a equalityAxioms, KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, Function2<? super KotlinType2, ? super KotlinType2, Boolean> function2) {
        Intrinsics.m19859f(equalityAxioms, "equalityAxioms");
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics.m19859f(kotlinTypePreparator, "kotlinTypePreparator");
        this.f21040a = map;
        this.f21041b = equalityAxioms;
        this.f21042c = kotlinTypeRefiner;
        this.f21043d = kotlinTypePreparator;
        this.f21044e = function2;
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: A */
    public boolean mo3084A(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m2986O(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: A0 */
    public InterfaceC1003l mo3085A0(InterfaceC1001j interfaceC1001j, int i9) {
        Intrinsics.m19859f(interfaceC1001j, "<this>");
        if (i9 < 0 || i9 >= mo3109W(interfaceC1001j)) {
            return null;
        }
        return mo3132q(interfaceC1001j, i9);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: B */
    public InterfaceC1005n mo3086B(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m3037w(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: B0 */
    public Collection<InterfaceC1000i> mo3087B0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m3021l0(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: C */
    public boolean mo3088C(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2979H(this, interfaceC1004m);
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: C0 */
    public FqNameUnsafe mo2784C0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m3026o(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: D */
    public InterfaceC1001j mo3089D(InterfaceC1000i interfaceC1000i) {
        InterfaceC1001j interfaceC1001jMo2965a;
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        InterfaceC0998g interfaceC0998gMo3118h0 = mo3118h0(interfaceC1000i);
        if (interfaceC0998gMo3118h0 != null && (interfaceC1001jMo2965a = mo2965a(interfaceC0998gMo3118h0)) != null) {
            return interfaceC1001jMo2965a;
        }
        InterfaceC1001j interfaceC1001jMo2967c = mo2967c(interfaceC1000i);
        Intrinsics.m19856c(interfaceC1001jMo2967c);
        return interfaceC1001jMo2967c;
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: D0 */
    public AbstractTypeChecker3.c mo3090D0(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m3019k0(this, interfaceC1001j);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: E */
    public boolean mo3091E(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m2999a0(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: E0 */
    public InterfaceC1000i mo3092E0(InterfaceC0995d interfaceC0995d) {
        return ClassicTypeSystemContext.a.m3005d0(this, interfaceC0995d);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: F */
    public boolean mo3093F(InterfaceC1003l interfaceC1003l) {
        return ClassicTypeSystemContext.a.m2995X(this, interfaceC1003l);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: F0 */
    public boolean mo3094F0(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        InterfaceC1001j interfaceC1001jMo2967c = mo2967c(interfaceC1000i);
        return (interfaceC1001jMo2967c != null ? mo2968d(interfaceC1001jMo2967c) : null) != null;
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: G */
    public InterfaceC0997f mo3095G(InterfaceC0998g interfaceC0998g) {
        return ClassicTypeSystemContext.a.m3008f(this, interfaceC0998g);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: H */
    public InterfaceC1000i mo3097H(InterfaceC1003l interfaceC1003l) {
        return ClassicTypeSystemContext.a.m3035u(this, interfaceC1003l);
    }

    /* JADX INFO: renamed from: H0 */
    public final boolean m25399H0(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
        if (this.f21041b.mo3046a(typeConstructor, typeConstructor2)) {
            return true;
        }
        Map<TypeConstructor, TypeConstructor> map = this.f21040a;
        if (map == null) {
            return false;
        }
        TypeConstructor typeConstructor3 = map.get(typeConstructor);
        TypeConstructor typeConstructor4 = this.f21040a.get(typeConstructor2);
        if (typeConstructor3 == null || !Intrinsics.m19854a(typeConstructor3, typeConstructor2)) {
            return typeConstructor4 != null && Intrinsics.m19854a(typeConstructor4, typeConstructor);
        }
        return true;
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: I */
    public boolean mo3098I(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m2990S(this, interfaceC1001j);
    }

    /* JADX INFO: renamed from: I0 */
    public AbstractTypeChecker3 m25400I0(boolean z9, boolean z10) {
        if (this.f21044e != null) {
            return new a(z9, z10, this, this.f21043d, this.f21042c);
        }
        return ClassicTypeCheckerState.m2962a(z9, z10, this, this.f21043d, this.f21042c);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: J */
    public InterfaceC1002k mo3099J(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m3002c(this, interfaceC1001j);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: K */
    public InterfaceC1003l mo3100K(InterfaceC1002k interfaceC1002k, int i9) {
        Intrinsics.m19859f(interfaceC1002k, "<this>");
        if (interfaceC1002k instanceof InterfaceC1001j) {
            return mo3132q((InterfaceC1000i) interfaceC1002k, i9);
        }
        if (interfaceC1002k instanceof C0992a) {
            InterfaceC1003l interfaceC1003l = ((C0992a) interfaceC1002k).get(i9);
            Intrinsics.m19858e(interfaceC1003l, "get(...)");
            return interfaceC1003l;
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC1002k + ", " + Reflection.m19809b(interfaceC1002k.getClass())).toString());
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: L */
    public boolean mo3101L(InterfaceC0995d interfaceC0995d) {
        return ClassicTypeSystemContext.a.m2989R(this, interfaceC0995d);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: M */
    public InterfaceC1000i mo3102M(InterfaceC1000i interfaceC1000i, boolean z9) {
        return ClassicTypeSystemContext.a.m3029p0(this, interfaceC1000i, z9);
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: N */
    public InterfaceC1000i mo2785N(InterfaceC1000i interfaceC1000i) {
        InterfaceC1001j interfaceC1001jMo2971g;
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        InterfaceC1001j interfaceC1001jMo2967c = mo2967c(interfaceC1000i);
        return (interfaceC1001jMo2967c == null || (interfaceC1001jMo2971g = mo2971g(interfaceC1001jMo2967c, true)) == null) ? interfaceC1000i : interfaceC1001jMo2971g;
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: O */
    public InterfaceC1000i mo2786O(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m3038x(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: P */
    public boolean mo3103P(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m2981J(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: Q */
    public InterfaceC1000i mo3104Q(List<? extends InterfaceC1000i> list) {
        return ClassicTypeSystemContext.a.m2976E(this, list);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: R */
    public InterfaceC0996e mo3105R(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m3006e(this, interfaceC1001j);
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: S */
    public boolean mo2787S(InterfaceC1000i interfaceC1000i, FqName fqName) {
        return ClassicTypeSystemContext.a.m2973B(this, interfaceC1000i, fqName);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: T */
    public InterfaceC1001j mo3106T(InterfaceC1001j interfaceC1001j, EnumC0993b enumC0993b) {
        return ClassicTypeSystemContext.a.m3016j(this, interfaceC1001j, enumC0993b);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: U */
    public InterfaceC1000i mo3107U(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m3007e0(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: V */
    public InterfaceC1001j mo3108V(InterfaceC1001j interfaceC1001j) {
        InterfaceC1001j interfaceC1001jMo3125l0;
        Intrinsics.m19859f(interfaceC1001j, "<this>");
        InterfaceC0996e interfaceC0996eMo3105R = mo3105R(interfaceC1001j);
        return (interfaceC0996eMo3105R == null || (interfaceC1001jMo3125l0 = mo3125l0(interfaceC0996eMo3105R)) == null) ? interfaceC1001j : interfaceC1001jMo3125l0;
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: W */
    public int mo3109W(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m3000b(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1009r
    /* JADX INFO: renamed from: X */
    public boolean mo3110X(InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
        return ClassicTypeSystemContext.a.m2975D(this, interfaceC1001j, interfaceC1001j2);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: Y */
    public boolean mo3111Y(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2978G(this, interfaceC1004m);
    }

    @Override // p089J7.ClassicTypeSystemContext
    /* JADX INFO: renamed from: Z */
    public InterfaceC1000i mo2964Z(InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
        return ClassicTypeSystemContext.a.m3020l(this, interfaceC1001j, interfaceC1001j2);
    }

    @Override // p089J7.ClassicTypeSystemContext, p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: a */
    public InterfaceC1001j mo2965a(InterfaceC0998g interfaceC0998g) {
        return ClassicTypeSystemContext.a.m3027o0(this, interfaceC0998g);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: a0 */
    public InterfaceC1005n mo3112a0(InterfaceC1004m interfaceC1004m, int i9) {
        return ClassicTypeSystemContext.a.m3028p(this, interfaceC1004m, i9);
    }

    @Override // p089J7.ClassicTypeSystemContext, p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: b */
    public InterfaceC1001j mo2966b(InterfaceC0998g interfaceC0998g) {
        return ClassicTypeSystemContext.a.m3003c0(this, interfaceC0998g);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: b0 */
    public boolean mo3113b0(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        return mo3123k0(mo3130o(interfaceC1000i)) != mo3123k0(mo3089D(interfaceC1000i));
    }

    @Override // p089J7.ClassicTypeSystemContext, p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: c */
    public InterfaceC1001j mo2967c(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m3012h(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: c0 */
    public boolean mo3114c0(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m2988Q(this, interfaceC1000i);
    }

    @Override // p089J7.ClassicTypeSystemContext, p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: d */
    public InterfaceC0995d mo2968d(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m3004d(this, interfaceC1001j);
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: d0 */
    public InterfaceC1000i mo2788d0(InterfaceC1005n interfaceC1005n) {
        return ClassicTypeSystemContext.a.m3034t(this, interfaceC1005n);
    }

    @Override // p089J7.ClassicTypeSystemContext, p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: e */
    public boolean mo2969e(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m2993V(this, interfaceC1001j);
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: e0 */
    public boolean mo2789e0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2982K(this, interfaceC1004m);
    }

    @Override // p089J7.ClassicTypeSystemContext, p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: f */
    public InterfaceC1004m mo2970f(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m3025n0(this, interfaceC1001j);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: f0 */
    public List<InterfaceC1005n> mo3115f0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m3030q(this, interfaceC1004m);
    }

    @Override // p089J7.ClassicTypeSystemContext, p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: g */
    public InterfaceC1001j mo2971g(InterfaceC1001j interfaceC1001j, boolean z9) {
        return ClassicTypeSystemContext.a.m3031q0(this, interfaceC1001j, z9);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: g0 */
    public boolean mo3116g0(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        InterfaceC1001j interfaceC1001jMo2967c = mo2967c(interfaceC1000i);
        return (interfaceC1001jMo2967c != null ? mo3105R(interfaceC1001jMo2967c) : null) != null;
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: h */
    public boolean mo3117h(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2983L(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: h0 */
    public InterfaceC0998g mo3118h0(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m3010g(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: i */
    public boolean mo3119i(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m2996Y(this, interfaceC1001j);
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: i0 */
    public PrimitiveType mo2790i0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m3033s(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: j */
    public boolean mo3120j(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        return mo3138t(mo3128n(interfaceC1000i)) && !mo3114c0(interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: j0 */
    public boolean mo3121j0(InterfaceC1001j interfaceC1001j) {
        Intrinsics.m19859f(interfaceC1001j, "<this>");
        return mo3111Y(mo2970f(interfaceC1001j));
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: k */
    public InterfaceC0994c mo3122k(InterfaceC0995d interfaceC0995d) {
        return ClassicTypeSystemContext.a.m3023m0(this, interfaceC0995d);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: k0 */
    public boolean mo3123k0(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m2985N(this, interfaceC1001j);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: l */
    public boolean mo3124l(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2980I(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: l0 */
    public InterfaceC1001j mo3125l0(InterfaceC0996e interfaceC0996e) {
        return ClassicTypeSystemContext.a.m3011g0(this, interfaceC0996e);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: m */
    public boolean mo3126m(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        return (interfaceC1000i instanceof InterfaceC1001j) && mo3123k0((InterfaceC1001j) interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: m0 */
    public boolean mo3127m0(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        InterfaceC0998g interfaceC0998gMo3118h0 = mo3118h0(interfaceC1000i);
        return (interfaceC0998gMo3118h0 != null ? mo3095G(interfaceC0998gMo3118h0) : null) != null;
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: n */
    public InterfaceC1004m mo3128n(InterfaceC1000i interfaceC1000i) {
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        InterfaceC1001j interfaceC1001jMo2967c = mo2967c(interfaceC1000i);
        if (interfaceC1001jMo2967c == null) {
            interfaceC1001jMo2967c = mo3130o(interfaceC1000i);
        }
        return mo2970f(interfaceC1001jMo2967c);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: n0 */
    public InterfaceC1005n mo3129n0(InterfaceC1010s interfaceC1010s) {
        return ClassicTypeSystemContext.a.m3036v(this, interfaceC1010s);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: o */
    public InterfaceC1001j mo3130o(InterfaceC1000i interfaceC1000i) {
        InterfaceC1001j interfaceC1001jMo2966b;
        Intrinsics.m19859f(interfaceC1000i, "<this>");
        InterfaceC0998g interfaceC0998gMo3118h0 = mo3118h0(interfaceC1000i);
        if (interfaceC0998gMo3118h0 != null && (interfaceC1001jMo2966b = mo2966b(interfaceC0998gMo3118h0)) != null) {
            return interfaceC1001jMo2966b;
        }
        InterfaceC1001j interfaceC1001jMo2967c = mo2967c(interfaceC1000i);
        Intrinsics.m19856c(interfaceC1001jMo2967c);
        return interfaceC1001jMo2967c;
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: o0 */
    public PrimitiveType mo2791o0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m3032r(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: p */
    public EnumC1011t mo3131p(InterfaceC1003l interfaceC1003l) {
        return ClassicTypeSystemContext.a.m3040z(this, interfaceC1003l);
    }

    @Override // p080I7.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: p0 */
    public boolean mo2792p0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m3001b0(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: q */
    public InterfaceC1003l mo3132q(InterfaceC1000i interfaceC1000i, int i9) {
        return ClassicTypeSystemContext.a.m3022m(this, interfaceC1000i, i9);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: q0 */
    public int mo3133q0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m3013h0(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: r */
    public boolean mo3134r(InterfaceC1005n interfaceC1005n, InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2974C(this, interfaceC1005n, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: r0 */
    public boolean mo3135r0(InterfaceC0995d interfaceC0995d) {
        return ClassicTypeSystemContext.a.m2991T(this, interfaceC0995d);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: s */
    public boolean mo3136s(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2977F(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: s0 */
    public boolean mo3137s0(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m2992U(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: t */
    public boolean mo3138t(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2987P(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: t0 */
    public InterfaceC1003l mo3139t0(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m3014i(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: u */
    public List<InterfaceC1000i> mo3140u(InterfaceC1005n interfaceC1005n) {
        return ClassicTypeSystemContext.a.m3039y(this, interfaceC1005n);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: u0 */
    public boolean mo3141u0(InterfaceC1004m interfaceC1004m) {
        return ClassicTypeSystemContext.a.m2984M(this, interfaceC1004m);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: v */
    public int mo3142v(InterfaceC1002k interfaceC1002k) {
        Intrinsics.m19859f(interfaceC1002k, "<this>");
        if (interfaceC1002k instanceof InterfaceC1001j) {
            return mo3109W((InterfaceC1000i) interfaceC1002k);
        }
        if (interfaceC1002k instanceof C0992a) {
            return ((C0992a) interfaceC1002k).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC1002k + ", " + Reflection.m19809b(interfaceC1002k.getClass())).toString());
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: v0 */
    public List<InterfaceC1003l> mo3143v0(InterfaceC1000i interfaceC1000i) {
        return ClassicTypeSystemContext.a.m3024n(this, interfaceC1000i);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: w */
    public EnumC0993b mo3144w(InterfaceC0995d interfaceC0995d) {
        return ClassicTypeSystemContext.a.m3018k(this, interfaceC0995d);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: w0 */
    public List<InterfaceC1001j> mo3145w0(InterfaceC1001j interfaceC1001j, InterfaceC1004m constructor) {
        Intrinsics.m19859f(interfaceC1001j, "<this>");
        Intrinsics.m19859f(constructor, "constructor");
        return null;
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: x */
    public EnumC1011t mo3146x(InterfaceC1005n interfaceC1005n) {
        return ClassicTypeSystemContext.a.m2972A(this, interfaceC1005n);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: x0 */
    public boolean mo3147x0(InterfaceC1001j interfaceC1001j) {
        Intrinsics.m19859f(interfaceC1001j, "<this>");
        return mo3117h(mo2970f(interfaceC1001j));
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: y */
    public InterfaceC1003l mo3148y(InterfaceC0994c interfaceC0994c) {
        return ClassicTypeSystemContext.a.m3017j0(this, interfaceC0994c);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: y0 */
    public Collection<InterfaceC1000i> mo3149y0(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m3015i0(this, interfaceC1001j);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: z */
    public boolean mo3150z(InterfaceC1001j interfaceC1001j) {
        return ClassicTypeSystemContext.a.m2997Z(this, interfaceC1001j);
    }

    @Override // p116M7.InterfaceC1006o
    /* JADX INFO: renamed from: z0 */
    public boolean mo3151z0(InterfaceC1004m c9, InterfaceC1004m c10) {
        Intrinsics.m19859f(c9, "c1");
        Intrinsics.m19859f(c10, "c2");
        if (!(c9 instanceof TypeConstructor)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (c10 instanceof TypeConstructor) {
            return ClassicTypeSystemContext.a.m2998a(this, c9, c10) || m25399H0((TypeConstructor) c9, (TypeConstructor) c10);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }
}
