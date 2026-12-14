package N2;

/** ImportViewModel.kt */
public final class b$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N2.b e;

    public b$c$a(N2.b item) {
        super(1);
        this.e = item;
    }

    public final O2.j a(O2.j state) {
        kotlin.jvm.internal.p.g((Object) state, "state");
        C3.n item = N2.b.m();
        String text = N2.c.b(state);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The dialog is shown, ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        item.info(text2);
        state.g(false);
        O2.c item2 = state.a();
        if (item2 != null) {
            O2.m item3 = state.c();
            if (item3 != null) {
                int[] array = N2.b$c$a$a.a;
                int value = ((Enum) item3).ordinal();
                int value2 = array[value];
                if (value2 == -1) {
                    C3.n item4 = N2.b.m();
                    String text3 = N2.c.b(state);
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("The pending settings result is processed, ");
                    stringBuilder2.append(text3);
                    String text4 = stringBuilder2.toString();
                    item4.info(text4);
                    return state;
                }
                if (value2 == 1) {
                    N2.b item5 = this.e;
                    O2.j item6 = N2.b.r(item5, state);
                    C3.n item7 = N2.b.m();
                    String text5 = N2.c.b(item6);
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("The pending settings result is processed, ");
                    stringBuilder3.append(text5);
                    String text6 = stringBuilder3.toString();
                    item7.info(text6);
                    return item6;
                }
                if (value2 == 2) {
                    N2.b item8 = this.e;
                    O2.j item9 = N2.b.q(item8, state);
                    C3.n item10 = N2.b.m();
                    String text7 = N2.c.b(item9);
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("The pending settings result is processed, ");
                    stringBuilder4.append(text7);
                    String text8 = stringBuilder4.toString();
                    item10.info(text8);
                    return item9;
                }
                if (value2 == 3) {
                    N2.b item11 = this.e;
                    O2.j item12 = N2.b.s(item11, state);
                    C3.n item13 = N2.b.m();
                    String text9 = N2.c.b(item12);
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("The pending settings result is processed, ");
                    stringBuilder5.append(text9);
                    String text10 = stringBuilder5.toString();
                    item13.info(text10);
                    return item12;
                }
                if (value2 != 4) {
                    e7.l item14 = new e7.l();
                    throw item14;
                }
                N2.b item15 = this.e;
                O2.j item16 = N2.b.t(item15, state);
                C3.n item17 = N2.b.m();
                String text11 = N2.c.b(item16);
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("The pending settings result is processed, ");
                stringBuilder6.append(text11);
                String text12 = stringBuilder6.toString();
                item17.info(text12);
                return item16;
            }
            if (-1 == -1) {
                C3.n item18 = N2.b.m();
                String text13 = N2.c.b(state);
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("The pending settings result is processed, ");
                stringBuilder7.append(text13);
                String text14 = stringBuilder7.toString();
                item18.info(text14);
                return state;
            }
            if (-1 == 1) {
                N2.b item19 = this.e;
                O2.j item20 = N2.b.r(item19, state);
                C3.n item21 = N2.b.m();
                String text15 = N2.c.b(item20);
                StringBuilder stringBuilder8 = new StringBuilder();
                stringBuilder8.append("The pending settings result is processed, ");
                stringBuilder8.append(text15);
                String text16 = stringBuilder8.toString();
                item21.info(text16);
                return item20;
            }
            if (-1 == 2) {
                N2.b item22 = this.e;
                O2.j item23 = N2.b.q(item22, state);
                C3.n item24 = N2.b.m();
                String text17 = N2.c.b(item23);
                StringBuilder stringBuilder9 = new StringBuilder();
                stringBuilder9.append("The pending settings result is processed, ");
                stringBuilder9.append(text17);
                String text18 = stringBuilder9.toString();
                item24.info(text18);
                return item23;
            }
            if (-1 == 3) {
                N2.b item25 = this.e;
                O2.j item26 = N2.b.s(item25, state);
                C3.n item27 = N2.b.m();
                String text19 = N2.c.b(item26);
                StringBuilder stringBuilder10 = new StringBuilder();
                stringBuilder10.append("The pending settings result is processed, ");
                stringBuilder10.append(text19);
                String text20 = stringBuilder10.toString();
                item27.info(text20);
                return item26;
            }
            if (-1 != 4) {
                e7.l item28 = new e7.l();
                throw item28;
            }
            N2.b item29 = this.e;
            O2.j item30 = N2.b.t(item29, state);
            C3.n item31 = N2.b.m();
            String text21 = N2.c.b(item30);
            StringBuilder stringBuilder11 = new StringBuilder();
            stringBuilder11.append("The pending settings result is processed, ");
            stringBuilder11.append(text21);
            String text22 = stringBuilder11.toString();
            item31.info(text22);
            return item30;
        }
        return state;
    }

    public Object invoke(Object object) {
        O2.j item = (O2.j) object;
        O2.j item2 = this.a(item);
        return item2;
    }
}
