package p080I7;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p116M7.C0992a;
import p116M7.EnumC0993b;
import p116M7.EnumC1011t;
import p116M7.InterfaceC0995d;
import p116M7.InterfaceC0996e;
import p116M7.InterfaceC0999h;
import p116M7.InterfaceC1000i;
import p116M7.InterfaceC1001j;
import p116M7.InterfaceC1002k;
import p116M7.InterfaceC1003l;
import p116M7.InterfaceC1004m;
import p116M7.InterfaceC1005n;
import p116M7.InterfaceC1006o;
import p116M7.InterfaceC1010s;
import p170S7.SmartList;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p386n6.MutableCollections;
import p386n6._Collections;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I7.f, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractTypeChecker2 {

    /* JADX INFO: renamed from: a */
    public static final AbstractTypeChecker2 f2258a = new AbstractTypeChecker2();

    /* JADX INFO: renamed from: b */
    public static boolean f2259b;

    /* JADX INFO: renamed from: I7.f$a */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2260a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f2261b;

        static {
            int[] iArr = new int[EnumC1011t.values().length];
            try {
                iArr[EnumC1011t.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1011t.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1011t.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2260a = iArr;
            int[] iArr2 = new int[AbstractTypeChecker3.b.values().length];
            try {
                iArr2[AbstractTypeChecker3.b.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AbstractTypeChecker3.b.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AbstractTypeChecker3.b.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f2261b = iArr2;
        }
    }

    /* JADX INFO: renamed from: I7.f$b */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static final class b extends Lambda implements Function1<AbstractTypeChecker3.a, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<InterfaceC1001j> f2262e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractTypeChecker3 f2263i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC1006o f2264j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC1001j f2265k;

        /* JADX INFO: renamed from: I7.f$b$a */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class a extends Lambda implements InterfaceC0107a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeChecker3 f2266e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC1006o f2267i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC1001j f2268j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC1001j f2269k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1006o interfaceC1006o, InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
                super(0);
                this.f2266e = abstractTypeChecker3;
                this.f2267i = interfaceC1006o;
                this.f2268j = interfaceC1001j;
                this.f2269k = interfaceC1001j2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p016B6.InterfaceC0107a
            public final Boolean invoke() {
                return Boolean.valueOf(AbstractTypeChecker2.f2258a.m2662q(this.f2266e, this.f2267i.mo3099J(this.f2268j), this.f2269k));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends InterfaceC1001j> list, AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1006o interfaceC1006o, InterfaceC1001j interfaceC1001j) {
            super(1);
            this.f2262e = list;
            this.f2263i = abstractTypeChecker3;
            this.f2264j = interfaceC1006o;
            this.f2265k = interfaceC1001j;
        }

        /* JADX INFO: renamed from: a */
        public final void m2668a(AbstractTypeChecker3.a runForkingPoint) {
            Intrinsics.m19859f(runForkingPoint, "$this$runForkingPoint");
            Iterator<InterfaceC1001j> it = this.f2262e.iterator();
            while (it.hasNext()) {
                runForkingPoint.mo2708a(new a(this.f2263i, this.f2264j, it.next(), this.f2265k));
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractTypeChecker3.a aVar) {
            m2668a(aVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m2645b(InterfaceC1006o interfaceC1006o, InterfaceC1001j interfaceC1001j) {
        if (!(interfaceC1001j instanceof InterfaceC0995d)) {
            return false;
        }
        InterfaceC1003l interfaceC1003lMo3148y = interfaceC1006o.mo3148y(interfaceC1006o.mo3122k((InterfaceC0995d) interfaceC1001j));
        return !interfaceC1006o.mo3093F(interfaceC1003lMo3148y) && interfaceC1006o.mo3147x0(interfaceC1006o.mo3089D(interfaceC1006o.mo3097H(interfaceC1003lMo3148y)));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m2646c(InterfaceC1006o interfaceC1006o, InterfaceC1001j interfaceC1001j) {
        InterfaceC1004m interfaceC1004mMo2970f = interfaceC1006o.mo2970f(interfaceC1001j);
        if (interfaceC1004mMo2970f instanceof InterfaceC0999h) {
            Collection<InterfaceC1000i> collectionMo3087B0 = interfaceC1006o.mo3087B0(interfaceC1004mMo2970f);
            if (!(collectionMo3087B0 instanceof Collection) || !collectionMo3087B0.isEmpty()) {
                Iterator<T> it = collectionMo3087B0.iterator();
                while (it.hasNext()) {
                    InterfaceC1001j interfaceC1001jMo2967c = interfaceC1006o.mo2967c((InterfaceC1000i) it.next());
                    if (interfaceC1001jMo2967c != null && interfaceC1006o.mo3147x0(interfaceC1001jMo2967c)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m2647d(InterfaceC1006o interfaceC1006o, InterfaceC1001j interfaceC1001j) {
        return interfaceC1006o.mo3147x0(interfaceC1001j) || m2645b(interfaceC1006o, interfaceC1001j);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m2648e(InterfaceC1006o interfaceC1006o, AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2, boolean z9) {
        Collection<InterfaceC1000i> collectionMo3149y0 = interfaceC1006o.mo3149y0(interfaceC1001j);
        if ((collectionMo3149y0 instanceof Collection) && collectionMo3149y0.isEmpty()) {
            return false;
        }
        for (InterfaceC1000i interfaceC1000i : collectionMo3149y0) {
            if (Intrinsics.m19854a(interfaceC1006o.mo3128n(interfaceC1000i), interfaceC1006o.mo2970f(interfaceC1001j2)) || (z9 && m2649t(f2258a, abstractTypeChecker3, interfaceC1001j2, interfaceC1000i, false, 8, null))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ boolean m2649t(AbstractTypeChecker2 abstractTypeChecker2, AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1000i interfaceC1000i, InterfaceC1000i interfaceC1000i2, boolean z9, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            z9 = false;
        }
        return abstractTypeChecker2.m2664s(abstractTypeChecker3, interfaceC1000i, interfaceC1000i2, z9);
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m2650a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        if (!interfaceC1006oM2700j.mo3147x0(interfaceC1001j) && !interfaceC1006oM2700j.mo3147x0(interfaceC1001j2)) {
            return null;
        }
        if (m2647d(interfaceC1006oM2700j, interfaceC1001j) && m2647d(interfaceC1006oM2700j, interfaceC1001j2)) {
            return Boolean.TRUE;
        }
        if (interfaceC1006oM2700j.mo3147x0(interfaceC1001j)) {
            if (m2648e(interfaceC1006oM2700j, abstractTypeChecker3, interfaceC1001j, interfaceC1001j2, false)) {
                return Boolean.TRUE;
            }
        } else if (interfaceC1006oM2700j.mo3147x0(interfaceC1001j2) && (m2646c(interfaceC1006oM2700j, interfaceC1001j) || m2648e(interfaceC1006oM2700j, abstractTypeChecker3, interfaceC1001j2, interfaceC1001j, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x0135  */
    /* JADX INFO: renamed from: f */
    public final Boolean m2651f(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
        InterfaceC1001j interfaceC1001jMo3125l0;
        InterfaceC1005n interfaceC1005nM2658m;
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        boolean z9 = false;
        if (interfaceC1006oM2700j.mo3103P(interfaceC1001j) || interfaceC1006oM2700j.mo3103P(interfaceC1001j2)) {
            if (abstractTypeChecker3.m2703m()) {
                return Boolean.TRUE;
            }
            return (!interfaceC1006oM2700j.mo3123k0(interfaceC1001j) || interfaceC1006oM2700j.mo3123k0(interfaceC1001j2)) ? Boolean.valueOf(AbstractStrictEqualityTypeChecker.f2251a.m2628b(interfaceC1006oM2700j, interfaceC1006oM2700j.mo2971g(interfaceC1001j, false), interfaceC1006oM2700j.mo2971g(interfaceC1001j2, false))) : Boolean.FALSE;
        }
        if (interfaceC1006oM2700j.mo3150z(interfaceC1001j) && interfaceC1006oM2700j.mo3150z(interfaceC1001j2)) {
            return Boolean.valueOf(f2258a.m2661p(interfaceC1006oM2700j, interfaceC1001j, interfaceC1001j2) || abstractTypeChecker3.m2704n());
        }
        if (interfaceC1006oM2700j.mo3119i(interfaceC1001j) || interfaceC1006oM2700j.mo3119i(interfaceC1001j2)) {
            return Boolean.valueOf(abstractTypeChecker3.m2704n());
        }
        InterfaceC0996e interfaceC0996eMo3105R = interfaceC1006oM2700j.mo3105R(interfaceC1001j2);
        if (interfaceC0996eMo3105R == null || (interfaceC1001jMo3125l0 = interfaceC1006oM2700j.mo3125l0(interfaceC0996eMo3105R)) == null) {
            interfaceC1001jMo3125l0 = interfaceC1001j2;
        }
        InterfaceC0995d interfaceC0995dMo2968d = interfaceC1006oM2700j.mo2968d(interfaceC1001jMo3125l0);
        InterfaceC1000i interfaceC1000iMo3092E0 = interfaceC0995dMo2968d != null ? interfaceC1006oM2700j.mo3092E0(interfaceC0995dMo2968d) : null;
        if (interfaceC0995dMo2968d != null && interfaceC1000iMo3092E0 != null) {
            if (interfaceC1006oM2700j.mo3123k0(interfaceC1001j2)) {
                interfaceC1000iMo3092E0 = interfaceC1006oM2700j.mo3102M(interfaceC1000iMo3092E0, true);
            } else if (interfaceC1006oM2700j.mo3116g0(interfaceC1001j2)) {
                interfaceC1000iMo3092E0 = interfaceC1006oM2700j.mo3107U(interfaceC1000iMo3092E0);
            }
            InterfaceC1000i interfaceC1000i = interfaceC1000iMo3092E0;
            int i9 = a.f2261b[abstractTypeChecker3.m2697g(interfaceC1001j, interfaceC0995dMo2968d).ordinal()];
            if (i9 == 1) {
                return Boolean.valueOf(m2649t(f2258a, abstractTypeChecker3, interfaceC1001j, interfaceC1000i, false, 8, null));
            }
            if (i9 == 2 && m2649t(f2258a, abstractTypeChecker3, interfaceC1001j, interfaceC1000i, false, 8, null)) {
                return Boolean.TRUE;
            }
        }
        InterfaceC1004m interfaceC1004mMo2970f = interfaceC1006oM2700j.mo2970f(interfaceC1001j2);
        if (interfaceC1006oM2700j.mo3141u0(interfaceC1004mMo2970f)) {
            interfaceC1006oM2700j.mo3123k0(interfaceC1001j2);
            Collection<InterfaceC1000i> collectionMo3087B0 = interfaceC1006oM2700j.mo3087B0(interfaceC1004mMo2970f);
            if ((collectionMo3087B0 instanceof Collection) && collectionMo3087B0.isEmpty()) {
                z9 = true;
            } else {
                Iterator<T> it = collectionMo3087B0.iterator();
                while (it.hasNext()) {
                    if (!m2649t(f2258a, abstractTypeChecker3, interfaceC1001j, (InterfaceC1000i) it.next(), false, 8, null)) {
                    }
                }
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
        InterfaceC1004m interfaceC1004mMo2970f2 = interfaceC1006oM2700j.mo2970f(interfaceC1001j);
        if (interfaceC1001j instanceof InterfaceC0995d) {
            interfaceC1005nM2658m = f2258a.m2658m(abstractTypeChecker3.m2700j(), interfaceC1001j2, interfaceC1001j);
            if (interfaceC1005nM2658m != null && interfaceC1006oM2700j.mo3134r(interfaceC1005nM2658m, interfaceC1006oM2700j.mo2970f(interfaceC1001j2))) {
                return Boolean.TRUE;
            }
        } else if (interfaceC1006oM2700j.mo3141u0(interfaceC1004mMo2970f2)) {
            Collection<InterfaceC1000i> collectionMo3087B1 = interfaceC1006oM2700j.mo3087B0(interfaceC1004mMo2970f2);
            if ((collectionMo3087B1 instanceof Collection) && collectionMo3087B1.isEmpty()) {
                interfaceC1005nM2658m = f2258a.m2658m(abstractTypeChecker3.m2700j(), interfaceC1001j2, interfaceC1001j);
                if (interfaceC1005nM2658m != null) {
                    return Boolean.TRUE;
                }
            } else {
                Iterator<T> it2 = collectionMo3087B1.iterator();
                while (it2.hasNext()) {
                    if (!(((InterfaceC1000i) it2.next()) instanceof InterfaceC0995d)) {
                    }
                }
                interfaceC1005nM2658m = f2258a.m2658m(abstractTypeChecker3.m2700j(), interfaceC1001j2, interfaceC1001j);
                if (interfaceC1005nM2658m != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final List<InterfaceC1001j> m2652g(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j, InterfaceC1004m interfaceC1004m) {
        AbstractTypeChecker3.c cVarMo3090D0;
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        List<InterfaceC1001j> listMo3145w0 = interfaceC1006oM2700j.mo3145w0(interfaceC1001j, interfaceC1004m);
        if (listMo3145w0 != null) {
            return listMo3145w0;
        }
        if (!interfaceC1006oM2700j.mo3111Y(interfaceC1004m) && interfaceC1006oM2700j.mo3121j0(interfaceC1001j)) {
            return Collections5.m22325m();
        }
        if (interfaceC1006oM2700j.mo3088C(interfaceC1004m)) {
            if (!interfaceC1006oM2700j.mo3151z0(interfaceC1006oM2700j.mo2970f(interfaceC1001j), interfaceC1004m)) {
                return Collections5.m22325m();
            }
            InterfaceC1001j interfaceC1001jMo3106T = interfaceC1006oM2700j.mo3106T(interfaceC1001j, EnumC0993b.FOR_SUBTYPING);
            if (interfaceC1001jMo3106T != null) {
                interfaceC1001j = interfaceC1001jMo3106T;
            }
            return CollectionsJVM.m22317e(interfaceC1001j);
        }
        SmartList smartList = new SmartList();
        abstractTypeChecker3.m2701k();
        ArrayDeque<InterfaceC1001j> arrayDequeM2698h = abstractTypeChecker3.m2698h();
        Intrinsics.m19856c(arrayDequeM2698h);
        Set<InterfaceC1001j> setM2699i = abstractTypeChecker3.m2699i();
        Intrinsics.m19856c(setM2699i);
        arrayDequeM2698h.push(interfaceC1001j);
        while (!arrayDequeM2698h.isEmpty()) {
            if (setM2699i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + interfaceC1001j + ". Supertypes = " + _Collections.m21932v0(setM2699i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC1001j interfaceC1001jPop = arrayDequeM2698h.pop();
            Intrinsics.m19856c(interfaceC1001jPop);
            if (setM2699i.add(interfaceC1001jPop)) {
                InterfaceC1001j interfaceC1001jMo3106T2 = interfaceC1006oM2700j.mo3106T(interfaceC1001jPop, EnumC0993b.FOR_SUBTYPING);
                if (interfaceC1001jMo3106T2 == null) {
                    interfaceC1001jMo3106T2 = interfaceC1001jPop;
                }
                if (interfaceC1006oM2700j.mo3151z0(interfaceC1006oM2700j.mo2970f(interfaceC1001jMo3106T2), interfaceC1004m)) {
                    smartList.add(interfaceC1001jMo3106T2);
                    cVarMo3090D0 = AbstractTypeChecker3.c.C7685c.f2298a;
                } else {
                    cVarMo3090D0 = interfaceC1006oM2700j.mo3109W(interfaceC1001jMo3106T2) == 0 ? AbstractTypeChecker3.c.b.f2297a : abstractTypeChecker3.m2700j().mo3090D0(interfaceC1001jMo3106T2);
                }
                if (!(!Intrinsics.m19854a(cVarMo3090D0, AbstractTypeChecker3.c.C7685c.f2298a))) {
                    cVarMo3090D0 = null;
                }
                if (cVarMo3090D0 != null) {
                    InterfaceC1006o interfaceC1006oM2700j2 = abstractTypeChecker3.m2700j();
                    Iterator<InterfaceC1000i> it = interfaceC1006oM2700j2.mo3087B0(interfaceC1006oM2700j2.mo2970f(interfaceC1001jPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM2698h.add(cVarMo3090D0.mo2710a(abstractTypeChecker3, it.next()));
                    }
                }
            }
        }
        abstractTypeChecker3.m2695e();
        return smartList;
    }

    /* JADX INFO: renamed from: h */
    public final List<InterfaceC1001j> m2653h(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j, InterfaceC1004m interfaceC1004m) {
        return m2667w(abstractTypeChecker3, m2652g(abstractTypeChecker3, interfaceC1001j, interfaceC1004m));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m2654i(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1000i interfaceC1000i, InterfaceC1000i interfaceC1000i2, boolean z9) {
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        InterfaceC1000i interfaceC1000iM2705o = abstractTypeChecker3.m2705o(abstractTypeChecker3.m2706p(interfaceC1000i));
        InterfaceC1000i interfaceC1000iM2705o2 = abstractTypeChecker3.m2705o(abstractTypeChecker3.m2706p(interfaceC1000i2));
        AbstractTypeChecker2 abstractTypeChecker2 = f2258a;
        Boolean boolM2651f = abstractTypeChecker2.m2651f(abstractTypeChecker3, interfaceC1006oM2700j.mo3130o(interfaceC1000iM2705o), interfaceC1006oM2700j.mo3089D(interfaceC1000iM2705o2));
        if (boolM2651f == null) {
            Boolean boolM2694c = abstractTypeChecker3.m2694c(interfaceC1000iM2705o, interfaceC1000iM2705o2, z9);
            return boolM2694c != null ? boolM2694c.booleanValue() : abstractTypeChecker2.m2665u(abstractTypeChecker3, interfaceC1006oM2700j.mo3130o(interfaceC1000iM2705o), interfaceC1006oM2700j.mo3089D(interfaceC1000iM2705o2));
        }
        boolean zBooleanValue = boolM2651f.booleanValue();
        abstractTypeChecker3.m2694c(interfaceC1000iM2705o, interfaceC1000iM2705o2, z9);
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: j */
    public final EnumC1011t m2655j(EnumC1011t declared, EnumC1011t useSite) {
        Intrinsics.m19859f(declared, "declared");
        Intrinsics.m19859f(useSite, "useSite");
        EnumC1011t enumC1011t = EnumC1011t.INV;
        if (declared == enumC1011t) {
            return useSite;
        }
        if (useSite == enumC1011t || declared == useSite) {
            return declared;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2656k(AbstractTypeChecker3 state, InterfaceC1000i a9, InterfaceC1000i b9) {
        Intrinsics.m19859f(state, "state");
        Intrinsics.m19859f(a9, "a");
        Intrinsics.m19859f(b9, "b");
        InterfaceC1006o interfaceC1006oM2700j = state.m2700j();
        if (a9 == b9) {
            return true;
        }
        AbstractTypeChecker2 abstractTypeChecker2 = f2258a;
        if (abstractTypeChecker2.m2660o(interfaceC1006oM2700j, a9) && abstractTypeChecker2.m2660o(interfaceC1006oM2700j, b9)) {
            InterfaceC1000i interfaceC1000iM2705o = state.m2705o(state.m2706p(a9));
            InterfaceC1000i interfaceC1000iM2705o2 = state.m2705o(state.m2706p(b9));
            InterfaceC1001j interfaceC1001jMo3130o = interfaceC1006oM2700j.mo3130o(interfaceC1000iM2705o);
            if (!interfaceC1006oM2700j.mo3151z0(interfaceC1006oM2700j.mo3128n(interfaceC1000iM2705o), interfaceC1006oM2700j.mo3128n(interfaceC1000iM2705o2))) {
                return false;
            }
            if (interfaceC1006oM2700j.mo3109W(interfaceC1001jMo3130o) == 0) {
                return interfaceC1006oM2700j.mo3113b0(interfaceC1000iM2705o) || interfaceC1006oM2700j.mo3113b0(interfaceC1000iM2705o2) || interfaceC1006oM2700j.mo3123k0(interfaceC1001jMo3130o) == interfaceC1006oM2700j.mo3123k0(interfaceC1006oM2700j.mo3130o(interfaceC1000iM2705o2));
            }
        }
        return m2649t(abstractTypeChecker2, state, a9, b9, false, 8, null) && m2649t(abstractTypeChecker2, state, b9, a9, false, 8, null);
    }

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC1001j> m2657l(AbstractTypeChecker3 state, InterfaceC1001j subType, InterfaceC1004m superConstructor) {
        AbstractTypeChecker3.c cVar;
        Intrinsics.m19859f(state, "state");
        Intrinsics.m19859f(subType, "subType");
        Intrinsics.m19859f(superConstructor, "superConstructor");
        InterfaceC1006o interfaceC1006oM2700j = state.m2700j();
        if (interfaceC1006oM2700j.mo3121j0(subType)) {
            return f2258a.m2653h(state, subType, superConstructor);
        }
        if (!interfaceC1006oM2700j.mo3111Y(superConstructor) && !interfaceC1006oM2700j.mo3117h(superConstructor)) {
            return f2258a.m2652g(state, subType, superConstructor);
        }
        SmartList<InterfaceC1001j> smartList = new SmartList();
        state.m2701k();
        ArrayDeque<InterfaceC1001j> arrayDequeM2698h = state.m2698h();
        Intrinsics.m19856c(arrayDequeM2698h);
        Set<InterfaceC1001j> setM2699i = state.m2699i();
        Intrinsics.m19856c(setM2699i);
        arrayDequeM2698h.push(subType);
        while (!arrayDequeM2698h.isEmpty()) {
            if (setM2699i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + _Collections.m21932v0(setM2699i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC1001j interfaceC1001jPop = arrayDequeM2698h.pop();
            Intrinsics.m19856c(interfaceC1001jPop);
            if (setM2699i.add(interfaceC1001jPop)) {
                if (interfaceC1006oM2700j.mo3121j0(interfaceC1001jPop)) {
                    smartList.add(interfaceC1001jPop);
                    cVar = AbstractTypeChecker3.c.C7685c.f2298a;
                } else {
                    cVar = AbstractTypeChecker3.c.b.f2297a;
                }
                if (!(!Intrinsics.m19854a(cVar, AbstractTypeChecker3.c.C7685c.f2298a))) {
                    cVar = null;
                }
                if (cVar != null) {
                    InterfaceC1006o interfaceC1006oM2700j2 = state.m2700j();
                    Iterator<InterfaceC1000i> it = interfaceC1006oM2700j2.mo3087B0(interfaceC1006oM2700j2.mo2970f(interfaceC1001jPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM2698h.add(cVar.mo2710a(state, it.next()));
                    }
                }
            }
        }
        state.m2695e();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1001j interfaceC1001j : smartList) {
            AbstractTypeChecker2 abstractTypeChecker2 = f2258a;
            Intrinsics.m19856c(interfaceC1001j);
            MutableCollections.m22341C(arrayList, abstractTypeChecker2.m2653h(state, interfaceC1001j, superConstructor));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC1005n m2658m(InterfaceC1006o interfaceC1006o, InterfaceC1000i interfaceC1000i, InterfaceC1000i interfaceC1000i2) {
        InterfaceC1000i interfaceC1000iMo3097H;
        int iMo3109W = interfaceC1006o.mo3109W(interfaceC1000i);
        int i9 = 0;
        while (true) {
            if (i9 >= iMo3109W) {
                return null;
            }
            InterfaceC1003l interfaceC1003lMo3132q = interfaceC1006o.mo3132q(interfaceC1000i, i9);
            InterfaceC1003l interfaceC1003l = interfaceC1006o.mo3093F(interfaceC1003lMo3132q) ^ true ? interfaceC1003lMo3132q : null;
            if (interfaceC1003l != null && (interfaceC1000iMo3097H = interfaceC1006o.mo3097H(interfaceC1003l)) != null) {
                boolean z9 = interfaceC1006o.mo3094F0(interfaceC1006o.mo3108V(interfaceC1006o.mo3130o(interfaceC1000iMo3097H))) && interfaceC1006o.mo3094F0(interfaceC1006o.mo3108V(interfaceC1006o.mo3130o(interfaceC1000i2)));
                if (Intrinsics.m19854a(interfaceC1000iMo3097H, interfaceC1000i2) || (z9 && Intrinsics.m19854a(interfaceC1006o.mo3128n(interfaceC1000iMo3097H), interfaceC1006o.mo3128n(interfaceC1000i2)))) {
                    return interfaceC1006o.mo3112a0(interfaceC1006o.mo3128n(interfaceC1000i), i9);
                }
                InterfaceC1005n interfaceC1005nM2658m = m2658m(interfaceC1006o, interfaceC1000iMo3097H, interfaceC1000i2);
                if (interfaceC1005nM2658m != null) {
                    return interfaceC1005nM2658m;
                }
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m2659n(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j) {
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        InterfaceC1004m interfaceC1004mMo2970f = interfaceC1006oM2700j.mo2970f(interfaceC1001j);
        if (interfaceC1006oM2700j.mo3111Y(interfaceC1004mMo2970f)) {
            return interfaceC1006oM2700j.mo3138t(interfaceC1004mMo2970f);
        }
        if (interfaceC1006oM2700j.mo3138t(interfaceC1006oM2700j.mo2970f(interfaceC1001j))) {
            return true;
        }
        abstractTypeChecker3.m2701k();
        ArrayDeque<InterfaceC1001j> arrayDequeM2698h = abstractTypeChecker3.m2698h();
        Intrinsics.m19856c(arrayDequeM2698h);
        Set<InterfaceC1001j> setM2699i = abstractTypeChecker3.m2699i();
        Intrinsics.m19856c(setM2699i);
        arrayDequeM2698h.push(interfaceC1001j);
        while (!arrayDequeM2698h.isEmpty()) {
            if (setM2699i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + interfaceC1001j + ". Supertypes = " + _Collections.m21932v0(setM2699i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC1001j interfaceC1001jPop = arrayDequeM2698h.pop();
            Intrinsics.m19856c(interfaceC1001jPop);
            if (setM2699i.add(interfaceC1001jPop)) {
                AbstractTypeChecker3.c cVar = interfaceC1006oM2700j.mo3121j0(interfaceC1001jPop) ? AbstractTypeChecker3.c.C7685c.f2298a : AbstractTypeChecker3.c.b.f2297a;
                if (!(!Intrinsics.m19854a(cVar, AbstractTypeChecker3.c.C7685c.f2298a))) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC1006o interfaceC1006oM2700j2 = abstractTypeChecker3.m2700j();
                    Iterator<InterfaceC1000i> it = interfaceC1006oM2700j2.mo3087B0(interfaceC1006oM2700j2.mo2970f(interfaceC1001jPop)).iterator();
                    while (it.hasNext()) {
                        InterfaceC1001j interfaceC1001jMo2710a = cVar.mo2710a(abstractTypeChecker3, it.next());
                        if (interfaceC1006oM2700j.mo3138t(interfaceC1006oM2700j.mo2970f(interfaceC1001jMo2710a))) {
                            abstractTypeChecker3.m2695e();
                            return true;
                        }
                        arrayDequeM2698h.add(interfaceC1001jMo2710a);
                    }
                }
            }
        }
        abstractTypeChecker3.m2695e();
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m2660o(InterfaceC1006o interfaceC1006o, InterfaceC1000i interfaceC1000i) {
        return (!interfaceC1006o.mo3124l(interfaceC1006o.mo3128n(interfaceC1000i)) || interfaceC1006o.mo3127m0(interfaceC1000i) || interfaceC1006o.mo3116g0(interfaceC1000i) || interfaceC1006o.mo3084A(interfaceC1000i) || !Intrinsics.m19854a(interfaceC1006o.mo2970f(interfaceC1006o.mo3130o(interfaceC1000i)), interfaceC1006o.mo2970f(interfaceC1006o.mo3089D(interfaceC1000i)))) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m2661p(InterfaceC1006o interfaceC1006o, InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
        InterfaceC1001j interfaceC1001jMo3125l0;
        InterfaceC1001j interfaceC1001jMo3125l1;
        InterfaceC0996e interfaceC0996eMo3105R = interfaceC1006o.mo3105R(interfaceC1001j);
        if (interfaceC0996eMo3105R == null || (interfaceC1001jMo3125l0 = interfaceC1006o.mo3125l0(interfaceC0996eMo3105R)) == null) {
            interfaceC1001jMo3125l0 = interfaceC1001j;
        }
        InterfaceC0996e interfaceC0996eMo3105R2 = interfaceC1006o.mo3105R(interfaceC1001j2);
        if (interfaceC0996eMo3105R2 == null || (interfaceC1001jMo3125l1 = interfaceC1006o.mo3125l0(interfaceC0996eMo3105R2)) == null) {
            interfaceC1001jMo3125l1 = interfaceC1001j2;
        }
        if (interfaceC1006o.mo2970f(interfaceC1001jMo3125l0) != interfaceC1006o.mo2970f(interfaceC1001jMo3125l1)) {
            return false;
        }
        if (interfaceC1006o.mo3116g0(interfaceC1001j) || !interfaceC1006o.mo3116g0(interfaceC1001j2)) {
            return !interfaceC1006o.mo3123k0(interfaceC1001j) || interfaceC1006o.mo3123k0(interfaceC1001j2);
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m2662q(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1002k capturedSubArguments, InterfaceC1001j superType) {
        boolean zM2656k;
        Intrinsics.m19859f(abstractTypeChecker3, "<this>");
        Intrinsics.m19859f(capturedSubArguments, "capturedSubArguments");
        Intrinsics.m19859f(superType, "superType");
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        InterfaceC1004m interfaceC1004mMo2970f = interfaceC1006oM2700j.mo2970f(superType);
        int iMo3142v = interfaceC1006oM2700j.mo3142v(capturedSubArguments);
        int iMo3133q0 = interfaceC1006oM2700j.mo3133q0(interfaceC1004mMo2970f);
        if (iMo3142v != iMo3133q0 || iMo3142v != interfaceC1006oM2700j.mo3109W(superType)) {
            return false;
        }
        for (int i9 = 0; i9 < iMo3133q0; i9++) {
            InterfaceC1003l interfaceC1003lMo3132q = interfaceC1006oM2700j.mo3132q(superType, i9);
            if (!interfaceC1006oM2700j.mo3093F(interfaceC1003lMo3132q)) {
                InterfaceC1000i interfaceC1000iMo3097H = interfaceC1006oM2700j.mo3097H(interfaceC1003lMo3132q);
                InterfaceC1003l interfaceC1003lMo3100K = interfaceC1006oM2700j.mo3100K(capturedSubArguments, i9);
                interfaceC1006oM2700j.mo3131p(interfaceC1003lMo3100K);
                EnumC1011t enumC1011t = EnumC1011t.INV;
                InterfaceC1000i interfaceC1000iMo3097H2 = interfaceC1006oM2700j.mo3097H(interfaceC1003lMo3100K);
                AbstractTypeChecker2 abstractTypeChecker2 = f2258a;
                EnumC1011t enumC1011tM2655j = abstractTypeChecker2.m2655j(interfaceC1006oM2700j.mo3146x(interfaceC1006oM2700j.mo3112a0(interfaceC1004mMo2970f, i9)), interfaceC1006oM2700j.mo3131p(interfaceC1003lMo3132q));
                if (enumC1011tM2655j == null) {
                    return abstractTypeChecker3.m2703m();
                }
                if (enumC1011tM2655j != enumC1011t || (!abstractTypeChecker2.m2666v(interfaceC1006oM2700j, interfaceC1000iMo3097H2, interfaceC1000iMo3097H, interfaceC1004mMo2970f) && !abstractTypeChecker2.m2666v(interfaceC1006oM2700j, interfaceC1000iMo3097H, interfaceC1000iMo3097H2, interfaceC1004mMo2970f))) {
                    if (abstractTypeChecker3.f2292g > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + interfaceC1000iMo3097H2).toString());
                    }
                    abstractTypeChecker3.f2292g++;
                    int i10 = a.f2260a[enumC1011tM2655j.ordinal()];
                    if (i10 == 1) {
                        zM2656k = abstractTypeChecker2.m2656k(abstractTypeChecker3, interfaceC1000iMo3097H2, interfaceC1000iMo3097H);
                    } else if (i10 == 2) {
                        zM2656k = m2649t(abstractTypeChecker2, abstractTypeChecker3, interfaceC1000iMo3097H2, interfaceC1000iMo3097H, false, 8, null);
                    } else {
                        if (i10 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM2656k = m2649t(abstractTypeChecker2, abstractTypeChecker3, interfaceC1000iMo3097H, interfaceC1000iMo3097H2, false, 8, null);
                    }
                    abstractTypeChecker3.f2292g--;
                    if (!zM2656k) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m2663r(AbstractTypeChecker3 state, InterfaceC1000i subType, InterfaceC1000i superType) {
        Intrinsics.m19859f(state, "state");
        Intrinsics.m19859f(subType, "subType");
        Intrinsics.m19859f(superType, "superType");
        return m2649t(this, state, subType, superType, false, 8, null);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m2664s(AbstractTypeChecker3 state, InterfaceC1000i subType, InterfaceC1000i superType, boolean z9) {
        Intrinsics.m19859f(state, "state");
        Intrinsics.m19859f(subType, "subType");
        Intrinsics.m19859f(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.mo2696f(subType, superType)) {
            return m2654i(state, subType, superType, z9);
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m2665u(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC1001j interfaceC1001j, InterfaceC1001j interfaceC1001j2) {
        InterfaceC1000i interfaceC1000iMo3097H;
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        if (f2259b) {
            if (!interfaceC1006oM2700j.mo2969e(interfaceC1001j) && !interfaceC1006oM2700j.mo3141u0(interfaceC1006oM2700j.mo2970f(interfaceC1001j))) {
                abstractTypeChecker3.m2702l(interfaceC1001j);
            }
            if (!interfaceC1006oM2700j.mo2969e(interfaceC1001j2)) {
                abstractTypeChecker3.m2702l(interfaceC1001j2);
            }
        }
        boolean z9 = false;
        if (!AbstractTypeChecker.f2250a.m2623d(abstractTypeChecker3, interfaceC1001j, interfaceC1001j2)) {
            return false;
        }
        AbstractTypeChecker2 abstractTypeChecker2 = f2258a;
        Boolean boolM2650a = abstractTypeChecker2.m2650a(abstractTypeChecker3, interfaceC1006oM2700j.mo3130o(interfaceC1001j), interfaceC1006oM2700j.mo3089D(interfaceC1001j2));
        if (boolM2650a != null) {
            boolean zBooleanValue = boolM2650a.booleanValue();
            AbstractTypeChecker3.m2693d(abstractTypeChecker3, interfaceC1001j, interfaceC1001j2, false, 4, null);
            return zBooleanValue;
        }
        InterfaceC1004m interfaceC1004mMo2970f = interfaceC1006oM2700j.mo2970f(interfaceC1001j2);
        boolean z10 = true;
        if ((interfaceC1006oM2700j.mo3151z0(interfaceC1006oM2700j.mo2970f(interfaceC1001j), interfaceC1004mMo2970f) && interfaceC1006oM2700j.mo3133q0(interfaceC1004mMo2970f) == 0) || interfaceC1006oM2700j.mo3136s(interfaceC1006oM2700j.mo2970f(interfaceC1001j2))) {
            return true;
        }
        List<InterfaceC1001j> listM2657l = abstractTypeChecker2.m2657l(abstractTypeChecker3, interfaceC1001j, interfaceC1004mMo2970f);
        int i9 = 10;
        ArrayList<InterfaceC1001j> arrayList = new ArrayList(Iterables2.m22336x(listM2657l, 10));
        for (InterfaceC1001j interfaceC1001j3 : listM2657l) {
            InterfaceC1001j interfaceC1001jMo2967c = interfaceC1006oM2700j.mo2967c(abstractTypeChecker3.m2705o(interfaceC1001j3));
            if (interfaceC1001jMo2967c != null) {
                interfaceC1001j3 = interfaceC1001jMo2967c;
            }
            arrayList.add(interfaceC1001j3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return f2258a.m2659n(abstractTypeChecker3, interfaceC1001j);
        }
        if (size == 1) {
            return f2258a.m2662q(abstractTypeChecker3, interfaceC1006oM2700j.mo3099J((InterfaceC1001j) _Collections.m21923m0(arrayList)), interfaceC1001j2);
        }
        C0992a c0992a = new C0992a(interfaceC1006oM2700j.mo3133q0(interfaceC1004mMo2970f));
        int iMo3133q0 = interfaceC1006oM2700j.mo3133q0(interfaceC1004mMo2970f);
        int i10 = 0;
        boolean z11 = false;
        while (i10 < iMo3133q0) {
            z11 = (z11 || interfaceC1006oM2700j.mo3146x(interfaceC1006oM2700j.mo3112a0(interfaceC1004mMo2970f, i10)) != EnumC1011t.OUT) ? z10 : z9;
            if (!z11) {
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, i9));
                for (InterfaceC1001j interfaceC1001j4 : arrayList) {
                    InterfaceC1003l interfaceC1003lMo3085A0 = interfaceC1006oM2700j.mo3085A0(interfaceC1001j4, i10);
                    if (interfaceC1003lMo3085A0 != null) {
                        if (interfaceC1006oM2700j.mo3131p(interfaceC1003lMo3085A0) != EnumC1011t.INV) {
                            interfaceC1003lMo3085A0 = null;
                        }
                        if (interfaceC1003lMo3085A0 != null && (interfaceC1000iMo3097H = interfaceC1006oM2700j.mo3097H(interfaceC1003lMo3085A0)) != null) {
                            arrayList2.add(interfaceC1000iMo3097H);
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + interfaceC1001j4 + ", subType: " + interfaceC1001j + ", superType: " + interfaceC1001j2).toString());
                }
                c0992a.add(interfaceC1006oM2700j.mo3139t0(interfaceC1006oM2700j.mo3104Q(arrayList2)));
            }
            i10++;
            z9 = false;
            z10 = true;
            i9 = 10;
        }
        if (z11 || !f2258a.m2662q(abstractTypeChecker3, c0992a, interfaceC1001j2)) {
            return abstractTypeChecker3.m2707q(new b(arrayList, abstractTypeChecker3, interfaceC1006oM2700j, interfaceC1001j2));
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m2666v(InterfaceC1006o interfaceC1006o, InterfaceC1000i interfaceC1000i, InterfaceC1000i interfaceC1000i2, InterfaceC1004m interfaceC1004m) {
        InterfaceC1005n interfaceC1005nMo3129n0;
        InterfaceC1001j interfaceC1001jMo2967c = interfaceC1006o.mo2967c(interfaceC1000i);
        if (!(interfaceC1001jMo2967c instanceof InterfaceC0995d)) {
            return false;
        }
        InterfaceC0995d interfaceC0995d = (InterfaceC0995d) interfaceC1001jMo2967c;
        if (interfaceC1006o.mo3101L(interfaceC0995d) || !interfaceC1006o.mo3093F(interfaceC1006o.mo3148y(interfaceC1006o.mo3122k(interfaceC0995d))) || interfaceC1006o.mo3144w(interfaceC0995d) != EnumC0993b.FOR_SUBTYPING) {
            return false;
        }
        InterfaceC1004m interfaceC1004mMo3128n = interfaceC1006o.mo3128n(interfaceC1000i2);
        InterfaceC1010s interfaceC1010s = interfaceC1004mMo3128n instanceof InterfaceC1010s ? (InterfaceC1010s) interfaceC1004mMo3128n : null;
        return (interfaceC1010s == null || (interfaceC1005nMo3129n0 = interfaceC1006o.mo3129n0(interfaceC1010s)) == null || !interfaceC1006o.mo3134r(interfaceC1005nMo3129n0, interfaceC1004m)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public final List<InterfaceC1001j> m2667w(AbstractTypeChecker3 abstractTypeChecker3, List<? extends InterfaceC1001j> list) {
        InterfaceC1006o interfaceC1006oM2700j = abstractTypeChecker3.m2700j();
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            InterfaceC1002k interfaceC1002kMo3099J = interfaceC1006oM2700j.mo3099J((InterfaceC1001j) obj);
            int iMo3142v = interfaceC1006oM2700j.mo3142v(interfaceC1002kMo3099J);
            int i9 = 0;
            while (true) {
                if (i9 >= iMo3142v) {
                    arrayList.add(obj);
                    break;
                }
                if (interfaceC1006oM2700j.mo3118h0(interfaceC1006oM2700j.mo3097H(interfaceC1006oM2700j.mo3100K(interfaceC1002kMo3099J, i9))) != null) {
                    break;
                }
                i9++;
            }
        }
        return arrayList.isEmpty() ^ true ? arrayList : list;
    }
}
