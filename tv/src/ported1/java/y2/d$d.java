package y2;

/** DI.kt */
public final class d$d extends kotlin.jvm.internal.r implements B6.a {
    public final String e;
    public final y2.e i;
    public final boolean j;

    public d$d(String text, y2.e item, boolean flag) {
        super(0);
        this.e = text;
        this.i = item;
        this.j = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        y2.d item = y2.d.a;
        String text = this.e;
        y2.l item2 = y2.d.a(item, text);
        y2.e item3 = this.i;
        java.util.HashMap hashMap = item3.c();
        boolean flag = this.j;
        item2.h(hashMap, flag);
    }
}
