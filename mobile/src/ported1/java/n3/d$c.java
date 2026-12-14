package n3;

/** SimpleButler.kt */
public final class d$c extends kotlin.jvm.internal.r implements t7.a {
    public final n3.d e;
    public final kotlin.jvm.functions.Function1 i;

    public d$c(n3.d item, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = function1;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        n3.d item = this.e;
        n3.b item2 = item.d();
        boolean flag = item2.a();
        if (flag) {
            kotlin.jvm.functions.Function1 function1 = this.i;
            n3.d item3 = this.e;
            function1.invoke((Object) item3);
            return;
        }
    }
}
