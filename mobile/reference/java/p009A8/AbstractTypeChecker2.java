package p009A8;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p049E8.C0503a;
import p049E8.EnumC0504b;
import p049E8.EnumC0522t;
import p049E8.InterfaceC0506d;
import p049E8.InterfaceC0507e;
import p049E8.InterfaceC0510h;
import p049E8.InterfaceC0511i;
import p049E8.InterfaceC0512j;
import p049E8.InterfaceC0513k;
import p049E8.InterfaceC0514l;
import p049E8.InterfaceC0515m;
import p049E8.InterfaceC0516n;
import p049E8.InterfaceC0517o;
import p049E8.InterfaceC0521s;
import p109K8.SmartList;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p334f7._Collections;
import p488t7.InterfaceC10177a;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A8.f, reason: use source file name */
/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AbstractTypeChecker2 {

    /* JADX INFO: renamed from: a */
    public static final AbstractTypeChecker2 f341a = new AbstractTypeChecker2();

    /* JADX INFO: renamed from: b */
    public static boolean f342b;

    /* JADX INFO: renamed from: A8.f$a */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f343a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f344b;

        static {
            int[] iArr = new int[EnumC0522t.values().length];
            try {
                iArr[EnumC0522t.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0522t.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0522t.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f343a = iArr;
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
            f344b = iArr2;
        }
    }

    /* JADX INFO: renamed from: A8.f$b */
    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static final class b extends Lambda implements Function1<AbstractTypeChecker3.a, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<InterfaceC0512j> f345e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AbstractTypeChecker3 f346i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC0517o f347j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC0512j f348k;

        /* JADX INFO: renamed from: A8.f$b$a */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class a extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AbstractTypeChecker3 f349e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC0517o f350i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC0512j f351j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC0512j f352k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0517o interfaceC0517o, InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
                super(0);
                this.f349e = abstractTypeChecker3;
                this.f350i = interfaceC0517o;
                this.f351j = interfaceC0512j;
                this.f352k = interfaceC0512j2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(AbstractTypeChecker2.f341a.m433q(this.f349e, this.f350i.mo938k0(this.f351j), this.f352k));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends InterfaceC0512j> list, AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0517o interfaceC0517o, InterfaceC0512j interfaceC0512j) {
            super(1);
            this.f345e = list;
            this.f346i = abstractTypeChecker3;
            this.f347j = interfaceC0517o;
            this.f348k = interfaceC0512j;
        }

        /* JADX INFO: renamed from: a */
        public final void m439a(AbstractTypeChecker3.a runForkingPoint) {
            Intrinsics3.m34267g(runForkingPoint, "$this$runForkingPoint");
            Iterator<InterfaceC0512j> it = this.f345e.iterator();
            while (it.hasNext()) {
                runForkingPoint.mo481a(new a(this.f346i, this.f347j, it.next(), this.f348k));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractTypeChecker3.a aVar) {
            m439a(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m416b(InterfaceC0517o interfaceC0517o, InterfaceC0512j interfaceC0512j) {
        if (!(interfaceC0512j instanceof InterfaceC0506d)) {
            return false;
        }
        InterfaceC0514l interfaceC0514lMo964z = interfaceC0517o.mo964z(interfaceC0517o.mo931f0((InterfaceC0506d) interfaceC0512j));
        return !interfaceC0517o.mo923W(interfaceC0514lMo964z) && interfaceC0517o.mo925Y(interfaceC0517o.mo933h(interfaceC0517o.mo898A(interfaceC0514lMo964z)));
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m417c(InterfaceC0517o interfaceC0517o, InterfaceC0512j interfaceC0512j) {
        InterfaceC0515m interfaceC0515mMo780c = interfaceC0517o.mo780c(interfaceC0512j);
        if (interfaceC0515mMo780c instanceof InterfaceC0510h) {
            Collection<InterfaceC0511i> collectionMo903D = interfaceC0517o.mo903D(interfaceC0515mMo780c);
            if (!(collectionMo903D instanceof Collection) || !collectionMo903D.isEmpty()) {
                Iterator<T> it = collectionMo903D.iterator();
                while (it.hasNext()) {
                    InterfaceC0512j interfaceC0512jMo783f = interfaceC0517o.mo783f((InterfaceC0511i) it.next());
                    if (interfaceC0512jMo783f != null && interfaceC0517o.mo925Y(interfaceC0512jMo783f)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m418d(InterfaceC0517o interfaceC0517o, InterfaceC0512j interfaceC0512j) {
        return interfaceC0517o.mo925Y(interfaceC0512j) || m416b(interfaceC0517o, interfaceC0512j);
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m419e(InterfaceC0517o interfaceC0517o, AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2, boolean z9) {
        Collection<InterfaceC0511i> collectionMo915M = interfaceC0517o.mo915M(interfaceC0512j);
        if ((collectionMo915M instanceof Collection) && collectionMo915M.isEmpty()) {
            return false;
        }
        for (InterfaceC0511i interfaceC0511i : collectionMo915M) {
            if (Intrinsics3.m34262b(interfaceC0517o.mo947p0(interfaceC0511i), interfaceC0517o.mo780c(interfaceC0512j2)) || (z9 && m420t(f341a, abstractTypeChecker3, interfaceC0512j2, interfaceC0511i, false, 8, null))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ boolean m420t(AbstractTypeChecker2 abstractTypeChecker2, AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0511i interfaceC0511i, InterfaceC0511i interfaceC0511i2, boolean z9, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z9 = false;
        }
        return abstractTypeChecker2.m435s(abstractTypeChecker3, interfaceC0511i, interfaceC0511i2, z9);
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m421a(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        if (!interfaceC0517oM473j.mo925Y(interfaceC0512j) && !interfaceC0517oM473j.mo925Y(interfaceC0512j2)) {
            return null;
        }
        if (m418d(interfaceC0517oM473j, interfaceC0512j) && m418d(interfaceC0517oM473j, interfaceC0512j2)) {
            return Boolean.TRUE;
        }
        if (interfaceC0517oM473j.mo925Y(interfaceC0512j)) {
            if (m419e(interfaceC0517oM473j, abstractTypeChecker3, interfaceC0512j, interfaceC0512j2, false)) {
                return Boolean.TRUE;
            }
        } else if (interfaceC0517oM473j.mo925Y(interfaceC0512j2) && (m417c(interfaceC0517oM473j, interfaceC0512j) || m419e(interfaceC0517oM473j, abstractTypeChecker3, interfaceC0512j2, interfaceC0512j, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX WARN: Code duplicated, block: B:84:0x0135  */
    /* JADX INFO: renamed from: f */
    public final Boolean m422f(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
        InterfaceC0512j interfaceC0512jMo946p;
        InterfaceC0516n interfaceC0516nM429m;
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        boolean z9 = false;
        if (interfaceC0517oM473j.mo899A0(interfaceC0512j) || interfaceC0517oM473j.mo899A0(interfaceC0512j2)) {
            if (abstractTypeChecker3.m476m()) {
                return Boolean.TRUE;
            }
            return (!interfaceC0517oM473j.mo942n(interfaceC0512j) || interfaceC0517oM473j.mo942n(interfaceC0512j2)) ? Boolean.valueOf(AbstractStrictEqualityTypeChecker.f334a.m399b(interfaceC0517oM473j, interfaceC0517oM473j.mo782e(interfaceC0512j, false), interfaceC0517oM473j.mo782e(interfaceC0512j2, false))) : Boolean.FALSE;
        }
        if (interfaceC0517oM473j.mo939l0(interfaceC0512j) && interfaceC0517oM473j.mo939l0(interfaceC0512j2)) {
            return Boolean.valueOf(f341a.m432p(interfaceC0517oM473j, interfaceC0512j, interfaceC0512j2) || abstractTypeChecker3.m477n());
        }
        if (interfaceC0517oM473j.mo910H(interfaceC0512j) || interfaceC0517oM473j.mo910H(interfaceC0512j2)) {
            return Boolean.valueOf(abstractTypeChecker3.m477n());
        }
        InterfaceC0507e interfaceC0507eMo901B0 = interfaceC0517oM473j.mo901B0(interfaceC0512j2);
        if (interfaceC0507eMo901B0 == null || (interfaceC0512jMo946p = interfaceC0517oM473j.mo946p(interfaceC0507eMo901B0)) == null) {
            interfaceC0512jMo946p = interfaceC0512j2;
        }
        InterfaceC0506d interfaceC0506dMo778a = interfaceC0517oM473j.mo778a(interfaceC0512jMo946p);
        InterfaceC0511i interfaceC0511iMo955t0 = interfaceC0506dMo778a != null ? interfaceC0517oM473j.mo955t0(interfaceC0506dMo778a) : null;
        if (interfaceC0506dMo778a != null && interfaceC0511iMo955t0 != null) {
            if (interfaceC0517oM473j.mo942n(interfaceC0512j2)) {
                interfaceC0511iMo955t0 = interfaceC0517oM473j.mo954t(interfaceC0511iMo955t0, true);
            } else if (interfaceC0517oM473j.mo930e0(interfaceC0512j2)) {
                interfaceC0511iMo955t0 = interfaceC0517oM473j.mo935j(interfaceC0511iMo955t0);
            }
            InterfaceC0511i interfaceC0511i = interfaceC0511iMo955t0;
            int i10 = a.f344b[abstractTypeChecker3.m470g(interfaceC0512j, interfaceC0506dMo778a).ordinal()];
            if (i10 == 1) {
                return Boolean.valueOf(m420t(f341a, abstractTypeChecker3, interfaceC0512j, interfaceC0511i, false, 8, null));
            }
            if (i10 == 2 && m420t(f341a, abstractTypeChecker3, interfaceC0512j, interfaceC0511i, false, 8, null)) {
                return Boolean.TRUE;
            }
        }
        InterfaceC0515m interfaceC0515mMo780c = interfaceC0517oM473j.mo780c(interfaceC0512j2);
        if (interfaceC0517oM473j.mo918P(interfaceC0515mMo780c)) {
            interfaceC0517oM473j.mo942n(interfaceC0512j2);
            Collection<InterfaceC0511i> collectionMo903D = interfaceC0517oM473j.mo903D(interfaceC0515mMo780c);
            if ((collectionMo903D instanceof Collection) && collectionMo903D.isEmpty()) {
                z9 = true;
            } else {
                Iterator<T> it = collectionMo903D.iterator();
                while (it.hasNext()) {
                    if (!m420t(f341a, abstractTypeChecker3, interfaceC0512j, (InterfaceC0511i) it.next(), false, 8, null)) {
                    }
                }
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
        InterfaceC0515m interfaceC0515mMo780c2 = interfaceC0517oM473j.mo780c(interfaceC0512j);
        if (interfaceC0512j instanceof InterfaceC0506d) {
            interfaceC0516nM429m = f341a.m429m(abstractTypeChecker3.m473j(), interfaceC0512j2, interfaceC0512j);
            if (interfaceC0516nM429m != null && interfaceC0517oM473j.mo913K(interfaceC0516nM429m, interfaceC0517oM473j.mo780c(interfaceC0512j2))) {
                return Boolean.TRUE;
            }
        } else if (interfaceC0517oM473j.mo918P(interfaceC0515mMo780c2)) {
            Collection<InterfaceC0511i> collectionMo903D2 = interfaceC0517oM473j.mo903D(interfaceC0515mMo780c2);
            if ((collectionMo903D2 instanceof Collection) && collectionMo903D2.isEmpty()) {
                interfaceC0516nM429m = f341a.m429m(abstractTypeChecker3.m473j(), interfaceC0512j2, interfaceC0512j);
                if (interfaceC0516nM429m != null) {
                    return Boolean.TRUE;
                }
            } else {
                Iterator<T> it2 = collectionMo903D2.iterator();
                while (it2.hasNext()) {
                    if (!(((InterfaceC0511i) it2.next()) instanceof InterfaceC0506d)) {
                    }
                }
                interfaceC0516nM429m = f341a.m429m(abstractTypeChecker3.m473j(), interfaceC0512j2, interfaceC0512j);
                if (interfaceC0516nM429m != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final List<InterfaceC0512j> m423g(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j, InterfaceC0515m interfaceC0515m) {
        AbstractTypeChecker3.c cVarMo914L;
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        List<InterfaceC0512j> listMo965z0 = interfaceC0517oM473j.mo965z0(interfaceC0512j, interfaceC0515m);
        if (listMo965z0 != null) {
            return listMo965z0;
        }
        if (!interfaceC0517oM473j.mo953s0(interfaceC0515m) && interfaceC0517oM473j.mo957u0(interfaceC0512j)) {
            return Collections4.m28624m();
        }
        if (interfaceC0517oM473j.mo929d0(interfaceC0515m)) {
            if (!interfaceC0517oM473j.mo940m(interfaceC0517oM473j.mo780c(interfaceC0512j), interfaceC0515m)) {
                return Collections4.m28624m();
            }
            InterfaceC0512j interfaceC0512jMo907F0 = interfaceC0517oM473j.mo907F0(interfaceC0512j, EnumC0504b.FOR_SUBTYPING);
            if (interfaceC0512jMo907F0 != null) {
                interfaceC0512j = interfaceC0512jMo907F0;
            }
            return CollectionsJVM.m28616e(interfaceC0512j);
        }
        SmartList smartList = new SmartList();
        abstractTypeChecker3.m474k();
        ArrayDeque<InterfaceC0512j> arrayDequeM471h = abstractTypeChecker3.m471h();
        Intrinsics3.m34264d(arrayDequeM471h);
        Set<InterfaceC0512j> setM472i = abstractTypeChecker3.m472i();
        Intrinsics3.m34264d(setM472i);
        arrayDequeM471h.push(interfaceC0512j);
        while (!arrayDequeM471h.isEmpty()) {
            if (setM472i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + interfaceC0512j + ". Supertypes = " + _Collections.m28223u0(setM472i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC0512j interfaceC0512jPop = arrayDequeM471h.pop();
            Intrinsics3.m34264d(interfaceC0512jPop);
            if (setM472i.add(interfaceC0512jPop)) {
                InterfaceC0512j interfaceC0512jMo907F1 = interfaceC0517oM473j.mo907F0(interfaceC0512jPop, EnumC0504b.FOR_SUBTYPING);
                if (interfaceC0512jMo907F1 == null) {
                    interfaceC0512jMo907F1 = interfaceC0512jPop;
                }
                if (interfaceC0517oM473j.mo940m(interfaceC0517oM473j.mo780c(interfaceC0512jMo907F1), interfaceC0515m)) {
                    smartList.add(interfaceC0512jMo907F1);
                    cVarMo914L = AbstractTypeChecker3.c.C10836c.f381a;
                } else {
                    cVarMo914L = interfaceC0517oM473j.mo941m0(interfaceC0512jMo907F1) == 0 ? AbstractTypeChecker3.c.b.f380a : abstractTypeChecker3.m473j().mo914L(interfaceC0512jMo907F1);
                }
                if (!(!Intrinsics3.m34262b(cVarMo914L, AbstractTypeChecker3.c.C10836c.f381a))) {
                    cVarMo914L = null;
                }
                if (cVarMo914L != null) {
                    InterfaceC0517o interfaceC0517oM473j2 = abstractTypeChecker3.m473j();
                    Iterator<InterfaceC0511i> it = interfaceC0517oM473j2.mo903D(interfaceC0517oM473j2.mo780c(interfaceC0512jPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM471h.add(cVarMo914L.mo483a(abstractTypeChecker3, it.next()));
                    }
                }
            }
        }
        abstractTypeChecker3.m468e();
        return smartList;
    }

    /* JADX INFO: renamed from: h */
    public final List<InterfaceC0512j> m424h(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j, InterfaceC0515m interfaceC0515m) {
        return m438w(abstractTypeChecker3, m423g(abstractTypeChecker3, interfaceC0512j, interfaceC0515m));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m425i(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0511i interfaceC0511i, InterfaceC0511i interfaceC0511i2, boolean z9) {
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        InterfaceC0511i interfaceC0511iM478o = abstractTypeChecker3.m478o(abstractTypeChecker3.m479p(interfaceC0511i));
        InterfaceC0511i interfaceC0511iM478o2 = abstractTypeChecker3.m478o(abstractTypeChecker3.m479p(interfaceC0511i2));
        AbstractTypeChecker2 abstractTypeChecker2 = f341a;
        Boolean boolM422f = abstractTypeChecker2.m422f(abstractTypeChecker3, interfaceC0517oM473j.mo911I(interfaceC0511iM478o), interfaceC0517oM473j.mo933h(interfaceC0511iM478o2));
        if (boolM422f == null) {
            Boolean boolM467c = abstractTypeChecker3.m467c(interfaceC0511iM478o, interfaceC0511iM478o2, z9);
            return boolM467c != null ? boolM467c.booleanValue() : abstractTypeChecker2.m436u(abstractTypeChecker3, interfaceC0517oM473j.mo911I(interfaceC0511iM478o), interfaceC0517oM473j.mo933h(interfaceC0511iM478o2));
        }
        boolean zBooleanValue = boolM422f.booleanValue();
        abstractTypeChecker3.m467c(interfaceC0511iM478o, interfaceC0511iM478o2, z9);
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: j */
    public final EnumC0522t m426j(EnumC0522t declared, EnumC0522t useSite) {
        Intrinsics3.m34267g(declared, "declared");
        Intrinsics3.m34267g(useSite, "useSite");
        EnumC0522t enumC0522t = EnumC0522t.INV;
        if (declared == enumC0522t) {
            return useSite;
        }
        if (useSite == enumC0522t || declared == useSite) {
            return declared;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m427k(AbstractTypeChecker3 state, InterfaceC0511i a10, InterfaceC0511i b10) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(a10, "a");
        Intrinsics3.m34267g(b10, "b");
        InterfaceC0517o interfaceC0517oM473j = state.m473j();
        if (a10 == b10) {
            return true;
        }
        AbstractTypeChecker2 abstractTypeChecker2 = f341a;
        if (abstractTypeChecker2.m431o(interfaceC0517oM473j, a10) && abstractTypeChecker2.m431o(interfaceC0517oM473j, b10)) {
            InterfaceC0511i interfaceC0511iM478o = state.m478o(state.m479p(a10));
            InterfaceC0511i interfaceC0511iM478o2 = state.m478o(state.m479p(b10));
            InterfaceC0512j interfaceC0512jMo911I = interfaceC0517oM473j.mo911I(interfaceC0511iM478o);
            if (!interfaceC0517oM473j.mo940m(interfaceC0517oM473j.mo947p0(interfaceC0511iM478o), interfaceC0517oM473j.mo947p0(interfaceC0511iM478o2))) {
                return false;
            }
            if (interfaceC0517oM473j.mo941m0(interfaceC0512jMo911I) == 0) {
                return interfaceC0517oM473j.mo920R(interfaceC0511iM478o) || interfaceC0517oM473j.mo920R(interfaceC0511iM478o2) || interfaceC0517oM473j.mo942n(interfaceC0512jMo911I) == interfaceC0517oM473j.mo942n(interfaceC0517oM473j.mo911I(interfaceC0511iM478o2));
            }
        }
        return m420t(abstractTypeChecker2, state, a10, b10, false, 8, null) && m420t(abstractTypeChecker2, state, b10, a10, false, 8, null);
    }

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC0512j> m428l(AbstractTypeChecker3 state, InterfaceC0512j subType, InterfaceC0515m superConstructor) {
        AbstractTypeChecker3.c cVar;
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(subType, "subType");
        Intrinsics3.m34267g(superConstructor, "superConstructor");
        InterfaceC0517o interfaceC0517oM473j = state.m473j();
        if (interfaceC0517oM473j.mo957u0(subType)) {
            return f341a.m424h(state, subType, superConstructor);
        }
        if (!interfaceC0517oM473j.mo953s0(superConstructor) && !interfaceC0517oM473j.mo928c0(superConstructor)) {
            return f341a.m423g(state, subType, superConstructor);
        }
        SmartList<InterfaceC0512j> smartList = new SmartList();
        state.m474k();
        ArrayDeque<InterfaceC0512j> arrayDequeM471h = state.m471h();
        Intrinsics3.m34264d(arrayDequeM471h);
        Set<InterfaceC0512j> setM472i = state.m472i();
        Intrinsics3.m34264d(setM472i);
        arrayDequeM471h.push(subType);
        while (!arrayDequeM471h.isEmpty()) {
            if (setM472i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + subType + ". Supertypes = " + _Collections.m28223u0(setM472i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC0512j interfaceC0512jPop = arrayDequeM471h.pop();
            Intrinsics3.m34264d(interfaceC0512jPop);
            if (setM472i.add(interfaceC0512jPop)) {
                if (interfaceC0517oM473j.mo957u0(interfaceC0512jPop)) {
                    smartList.add(interfaceC0512jPop);
                    cVar = AbstractTypeChecker3.c.C10836c.f381a;
                } else {
                    cVar = AbstractTypeChecker3.c.b.f380a;
                }
                if (!(!Intrinsics3.m34262b(cVar, AbstractTypeChecker3.c.C10836c.f381a))) {
                    cVar = null;
                }
                if (cVar != null) {
                    InterfaceC0517o interfaceC0517oM473j2 = state.m473j();
                    Iterator<InterfaceC0511i> it = interfaceC0517oM473j2.mo903D(interfaceC0517oM473j2.mo780c(interfaceC0512jPop)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM471h.add(cVar.mo483a(state, it.next()));
                    }
                }
            }
        }
        state.m468e();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0512j interfaceC0512j : smartList) {
            AbstractTypeChecker2 abstractTypeChecker2 = f341a;
            Intrinsics3.m34264d(interfaceC0512j);
            MutableCollections.m28640C(arrayList, abstractTypeChecker2.m424h(state, interfaceC0512j, superConstructor));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC0516n m429m(InterfaceC0517o interfaceC0517o, InterfaceC0511i interfaceC0511i, InterfaceC0511i interfaceC0511i2) {
        InterfaceC0511i interfaceC0511iMo898A;
        int iMo941m0 = interfaceC0517o.mo941m0(interfaceC0511i);
        int i10 = 0;
        while (true) {
            if (i10 >= iMo941m0) {
                return null;
            }
            InterfaceC0514l interfaceC0514lMo924X = interfaceC0517o.mo924X(interfaceC0511i, i10);
            InterfaceC0514l interfaceC0514l = interfaceC0517o.mo923W(interfaceC0514lMo924X) ^ true ? interfaceC0514lMo924X : null;
            if (interfaceC0514l != null && (interfaceC0511iMo898A = interfaceC0517o.mo898A(interfaceC0514l)) != null) {
                boolean z9 = interfaceC0517o.mo917O(interfaceC0517o.mo962x0(interfaceC0517o.mo911I(interfaceC0511iMo898A))) && interfaceC0517o.mo917O(interfaceC0517o.mo962x0(interfaceC0517o.mo911I(interfaceC0511i2)));
                if (Intrinsics3.m34262b(interfaceC0511iMo898A, interfaceC0511i2) || (z9 && Intrinsics3.m34262b(interfaceC0517o.mo947p0(interfaceC0511iMo898A), interfaceC0517o.mo947p0(interfaceC0511i2)))) {
                    return interfaceC0517o.mo916N(interfaceC0517o.mo947p0(interfaceC0511i), i10);
                }
                InterfaceC0516n interfaceC0516nM429m = m429m(interfaceC0517o, interfaceC0511iMo898A, interfaceC0511i2);
                if (interfaceC0516nM429m != null) {
                    return interfaceC0516nM429m;
                }
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: n */
    public final boolean m430n(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j) {
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        InterfaceC0515m interfaceC0515mMo780c = interfaceC0517oM473j.mo780c(interfaceC0512j);
        if (interfaceC0517oM473j.mo953s0(interfaceC0515mMo780c)) {
            return interfaceC0517oM473j.mo937k(interfaceC0515mMo780c);
        }
        if (interfaceC0517oM473j.mo937k(interfaceC0517oM473j.mo780c(interfaceC0512j))) {
            return true;
        }
        abstractTypeChecker3.m474k();
        ArrayDeque<InterfaceC0512j> arrayDequeM471h = abstractTypeChecker3.m471h();
        Intrinsics3.m34264d(arrayDequeM471h);
        Set<InterfaceC0512j> setM472i = abstractTypeChecker3.m472i();
        Intrinsics3.m34264d(setM472i);
        arrayDequeM471h.push(interfaceC0512j);
        while (!arrayDequeM471h.isEmpty()) {
            if (setM472i.size() > 1000) {
                throw new IllegalStateException(("Too many supertypes for type: " + interfaceC0512j + ". Supertypes = " + _Collections.m28223u0(setM472i, null, null, null, 0, null, null, 63, null)).toString());
            }
            InterfaceC0512j interfaceC0512jPop = arrayDequeM471h.pop();
            Intrinsics3.m34264d(interfaceC0512jPop);
            if (setM472i.add(interfaceC0512jPop)) {
                AbstractTypeChecker3.c cVar = interfaceC0517oM473j.mo957u0(interfaceC0512jPop) ? AbstractTypeChecker3.c.C10836c.f381a : AbstractTypeChecker3.c.b.f380a;
                if (!(!Intrinsics3.m34262b(cVar, AbstractTypeChecker3.c.C10836c.f381a))) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC0517o interfaceC0517oM473j2 = abstractTypeChecker3.m473j();
                    Iterator<InterfaceC0511i> it = interfaceC0517oM473j2.mo903D(interfaceC0517oM473j2.mo780c(interfaceC0512jPop)).iterator();
                    while (it.hasNext()) {
                        InterfaceC0512j interfaceC0512jMo483a = cVar.mo483a(abstractTypeChecker3, it.next());
                        if (interfaceC0517oM473j.mo937k(interfaceC0517oM473j.mo780c(interfaceC0512jMo483a))) {
                            abstractTypeChecker3.m468e();
                            return true;
                        }
                        arrayDequeM471h.add(interfaceC0512jMo483a);
                    }
                }
            }
        }
        abstractTypeChecker3.m468e();
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m431o(InterfaceC0517o interfaceC0517o, InterfaceC0511i interfaceC0511i) {
        return (!interfaceC0517o.mo948q(interfaceC0517o.mo947p0(interfaceC0511i)) || interfaceC0517o.mo932g0(interfaceC0511i) || interfaceC0517o.mo930e0(interfaceC0511i) || interfaceC0517o.mo912J(interfaceC0511i) || !Intrinsics3.m34262b(interfaceC0517o.mo780c(interfaceC0517o.mo911I(interfaceC0511i)), interfaceC0517o.mo780c(interfaceC0517o.mo933h(interfaceC0511i)))) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m432p(InterfaceC0517o interfaceC0517o, InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
        InterfaceC0512j interfaceC0512jMo946p;
        InterfaceC0512j interfaceC0512jMo946p2;
        InterfaceC0507e interfaceC0507eMo901B0 = interfaceC0517o.mo901B0(interfaceC0512j);
        if (interfaceC0507eMo901B0 == null || (interfaceC0512jMo946p = interfaceC0517o.mo946p(interfaceC0507eMo901B0)) == null) {
            interfaceC0512jMo946p = interfaceC0512j;
        }
        InterfaceC0507e interfaceC0507eMo901B1 = interfaceC0517o.mo901B0(interfaceC0512j2);
        if (interfaceC0507eMo901B1 == null || (interfaceC0512jMo946p2 = interfaceC0517o.mo946p(interfaceC0507eMo901B1)) == null) {
            interfaceC0512jMo946p2 = interfaceC0512j2;
        }
        if (interfaceC0517o.mo780c(interfaceC0512jMo946p) != interfaceC0517o.mo780c(interfaceC0512jMo946p2)) {
            return false;
        }
        if (interfaceC0517o.mo930e0(interfaceC0512j) || !interfaceC0517o.mo930e0(interfaceC0512j2)) {
            return !interfaceC0517o.mo942n(interfaceC0512j) || interfaceC0517o.mo942n(interfaceC0512j2);
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m433q(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0513k capturedSubArguments, InterfaceC0512j superType) {
        boolean zM427k;
        Intrinsics3.m34267g(abstractTypeChecker3, "<this>");
        Intrinsics3.m34267g(capturedSubArguments, "capturedSubArguments");
        Intrinsics3.m34267g(superType, "superType");
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        InterfaceC0515m interfaceC0515mMo780c = interfaceC0517oM473j.mo780c(superType);
        int iMo934i0 = interfaceC0517oM473j.mo934i0(capturedSubArguments);
        int iMo919Q = interfaceC0517oM473j.mo919Q(interfaceC0515mMo780c);
        if (iMo934i0 != iMo919Q || iMo934i0 != interfaceC0517oM473j.mo941m0(superType)) {
            return false;
        }
        for (int i10 = 0; i10 < iMo919Q; i10++) {
            InterfaceC0514l interfaceC0514lMo924X = interfaceC0517oM473j.mo924X(superType, i10);
            if (!interfaceC0517oM473j.mo923W(interfaceC0514lMo924X)) {
                InterfaceC0511i interfaceC0511iMo898A = interfaceC0517oM473j.mo898A(interfaceC0514lMo924X);
                InterfaceC0514l interfaceC0514lMo956u = interfaceC0517oM473j.mo956u(capturedSubArguments, i10);
                interfaceC0517oM473j.mo902C(interfaceC0514lMo956u);
                EnumC0522t enumC0522t = EnumC0522t.INV;
                InterfaceC0511i interfaceC0511iMo898A2 = interfaceC0517oM473j.mo898A(interfaceC0514lMo956u);
                AbstractTypeChecker2 abstractTypeChecker2 = f341a;
                EnumC0522t enumC0522tM426j = abstractTypeChecker2.m426j(interfaceC0517oM473j.mo960w0(interfaceC0517oM473j.mo916N(interfaceC0515mMo780c, i10)), interfaceC0517oM473j.mo902C(interfaceC0514lMo924X));
                if (enumC0522tM426j == null) {
                    return abstractTypeChecker3.m476m();
                }
                if (enumC0522tM426j != enumC0522t || (!abstractTypeChecker2.m437v(interfaceC0517oM473j, interfaceC0511iMo898A2, interfaceC0511iMo898A, interfaceC0515mMo780c) && !abstractTypeChecker2.m437v(interfaceC0517oM473j, interfaceC0511iMo898A, interfaceC0511iMo898A2, interfaceC0515mMo780c))) {
                    if (abstractTypeChecker3.f375g > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + interfaceC0511iMo898A2).toString());
                    }
                    abstractTypeChecker3.f375g++;
                    int i11 = a.f343a[enumC0522tM426j.ordinal()];
                    if (i11 == 1) {
                        zM427k = abstractTypeChecker2.m427k(abstractTypeChecker3, interfaceC0511iMo898A2, interfaceC0511iMo898A);
                    } else if (i11 == 2) {
                        zM427k = m420t(abstractTypeChecker2, abstractTypeChecker3, interfaceC0511iMo898A2, interfaceC0511iMo898A, false, 8, null);
                    } else {
                        if (i11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM427k = m420t(abstractTypeChecker2, abstractTypeChecker3, interfaceC0511iMo898A, interfaceC0511iMo898A2, false, 8, null);
                    }
                    abstractTypeChecker3.f375g--;
                    if (!zM427k) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m434r(AbstractTypeChecker3 state, InterfaceC0511i subType, InterfaceC0511i superType) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(subType, "subType");
        Intrinsics3.m34267g(superType, "superType");
        return m420t(this, state, subType, superType, false, 8, null);
    }

    /* JADX INFO: renamed from: s */
    public final boolean m435s(AbstractTypeChecker3 state, InterfaceC0511i subType, InterfaceC0511i superType, boolean z9) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(subType, "subType");
        Intrinsics3.m34267g(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.mo469f(subType, superType)) {
            return m425i(state, subType, superType, z9);
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m436u(AbstractTypeChecker3 abstractTypeChecker3, InterfaceC0512j interfaceC0512j, InterfaceC0512j interfaceC0512j2) {
        InterfaceC0511i interfaceC0511iMo898A;
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        if (f342b) {
            if (!interfaceC0517oM473j.mo781d(interfaceC0512j) && !interfaceC0517oM473j.mo918P(interfaceC0517oM473j.mo780c(interfaceC0512j))) {
                abstractTypeChecker3.m475l(interfaceC0512j);
            }
            if (!interfaceC0517oM473j.mo781d(interfaceC0512j2)) {
                abstractTypeChecker3.m475l(interfaceC0512j2);
            }
        }
        boolean z9 = false;
        if (!AbstractTypeChecker.f333a.m394d(abstractTypeChecker3, interfaceC0512j, interfaceC0512j2)) {
            return false;
        }
        AbstractTypeChecker2 abstractTypeChecker2 = f341a;
        Boolean boolM421a = abstractTypeChecker2.m421a(abstractTypeChecker3, interfaceC0517oM473j.mo911I(interfaceC0512j), interfaceC0517oM473j.mo933h(interfaceC0512j2));
        if (boolM421a != null) {
            boolean zBooleanValue = boolM421a.booleanValue();
            AbstractTypeChecker3.m466d(abstractTypeChecker3, interfaceC0512j, interfaceC0512j2, false, 4, null);
            return zBooleanValue;
        }
        InterfaceC0515m interfaceC0515mMo780c = interfaceC0517oM473j.mo780c(interfaceC0512j2);
        boolean z10 = true;
        if ((interfaceC0517oM473j.mo940m(interfaceC0517oM473j.mo780c(interfaceC0512j), interfaceC0515mMo780c) && interfaceC0517oM473j.mo919Q(interfaceC0515mMo780c) == 0) || interfaceC0517oM473j.mo958v(interfaceC0517oM473j.mo780c(interfaceC0512j2))) {
            return true;
        }
        List<InterfaceC0512j> listM428l = abstractTypeChecker2.m428l(abstractTypeChecker3, interfaceC0512j, interfaceC0515mMo780c);
        int i10 = 10;
        ArrayList<InterfaceC0512j> arrayList = new ArrayList(Iterables2.m28635x(listM428l, 10));
        for (InterfaceC0512j interfaceC0512j3 : listM428l) {
            InterfaceC0512j interfaceC0512jMo783f = interfaceC0517oM473j.mo783f(abstractTypeChecker3.m478o(interfaceC0512j3));
            if (interfaceC0512jMo783f != null) {
                interfaceC0512j3 = interfaceC0512jMo783f;
            }
            arrayList.add(interfaceC0512j3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return f341a.m430n(abstractTypeChecker3, interfaceC0512j);
        }
        if (size == 1) {
            return f341a.m433q(abstractTypeChecker3, interfaceC0517oM473j.mo938k0((InterfaceC0512j) _Collections.m28214l0(arrayList)), interfaceC0512j2);
        }
        C0503a c0503a = new C0503a(interfaceC0517oM473j.mo919Q(interfaceC0515mMo780c));
        int iMo919Q = interfaceC0517oM473j.mo919Q(interfaceC0515mMo780c);
        int i11 = 0;
        boolean z11 = false;
        while (i11 < iMo919Q) {
            z11 = (z11 || interfaceC0517oM473j.mo960w0(interfaceC0517oM473j.mo916N(interfaceC0515mMo780c, i11)) != EnumC0522t.OUT) ? z10 : z9;
            if (!z11) {
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, i10));
                for (InterfaceC0512j interfaceC0512j4 : arrayList) {
                    InterfaceC0514l interfaceC0514lMo945o0 = interfaceC0517oM473j.mo945o0(interfaceC0512j4, i11);
                    if (interfaceC0514lMo945o0 != null) {
                        if (interfaceC0517oM473j.mo902C(interfaceC0514lMo945o0) != EnumC0522t.INV) {
                            interfaceC0514lMo945o0 = null;
                        }
                        if (interfaceC0514lMo945o0 != null && (interfaceC0511iMo898A = interfaceC0517oM473j.mo898A(interfaceC0514lMo945o0)) != null) {
                            arrayList2.add(interfaceC0511iMo898A);
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + interfaceC0512j4 + ", subType: " + interfaceC0512j + ", superType: " + interfaceC0512j2).toString());
                }
                c0503a.add(interfaceC0517oM473j.mo900B(interfaceC0517oM473j.mo922U(arrayList2)));
            }
            i11++;
            z9 = false;
            z10 = true;
            i10 = 10;
        }
        if (z11 || !f341a.m433q(abstractTypeChecker3, c0503a, interfaceC0512j2)) {
            return abstractTypeChecker3.m480q(new b(arrayList, abstractTypeChecker3, interfaceC0517oM473j, interfaceC0512j2));
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m437v(InterfaceC0517o interfaceC0517o, InterfaceC0511i interfaceC0511i, InterfaceC0511i interfaceC0511i2, InterfaceC0515m interfaceC0515m) {
        InterfaceC0516n interfaceC0516nMo943n0;
        InterfaceC0512j interfaceC0512jMo783f = interfaceC0517o.mo783f(interfaceC0511i);
        if (!(interfaceC0512jMo783f instanceof InterfaceC0506d)) {
            return false;
        }
        InterfaceC0506d interfaceC0506d = (InterfaceC0506d) interfaceC0512jMo783f;
        if (interfaceC0517o.mo926Z(interfaceC0506d) || !interfaceC0517o.mo923W(interfaceC0517o.mo964z(interfaceC0517o.mo931f0(interfaceC0506d))) || interfaceC0517o.mo906F(interfaceC0506d) != EnumC0504b.FOR_SUBTYPING) {
            return false;
        }
        InterfaceC0515m interfaceC0515mMo947p0 = interfaceC0517o.mo947p0(interfaceC0511i2);
        InterfaceC0521s interfaceC0521s = interfaceC0515mMo947p0 instanceof InterfaceC0521s ? (InterfaceC0521s) interfaceC0515mMo947p0 : null;
        return (interfaceC0521s == null || (interfaceC0516nMo943n0 = interfaceC0517o.mo943n0(interfaceC0521s)) == null || !interfaceC0517o.mo913K(interfaceC0516nMo943n0, interfaceC0515m)) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    public final List<InterfaceC0512j> m438w(AbstractTypeChecker3 abstractTypeChecker3, List<? extends InterfaceC0512j> list) {
        InterfaceC0517o interfaceC0517oM473j = abstractTypeChecker3.m473j();
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            InterfaceC0513k interfaceC0513kMo938k0 = interfaceC0517oM473j.mo938k0((InterfaceC0512j) obj);
            int iMo934i0 = interfaceC0517oM473j.mo934i0(interfaceC0513kMo938k0);
            int i10 = 0;
            while (true) {
                if (i10 >= iMo934i0) {
                    arrayList.add(obj);
                    break;
                }
                if (interfaceC0517oM473j.mo959w(interfaceC0517oM473j.mo898A(interfaceC0517oM473j.mo956u(interfaceC0513kMo938k0, i10))) != null) {
                    break;
                }
                i10++;
            }
        }
        return arrayList.isEmpty() ^ true ? arrayList : list;
    }
}
