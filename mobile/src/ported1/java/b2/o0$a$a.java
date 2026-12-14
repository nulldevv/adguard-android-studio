package b2;

/** RelatedToWatchdogExtension.kt */
public final class o0$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;

    public o0$a$a(t7.a item) {
        super(1);
        this.e = item;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        t7.a item2 = this.e;
        b2.o0$a$a$a item3 = new b2.o0$a$a$a(item2);
        item.q((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
