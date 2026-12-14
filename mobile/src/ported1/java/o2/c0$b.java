package o2;

/** OutcomeDelivery.kt */
public final class c0$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.N0 e;
    public final o2.z0 i;
    public final o2.A0 j;
    public final o2.h$a k;

    public c0$b(o2.N0 item, o2.z0 item2, o2.A0 item3, o2.h$a item4) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = item4;
    }

    public final void a(kotlin.jvm.functions.Function1 deliver) {
        kotlin.jvm.internal.p.g((Object) deliver, "deliver");
        o2.N0 item = this.e;
        o2.N0$d item2 = (o2.N0$d) item;
        kotlin.jvm.functions.Function1 function1 = item2.a();
        o2.z0 item3 = this.i;
        o2.A0 item4 = this.j;
        o2.h$a item5 = this.k;
        o2.c0$b$a item6 = new o2.c0$b$a(item3, item4, item5, deliver);
        function1.invoke((Object) item6);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        this.a(function1);
        e7.E item = e7.E.a;
        return item;
    }
}
