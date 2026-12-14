package lowered.q;

/** q.a$b */
public final class a$b {
    /** Lq/f; */
    public Object c;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object d;
    /** Ljava/util/List; */
    public Object e;

    /** <init>(Lq/f;Lcom/adguard/android/storage/RoutingMode;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suspiciousApp";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "languageCodes";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    o0 = api.q.d.ConflictSamsungPayApplications;
                    o1 = ((api.q.f) arg1).a();
                    o2 = "]";
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "; routing mode=[";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(arg2);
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
                    ((api.java.lang.StringBuilder) o4).append$2(arg3);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    i2 = 0;
                    o2 = null;
                    ((api.q.a) self).$init(o0, o1, o2);
                    ((api.q.a$b) self).c = arg1;
                    ((api.q.a$b) self).d = arg2;
                    ((api.q.a$b) self).e = arg3;
                    return;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q.a$b) self).e;
        return o0;
    }

    /** d()Lcom/adguard/android/storage/RoutingMode; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q.a$b) self).d;
        return o0;
    }

    /** e()Lq/f; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q.a$b) self).c;
        return o0;
    }
}
