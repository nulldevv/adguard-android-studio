package lowered.r3;

/** Subject.kt (r3.b) */
public final class Subject {
    /** Ljava/util/HashMap; */
    public Object subscriptionsWithActions;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.r3.Subject) self).subscriptionsWithActions = o0;
        return;
    }

    /** a(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void a(Object self, Object dataType, Object data) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dataType";
                    api.kotlin.jvm.internal.Intrinsics.g(dataType, o0);
                    o0 = ((api.r3.Subject) self).subscriptionsWithActions;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function2.class);
                    ((api.kotlin.jvm.functions.Function2) o1).invoke(dataType, data);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V */
    public static void b(Object self, Object dataType, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "dataType";
        api.kotlin.jvm.internal.Intrinsics.g(dataType, o0);
        dataType = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, dataType);
        return;
    }

    /** c(Lq3/b;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lp3/a; */
    public static Object c(Object self, Object scheduler, Object dataType, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "scheduler";
        api.kotlin.jvm.internal.Intrinsics.g(scheduler, o0);
        o0 = "dataType";
        api.kotlin.jvm.internal.Intrinsics.g(dataType, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = api.p3.Subscription.$allocate();
        o1 = api.java.lang.String.valueOf(dataType);
        ((api.p3.Subscription) o0).$init(o1);
        o1 = api.r3.Subject$a.$allocate();
        ((api.r3.Subject$a) o1).$init(scheduler, arg3);
        scheduler = ((api.r3.Subject) self).subscriptionsWithActions;
        ((api.java.util.Map) scheduler).put(o0, o1);
        ((api.r3.Subject) self).b(dataType, o1);
        return o0;
    }

    /** d(Lp3/a;)V */
    public static void d(Object self, Object subscription) throws Throwable {
        Object o0 = null;
        o0 = "subscription";
        api.kotlin.jvm.internal.Intrinsics.g(subscription, o0);
        o0 = ((api.r3.Subject) self).subscriptionsWithActions;
        ((api.java.util.HashMap) o0).remove(subscription);
        return;
    }
}
