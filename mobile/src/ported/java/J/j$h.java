package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$h extends kotlin.jvm.internal.r implements t7.a {
    public final Y.a e;
    public final J.j i;

    public j$h(Y.a item, J.j item2) {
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
        Y.a item = this.e;
        java.util.Map map = item.p();
        J.j item2 = this.i;
        if (map == null) {
            return;
        }
        java.util.Map map2 = f7.L.w(map);
        F.b item3 = J.j.c2(item2);
        J.j$h$a item4 = new J.j$h$a(item2, map2);
        item3.y((kotlin.jvm.functions.Function1) item4);
    }
}
