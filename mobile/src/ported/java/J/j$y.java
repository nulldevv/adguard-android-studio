package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$y extends kotlin.jvm.internal.r implements t7.a {
    public final J.j e;
    public final int i;
    public final kotlin.jvm.functions.Function1 j;

    public j$y(J.j item, int value, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = value;
        this.j = function1;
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
        kotlin.jvm.functions.Function1 function1 = this.j;
        J.j$y$a item4 = new J.j$y$a(item3, value, function1);
        item2.y((kotlin.jvm.functions.Function1) item4);
        J.j item5 = this.e;
        F.b item6 = J.j.c2(item5);
        item6.w();
    }
}
