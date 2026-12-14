package E;

/** FilteringLogManager.kt */
public final class l$g extends kotlin.jvm.internal.r implements B6.a {
    public final E.l e;

    public l$g(E.l item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        E.l item = this.e;
        p2.G item2 = E.l.X1(item);
        if (item2 == null) {
            E.l item3 = this.e;
            E.l.c2(item3);
            return;
        }
        E.l item4 = this.e;
        p2.G item5 = E.l.X1(item4);
        if (item5 == null) {
            E.l item6 = this.e;
            E.l.c2(item6);
            return;
        }
        item5.cancel();
        E.l item7 = this.e;
        E.l.c2(item7);
    }
}
