package x1;

/** AdguardTileCoordinator.kt */
public final class b$e extends kotlin.jvm.internal.r implements t7.a {
    public final T0.i e;
    public final x1.b i;

    public b$e(T0.i item, x1.b item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        T0.i item = this.e;
        T0.i$d item2 = item.f();
        x1.b item3 = this.i;
        T0.i$d item4 = x1.b.b(item3);
        if (item2 != item4) {
            x1.b item5 = this.i;
            T0.i item6 = this.e;
            T0.i$d item7 = item6.f();
            x1.b.j(item5, item7);
            C3.n item8 = x1.b.a();
            T0.i item9 = this.e;
            T0.i$d item10 = item9.f();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Protection state changed: ");
            stringBuilder.append((Object) item10);
            String text = stringBuilder.toString();
            item8.info(text);
            x1.b item11 = this.i;
            boolean flag = x1.b.c(item11);
            if (!flag) {
                x1.b item12 = this.i;
                x1.b.i(item12);
                return;
            }
            x1.b item13 = this.i;
            x1.b.h(item13);
            return;
        }
    }
}
