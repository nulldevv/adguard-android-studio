package R4;

/** AbstractSwipeCallback.kt */
public final class a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function2 e;
    public final N4.e0 i;
    public final N4.I j;

    public a$a(kotlin.jvm.functions.Function2 function2, N4.e0 item, N4.I item2) {
        super(1);
        this.e = function2;
        this.i = item;
        this.j = item2;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        kotlin.jvm.functions.Function2 function2 = this.e;
        N4.e0 item = this.i;
        N4.I item2 = this.j;
        function2.invoke((Object) item, (Object) item2);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        e7.E item = e7.E.a;
        return item;
    }
}
