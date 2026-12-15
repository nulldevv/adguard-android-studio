package lowered.E;

/** FilterAppsStoreImpl.kt (E.d) */
public final class FilterAppsStoreImpl {
    /** Lp1/c; */
    public Object storage;
    /** Ljava/lang/Object; */
    public Object sync;

    /** <init>(Lp1/c;)V */
    public static void initialize(Object self, Object storage) throws Throwable {
        Object o0 = null;
        o0 = "storage";
        api.kotlin.jvm.internal.Intrinsics.f(storage, o0);
        ((api.java.lang.Object) self).$init();
        ((api.E.FilterAppsStoreImpl) self).storage = storage;
        storage = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) storage).$init();
        ((api.E.FilterAppsStoreImpl) self).sync = storage;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, Object transform) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "transform";
                    api.kotlin.jvm.internal.Intrinsics.f(transform, o0);
                    o0 = ((api.E.FilterAppsStoreImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E.FilterAppsStoreImpl) self).storage;
                        o1 = ((api.p1.FilteringLogStorage) o1).f();
                        transform = ((api.kotlin.jvm.functions.Function1) transform).invoke(o1);
                        transform = bridge.Runtime.cast(transform, api.java.util.Set.class);
                        i1 = api.kotlin.jvm.internal.Intrinsics.a(transform, o1);
                        if (i1 != 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.E.FilterAppsStoreImpl) self).storage;
                        ((api.p1.FilteringLogStorage) o1).c(transform);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        transform = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        transform = api.m6.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) transform;
            }
        }
    }

    /** b()Ljava/util/Set; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.E.FilterAppsStoreImpl) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.E.FilterAppsStoreImpl) self).storage;
                        o1 = ((api.p1.FilteringLogStorage) o1).f();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return o1;
                case 3:
                    o1 = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) o1;
            }
        }
    }
}
