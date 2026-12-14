package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$w extends kotlin.jvm.internal.r implements t7.a {
    public final J.j e;
    public final int i;

    public j$w(J.j item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        J.j item = this.e;
        F.b item2 = J.j.c2(item);
        J.j item3 = this.e;
        int value = this.i;
        J.j$w$a item4 = new J.j$w$a(item3, value);
        item2.y((kotlin.jvm.functions.Function1) item4);
        J.j item5 = this.e;
        F.b item6 = J.j.c2(item5);
        F.b$e item7 = F.b$e.HttpsFiltering;
        F.b$e[] array = new F.b$e[] {item7};
        m3.s item8 = item6.h(array);
        item8.c();
        J.j item9 = this.e;
        F.b item10 = J.j.c2(item9);
        item10.w();
    }
}
