package lowered.N1;

/** RoutingActivity.kt (N1.t) */
public final class RoutingActivity {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object threadName) throws Throwable {
        Object o0 = null;
        o0 = "threadName";
        api.kotlin.jvm.internal.Intrinsics.g(threadName, o0);
        o0 = api.N1.RoutingActivity$a.e;
        ((api.s4.RoutingActivity) self).$init(threadName, o0);
        return;
    }

    /** L()V */
    public static void L(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W3.Respawner.a;
                    o1 = api.G2.ContextExtensions.a(self);
                    o0 = ((api.W3.Respawner) o0).g(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.m3.Future) o0).c();
                case 2:
                    return;
            }
        }
    }

    /** M()V */
    public static void M(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.W3.Respawner.a;
        o1 = api.G2.ContextExtensions.a(self);
        ((api.W3.Respawner) o0).g(o1);
        return;
    }
}
