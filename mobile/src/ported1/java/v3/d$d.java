package v3;

/** DI.kt */
public final class d$d extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final v3.e i;
    public final boolean j;

    public d$d(String text, v3.e item, boolean flag) {
        super(0);
        this.e = text;
        this.i = item;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        v3.d item = v3.d.a;
        String text = this.e;
        v3.l item2 = v3.d.a(item, text);
        v3.e item3 = this.i;
        java.util.HashMap hashMap = item3.d();
        boolean flag = this.j;
        item2.h(hashMap, flag);
    }
}
