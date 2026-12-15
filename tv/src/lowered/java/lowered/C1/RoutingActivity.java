package lowered.C1;

/** RoutingActivity.kt (C1.g) */
public final class RoutingActivity {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object threadName) throws Throwable {
        Object o0 = null;
        o0 = "threadName";
        api.kotlin.jvm.internal.Intrinsics.f(threadName, o0);
        o0 = api.C1.RoutingActivity$a.e;
        ((api.v3.RoutingActivity) self).$init(threadName, o0);
        return;
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z2.Respawner.a;
                    o1 = api.V1.ContextExtensions.a(self);
                    o0 = ((api.Z2.Respawner) o0).g(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.p2.Future) o0).c();
                case 2:
                    return;
            }
        }
    }

    /** E()V */
    public static void E(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.Z2.Respawner.a;
        o1 = api.V1.ContextExtensions.a(self);
        ((api.Z2.Respawner) o0).g(o1);
        return;
    }
}
