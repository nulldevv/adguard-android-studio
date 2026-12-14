package z1;

/** CompaniesDataProvider.kt */
public final class d$a extends kotlin.jvm.internal.r implements t7.a {
    public final z1.d e;

    public d$a(z1.d item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        z1.d item = this.e;
        z1.c item2 = z1.d.a(item);
        x5.b item3 = x5.b.a;
        t1.b$a item4 = t1.b.l;
        z1.d item5 = this.e;
        X3.c item6 = z1.d.b(item5);
        String text = item3.d("/preset/trackers.json");
        if (text != null) {
            Object object = item6.b(text, (X3.a) item4);
            t1.b item7 = (t1.b) object;
            return item2.b(item7);
        }
        t1.b item8 = (t1.b) null;
        return item2.b(item8);
    }
}
