package o2;

/** KitFailureRoute.android.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.c$a e;

    static {
        o2.c$a item = new o2.c$a();
        e = item;
    }

    public c$a() {
        super(1);
    }

    public final ThreadGroup a(ThreadGroup it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        return it.getParent();
    }

    public Object invoke(Object object) {
        ThreadGroup threadGroup = (ThreadGroup) object;
        ThreadGroup threadGroup2 = this.a(threadGroup);
        return threadGroup2;
    }
}
