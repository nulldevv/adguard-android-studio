package I2;

/** ExtensionEditorViewModel.kt */
public final class v$m extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final I2.v$e i;
    public final I2.v j;

    public v$m(String text, I2.v$e item, I2.v item2) {
        super(0);
        this.e = text;
        this.i = item;
        this.j = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = I2.v.r();
        String text = this.e;
        I2.v$e item2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Providing configuration for ");
        stringBuilder.append(text);
        stringBuilder.append(", ");
        stringBuilder.append((Object) item2);
        String text2 = stringBuilder.toString();
        item.info(text2);
        String text3 = this.e;
        if (text3 == null) {
            I2.v$d$a item3 = I2.v$d$a.a;
            I2.v item4 = this.j;
            String text4 = I2.v.n(item4);
            boolean flag = N8.o.y((CharSequence) text4);
            if (flag) {
                I2.v item5 = this.j;
                I2.v$e item6 = this.i;
                String text5 = I2.v.p(item5, (I2.v$d) item3, item6);
                I2.v.w(item5, text5);
                I2.v item7 = this.j;
                String text6 = I2.v.q(item7);
                I2.v.v(item7, text6);
                I2.v item8 = this.j;
                f5.a item9 = I2.v.s(item8);
                I2.v$e item10 = this.i;
                I2.v item11 = this.j;
                I2.v$m$a item12 = new I2.v$m$a((I2.v$d) item3, item10, item11);
                item9.a((kotlin.jvm.functions.Function1) item12);
                return;
            }
            I2.v item13 = this.j;
            String text7 = I2.v.q(item13);
            boolean flag2 = N8.o.y((CharSequence) text7);
            if (!flag2) {
                I2.v item14 = this.j;
                f5.a item15 = I2.v.s(item14);
                I2.v$e item16 = this.i;
                I2.v item17 = this.j;
                I2.v$m$a item18 = new I2.v$m$a((I2.v$d) item3, item16, item17);
                item15.a((kotlin.jvm.functions.Function1) item18);
                return;
            }
            I2.v item19 = this.j;
            I2.v$e item20 = this.i;
            String text8 = I2.v.p(item19, (I2.v$d) item3, item20);
            I2.v.w(item19, text8);
            I2.v item21 = this.j;
            String text9 = I2.v.q(item21);
            I2.v.v(item21, text9);
            I2.v item22 = this.j;
            f5.a item23 = I2.v.s(item22);
            I2.v$e item24 = this.i;
            I2.v item25 = this.j;
            I2.v$m$a item26 = new I2.v$m$a((I2.v$d) item3, item24, item25);
            item23.a((kotlin.jvm.functions.Function1) item26);
            return;
        }
        I2.v$d$b item27 = new I2.v$d$b(text3);
        I2.v item28 = this.j;
        String text10 = I2.v.n(item28);
        boolean flag3 = N8.o.y((CharSequence) text10);
        if (flag3) {
            I2.v item29 = this.j;
            I2.v$e item30 = this.i;
            String text11 = I2.v.p(item29, (I2.v$d) item27, item30);
            I2.v.w(item29, text11);
            I2.v item31 = this.j;
            String text12 = I2.v.q(item31);
            I2.v.v(item31, text12);
            I2.v item32 = this.j;
            f5.a item33 = I2.v.s(item32);
            I2.v$e item34 = this.i;
            I2.v item35 = this.j;
            I2.v$m$a item36 = new I2.v$m$a((I2.v$d) item27, item34, item35);
            item33.a((kotlin.jvm.functions.Function1) item36);
            return;
        }
        I2.v item37 = this.j;
        String text13 = I2.v.q(item37);
        boolean flag4 = N8.o.y((CharSequence) text13);
        if (!flag4) {
            I2.v item38 = this.j;
            f5.a item39 = I2.v.s(item38);
            I2.v$e item40 = this.i;
            I2.v item41 = this.j;
            I2.v$m$a item42 = new I2.v$m$a((I2.v$d) item27, item40, item41);
            item39.a((kotlin.jvm.functions.Function1) item42);
            return;
        }
        I2.v item43 = this.j;
        I2.v$e item44 = this.i;
        String text14 = I2.v.p(item43, (I2.v$d) item27, item44);
        I2.v.w(item43, text14);
        I2.v item45 = this.j;
        String text15 = I2.v.q(item45);
        I2.v.v(item45, text15);
        I2.v item46 = this.j;
        f5.a item47 = I2.v.s(item46);
        I2.v$e item48 = this.i;
        I2.v item49 = this.j;
        I2.v$m$a item50 = new I2.v$m$a((I2.v$d) item27, item48, item49);
        item47.a((kotlin.jvm.functions.Function1) item50);
    }
}
