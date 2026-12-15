package lowered.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle;

/** LifecycleOwnerManager.kt (com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) */
public final class LifecycleOwnerManager {
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/recycler/lifecycle/LifecycleOwnerManager$a; */
    public static Object i;
    /** LC3/a; */
    public static Object j;
    /** Ljava/util/EnumMap; */
    public Object observers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager.i = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager.j = o0;
        return;
    }

    /** <init>(Landroidx/lifecycle/LifecycleOwner;)V */
    public static void initialize(Object self, Object owner) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "owner";
        api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.EnumMap.$allocate();
        o1 = api.androidx.lifecycle.Lifecycle$Event.class;
        ((api.java.util.EnumMap) o0).$init(o1);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).observers = o0;
        owner = ((api.androidx.lifecycle.LifecycleOwner) owner).getLifecycle();
        ((api.androidx.lifecycle.Lifecycle) owner).addObserver(self);
        return;
    }

    /** onAny()V */
    public static void onAny(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_ANY;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).c(o0);
        return;
    }

    /** onCreate()V */
    public static void onCreate(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_CREATE;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).c(o0);
        return;
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_DESTROY;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).c(o0);
        return;
    }

    /** onPause()V */
    public static void onPause(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).c(o0);
        return;
    }

    /** onResume()V */
    public static void onResume(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).c(o0);
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_START;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).c(o0);
        return;
    }

    /** onStop()V */
    public static void onStop(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_STOP;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).c(o0);
        return;
    }

    /** a(Lt7/a;)Ljava/util/List; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_PAUSE;
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).d(o0, arg1);
        return arg1;
    }

    /** b(Lt7/a;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.androidx.lifecycle.Lifecycle$Event.ON_RESUME;
        arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).d(o0, arg1);
        return arg1;
    }

    /** c(Landroidx/lifecycle/Lifecycle$Event;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).observers;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).observers;
                        o1 = ((api.java.util.EnumMap) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                        if (o1 == null) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 2:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(o1);
                        o1 = api.f7.q.Z0(o1);
                        if (o1 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 3:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 5:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 6:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.t7.Functions$a.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 7:
                    try {
                        ((api.t7.Functions$a) o2).invoke();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 5; continue;
                case 9:
                    o2 = caughtError;
                case 10:
                    try {
                        o3 = api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager.j;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "The error occurred while invoking a listener for the ";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append$2(arg1);
                        o5 = " event";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.AsyncLoggerDecorator) o3).error(o4, o2);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        arg1 = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    bridge.Runtime.unlock(o0);
                    return;
                case 14:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** d(Landroidx/lifecycle/Lifecycle$Event;Lt7/a;)Ljava/util/List; */
    public static Object d(Object self, Object event, Object payload) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).observers;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).observers;
                        o1 = ((api.java.util.EnumMap) o1).get(event);
                        o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        ((api.java.util.List) o1).add(payload);
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        event = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.recycler.lifecycle.LifecycleOwnerManager) self).observers;
                        i2 = 1;
                        o2 = new api.t7.Functions$a[i2];
                        i3 = 0;
                        o3 = null;
                        ((Object[]) o2)[i3] = payload;
                        payload = api.f7.q.h(o2);
                        event = ((api.java.util.EnumMap) o1).put(event, payload);
                        o1 = event;
                        o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) event;
            }
        }
    }
}
