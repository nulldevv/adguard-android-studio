package L2;

/** DnsServersViewModel.kt */
public final class f$q extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final L2.f i;

    public f$q(String text, L2.f item) {
        super(0);
        this.e = text;
        this.i = item;
    }

    public final L2.f$f a() {
        C3.n item = L2.f.i();
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Receive \'select dns server with address\' request with address ");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        item.info(text2);
        L2.f item2 = this.i;
        y.c item3 = L2.f.g(item2);
        String text3 = this.e;
        L2.f$f item4 = L2.f.d(item2, item3, text3);
        if (item4 == null) {
            L2.f item5 = this.i;
            y.c item6 = L2.f.g(item5);
            String text4 = this.e;
            e7.n item7 = L2.f.f(item5, item6, text4);
            if (item7 == null) {
                L2.f item8 = this.i;
                y.c item9 = L2.f.g(item8);
                String text5 = this.e;
                I3.b item10 = L2.f.e(item8, item9, text5);
                if (item10 == null) {
                    C3.n item11 = L2.f.i();
                    String text6 = this.e;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Server with address: ");
                    stringBuilder2.append(text6);
                    stringBuilder2.append(" wasn\'t selected. Server with this name not found");
                    String text7 = stringBuilder2.toString();
                    item11.info(text7);
                    L2.f$f$c item12 = L2.f$f$c.a;
                    return item12;
                }
                L2.f item13 = this.i;
                String text8 = this.e;
                item13.H(item10);
                C3.n item14 = L2.f.i();
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Server with address: ");
                stringBuilder3.append(text8);
                stringBuilder3.append(" was selected from custom servers");
                String text9 = stringBuilder3.toString();
                item14.info(text9);
                L2.f$f$a item15 = new L2.f$f$a(item10);
                return item15;
            }
            L2.f item16 = this.i;
            String text10 = this.e;
            Object object = item7.d();
            I3.b item17 = (I3.b) object;
            L2.f.o(item16, item17);
            C3.n item18 = L2.f.i();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Server with address: ");
            stringBuilder4.append(text10);
            stringBuilder4.append(" was selected from providers");
            String text11 = stringBuilder4.toString();
            item18.info(text11);
            Object object2 = item7.c();
            I3.a item19 = (I3.a) object2;
            L2.f$f$b item20 = new L2.f$f$b(item19);
            return item20;
        }
        return item4;
    }

    public Object invoke() {
        L2.f$f item = this.a();
        return item;
    }
}
