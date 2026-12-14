package J;

/** HttpsFilteringManagerImpl.kt */
public final class j$z extends kotlin.jvm.internal.r implements t7.a {
    public final J.j e;
    public final java.util.List i;
    public final kotlin.jvm.functions.Function1 j;

    public j$z(J.j item, java.util.List list, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = list;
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
        java.util.List list = this.i;
        J.j item3 = this.e;
        kotlin.jvm.functions.Function1 function1 = this.j;
        J.j$z$a item4 = new J.j$z$a(list, item3, function1);
        item2.y((kotlin.jvm.functions.Function1) item4);
        J.j item5 = this.e;
        F.b item6 = J.j.c2(item5);
        item6.w();
    }
}
