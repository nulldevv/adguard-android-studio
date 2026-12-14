package D7;

/** util.kt */
public class e extends M7.l {
    public final D7.n a;

    public e(D7.n container) {
        super();
        kotlin.jvm.internal.p.g((Object) container, "container");
        this.a = container;
    }

    public Object h(J7.V item, Object object) {
        e7.E item2 = (e7.E) object;
        D7.j item3 = this.q(item, item2);
        return item3;
    }

    public Object l(J7.y item, Object object) {
        e7.E item2 = (e7.E) object;
        D7.j item3 = this.p(item, item2);
        return item3;
    }

    public D7.j p(J7.y descriptor, e7.E data) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) data, "data");
        D7.n item = this.a;
        D7.o item2 = new D7.o(item, descriptor);
        return item2;
    }

    public D7.j q(J7.V descriptor, e7.E data) {
        kotlin.jvm.internal.p.g((Object) descriptor, "descriptor");
        kotlin.jvm.internal.p.g((Object) data, "data");
        J7.Y item = ((J7.a) descriptor).Z();
        if (item == null) {
            J7.Y item2 = ((J7.a) descriptor).e0();
            if (item2 == null) {
                int value = (0 + 0);
                boolean flag = ((J7.l0) descriptor).c0();
                if (!flag) {
                    if (value == 0) {
                        D7.n item3 = this.a;
                        D7.v item4 = new D7.v(item3, descriptor);
                        return item4;
                    }
                    if (value == 1) {
                        D7.n item5 = this.a;
                        D7.w item6 = new D7.w(item5, descriptor);
                        return item6;
                    }
                    if (value != 2) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unsupported property: ");
                        stringBuilder.append((Object) descriptor);
                        String text = stringBuilder.toString();
                        D7.F item7 = new D7.F(text);
                        throw item7;
                    }
                    D7.n item8 = this.a;
                    D7.x item9 = new D7.x(item8, descriptor);
                    return item9;
                }
                if (value == 0) {
                    D7.n item10 = this.a;
                    D7.p item11 = new D7.p(item10, descriptor);
                    return item11;
                }
                if (value == 1) {
                    D7.n item12 = this.a;
                    D7.q item13 = new D7.q(item12, descriptor);
                    return item13;
                }
                if (value != 2) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Unsupported property: ");
                    stringBuilder2.append((Object) descriptor);
                    String text2 = stringBuilder2.toString();
                    D7.F item14 = new D7.F(text2);
                    throw item14;
                }
                D7.n item15 = this.a;
                D7.r item16 = new D7.r(item15, descriptor);
                return item16;
            }
            int value2 = (0 + 1);
            boolean flag2 = ((J7.l0) descriptor).c0();
            if (!flag2) {
                if (value2 == 0) {
                    D7.n item17 = this.a;
                    D7.v item18 = new D7.v(item17, descriptor);
                    return item18;
                }
                if (value2 == 1) {
                    D7.n item19 = this.a;
                    D7.w item20 = new D7.w(item19, descriptor);
                    return item20;
                }
                if (value2 != 2) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("Unsupported property: ");
                    stringBuilder3.append((Object) descriptor);
                    String text3 = stringBuilder3.toString();
                    D7.F item21 = new D7.F(text3);
                    throw item21;
                }
                D7.n item22 = this.a;
                D7.x item23 = new D7.x(item22, descriptor);
                return item23;
            }
            if (value2 == 0) {
                D7.n item24 = this.a;
                D7.p item25 = new D7.p(item24, descriptor);
                return item25;
            }
            if (value2 == 1) {
                D7.n item26 = this.a;
                D7.q item27 = new D7.q(item26, descriptor);
                return item27;
            }
            if (value2 != 2) {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Unsupported property: ");
                stringBuilder4.append((Object) descriptor);
                String text4 = stringBuilder4.toString();
                D7.F item28 = new D7.F(text4);
                throw item28;
            }
            D7.n item29 = this.a;
            D7.r item30 = new D7.r(item29, descriptor);
            return item30;
        }
        J7.Y item31 = ((J7.a) descriptor).e0();
        if (item31 == null) {
            int value3 = (1 + 0);
            boolean flag3 = ((J7.l0) descriptor).c0();
            if (!flag3) {
                if (value3 == 0) {
                    D7.n item32 = this.a;
                    D7.v item33 = new D7.v(item32, descriptor);
                    return item33;
                }
                if (value3 == 1) {
                    D7.n item34 = this.a;
                    D7.w item35 = new D7.w(item34, descriptor);
                    return item35;
                }
                if (value3 != 2) {
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("Unsupported property: ");
                    stringBuilder5.append((Object) descriptor);
                    String text5 = stringBuilder5.toString();
                    D7.F item36 = new D7.F(text5);
                    throw item36;
                }
                D7.n item37 = this.a;
                D7.x item38 = new D7.x(item37, descriptor);
                return item38;
            }
            if (value3 == 0) {
                D7.n item39 = this.a;
                D7.p item40 = new D7.p(item39, descriptor);
                return item40;
            }
            if (value3 == 1) {
                D7.n item41 = this.a;
                D7.q item42 = new D7.q(item41, descriptor);
                return item42;
            }
            if (value3 != 2) {
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("Unsupported property: ");
                stringBuilder6.append((Object) descriptor);
                String text6 = stringBuilder6.toString();
                D7.F item43 = new D7.F(text6);
                throw item43;
            }
            D7.n item44 = this.a;
            D7.r item45 = new D7.r(item44, descriptor);
            return item45;
        }
        int value4 = (1 + 1);
        boolean flag4 = ((J7.l0) descriptor).c0();
        if (!flag4) {
            if (value4 == 0) {
                D7.n item46 = this.a;
                D7.v item47 = new D7.v(item46, descriptor);
                return item47;
            }
            if (value4 == 1) {
                D7.n item48 = this.a;
                D7.w item49 = new D7.w(item48, descriptor);
                return item49;
            }
            if (value4 != 2) {
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("Unsupported property: ");
                stringBuilder7.append((Object) descriptor);
                String text7 = stringBuilder7.toString();
                D7.F item50 = new D7.F(text7);
                throw item50;
            }
            D7.n item51 = this.a;
            D7.x item52 = new D7.x(item51, descriptor);
            return item52;
        }
        if (value4 == 0) {
            D7.n item53 = this.a;
            D7.p item54 = new D7.p(item53, descriptor);
            return item54;
        }
        if (value4 == 1) {
            D7.n item55 = this.a;
            D7.q item56 = new D7.q(item55, descriptor);
            return item56;
        }
        if (value4 != 2) {
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append("Unsupported property: ");
            stringBuilder8.append((Object) descriptor);
            String text8 = stringBuilder8.toString();
            D7.F item57 = new D7.F(text8);
            throw item57;
        }
        D7.n item58 = this.a;
        D7.r item59 = new D7.r(item58, descriptor);
        return item59;
    }
}
