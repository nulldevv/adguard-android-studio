package o1;

/** CompaniesDataProvider.kt */
public final class d$a extends kotlin.jvm.internal.r implements B6.a {
    public final o1.d e;

    public d$a(o1.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        o1.d item = this.e;
        o1.c item2 = o1.d.a(item);
        t4.b item3 = t4.b.a;
        k1.b$a item4 = k1.b.l;
        o1.d item5 = this.e;
        a3.c item6 = o1.d.b(item5);
        String text = item3.d("/preset/trackers.json");
        if (text != null) {
            Object object = item6.a(text, (a3.a) item4);
            k1.b item7 = (k1.b) object;
            return item2.b(item7);
        }
        k1.b item8 = (k1.b) null;
        return item2.b(item8);
    }
}
