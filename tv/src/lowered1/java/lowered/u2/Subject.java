package lowered.u2;

/** Subject.kt (u2.b) */
public final class Subject {
    /** Ljava/util/HashMap; */
    public Object subscriptionsWithActions;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.u2.Subject) self).subscriptionsWithActions = o0;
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
                    api.kotlin.jvm.internal.Intrinsics.f(dataType, o0);
                    o0 = ((api.u2.Subject) self).subscriptionsWithActions;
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
        api.kotlin.jvm.internal.Intrinsics.f(dataType, o0);
        dataType = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, dataType);
        return;
    }

    /** c(Lt2/b;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ls2/a; */
    public static Object c(Object self, Object scheduler, Object dataType, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "scheduler";
        api.kotlin.jvm.internal.Intrinsics.f(scheduler, o0);
        o0 = "dataType";
        api.kotlin.jvm.internal.Intrinsics.f(dataType, o0);
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        o0 = api.s2.Subscription.$allocate();
        o1 = api.java.lang.String.valueOf(dataType);
        ((api.s2.Subscription) o0).$init(o1);
        o1 = api.u2.Subject$a.$allocate();
        ((api.u2.Subject$a) o1).$init(scheduler, arg3);
        scheduler = ((api.u2.Subject) self).subscriptionsWithActions;
        ((api.java.util.Map) scheduler).put(o0, o1);
        ((api.u2.Subject) self).b(dataType, o1);
        return o0;
    }

    /** d(Ls2/a;)V */
    public static void d(Object self, Object subscription) throws Throwable {
        Object o0 = null;
        o0 = "subscription";
        api.kotlin.jvm.internal.Intrinsics.f(subscription, o0);
        o0 = ((api.u2.Subject) self).subscriptionsWithActions;
        ((api.java.util.HashMap) o0).remove(subscription);
        return;
    }
}
