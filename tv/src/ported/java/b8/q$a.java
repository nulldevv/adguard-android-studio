package b8;

/** SafeCollector.kt */
public final class q$a extends kotlin.jvm.internal.n implements B6.o {
    public static final b8.q$a e;

    static {
        b8.q$a item = new b8.q$a();
        e = item;
    }

    public q$a() {
        super(3, a8.f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        a8.f item = (a8.f) object;
        r6.d item2 = (r6.d) object3;
        return this.t(item, object2, item2);
    }

    public final Object t(a8.f item, Object object, r6.d item2) {
        return item.emit(object, item2);
    }
}
