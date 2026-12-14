package N4;

/** AbstractRecyclerPackager.kt */
public final class a$w extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function1 e;
    public final N4.P$d i;

    public a$w(kotlin.jvm.functions.Function1 function1, N4.P$d item) {
        super(2);
        this.e = function1;
        this.i = item;
    }

    public final void a(N4.e0 item, N4.I info) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) info, "info");
        kotlin.jvm.functions.Function1 function1 = this.e;
        N4.S item2 = info.a();
        function1.invoke((Object) item2);
        N4.P$d item3 = this.i;
        int value = info.b();
        item3.v(value);
    }

    public Object invoke(Object object, Object object2) {
        N4.e0 item = (N4.e0) object;
        N4.I item2 = (N4.I) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
