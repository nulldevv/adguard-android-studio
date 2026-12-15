package lowered.Y4;

/** LiveData.kt (Y4.a) */
public final class LiveData {
    /** Lkotlin/jvm/functions/Function1; */
    public Object runOnMain;
    /** Lm3/b; */
    public Object currentData;
    /** Ljava/util/HashMap; */
    public Object observers;
    /** Ljava/lang/Object; */
    public Object sync;

    /** <init>(Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object runOnMain) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.Y4.LiveData) self).runOnMain = runOnMain;
        runOnMain = api.m3.AtomicHolder.$allocate();
        i0 = 0;
        o0 = null;
        ((api.m3.AtomicHolder) runOnMain).$init(o0);
        ((api.Y4.LiveData) self).currentData = runOnMain;
        runOnMain = api.java.util.HashMap.$allocate();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.java.util.HashMap) runOnMain).$init(o0);
        ((api.Y4.LiveData) self).observers = runOnMain;
        runOnMain = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) runOnMain).$init();
        ((api.Y4.LiveData) self).sync = runOnMain;
        return;
    }

    /** <init>(Lm3/L;)V */
    public static void initialize$2(Object self, Object main) throws Throwable {
        Object o0 = null;
        o0 = "main";
        api.kotlin.jvm.internal.Intrinsics.g(main, o0);
        o0 = api.Y4.LiveData$a.$allocate();
        ((api.Y4.LiveData$a) o0).$init(main);
        ((api.Y4.LiveData) self).$init$2(o0);
        return;
    }

    /** a(LB3/b;LB3/c;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.B3.ViewLifecycleState.class);
        ((api.Y4.LiveData) self).d(arg1, arg2);
        return;
    }

    /** b()Lm3/b; */
    public static Object getCurrentData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Y4.LiveData) self).currentData;
        return o0;
    }

    /** c(LB3/b;Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object observer, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.g(observer, o0);
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.Y4.LiveData) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        ((api.B3.LifecycleOwner) observer).a(self);
                        o1 = ((api.Y4.LiveData) self).observers;
                        ((api.java.util.Map) o1).put(observer, arg2);
                        observer = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    observer = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) observer;
            }
        }
    }

    /** d(LB3/b;LB3/d;)V */
    public static void d(Object self, Object owner, Object state) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.Intrinsics.g(owner, o0);
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.g(state, o0);
                    o0 = api.B3.ViewLifecycleState.Destroyed;
                    if (state != o0) { block = 2; continue; }
                case 1:
                    ((api.Y4.LiveData) self).f(owner);
                case 2:
                    return;
            }
        }
    }

    /** e(Ljava/lang/Object;)V */
    public static void e(Object self, Object value) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.Intrinsics.g(value, o0);
                    o0 = ((api.Y4.LiveData) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.Y4.LiveData) self).observers;
                        o1 = api.f7.L.u(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    o0 = ((api.Y4.LiveData) self).currentData;
                    ((api.m3.AtomicHolder) o0).setValue(value);
                    o0 = ((api.java.util.Map) o1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.B3.LifecycleOwner.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.kotlin.jvm.functions.Function1.class);
                    o3 = ((api.Y4.LiveData) self).runOnMain;
                    o4 = api.Y4.LiveData$b.$allocate();
                    ((api.Y4.LiveData$b) o4).$init(o2, o1, value);
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    block = 3; continue;
                case 5:
                    return;
                case 6:
                    value = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) value;
            }
        }
    }

    /** f(LB3/b;)V */
    public static void f(Object self, Object observer) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.g(observer, o0);
                    o0 = ((api.Y4.LiveData) self).sync;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.Y4.LiveData) self).observers;
                        ((api.java.util.HashMap) o1).remove(observer);
                        ((api.B3.LifecycleOwner) observer).d(self);
                        observer = api.e7.Unit.a;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(o0);
                    return;
                case 3:
                    observer = caughtError;
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) observer;
            }
        }
    }
}
