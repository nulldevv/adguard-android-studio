package m3;

/** Commons.kt */
public final class j$a extends kotlin.jvm.internal.r implements t7.a {
    public static final m3.j$a e;

    static {
        m3.j$a item = new m3.j$a();
        e = item;
    }

    public j$a() {
        super(0);
    }

    public final P6.g a() {
        v3.d item = v3.d.a;
        Class type = m3.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.f((Object) kClass, (String) null);
        m3.N item2 = (m3.N) object;
        m3.P item3 = item2.c("butlers-scheduler", 3);
        java.util.concurrent.ExecutorService executorService = m3.u.a(item3);
        return c7.a.a((java.util.concurrent.Executor) executorService);
    }

    public Object invoke() {
        P6.g item = this.a();
        return item;
    }
}
