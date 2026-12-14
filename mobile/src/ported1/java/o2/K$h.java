package o2;

/** HttpsFilteredWebsitesCatalog.kt */
public final class K$h extends kotlin.jvm.internal.r implements t7.a {
    public final t7.a e;

    public K$h(t7.a item) {
        super(0);
        this.e = item;
    }

    public final o2.n0 a() {
        t7.a item = this.e;
        Object object = item.invoke();
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        boolean flag2 = (flag ^ true);
        o2.K$a item3 = new o2.K$a(flag2);
        return item3;
    }

    public Object invoke() {
        o2.n0 item = this.a();
        return item;
    }
}
