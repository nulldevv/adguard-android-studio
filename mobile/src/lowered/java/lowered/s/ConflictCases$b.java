package lowered.s;

/** ConflictCases.kt (s.a$b) */
public final class ConflictCases$b {
    /** Ls/f; */
    public Object suspiciousApp;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object routingMode;
    /** Ljava/util/List; */
    public Object languageCodes;

    /** <init>(Ls/f;Lcom/adguard/android/storage/RoutingMode;Ljava/util/List;)V */
    public static void initialize(Object self, Object suspiciousApp, Object routingMode, Object languageCodes) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suspiciousApp";
                    api.kotlin.jvm.internal.Intrinsics.g(suspiciousApp, o0);
                    o0 = "languageCodes";
                    api.kotlin.jvm.internal.Intrinsics.g(languageCodes, o0);
                    o0 = api.s.NotificationKey.ConflictSamsungPayApplications;
                    o1 = ((api.s.SuspiciousApp) suspiciousApp).a();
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
                    o5 = "Conflict for Samsung Pay application package name=[";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o1 = ", for language codes=";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append$2(languageCodes);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    i2 = 0;
                    o2 = null;
                    ((api.s.ConflictCases) self).$init(o0, o1, o2);
                    ((api.s.ConflictCases$b) self).suspiciousApp = suspiciousApp;
                    ((api.s.ConflictCases$b) self).routingMode = routingMode;
                    ((api.s.ConflictCases$b) self).languageCodes = languageCodes;
                    return;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object getLanguageCodes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s.ConflictCases$b) self).languageCodes;
        return o0;
    }

    /** d()Lcom/adguard/android/storage/RoutingMode; */
    public static Object getRoutingMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s.ConflictCases$b) self).routingMode;
        return o0;
    }

    /** e()Ls/f; */
    public static Object getSuspiciousApp(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s.ConflictCases$b) self).suspiciousApp;
        return o0;
    }
}
