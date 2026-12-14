package a8;

/** signatureEnhancement.kt */
public final class n extends a8.a {
    public final K7.a a;
    public final boolean b;
    public final V7.g c;
    public final S7.b d;
    public final boolean e;

    public n(K7.a item, boolean flag, V7.g containerContext, S7.b containerApplicabilityType, boolean flag2) {
        super();
        kotlin.jvm.internal.p.g((Object) containerContext, "containerContext");
        kotlin.jvm.internal.p.g((Object) containerApplicabilityType, "containerApplicabilityType");
        this.a = item;
        this.b = flag;
        this.c = containerContext;
        this.d = containerApplicabilityType;
        this.e = flag2;
    }

    public n(K7.a item, boolean flag, V7.g item2, S7.b item3, boolean flag2, int value, kotlin.jvm.internal.h item4) {
        this(item, flag, item2, item3, ((value & 16) != 0 ? false : flag2));
    }

    public boolean A(E8.i item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.G item2 = (A8.G) item;
        A8.w0 item3 = item2.M0();
        return item3 instanceof a8.g;
    }

    public boolean D(K7.c item, E8.i item2) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        boolean flag = item instanceof U7.g;
        if (!flag) {
            boolean flag2 = item instanceof W7.e;
            if (!flag2) {
                if (item2 == null) {
                    return false;
                }
                A8.G item3 = (A8.G) item2;
                boolean flag3 = G7.h.q0(item3);
                if (!flag3) {
                    return false;
                }
                S7.d item4 = this.E();
                boolean flag4 = ((S7.a) item4).m((Object) item);
                if (!flag4) {
                    return false;
                }
                V7.g item5 = this.c;
                V7.b item6 = item5.a();
                V7.c item7 = item6.q();
                boolean flag5 = item7.c();
                if (flag5) {
                    return false;
                }
                return true;
            }
            boolean flag6 = this.p();
            if (flag6) {
                if (item2 == null) {
                    return false;
                }
                A8.G item8 = (A8.G) item2;
                boolean flag7 = G7.h.q0(item8);
                if (!flag7) {
                    return false;
                }
                S7.d item9 = this.E();
                boolean flag8 = ((S7.a) item9).m((Object) item);
                if (!flag8) {
                    return false;
                }
                V7.g item10 = this.c;
                V7.b item11 = item10.a();
                V7.c item12 = item11.q();
                boolean flag9 = item12.c();
                if (flag9) {
                    return false;
                }
                return true;
            }
            W7.e item13 = (W7.e) item;
            boolean flag10 = item13.j();
            if (flag10) {
                return true;
            }
            S7.b item14 = this.m();
            S7.b item15 = S7.b.TYPE_PARAMETER_BOUNDS;
            if (item14 == item15) {
                return true;
            }
            if (item2 == null) {
                return false;
            }
            A8.G item16 = (A8.G) item2;
            boolean flag11 = G7.h.q0(item16);
            if (!flag11) {
                return false;
            }
            S7.d item17 = this.E();
            boolean flag12 = ((S7.a) item17).m((Object) item);
            if (!flag12) {
                return false;
            }
            V7.g item18 = this.c;
            V7.b item19 = item18.a();
            V7.c item20 = item19.q();
            boolean flag13 = item20.c();
            if (flag13) {
                return false;
            }
            return true;
        }
        U7.g item21 = (U7.g) item;
        boolean flag14 = item21.k();
        if (flag14) {
            return true;
        }
        boolean flag15 = item instanceof W7.e;
        if (!flag15) {
            if (item2 == null) {
                return false;
            }
            A8.G item22 = (A8.G) item2;
            boolean flag16 = G7.h.q0(item22);
            if (!flag16) {
                return false;
            }
            S7.d item23 = this.E();
            boolean flag17 = ((S7.a) item23).m((Object) item);
            if (!flag17) {
                return false;
            }
            V7.g item24 = this.c;
            V7.b item25 = item24.a();
            V7.c item26 = item25.q();
            boolean flag18 = item26.c();
            if (flag18) {
                return false;
            }
            return true;
        }
        boolean flag19 = this.p();
        if (flag19) {
            if (item2 == null) {
                return false;
            }
            A8.G item27 = (A8.G) item2;
            boolean flag20 = G7.h.q0(item27);
            if (!flag20) {
                return false;
            }
            S7.d item28 = this.E();
            boolean flag21 = ((S7.a) item28).m((Object) item);
            if (!flag21) {
                return false;
            }
            V7.g item29 = this.c;
            V7.b item30 = item29.a();
            V7.c item31 = item30.q();
            boolean flag22 = item31.c();
            if (flag22) {
                return false;
            }
            return true;
        }
        W7.e item32 = (W7.e) item;
        boolean flag23 = item32.j();
        if (flag23) {
            return true;
        }
        S7.b item33 = this.m();
        S7.b item34 = S7.b.TYPE_PARAMETER_BOUNDS;
        if (item33 == item34) {
            return true;
        }
        if (item2 == null) {
            return false;
        }
        A8.G item35 = (A8.G) item2;
        boolean flag24 = G7.h.q0(item35);
        if (!flag24) {
            return false;
        }
        S7.d item36 = this.E();
        boolean flag25 = ((S7.a) item36).m((Object) item);
        if (!flag25) {
            return false;
        }
        V7.g item37 = this.c;
        V7.b item38 = item37.a();
        V7.c item39 = item38.q();
        boolean flag26 = item39.c();
        if (flag26) {
            return false;
        }
        return true;
    }

    public S7.d E() {
        V7.g item = this.c;
        V7.b item2 = item.a();
        return item2.a();
    }

    public A8.G F(E8.i item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.G item2 = (A8.G) item;
        return A8.v0.a(item2);
    }

    public E8.q G() {
        B8.q item = B8.q.a;
        return item;
    }

    public boolean h(Object object, E8.i item) {
        K7.c item2 = (K7.c) object;
        return this.D(item2, item);
    }

    public S7.a i() {
        S7.d item = this.E();
        return item;
    }

    public Iterable j(E8.i item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.G item2 = (A8.G) item;
        K7.g item3 = item2.getAnnotations();
        return item3;
    }

    public Iterable l() {
        K7.a item = this.a;
        if (item == null) {
            java.util.List list = f7.q.m();
            return list;
        }
        K7.g item2 = item.getAnnotations();
        if (item2 == null) {
            java.util.List list2 = f7.q.m();
            return list2;
        }
        return item2;
    }

    public S7.b m() {
        return this.d;
    }

    public S7.y n() {
        V7.g item = this.c;
        return item.b();
    }

    public boolean o() {
        K7.a item = this.a;
        boolean flag = item instanceof J7.k0;
        if (!flag) {
            return false;
        }
        J7.k0 item2 = (J7.k0) item;
        A8.G item3 = item2.d0();
        if (item3 == null) {
            return false;
        }
        return true;
    }

    public boolean p() {
        V7.g item = this.c;
        V7.b item2 = item.a();
        V7.c item3 = item2.q();
        return item3.d();
    }

    public E8.i q(E8.i item) {
        A8.G item2 = this.F(item);
        return item2;
    }

    public i8.d s(E8.i item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.G item2 = (A8.G) item;
        J7.e item3 = A8.t0.f(item2);
        if (item3 == null) {
            return null;
        }
        i8.d item4 = m8.f.m((J7.m) item3);
        return item4;
    }

    public boolean u() {
        return this.e;
    }

    public E8.o v() {
        E8.q item = this.G();
        return item;
    }

    public boolean w(E8.i item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        A8.G item2 = (A8.G) item;
        return G7.h.d0(item2);
    }

    public boolean x() {
        return this.b;
    }

    public boolean y(E8.i item, E8.i other) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) other, "other");
        V7.g item2 = this.c;
        V7.b item3 = item2.a();
        B8.l item4 = item3.k();
        A8.G item5 = (A8.G) item;
        A8.G item6 = (A8.G) other;
        return ((B8.e) item4).c(item5, item6);
    }

    public boolean z(E8.n item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        return item instanceof W7.n;
    }
}
