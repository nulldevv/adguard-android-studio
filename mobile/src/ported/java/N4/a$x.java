package N4;

/** AbstractRecyclerPackager.kt */
public final class a$x extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N4.P$d e;
    public final kotlin.jvm.functions.Function1 i;

    public a$x(N4.P$d item, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = function1;
    }

    public final N4.I a(N4.e0 holder) {
        kotlin.jvm.internal.p.g((Object) holder, "holder");
        N4.P$d item = this.e;
        N4.e0$a item2 = holder.b();
        N4.I item3 = item.u(item2);
        if (item3 == null) {
            return null;
        }
        kotlin.jvm.functions.Function1 function1 = this.i;
        if (function1 == null) {
            return item3;
        }
        N4.S item4 = item3.a();
        function1.invoke((Object) item4);
        return item3;
    }

    public Object invoke(Object object) {
        N4.e0 item = (N4.e0) object;
        N4.I item2 = this.a(item);
        return item2;
    }
}
