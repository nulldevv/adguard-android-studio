package o2;

/** OutcomeDelivery.kt */
public final class c0$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.z0 e;
    public final o2.A0 i;
    public final o2.h$a j;
    public final kotlin.jvm.functions.Function1 k;

    public c0$b$a(o2.z0 item, o2.A0 item2, o2.h$a item3, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = function1;
    }

    public final void a(o2.N0 result) {
        kotlin.jvm.internal.p.g((Object) result, "result");
        o2.z0 item = this.e;
        o2.l item2 = item.j();
        o2.h item3 = item2.a();
        o2.A0 item4 = this.i;
        o2.h$a item5 = this.j;
        item3.a(item4, item5);
        kotlin.jvm.functions.Function1 function1 = this.k;
        function1.invoke((Object) result);
    }

    public Object invoke(Object object) {
        o2.N0 item = (o2.N0) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
