package p2;

/** Commons.kt */
public final class i$a extends kotlin.jvm.internal.r implements B6.a {
    public static final p2.i$a e;

    static {
        p2.i$a item = new p2.i$a();
        e = item;
    }

    public i$a() {
        super(0);
    }

    public final X5.g a() {
        y2.d item = y2.d.a;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.f((Object) kClass, (String) null);
        p2.M item2 = (p2.M) object;
        p2.O item3 = item2.c("butlers-scheduler", 3);
        java.util.concurrent.ExecutorService executorService = p2.t.a(item3);
        return k6.a.a((java.util.concurrent.Executor) executorService);
    }

    public Object invoke() {
        X5.g item = this.a();
        return item;
    }
}
