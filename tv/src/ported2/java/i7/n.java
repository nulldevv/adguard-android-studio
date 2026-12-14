package i7;

/** signatureEnhancement.kt */
public final class n extends i7.a {
    public final S6.a a;
    public final boolean b;
    public final d7.g c;
    public final a7.b d;
    public final boolean e;

    public n(S6.a item, boolean flag, d7.g containerContext, a7.b containerApplicabilityType, boolean flag2) {
        super();
        kotlin.jvm.internal.p.f((Object) containerContext, "containerContext");
        kotlin.jvm.internal.p.f((Object) containerApplicabilityType, "containerApplicabilityType");
        this.a = item;
        this.b = flag;
        this.c = containerContext;
        this.d = containerApplicabilityType;
        this.e = flag2;
    }

    public n(S6.a item, boolean flag, d7.g item2, a7.b item3, boolean flag2, int value, kotlin.jvm.internal.h item4) {
        this(item, flag, item2, item3, ((value & 16) != 0 ? false : flag2));
    }

    public boolean A(M7.i item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.G item2 = (I7.G) item;
        I7.w0 item3 = item2.M0();
        return item3 instanceof i7.g;
    }

    public boolean D(S6.c item, M7.i item2) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        boolean flag = item instanceof c7.g;
        if (!flag) {
            boolean flag2 = item instanceof e7.e;
            if (!flag2) {
                if (item2 == null) {
                    return false;
                }
                I7.G item3 = (I7.G) item2;
                boolean flag3 = O6.h.q0(item3);
                if (!flag3) {
                    return false;
                }
                a7.d item4 = this.E();
                boolean flag4 = ((a7.a) item4).m((Object) item);
                if (!flag4) {
                    return false;
                }
                d7.g item5 = this.c;
                d7.b item6 = item5.a();
                d7.c item7 = item6.q();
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
                I7.G item8 = (I7.G) item2;
                boolean flag7 = O6.h.q0(item8);
                if (!flag7) {
                    return false;
                }
                a7.d item9 = this.E();
                boolean flag8 = ((a7.a) item9).m((Object) item);
                if (!flag8) {
                    return false;
                }
                d7.g item10 = this.c;
                d7.b item11 = item10.a();
                d7.c item12 = item11.q();
                boolean flag9 = item12.c();
                if (flag9) {
                    return false;
                }
                return true;
            }
            e7.e item13 = (e7.e) item;
            boolean flag10 = item13.j();
            if (flag10) {
                return true;
            }
            a7.b item14 = this.m();
            a7.b item15 = a7.b.TYPE_PARAMETER_BOUNDS;
            if (item14 == item15) {
                return true;
            }
            if (item2 == null) {
                return false;
            }
            I7.G item16 = (I7.G) item2;
            boolean flag11 = O6.h.q0(item16);
            if (!flag11) {
                return false;
            }
            a7.d item17 = this.E();
            boolean flag12 = ((a7.a) item17).m((Object) item);
            if (!flag12) {
                return false;
            }
            d7.g item18 = this.c;
            d7.b item19 = item18.a();
            d7.c item20 = item19.q();
            boolean flag13 = item20.c();
            if (flag13) {
                return false;
            }
            return true;
        }
        c7.g item21 = (c7.g) item;
        boolean flag14 = item21.k();
        if (flag14) {
            return true;
        }
        boolean flag15 = item instanceof e7.e;
        if (!flag15) {
            if (item2 == null) {
                return false;
            }
            I7.G item22 = (I7.G) item2;
            boolean flag16 = O6.h.q0(item22);
            if (!flag16) {
                return false;
            }
            a7.d item23 = this.E();
            boolean flag17 = ((a7.a) item23).m((Object) item);
            if (!flag17) {
                return false;
            }
            d7.g item24 = this.c;
            d7.b item25 = item24.a();
            d7.c item26 = item25.q();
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
            I7.G item27 = (I7.G) item2;
            boolean flag20 = O6.h.q0(item27);
            if (!flag20) {
                return false;
            }
            a7.d item28 = this.E();
            boolean flag21 = ((a7.a) item28).m((Object) item);
            if (!flag21) {
                return false;
            }
            d7.g item29 = this.c;
            d7.b item30 = item29.a();
            d7.c item31 = item30.q();
            boolean flag22 = item31.c();
            if (flag22) {
                return false;
            }
            return true;
        }
        e7.e item32 = (e7.e) item;
        boolean flag23 = item32.j();
        if (flag23) {
            return true;
        }
        a7.b item33 = this.m();
        a7.b item34 = a7.b.TYPE_PARAMETER_BOUNDS;
        if (item33 == item34) {
            return true;
        }
        if (item2 == null) {
            return false;
        }
        I7.G item35 = (I7.G) item2;
        boolean flag24 = O6.h.q0(item35);
        if (!flag24) {
            return false;
        }
        a7.d item36 = this.E();
        boolean flag25 = ((a7.a) item36).m((Object) item);
        if (!flag25) {
            return false;
        }
        d7.g item37 = this.c;
        d7.b item38 = item37.a();
        d7.c item39 = item38.q();
        boolean flag26 = item39.c();
        if (flag26) {
            return false;
        }
        return true;
    }

    public a7.d E() {
        d7.g item = this.c;
        d7.b item2 = item.a();
        return item2.a();
    }

    public I7.G F(M7.i item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.G item2 = (I7.G) item;
        return I7.v0.a(item2);
    }

    public M7.q G() {
        J7.q item = J7.q.a;
        return item;
    }

    public boolean h(Object object, M7.i item) {
        S6.c item2 = (S6.c) object;
        return this.D(item2, item);
    }

    public a7.a i() {
        a7.d item = this.E();
        return item;
    }

    public Iterable j(M7.i item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.G item2 = (I7.G) item;
        S6.g item3 = item2.getAnnotations();
        return item3;
    }

    public Iterable l() {
        S6.a item = this.a;
        if (item == null) {
            java.util.List list = n6.q.m();
            return list;
        }
        S6.g item2 = item.getAnnotations();
        if (item2 == null) {
            java.util.List list2 = n6.q.m();
            return list2;
        }
        return item2;
    }

    public a7.b m() {
        return this.d;
    }

    public a7.y n() {
        d7.g item = this.c;
        return item.b();
    }

    public boolean o() {
        S6.a item = this.a;
        boolean flag = item instanceof R6.k0;
        if (!flag) {
            return false;
        }
        R6.k0 item2 = (R6.k0) item;
        I7.G item3 = item2.g0();
        if (item3 == null) {
            return false;
        }
        return true;
    }

    public boolean p() {
        d7.g item = this.c;
        d7.b item2 = item.a();
        d7.c item3 = item2.q();
        return item3.d();
    }

    public M7.i q(M7.i item) {
        I7.G item2 = this.F(item);
        return item2;
    }

    public q7.d s(M7.i item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.G item2 = (I7.G) item;
        R6.e item3 = I7.t0.f(item2);
        if (item3 == null) {
            return null;
        }
        q7.d item4 = u7.f.m((R6.m) item3);
        return item4;
    }

    public boolean u() {
        return this.e;
    }

    public M7.o v() {
        M7.q item = this.G();
        return item;
    }

    public boolean w(M7.i item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        I7.G item2 = (I7.G) item;
        return O6.h.d0(item2);
    }

    public boolean x() {
        return this.b;
    }

    public boolean y(M7.i item, M7.i other) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) other, "other");
        d7.g item2 = this.c;
        d7.b item3 = item2.a();
        J7.l item4 = item3.k();
        I7.G item5 = (I7.G) item;
        I7.G item6 = (I7.G) other;
        return ((J7.e) item4).b(item5, item6);
    }

    public boolean z(M7.n item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        return item instanceof e7.n;
    }
}
