package T8;

/** SafeCollector.kt */
public final class q$a extends kotlin.jvm.internal.n implements t7.o {
    public static final T8.q$a e;

    static {
        T8.q$a item = new T8.q$a();
        e = item;
    }

    public q$a() {
        super(3, S8.f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final Object b(S8.f item, Object object, j7.d item2) {
        return item.emit(object, item2);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        S8.f item = (S8.f) object;
        j7.d item2 = (j7.d) object3;
        return this.b(item, object2, item2);
    }
}
