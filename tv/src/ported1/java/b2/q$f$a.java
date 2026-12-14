package b2;

/** TvDialogQrLogInViewModel.kt */
public final class q$f$a extends kotlin.jvm.internal.r implements B6.a {
    public final int e;
    public final b2.q i;
    public final P1.b j;

    public q$f$a(int value, b2.q item, P1.b item2) {
        super(0);
        this.e = value;
        this.i = item;
        this.j = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        int value = this.e;
        b2.q item = this.i;
        int value2 = b2.q.b(item);
        if (value == value2) {
            F2.n item2 = b2.q.c();
            P1.b item3 = this.j;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Requesting plus state, strategy: ");
            stringBuilder.append((Object) item3);
            String text = stringBuilder.toString();
            item2.info(text);
            b2.q item4 = this.i;
            E0.a item5 = b2.q.d(item4);
            E0.a$a$b$a item6 = E0.a$a$b$a.a;
            H0.i item7 = E0.a$b.a(item5, (E0.a$a) item6, (E0.a$e) null, 2, (Object) null);
            boolean flag = item7 instanceof H0.i$t;
            if (!flag) {
                boolean flag2 = item7 instanceof H0.i$k;
                if (!flag2) {
                    boolean flag3 = item7 instanceof H0.i$d;
                    if (!flag3) {
                        boolean flag4 = item7 instanceof H0.i$i;
                        if (!flag4) {
                            boolean flag5 = item7 instanceof H0.i$b;
                            if (!flag5) {
                                boolean flag6 = item7 instanceof H0.i$c;
                                if (!flag6) {
                                    boolean flag7 = item7 instanceof H0.i$a;
                                    if (!flag7) {
                                        boolean flag8 = item7 instanceof H0.i$j;
                                        if (flag8) {
                                            F2.n item8 = b2.q.c();
                                            item8.info("Reschedule requesting plus state again, it is still free");
                                            b2.q item9 = this.i;
                                            P1.b item10 = this.j;
                                            b2.q.g(item9, item10);
                                            return;
                                        }
                                        boolean flag9 = item7 instanceof H0.i$s;
                                        if (!flag9) {
                                            boolean flag10 = item7 instanceof H0.i$f;
                                            if (!flag10) {
                                                boolean flag11 = item7 instanceof H0.i$e;
                                                if (!flag11) {
                                                    boolean flag12 = item7 instanceof H0.i$n;
                                                    if (!flag12) {
                                                        boolean flag13 = item7 instanceof H0.i$o;
                                                        if (!flag13) {
                                                            boolean flag14 = item7 instanceof H0.i$p;
                                                            if (!flag14) {
                                                                F2.n item11 = b2.q.c();
                                                                item11.info("Reschedule requesting plus state again, it is still free");
                                                                b2.q item12 = this.i;
                                                                P1.b item13 = this.j;
                                                                b2.q.g(item12, item13);
                                                                return;
                                                            }
                                                            b2.q item14 = this.i;
                                                            P1.b item15 = this.j;
                                                            b2.q.f(item14, item7, item15);
                                                            return;
                                                        }
                                                        b2.q item16 = this.i;
                                                        P1.b item17 = this.j;
                                                        b2.q.f(item16, item7, item17);
                                                        return;
                                                    }
                                                    b2.q item18 = this.i;
                                                    P1.b item19 = this.j;
                                                    b2.q.f(item18, item7, item19);
                                                    return;
                                                }
                                                b2.q item20 = this.i;
                                                P1.b item21 = this.j;
                                                b2.q.f(item20, item7, item21);
                                                return;
                                            }
                                            P1.b item22 = this.j;
                                            int[] array = b2.q$f$a$a.a;
                                            int value3 = ((Enum) item22).ordinal();
                                            int value4 = array[value3];
                                            if (value4 == 2) {
                                                b2.q item23 = this.i;
                                                P1.b item24 = this.j;
                                                b2.q.f(item23, item7, item24);
                                                return;
                                            }
                                            F2.n item25 = b2.q.c();
                                            item25.info("Reschedule requesting plus state again, it is still free");
                                            b2.q item26 = this.i;
                                            P1.b item27 = this.j;
                                            b2.q.g(item26, item27);
                                            return;
                                        }
                                        P1.b item28 = this.j;
                                        int[] array2 = b2.q$f$a$a.a;
                                        int value5 = ((Enum) item28).ordinal();
                                        int value6 = array2[value5];
                                        if (value6 == 2) {
                                            b2.q item29 = this.i;
                                            P1.b item30 = this.j;
                                            b2.q.f(item29, item7, item30);
                                            return;
                                        }
                                        F2.n item31 = b2.q.c();
                                        item31.info("Reschedule requesting plus state again, it is still free");
                                        b2.q item32 = this.i;
                                        P1.b item33 = this.j;
                                        b2.q.g(item32, item33);
                                        return;
                                    }
                                    F2.n item34 = b2.q.c();
                                    item34.info("Reschedule requesting plus state again, it is still free");
                                    b2.q item35 = this.i;
                                    P1.b item36 = this.j;
                                    b2.q.g(item35, item36);
                                    return;
                                }
                                F2.n item37 = b2.q.c();
                                item37.info("Reschedule requesting plus state again, it is still free");
                                b2.q item38 = this.i;
                                P1.b item39 = this.j;
                                b2.q.g(item38, item39);
                                return;
                            }
                            F2.n item40 = b2.q.c();
                            item40.info("Reschedule requesting plus state again, it is still free");
                            b2.q item41 = this.i;
                            P1.b item42 = this.j;
                            b2.q.g(item41, item42);
                            return;
                        }
                        F2.n item43 = b2.q.c();
                        item43.info("Reschedule requesting plus state again, it is still free");
                        b2.q item44 = this.i;
                        P1.b item45 = this.j;
                        b2.q.g(item44, item45);
                        return;
                    }
                    F2.n item46 = b2.q.c();
                    item46.info("Reschedule requesting plus state again, it is still free");
                    b2.q item47 = this.i;
                    P1.b item48 = this.j;
                    b2.q.g(item47, item48);
                    return;
                }
                F2.n item49 = b2.q.c();
                item49.info("Reschedule requesting plus state again, it is still free");
                b2.q item50 = this.i;
                P1.b item51 = this.j;
                b2.q.g(item50, item51);
                return;
            }
            F2.n item52 = b2.q.c();
            item52.info("Reschedule requesting plus state again, it is still free");
            b2.q item53 = this.i;
            P1.b item54 = this.j;
            b2.q.g(item53, item54);
            return;
        }
    }
}
