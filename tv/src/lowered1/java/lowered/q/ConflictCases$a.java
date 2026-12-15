package lowered.q;

/** ConflictCases.kt (q.a$a) */
public final class ConflictCases$a {
    /** Lq/f; */
    public Object suspiciousApp;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object routingMode;

    /** <init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;)V */
    public static void initialize(Object self, Object suspiciousApp, Object routingMode) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suspiciousApp";
                    api.kotlin.jvm.internal.Intrinsics.f(suspiciousApp, o0);
                    o0 = api.q.NotificationKey.ConflictApplications;
                    o1 = ((api.q.SuspiciousApp) suspiciousApp).a();
                    o2 = "]";
                    if (routingMode == null) { block = 2; continue; }
                case 1:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "; routing mode=[";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(routingMode);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    if (o3 != null) { block = 3; continue; }
                case 2:
                    o3 = "";
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Conflict for application package name=[";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    i2 = 0;
                    o2 = null;
                    ((api.q.ConflictCases) self).$init(o0, o1, o2);
                    ((api.q.ConflictCases$a) self).suspiciousApp = suspiciousApp;
                    ((api.q.ConflictCases$a) self).routingMode = routingMode;
                    return;
            }
        }
    }

    /** c()Lcom/adguard/android/storage/RoutingMode; */
    public static Object getRoutingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q.ConflictCases$a) self).routingMode;
        return o0;
    }

    /** d()Lq/f; */
    public static Object getSuspiciousApp(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q.ConflictCases$a) self).suspiciousApp;
        return o0;
    }
}
