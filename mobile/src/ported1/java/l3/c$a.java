package l3;

/** KitFailureRoute.android.kt */
public final class c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final l3.c$a e;

    static {
        l3.c$a item = new l3.c$a();
        e = item;
    }

    public c$a() {
        super(1);
    }

    public final ThreadGroup a(ThreadGroup it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        return it.getParent();
    }

    public Object invoke(Object object) {
        ThreadGroup threadGroup = (ThreadGroup) object;
        ThreadGroup threadGroup2 = this.a(threadGroup);
        return threadGroup2;
    }
}
