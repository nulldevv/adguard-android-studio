package x1;

/** AdguardTileCoordinator.kt */
public final class b$d extends kotlin.jvm.internal.r implements t7.a {
    public final x1.b e;

    public b$d(x1.b item) {
        super(0);
        this.e = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        x1.b item = this.e;
        a1.a item2 = x1.b.e(item);
        boolean flag = item2.r7();
        if (flag) {
            x1.b item3 = this.e;
            T0.g item4 = x1.b.d(item3);
            boolean flag2 = item4.z0();
            if (!flag2) {
                C3.n item5 = x1.b.a();
                item5.info("User stopping protection via tile");
                x1.b item6 = this.e;
                T0.g item7 = x1.b.d(item6);
                item7.d1();
                return;
            }
            x1.b item8 = this.e;
            x1.b.m(item8);
            return;
        }
        x1.b item9 = this.e;
        x1.b.f(item9);
    }
}
