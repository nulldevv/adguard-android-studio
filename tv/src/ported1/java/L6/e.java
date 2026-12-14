package L6;

/** util.kt */
public class e extends U6.l {
    public final L6.n a;

    public e(L6.n container) {
        super();
        kotlin.jvm.internal.p.f((Object) container, "container");
        this.a = container;
    }

    public Object a(R6.y item, Object object) {
        m6.E item2 = (m6.E) object;
        L6.j item3 = this.p(item, item2);
        return item3;
    }

    public Object f(R6.V item, Object object) {
        m6.E item2 = (m6.E) object;
        L6.j item3 = this.q(item, item2);
        return item3;
    }

    public L6.j p(R6.y descriptor, m6.E data) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) data, "data");
        L6.n item = this.a;
        L6.o item2 = new L6.o(item, descriptor);
        return item2;
    }

    public L6.j q(R6.V descriptor, m6.E data) {
        kotlin.jvm.internal.p.f((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.f((Object) data, "data");
        R6.Y item = ((R6.a) descriptor).b0();
        if (item == null) {
            R6.Y item2 = ((R6.a) descriptor).h0();
            if (item2 == null) {
                int value = (0 + 0);
                boolean flag = ((R6.l0) descriptor).f0();
                if (!flag) {
                    if (value == 0) {
                        L6.n item3 = this.a;
                        L6.v item4 = new L6.v(item3, descriptor);
                        return item4;
                    }
                    if (value == 1) {
                        L6.n item5 = this.a;
                        L6.w item6 = new L6.w(item5, descriptor);
                        return item6;
                    }
                    if (value != 2) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unsupported property: ");
                        stringBuilder.append((Object) descriptor);
                        String text = stringBuilder.toString();
                        L6.F item7 = new L6.F(text);
                        throw item7;
                    }
                    L6.n item8 = this.a;
                    L6.x item9 = new L6.x(item8, descriptor);
                    return item9;
                }
                if (value == 0) {
                    L6.n item10 = this.a;
                    L6.p item11 = new L6.p(item10, descriptor);
                    return item11;
                }
                if (value == 1) {
                    L6.n item12 = this.a;
                    L6.q item13 = new L6.q(item12, descriptor);
                    return item13;
                }
                if (value != 2) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Unsupported property: ");
                    stringBuilder2.append((Object) descriptor);
                    String text2 = stringBuilder2.toString();
                    L6.F item14 = new L6.F(text2);
                    throw item14;
                }
                L6.n item15 = this.a;
                L6.r item16 = new L6.r(item15, descriptor);
                return item16;
            }
            int value2 = (0 + 1);
            boolean flag2 = ((R6.l0) descriptor).f0();
            if (!flag2) {
                if (value2 == 0) {
                    L6.n item17 = this.a;
                    L6.v item18 = new L6.v(item17, descriptor);
                    return item18;
                }
                if (value2 == 1) {
                    L6.n item19 = this.a;
                    L6.w item20 = new L6.w(item19, descriptor);
                    return item20;
                }
                if (value2 != 2) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Unsupported property: ");
                    stringBuilder3.append((Object) descriptor);
                    String text3 = stringBuilder3.toString();
                    L6.F item21 = new L6.F(text3);
                    throw item21;
                }
                L6.n item22 = this.a;
                L6.x item23 = new L6.x(item22, descriptor);
                return item23;
            }
            if (value2 == 0) {
                L6.n item24 = this.a;
                L6.p item25 = new L6.p(item24, descriptor);
                return item25;
            }
            if (value2 == 1) {
                L6.n item26 = this.a;
                L6.q item27 = new L6.q(item26, descriptor);
                return item27;
            }
            if (value2 != 2) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Unsupported property: ");
                stringBuilder4.append((Object) descriptor);
                String text4 = stringBuilder4.toString();
                L6.F item28 = new L6.F(text4);
                throw item28;
            }
            L6.n item29 = this.a;
            L6.r item30 = new L6.r(item29, descriptor);
            return item30;
        }
        R6.Y item31 = ((R6.a) descriptor).h0();
        if (item31 == null) {
            int value3 = (1 + 0);
            boolean flag3 = ((R6.l0) descriptor).f0();
            if (!flag3) {
                if (value3 == 0) {
                    L6.n item32 = this.a;
                    L6.v item33 = new L6.v(item32, descriptor);
                    return item33;
                }
                if (value3 == 1) {
                    L6.n item34 = this.a;
                    L6.w item35 = new L6.w(item34, descriptor);
                    return item35;
                }
                if (value3 != 2) {
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("Unsupported property: ");
                    stringBuilder5.append((Object) descriptor);
                    String text5 = stringBuilder5.toString();
                    L6.F item36 = new L6.F(text5);
                    throw item36;
                }
                L6.n item37 = this.a;
                L6.x item38 = new L6.x(item37, descriptor);
                return item38;
            }
            if (value3 == 0) {
                L6.n item39 = this.a;
                L6.p item40 = new L6.p(item39, descriptor);
                return item40;
            }
            if (value3 == 1) {
                L6.n item41 = this.a;
                L6.q item42 = new L6.q(item41, descriptor);
                return item42;
            }
            if (value3 != 2) {
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("Unsupported property: ");
                stringBuilder6.append((Object) descriptor);
                String text6 = stringBuilder6.toString();
                L6.F item43 = new L6.F(text6);
                throw item43;
            }
            L6.n item44 = this.a;
            L6.r item45 = new L6.r(item44, descriptor);
            return item45;
        }
        int value4 = (1 + 1);
        boolean flag4 = ((R6.l0) descriptor).f0();
        if (!flag4) {
            if (value4 == 0) {
                L6.n item46 = this.a;
                L6.v item47 = new L6.v(item46, descriptor);
                return item47;
            }
            if (value4 == 1) {
                L6.n item48 = this.a;
                L6.w item49 = new L6.w(item48, descriptor);
                return item49;
            }
            if (value4 != 2) {
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("Unsupported property: ");
                stringBuilder7.append((Object) descriptor);
                String text7 = stringBuilder7.toString();
                L6.F item50 = new L6.F(text7);
                throw item50;
            }
            L6.n item51 = this.a;
            L6.x item52 = new L6.x(item51, descriptor);
            return item52;
        }
        if (value4 == 0) {
            L6.n item53 = this.a;
            L6.p item54 = new L6.p(item53, descriptor);
            return item54;
        }
        if (value4 == 1) {
            L6.n item55 = this.a;
            L6.q item56 = new L6.q(item55, descriptor);
            return item56;
        }
        if (value4 != 2) {
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append("Unsupported property: ");
            stringBuilder8.append((Object) descriptor);
            String text8 = stringBuilder8.toString();
            L6.F item57 = new L6.F(text8);
            throw item57;
        }
        L6.n item58 = this.a;
        L6.r item59 = new L6.r(item58, descriptor);
        return item59;
    }
}
