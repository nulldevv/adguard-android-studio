package p412m8;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import p009A8.AbstractTypeChecker3;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p019B8.ClassicTypeCheckerState;
import p019B8.ClassicTypeSystemContext;
import p019B8.KotlinTypeChecker;
import p019B8.KotlinTypePreparator;
import p019B8.KotlinTypeRefiner;
import p049E8.C0503a;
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
import p049E8.InterfaceC0521s;
import p068G7.PrimitiveType;
import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m8.m, reason: use source file name */
/* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class OverridingUtilTypeSystemContext implements ClassicTypeSystemContext {

    /* JADX INFO: renamed from: a */
    public final Map<TypeConstructor, TypeConstructor> f37466a;

    /* JADX INFO: renamed from: b */
    public final KotlinTypeChecker.a f37467b;

    /* JADX INFO: renamed from: c */
    public final KotlinTypeRefiner f37468c;

    /* JADX INFO: renamed from: d */
    public final KotlinTypePreparator f37469d;

    /* JADX INFO: renamed from: e */
    public final Function2<KotlinType2, KotlinType2, Boolean> f37470e;

    /* JADX INFO: renamed from: m8.m$a */
    /* JADX INFO: compiled from: OverridingUtilTypeSystemContext.kt */
    public static final class a extends AbstractTypeChecker3 {

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ OverridingUtilTypeSystemContext f37471k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z9, boolean z10, OverridingUtilTypeSystemContext overridingUtilTypeSystemContext, KotlinTypePreparator kotlinTypePreparator, KotlinTypeRefiner kotlinTypeRefiner) {
            super(z9, z10, true, overridingUtilTypeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
            this.f37471k = overridingUtilTypeSystemContext;
        }

        @Override // p009A8.AbstractTypeChecker3
        /* JADX INFO: renamed from: f */
        public boolean mo469f(InterfaceC0511i subType, InterfaceC0511i superType) {
            Intrinsics3.m34267g(subType, "subType");
            Intrinsics3.m34267g(superType, "superType");
            if (!(subType instanceof KotlinType2)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            if (superType instanceof KotlinType2) {
                return ((Boolean) this.f37471k.f37470e.mo40893invoke(subType, superType)).booleanValue();
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OverridingUtilTypeSystemContext(Map<TypeConstructor, ? extends TypeConstructor> map, KotlinTypeChecker.a equalityAxioms, KotlinTypeRefiner kotlinTypeRefiner, KotlinTypePreparator kotlinTypePreparator, Function2<? super KotlinType2, ? super KotlinType2, Boolean> function2) {
        Intrinsics3.m34267g(equalityAxioms, "equalityAxioms");
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        Intrinsics3.m34267g(kotlinTypePreparator, "kotlinTypePreparator");
        this.f37466a = map;
        this.f37467b = equalityAxioms;
        this.f37468c = kotlinTypeRefiner;
        this.f37469d = kotlinTypePreparator;
        this.f37470e = function2;
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: A */
    public InterfaceC0511i mo898A(InterfaceC0514l interfaceC0514l) {
        return ClassicTypeSystemContext.a.m849u(this, interfaceC0514l);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: A0 */
    public boolean mo899A0(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m795J(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: B */
    public InterfaceC0514l mo900B(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m828i(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: B0 */
    public InterfaceC0507e mo901B0(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m820e(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: C */
    public EnumC0522t mo902C(InterfaceC0514l interfaceC0514l) {
        return ClassicTypeSystemContext.a.m854z(this, interfaceC0514l);
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: C0 */
    public InterfaceC0511i mo557C0(InterfaceC0511i interfaceC0511i) {
        InterfaceC0512j interfaceC0512jMo782e;
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        InterfaceC0512j interfaceC0512jMo783f = mo783f(interfaceC0511i);
        return (interfaceC0512jMo783f == null || (interfaceC0512jMo782e = mo782e(interfaceC0512jMo783f, true)) == null) ? interfaceC0511i : interfaceC0512jMo782e;
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: D */
    public Collection<InterfaceC0511i> mo903D(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m835l0(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: D0 */
    public boolean mo904D0(InterfaceC0506d interfaceC0506d) {
        return ClassicTypeSystemContext.a.m805T(this, interfaceC0506d);
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: E */
    public PrimitiveType mo558E(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m846r(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: E0 */
    public boolean mo905E0(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m802Q(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: F */
    public EnumC0504b mo906F(InterfaceC0506d interfaceC0506d) {
        return ClassicTypeSystemContext.a.m832k(this, interfaceC0506d);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: F0 */
    public InterfaceC0512j mo907F0(InterfaceC0512j interfaceC0512j, EnumC0504b enumC0504b) {
        return ClassicTypeSystemContext.a.m830j(this, interfaceC0512j, enumC0504b);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: G */
    public boolean mo908G(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        return mo937k(mo947p0(interfaceC0511i)) && !mo905E0(interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: H */
    public boolean mo910H(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m810Y(this, interfaceC0512j);
    }

    /* JADX INFO: renamed from: H0 */
    public final boolean m35272H0(TypeConstructor typeConstructor, TypeConstructor typeConstructor2) {
        if (this.f37467b.mo860a(typeConstructor, typeConstructor2)) {
            return true;
        }
        Map<TypeConstructor, TypeConstructor> map = this.f37466a;
        if (map == null) {
            return false;
        }
        TypeConstructor typeConstructor3 = map.get(typeConstructor);
        TypeConstructor typeConstructor4 = this.f37466a.get(typeConstructor2);
        if (typeConstructor3 == null || !Intrinsics3.m34262b(typeConstructor3, typeConstructor2)) {
            return typeConstructor4 != null && Intrinsics3.m34262b(typeConstructor4, typeConstructor);
        }
        return true;
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: I */
    public InterfaceC0512j mo911I(InterfaceC0511i interfaceC0511i) {
        InterfaceC0512j interfaceC0512jMo784g;
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        InterfaceC0509g interfaceC0509gMo959w = mo959w(interfaceC0511i);
        if (interfaceC0509gMo959w != null && (interfaceC0512jMo784g = mo784g(interfaceC0509gMo959w)) != null) {
            return interfaceC0512jMo784g;
        }
        InterfaceC0512j interfaceC0512jMo783f = mo783f(interfaceC0511i);
        Intrinsics3.m34264d(interfaceC0512jMo783f);
        return interfaceC0512jMo783f;
    }

    /* JADX INFO: renamed from: I0 */
    public AbstractTypeChecker3 m35273I0(boolean z9, boolean z10) {
        if (this.f37470e != null) {
            return new a(z9, z10, this, this.f37469d, this.f37468c);
        }
        return ClassicTypeCheckerState.m776a(z9, z10, this, this.f37469d, this.f37468c);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: J */
    public boolean mo912J(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m800O(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: K */
    public boolean mo913K(InterfaceC0516n interfaceC0516n, InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m788C(this, interfaceC0516n, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: L */
    public AbstractTypeChecker3.c mo914L(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m833k0(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: M */
    public Collection<InterfaceC0511i> mo915M(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m829i0(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: N */
    public InterfaceC0516n mo916N(InterfaceC0515m interfaceC0515m, int i10) {
        return ClassicTypeSystemContext.a.m842p(this, interfaceC0515m, i10);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: O */
    public boolean mo917O(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        InterfaceC0512j interfaceC0512jMo783f = mo783f(interfaceC0511i);
        return (interfaceC0512jMo783f != null ? mo778a(interfaceC0512jMo783f) : null) != null;
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: P */
    public boolean mo918P(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m798M(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: Q */
    public int mo919Q(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m827h0(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: R */
    public boolean mo920R(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        return mo942n(mo911I(interfaceC0511i)) != mo942n(mo933h(interfaceC0511i));
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: S */
    public List<InterfaceC0514l> mo921S(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m838n(this, interfaceC0511i);
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: T */
    public PrimitiveType mo559T(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m847s(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: U */
    public InterfaceC0511i mo922U(List<? extends InterfaceC0511i> list) {
        return ClassicTypeSystemContext.a.m790E(this, list);
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: V */
    public boolean mo560V(InterfaceC0511i interfaceC0511i, FqName fqName) {
        return ClassicTypeSystemContext.a.m787B(this, interfaceC0511i, fqName);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: W */
    public boolean mo923W(InterfaceC0514l interfaceC0514l) {
        return ClassicTypeSystemContext.a.m809X(this, interfaceC0514l);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: X */
    public InterfaceC0514l mo924X(InterfaceC0511i interfaceC0511i, int i10) {
        return ClassicTypeSystemContext.a.m836m(this, interfaceC0511i, i10);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: Y */
    public boolean mo925Y(InterfaceC0512j interfaceC0512j) {
        Intrinsics3.m34267g(interfaceC0512j, "<this>");
        return mo928c0(mo780c(interfaceC0512j));
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: Z */
    public boolean mo926Z(InterfaceC0506d interfaceC0506d) {
        return ClassicTypeSystemContext.a.m803R(this, interfaceC0506d);
    }

    @Override // p019B8.ClassicTypeSystemContext, p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: a */
    public InterfaceC0506d mo778a(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m818d(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: a0 */
    public List<InterfaceC0516n> mo927a0(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m844q(this, interfaceC0515m);
    }

    @Override // p019B8.ClassicTypeSystemContext, p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: b */
    public InterfaceC0512j mo779b(InterfaceC0509g interfaceC0509g) {
        return ClassicTypeSystemContext.a.m841o0(this, interfaceC0509g);
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: b0 */
    public InterfaceC0511i mo561b0(InterfaceC0516n interfaceC0516n) {
        return ClassicTypeSystemContext.a.m848t(this, interfaceC0516n);
    }

    @Override // p019B8.ClassicTypeSystemContext, p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: c */
    public InterfaceC0515m mo780c(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m839n0(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: c0 */
    public boolean mo928c0(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m797L(this, interfaceC0515m);
    }

    @Override // p019B8.ClassicTypeSystemContext, p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: d */
    public boolean mo781d(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m807V(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: d0 */
    public boolean mo929d0(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m793H(this, interfaceC0515m);
    }

    @Override // p019B8.ClassicTypeSystemContext, p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: e */
    public InterfaceC0512j mo782e(InterfaceC0512j interfaceC0512j, boolean z9) {
        return ClassicTypeSystemContext.a.m845q0(this, interfaceC0512j, z9);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: e0 */
    public boolean mo930e0(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        InterfaceC0512j interfaceC0512jMo783f = mo783f(interfaceC0511i);
        return (interfaceC0512jMo783f != null ? mo901B0(interfaceC0512jMo783f) : null) != null;
    }

    @Override // p019B8.ClassicTypeSystemContext, p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: f */
    public InterfaceC0512j mo783f(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m826h(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: f0 */
    public InterfaceC0505c mo931f0(InterfaceC0506d interfaceC0506d) {
        return ClassicTypeSystemContext.a.m837m0(this, interfaceC0506d);
    }

    @Override // p019B8.ClassicTypeSystemContext, p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: g */
    public InterfaceC0512j mo784g(InterfaceC0509g interfaceC0509g) {
        return ClassicTypeSystemContext.a.m817c0(this, interfaceC0509g);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: g0 */
    public boolean mo932g0(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        InterfaceC0509g interfaceC0509gMo959w = mo959w(interfaceC0511i);
        return (interfaceC0509gMo959w != null ? mo949q0(interfaceC0509gMo959w) : null) != null;
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: h */
    public InterfaceC0512j mo933h(InterfaceC0511i interfaceC0511i) {
        InterfaceC0512j interfaceC0512jMo779b;
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        InterfaceC0509g interfaceC0509gMo959w = mo959w(interfaceC0511i);
        if (interfaceC0509gMo959w != null && (interfaceC0512jMo779b = mo779b(interfaceC0509gMo959w)) != null) {
            return interfaceC0512jMo779b;
        }
        InterfaceC0512j interfaceC0512jMo783f = mo783f(interfaceC0511i);
        Intrinsics3.m34264d(interfaceC0512jMo783f);
        return interfaceC0512jMo783f;
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: h0 */
    public boolean mo562h0(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m796K(this, interfaceC0515m);
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: i */
    public FqNameUnsafe mo563i(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m840o(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: i0 */
    public int mo934i0(InterfaceC0513k interfaceC0513k) {
        Intrinsics3.m34267g(interfaceC0513k, "<this>");
        if (interfaceC0513k instanceof InterfaceC0512j) {
            return mo941m0((InterfaceC0511i) interfaceC0513k);
        }
        if (interfaceC0513k instanceof C0503a) {
            return ((C0503a) interfaceC0513k).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC0513k + ", " + Reflection.m34216b(interfaceC0513k.getClass())).toString());
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: j */
    public InterfaceC0511i mo935j(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m821e0(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: j0 */
    public boolean mo936j0(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m806U(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: k */
    public boolean mo937k(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m801P(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: k0 */
    public InterfaceC0513k mo938k0(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m816c(this, interfaceC0512j);
    }

    @Override // p019B8.ClassicTypeSystemContext
    /* JADX INFO: renamed from: l */
    public InterfaceC0511i mo785l(InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
        return ClassicTypeSystemContext.a.m834l(this, interfaceC0512j, interfaceC0512j2);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: l0 */
    public boolean mo939l0(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m811Z(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: m */
    public boolean mo940m(InterfaceC0515m c10, InterfaceC0515m c11) {
        Intrinsics3.m34267g(c10, "c1");
        Intrinsics3.m34267g(c11, "c2");
        if (!(c10 instanceof TypeConstructor)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (c11 instanceof TypeConstructor) {
            return ClassicTypeSystemContext.a.m812a(this, c10, c11) || m35272H0((TypeConstructor) c10, (TypeConstructor) c11);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: m0 */
    public int mo941m0(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m814b(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: n */
    public boolean mo942n(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m799N(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: n0 */
    public InterfaceC0516n mo943n0(InterfaceC0521s interfaceC0521s) {
        return ClassicTypeSystemContext.a.m850v(this, interfaceC0521s);
    }

    @Override // p049E8.InterfaceC0520r
    /* JADX INFO: renamed from: o */
    public boolean mo944o(InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
        return ClassicTypeSystemContext.a.m789D(this, interfaceC0512j, interfaceC0512j2);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: o0 */
    public InterfaceC0514l mo945o0(InterfaceC0512j interfaceC0512j, int i10) {
        Intrinsics3.m34267g(interfaceC0512j, "<this>");
        if (i10 < 0 || i10 >= mo941m0(interfaceC0512j)) {
            return null;
        }
        return mo924X(interfaceC0512j, i10);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: p */
    public InterfaceC0512j mo946p(InterfaceC0507e interfaceC0507e) {
        return ClassicTypeSystemContext.a.m825g0(this, interfaceC0507e);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: p0 */
    public InterfaceC0515m mo947p0(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        InterfaceC0512j interfaceC0512jMo783f = mo783f(interfaceC0511i);
        if (interfaceC0512jMo783f == null) {
            interfaceC0512jMo783f = mo911I(interfaceC0511i);
        }
        return mo780c(interfaceC0512jMo783f);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: q */
    public boolean mo948q(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m794I(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: q0 */
    public InterfaceC0508f mo949q0(InterfaceC0509g interfaceC0509g) {
        return ClassicTypeSystemContext.a.m822f(this, interfaceC0509g);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: r */
    public boolean mo950r(InterfaceC0512j interfaceC0512j) {
        return ClassicTypeSystemContext.a.m804S(this, interfaceC0512j);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: r0 */
    public boolean mo951r0(InterfaceC0511i interfaceC0511i) {
        Intrinsics3.m34267g(interfaceC0511i, "<this>");
        return (interfaceC0511i instanceof InterfaceC0512j) && mo942n((InterfaceC0512j) interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: s */
    public boolean mo952s(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m813a0(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: s0 */
    public boolean mo953s0(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m792G(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: t */
    public InterfaceC0511i mo954t(InterfaceC0511i interfaceC0511i, boolean z9) {
        return ClassicTypeSystemContext.a.m843p0(this, interfaceC0511i, z9);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: t0 */
    public InterfaceC0511i mo955t0(InterfaceC0506d interfaceC0506d) {
        return ClassicTypeSystemContext.a.m819d0(this, interfaceC0506d);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: u */
    public InterfaceC0514l mo956u(InterfaceC0513k interfaceC0513k, int i10) {
        Intrinsics3.m34267g(interfaceC0513k, "<this>");
        if (interfaceC0513k instanceof InterfaceC0512j) {
            return mo924X((InterfaceC0511i) interfaceC0513k, i10);
        }
        if (interfaceC0513k instanceof C0503a) {
            InterfaceC0514l interfaceC0514l = ((C0503a) interfaceC0513k).get(i10);
            Intrinsics3.m34266f(interfaceC0514l, "get(...)");
            return interfaceC0514l;
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC0513k + ", " + Reflection.m34216b(interfaceC0513k.getClass())).toString());
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: u0 */
    public boolean mo957u0(InterfaceC0512j interfaceC0512j) {
        Intrinsics3.m34267g(interfaceC0512j, "<this>");
        return mo953s0(mo780c(interfaceC0512j));
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: v */
    public boolean mo958v(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m791F(this, interfaceC0515m);
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: v0 */
    public boolean mo564v0(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m815b0(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: w */
    public InterfaceC0509g mo959w(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m824g(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: w0 */
    public EnumC0522t mo960w0(InterfaceC0516n interfaceC0516n) {
        return ClassicTypeSystemContext.a.m786A(this, interfaceC0516n);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: x */
    public List<InterfaceC0511i> mo961x(InterfaceC0516n interfaceC0516n) {
        return ClassicTypeSystemContext.a.m853y(this, interfaceC0516n);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: x0 */
    public InterfaceC0512j mo962x0(InterfaceC0512j interfaceC0512j) {
        InterfaceC0512j interfaceC0512jMo946p;
        Intrinsics3.m34267g(interfaceC0512j, "<this>");
        InterfaceC0507e interfaceC0507eMo901B0 = mo901B0(interfaceC0512j);
        return (interfaceC0507eMo901B0 == null || (interfaceC0512jMo946p = mo946p(interfaceC0507eMo901B0)) == null) ? interfaceC0512j : interfaceC0512jMo946p;
    }

    @Override // p009A8.TypeSystemCommonBackendContext
    /* JADX INFO: renamed from: y */
    public InterfaceC0511i mo565y(InterfaceC0511i interfaceC0511i) {
        return ClassicTypeSystemContext.a.m852x(this, interfaceC0511i);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: y0 */
    public InterfaceC0516n mo963y0(InterfaceC0515m interfaceC0515m) {
        return ClassicTypeSystemContext.a.m851w(this, interfaceC0515m);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: z */
    public InterfaceC0514l mo964z(InterfaceC0505c interfaceC0505c) {
        return ClassicTypeSystemContext.a.m831j0(this, interfaceC0505c);
    }

    @Override // p049E8.InterfaceC0517o
    /* JADX INFO: renamed from: z0 */
    public List<InterfaceC0512j> mo965z0(InterfaceC0512j interfaceC0512j, InterfaceC0515m constructor) {
        Intrinsics3.m34267g(interfaceC0512j, "<this>");
        Intrinsics3.m34267g(constructor, "constructor");
        return null;
    }
}
