package lowered.P3;

/** BaseNotificationManager.kt (P3.b) */
public abstract class BaseNotificationManager {
    /** LP3/b$b; */
    public static Object k;
    /** Landroid/content/Context; */
    public Object context;
    /** Lt4/t; */
    public Object threader;
    /** Lp2/K; */
    public Object serialToUpdateNotifications;
    /** Lkotlin/jvm/functions/Function1; */
    public Object runInflation;
    /** Lm6/g; */
    public Object notificationManager;
    /** Landroid/content/Context; */
    public Object localContext;
    /** Lp2/j; */
    public Object inflationLatch;
    /** Ljava/util/HashMap; */
    public Object builders;
    /** Ljava/util/HashMap; */
    public Object groupNotificationsParamsWithNotificationIds;
    /** Ljava/util/concurrent/atomic/AtomicInteger; */
    public Object idFactory;

    /** h(LJ3/a;LP3/c;)V */
    public abstract void h(Object packager, Object info);

    /** i()V */
    public abstract void i();

    /** q()Ljava/lang/String; */
    public abstract String getNotificationCancelledAction();

    /** r()Ljava/lang/String; */
    public abstract String getNotificationCancelledExtra();

    /** z()V */
    public abstract void z();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P3.BaseNotificationManager$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.P3.BaseNotificationManager$b) o0).$init(o1);
        api.P3.BaseNotificationManager.k = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Lt4/t;Lp2/K;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object context, Object threader, Object serialToUpdateNotifications, Object runInflation) throws Throwable {
        int iA2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.P3.BaseNotificationManager) self).context = context;
        ((api.P3.BaseNotificationManager) self).threader = threader;
        ((api.P3.BaseNotificationManager) self).serialToUpdateNotifications = serialToUpdateNotifications;
        ((api.P3.BaseNotificationManager) self).runInflation = runInflation;
        threader = api.P3.BaseNotificationManager$i.$allocate();
        ((api.P3.BaseNotificationManager$i) threader).$init(self);
        threader = api.m6.h.a(threader);
        ((api.P3.BaseNotificationManager) self).notificationManager = threader;
        ((api.P3.BaseNotificationManager) self).localContext = context;
        context = api.p2.CountDownLatch.$allocate();
        iA2 = 1;
        ((api.p2.CountDownLatch) context).$init(iA2);
        ((api.P3.BaseNotificationManager) self).inflationLatch = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.P3.BaseNotificationManager) self).builders = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.P3.BaseNotificationManager) self).groupNotificationsParamsWithNotificationIds = context;
        context = api.java.util.concurrent.atomic.AtomicInteger.$allocate();
        iA2 = 10000;
        ((api.java.util.concurrent.atomic.AtomicInteger) context).$init(iA2);
        ((api.P3.BaseNotificationManager) self).idFactory = context;
        return;
    }

    /** <init>(Landroid/content/Context;Lt4/t;Lp2/M;)V */
    public static void initialize$2(Object self, Object context, Object threader, Object threading) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "threader";
        api.kotlin.jvm.internal.Intrinsics.f(threader, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        o0 = "base-notification-manager-updates";
        o0 = ((api.p2.Threading) threading).b(o0);
        o1 = api.P3.BaseNotificationManager$a.$allocate();
        ((api.P3.BaseNotificationManager$a) o1).$init(threading);
        ((api.P3.BaseNotificationManager) self).$init(context, threader, o0, o1);
        return;
    }

    /** d(LP3/b;)Ljava/util/HashMap; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.P3.BaseNotificationManager) arg1).builders;
        return arg1;
    }

    /** e(LP3/b;)Lp2/j; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.P3.BaseNotificationManager) arg1).inflationLatch;
        return arg1;
    }

    /** f(LP3/b;)Lt4/t; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.P3.BaseNotificationManager) arg1).threader;
        return arg1;
    }

    /** g(LP3/b;Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object g(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        arg1 = ((api.P3.BaseNotificationManager) arg1).x(arg2, arg3, arg4);
        return arg1;
    }

    /** A(LP3/e;)Z */
    public static int A(Object self, Object id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.f(id, o0);
                    o0 = ((api.P3.BaseNotificationManager) self).builders;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.BaseNotificationManager) self).builders;
                        i2 = ((api.P3.NotificationId) id).a();
                        o2 = api.java.lang.Integer.valueOf(i2);
                        o1 = ((api.java.util.HashMap) o1).get(o2);
                        o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function1.class);
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        o2 = api.P3.BaseNotificationManager$n.$allocate();
                        ((api.P3.BaseNotificationManager$n) o2).$init(o1, self);
                        o1 = ((api.P3.BaseNotificationManager) self).j(o2);
                        o1 = bridge.Runtime.cast(o1, api.androidx.core.app.NotificationCompat$Builder.class);
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.core.app.NotificationCompat$Builder) o1).build();
                        if (o1 == null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.P3.BaseNotificationManager) self).getNotificationManager();
                        iA1 = ((api.P3.NotificationId) id).a();
                        ((api.androidx.core.app.NotificationManagerCompat) o2).$notify(iA1, o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    iA1 = 1;
                    block = 8; continue;
                case 6:
                    id = caughtError;
                    block = 9; continue;
                case 7:
                    iA1 = 0;
                    id = null;
                case 8:
                    bridge.Runtime.unlock(o0);
                    return iA1;
                case 9:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) id;
            }
        }
    }

    /** a(LP3/c;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)LP3/e; */
    public static Object a(Object self, Object info, Object arg2, Object onBuilderInflated) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.f(info, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.P3.BaseNotificationManager) self).builders;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.BaseNotificationManager) self).n();
                        i2 = ((api.P3.NotificationId) o1).a();
                        arg2 = ((api.P3.BaseNotificationManager) self).m(info, i2, onBuilderInflated, arg2);
                        onBuilderInflated = ((api.P3.BaseNotificationManager) self).builders;
                        i2 = ((api.P3.NotificationId) o1).a();
                        o2 = api.java.lang.Integer.valueOf(i2);
                        ((api.java.util.Map) onBuilderInflated).put(o2, arg2);
                        onBuilderInflated = api.P3.BaseNotificationManager$l.$allocate();
                        ((api.P3.BaseNotificationManager$l) onBuilderInflated).$init(self, o1, arg2);
                        ((api.P3.BaseNotificationManager) self).j(onBuilderInflated);
                        arg2 = ((api.P3.ChannelInfo) info).getGroup();
                        if (arg2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.P3.Group) arg2).getGroup();
                        if (arg2 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        onBuilderInflated = ((api.P3.BaseNotificationManager) self).groupNotificationsParamsWithNotificationIds;
                        onBuilderInflated = ((api.java.util.HashMap) onBuilderInflated).keySet();
                        o2 = "<get-keys>(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(onBuilderInflated, o2);
                        onBuilderInflated = ((api.java.lang.Iterable) onBuilderInflated).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i2 = ((api.java.util.Iterator) onBuilderInflated).hasNext();
                        if (i2 == 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.java.util.Iterator) onBuilderInflated).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.m6.Tuples$n.class);
                        o3 = ((api.m6.Tuples$n) o3).c();
                        i3 = api.kotlin.jvm.internal.Intrinsics.a(o3, arg2);
                        if (i3 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        info = caughtError;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i2 = 0;
                        o2 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                        arg2 = ((api.P3.BaseNotificationManager) self).groupNotificationsParamsWithNotificationIds;
                        arg2 = ((api.java.util.Map) arg2).get(o2);
                        arg2 = bridge.Runtime.cast(arg2, api.java.util.ArrayList.class);
                        if (arg2 == null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        iA1 = ((api.P3.NotificationId) o1).a();
                        info = api.java.lang.Integer.valueOf(iA1);
                        ((api.java.util.ArrayList) arg2).add(info);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        iA2 = ((api.P3.NotificationId) o1).a();
                        ((api.P3.BaseNotificationManager) self).l(info, iA2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 13:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) info;
            }
        }
    }

    /** b(LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object b(Object self, Object info, Object id, Object arg3, Object onBuilderInflated) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.f(info, o0);
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.f(id, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.P3.BaseNotificationManager) self).builders;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.P3.NotificationId) id).a();
                        info = ((api.P3.BaseNotificationManager) self).m(info, i1, onBuilderInflated, arg3);
                        arg3 = ((api.P3.BaseNotificationManager) self).builders;
                        iA2 = ((api.P3.NotificationId) id).a();
                        id = api.java.lang.Integer.valueOf(iA2);
                        ((api.java.util.Map) arg3).put(id, info);
                        id = api.P3.BaseNotificationManager$j.$allocate();
                        ((api.P3.BaseNotificationManager$j) id).$init(info, self);
                        info = ((api.P3.BaseNotificationManager) self).j(id);
                        info = bridge.Runtime.cast(info, api.androidx.core.app.NotificationCompat$Builder.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return info;
                case 3:
                    info = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) info;
            }
        }
    }

    /** c(LP3/c;LP3/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V */
    public static void c(Object self, Object info, Object id, Object arg3, Object onBuilderInflated) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.Intrinsics.f(info, o0);
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.f(id, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.P3.BaseNotificationManager) self).builders;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        i1 = ((api.P3.NotificationId) id).a();
                        info = ((api.P3.BaseNotificationManager) self).m(info, i1, onBuilderInflated, arg3);
                        arg3 = ((api.P3.BaseNotificationManager) self).builders;
                        iA4 = ((api.P3.NotificationId) id).a();
                        onBuilderInflated = api.java.lang.Integer.valueOf(iA4);
                        ((api.java.util.Map) arg3).put(onBuilderInflated, info);
                        arg3 = api.P3.BaseNotificationManager$m.$allocate();
                        ((api.P3.BaseNotificationManager$m) arg3).$init(self, id, info);
                        ((api.P3.BaseNotificationManager) self).j(arg3);
                        info = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    info = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) info;
            }
        }
    }

    /** j(LB6/a;)Ljava/lang/Object; */
    public static Object j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = ((api.P3.BaseNotificationManager) self).inflationLatch;
        ((api.p2.CountDownLatch) o0).a();
        arg1 = ((api.B6.Functions$a) arg1).invoke();
        return arg1;
    }

    /** k(LP3/e;)V */
    public static void k(Object self, Object notificationId) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "notificationId";
                    api.kotlin.jvm.internal.Intrinsics.f(notificationId, o0);
                    o0 = ((api.P3.BaseNotificationManager) self).builders;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.BaseNotificationManager) self).getNotificationManager();
                        i2 = ((api.P3.NotificationId) notificationId).a();
                        ((api.androidx.core.app.NotificationManagerCompat) o1).cancel(i2);
                        iA1 = ((api.P3.NotificationId) notificationId).a();
                        ((api.P3.BaseNotificationManager) self).v(iA1);
                        notificationId = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    notificationId = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) notificationId;
            }
        }
    }

    /** l(LP3/c;I)V */
    public static void l(Object self, Object info, int notificationIdInsideGroup) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.BaseNotificationManager) self).builders;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.ChannelInfo) info).getGroup();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    bridge.Runtime.unlock(o0);
                    return;
                case 4:
                    try {
                        o2 = ((api.P3.BaseNotificationManager) self).n();
                        i3 = ((api.P3.NotificationId) o2).a();
                        o4 = api.P3.BaseNotificationManager$e.e;
                        o5 = api.P3.BaseNotificationManager$f.$allocate();
                        ((api.P3.BaseNotificationManager$f) o5).$init(o1);
                        info = ((api.P3.BaseNotificationManager) self).m(info, i3, o4, o5);
                        o3 = ((api.P3.BaseNotificationManager) self).builders;
                        i4 = ((api.P3.NotificationId) o2).a();
                        o4 = api.java.lang.Integer.valueOf(i4);
                        ((api.java.util.Map) o3).put(o4, info);
                        o3 = ((api.P3.BaseNotificationManager) self).groupNotificationsParamsWithNotificationIds;
                        o1 = ((api.P3.Group) o1).getGroup();
                        i4 = ((api.P3.NotificationId) o2).a();
                        o4 = api.java.lang.Integer.valueOf(i4);
                        o1 = api.m6.Tuples$t.a(o1, o4);
                        oA2 = api.java.lang.Integer.valueOf(notificationIdInsideGroup);
                        oA2 = new api.java.lang.Integer[] {(api.java.lang.Integer) oA2};
                        oA2 = api.n6.q.h(oA2);
                        ((api.java.util.Map) o3).put(o1, oA2);
                        oA2 = api.P3.BaseNotificationManager$d.$allocate();
                        ((api.P3.BaseNotificationManager$d) oA2).$init(self, o2, info);
                        ((api.P3.BaseNotificationManager) self).j(oA2);
                        info = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    info = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) info;
            }
        }
    }

    /** m(LP3/c;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function1; */
    public static Object m(Object self, Object info, int notificationId, Object onBuilderInflated, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0;
        o6 = api.P3.BaseNotificationManager$g.$allocate();
        o0 = o6;
        o1 = self;
        o2 = info;
        i3 = notificationId;
        o4 = arg4;
        o5 = onBuilderInflated;
        ((api.P3.BaseNotificationManager$g) o0).$init(o1, o2, i3, o4, o5);
        return o6;
    }

    /** n()LP3/e; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.P3.BaseNotificationManager$c.$allocate();
        o1 = ((api.P3.BaseNotificationManager) self).idFactory;
        i1 = ((api.java.util.concurrent.atomic.AtomicInteger) o1).getAndIncrement();
        ((api.P3.BaseNotificationManager$c) o0).$init(i1);
        return o0;
    }

    /** o()Landroid/content/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P3.BaseNotificationManager) self).context;
        return o0;
    }

    /** p()Landroid/content/Context; */
    public static Object getLocalContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P3.BaseNotificationManager) self).localContext;
        return o0;
    }

    /** s()Landroidx/core/app/NotificationManagerCompat; */
    public static Object getNotificationManager(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P3.BaseNotificationManager) self).notificationManager;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.androidx.core.app.NotificationManagerCompat.class);
        return o0;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P3.BaseNotificationManager) self).runInflation;
        o1 = api.P3.BaseNotificationManager$h.$allocate();
        ((api.P3.BaseNotificationManager$h) o1).$init(self);
        ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        ((api.P3.BaseNotificationManager) self).z();
        return;
    }

    /** u(LP3/e;)V */
    public static void u(Object self, Object notificationId) throws Throwable {
        Object o0 = null;
        o0 = "notificationId";
        api.kotlin.jvm.internal.Intrinsics.f(notificationId, o0);
        return;
    }

    /** v(I)V */
    public static void v(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.BaseNotificationManager) self).builders;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.BaseNotificationManager) self).builders;
                        o2 = api.java.lang.Integer.valueOf(id);
                        ((api.java.util.HashMap) o1).remove(o2);
                        o1 = ((api.P3.BaseNotificationManager) self).groupNotificationsParamsWithNotificationIds;
                        o2 = api.java.util.LinkedHashMap.$allocate();
                        ((api.java.util.LinkedHashMap) o2).$init();
                        o1 = ((api.java.util.Map) o1).entrySet();
                        o1 = ((api.java.util.Set) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i3 = ((api.java.util.Iterator) o1).hasNext();
                        if (i3 == 0) { block = 6; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o3 = ((api.java.util.Iterator) o1).next();
                        o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                        o4 = ((api.java.util.Map$Entry) o3).getValue();
                        o4 = bridge.Runtime.cast(o4, api.java.util.ArrayList.class);
                        o5 = api.java.lang.Integer.valueOf(id);
                        i4 = ((api.java.util.ArrayList) o4).contains(o5);
                        if (i4 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o4 = ((api.java.util.Map$Entry) o3).getKey();
                        o3 = ((api.java.util.Map$Entry) o3).getValue();
                        ((api.java.util.Map) o2).put(o4, o3);
                        block = 2; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        oA1 = caughtError;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o1 = ((api.java.util.Map) o2).entrySet();
                        o1 = ((api.java.util.Set) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 13; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                        o2 = ((api.java.util.Map$Entry) o2).getKey();
                        o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                        o3 = ((api.P3.BaseNotificationManager) self).groupNotificationsParamsWithNotificationIds;
                        o3 = ((api.java.util.HashMap) o3).get(o2);
                        o3 = bridge.Runtime.cast(o3, api.java.util.ArrayList.class);
                        if (o3 == null) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    try {
                        o4 = api.java.lang.Integer.valueOf(id);
                        ((api.java.util.ArrayList) o3).remove(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    try {
                        o3 = ((api.P3.BaseNotificationManager) self).groupNotificationsParamsWithNotificationIds;
                        o3 = ((api.java.util.HashMap) o3).get(o2);
                        o3 = bridge.Runtime.cast(o3, api.java.util.Collection.class);
                        if (o3 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 11:
                    try {
                        i3 = ((api.java.util.Collection) o3).isEmpty();
                        if (i3 == 0) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 12:
                    try {
                        o3 = ((api.P3.BaseNotificationManager) self).getNotificationManager();
                        o4 = ((api.m6.Tuples$n) o2).d();
                        o4 = bridge.Runtime.cast(o4, api.java.lang.Number.class);
                        i4 = ((api.java.lang.Number) o4).intValue();
                        ((api.androidx.core.app.NotificationManagerCompat) o3).cancel(i4);
                        o3 = ((api.P3.BaseNotificationManager) self).groupNotificationsParamsWithNotificationIds;
                        ((api.java.util.HashMap) o3).remove(o2);
                        o3 = ((api.P3.BaseNotificationManager) self).builders;
                        o2 = ((api.m6.Tuples$n) o2).d();
                        ((api.java.util.HashMap) o3).remove(o2);
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 13:
                    try {
                        o1 = api.P3.BaseNotificationManager$c.$allocate();
                        ((api.P3.BaseNotificationManager$c) o1).$init(id);
                        ((api.P3.BaseNotificationManager) self).u(o1);
                        oA1 = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 14:
                    bridge.Runtime.unlock(o0);
                    return;
                case 15:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** w()V */
    public static void w(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P3.BaseNotificationManager) self).builders;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.P3.BaseNotificationManager) self).builders;
                        o1 = ((api.java.util.HashMap) o1).keySet();
                        o2 = "<get-keys>(...)";
                        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                        o1 = api.n6.q.Z0(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.P3.BaseNotificationManager) self).serialToUpdateNotifications;
                    o2 = api.P3.BaseNotificationManager$k.$allocate();
                    ((api.P3.BaseNotificationManager$k) o2).$init(o1, self);
                    ((api.p2.WorkExecutor$O) o0).a(o2);
                    return;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** x(Landroidx/core/app/NotificationCompat$Builder;Landroid/content/Context;I)Landroidx/core/app/NotificationCompat$Builder; */
    public static Object x(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.android.content.Intent.$allocate();
        o1 = ((api.P3.BaseNotificationManager) self).getNotificationCancelledAction();
        ((api.android.content.Intent) o0).$init(o1);
        o1 = ((api.P3.BaseNotificationManager) self).getNotificationCancelledExtra();
        o0 = ((api.android.content.Intent) o0).putExtra$2(o1, arg3);
        o1 = ((api.android.content.Context) arg2).getPackageName();
        o0 = ((api.android.content.Intent) o0).setPackage(o1);
        i1 = 0x40000000;
        i1 = api.A2.PendingIntentExtensions.a(i1);
        arg2 = api.android.app.PendingIntent.getBroadcast(arg2, arg3, o0, i1);
        ((api.androidx.core.app.NotificationCompat$Builder) arg1).setDeleteIntent(arg2);
        return arg1;
    }

    /** y(Landroid/content/Context;)V */
    public static void setLocalContext(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.P3.BaseNotificationManager) self).localContext = arg1;
        return;
    }
}
