package q2;

/** SimpleButler.kt */
public final class d$c extends kotlin.jvm.internal.r implements B6.a {
    public final q2.d e;
    public final kotlin.jvm.functions.Function1 i;

    public d$c(q2.d item, kotlin.jvm.functions.Function1 function1) {
        super(0);
        this.e = item;
        this.i = function1;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        q2.d item = this.e;
        q2.b item2 = item.d();
        boolean flag = item2.a();
        if (flag) {
            kotlin.jvm.functions.Function1 function1 = this.i;
            q2.d item3 = this.e;
            function1.invoke((Object) item3);
            return;
        }
    }
}
