package o2;

/** OutcomeDelivery.kt */
public final class c0$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;

    public c0$c(t7.a item) {
        super(1);
        this.e = item;
    }

    public final void a(kotlin.jvm.functions.Function1 deliver) {
        kotlin.jvm.internal.p.g((Object) deliver, "deliver");
        o2.o item = o2.o.a;
        m3.L item2 = item.b();
        t7.a item3 = this.e;
        o2.c0$c$a item4 = new o2.c0$c$a(item3, deliver);
        ((m3.P) item2).d((t7.a) item4);
    }

    public Object invoke(Object object) {
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object;
        this.a(function1);
        e7.E item = e7.E.a;
        return item;
    }
}
