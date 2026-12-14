package lowered.Z3;

/** Z3.i */
public final class i {
    /** Ljava/util/Map; */
    public Object a;
    public int b;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.lifecycle.MutableLiveData) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.Z3.i) self).a = o0;
        return;
    }

    /** a(LZ3/i;Landroidx/lifecycle/Observer;Lb4/a;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.Z3.i.d(arg1, arg2, arg3);
        return;
    }

    /** d(LZ3/i;Landroidx/lifecycle/Observer;Lb4/a;)V */
    public static void d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "$observer";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = "snapshot";
                    api.kotlin.jvm.internal.p.f(arg3, o0);
                    i0 = ((api.Z3.i) arg1).b;
                    i0 = i0 + 1;
                    ((api.Z3.i) arg1).b = i0;
                case 1:
                    try {
                        ((api.androidx.lifecycle.Observer) arg2).onChanged(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = ((api.Z3.i) arg1).b;
                    iA1 = iA1 + -1;
                    ((api.Z3.i) arg1).b = iA1;
                    return;
                case 3:
                    arg2 = caughtError;
                    iA2 = ((api.Z3.i) arg1).b;
                    iA2 = iA2 + -1;
                    ((api.Z3.i) arg1).b = iA2;
                    throw (Throwable) arg2;
            }
        }
    }

    /** b()Z */
    public static int b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z3.i) self).b;
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** c(Landroidx/lifecycle/Observer;)Landroidx/lifecycle/Observer; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z3.i) self).a;
                    o1 = ((api.java.util.Map) o0).get(arg1);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.Z3.h.$allocate();
                    ((api.Z3.h) o1).$init(self, arg1);
                    ((api.java.util.Map) o0).put(arg1, o1);
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.Observer.class);
                    return o1;
            }
        }
    }

    /** observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V */
    public static void observe(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "observer";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) arg1).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg2 = ((api.Z3.i) self).c(arg2);
                    ((api.androidx.lifecycle.LiveData) self).$parent$observe(arg1, arg2);
                    return;
            }
        }
    }

    /** observeForever(Landroidx/lifecycle/Observer;)V */
    public static void observeForever(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.Z3.i) self).c(arg1);
        ((api.androidx.lifecycle.LiveData) self).$parent$observeForever(arg1);
        return;
    }

    /** removeObserver(Landroidx/lifecycle/Observer;)V */
    public static void removeObserver(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.Z3.i) self).a;
                    o0 = ((api.java.util.Map) o0).remove(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.Observer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.LiveData) self).$parent$removeObserver(o0);
                    block = 12; continue;
                case 2:
                    o0 = ((api.Z3.i) self).a;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    if (o3 != arg1) { block = 3; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o2;
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.lifecycle.Observer.class);
                case 9:
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    o0 = ((api.Z3.i) self).a;
                    ((api.java.util.Map) o0).remove(o2);
                case 11:
                    ((api.androidx.lifecycle.LiveData) self).$parent$removeObserver(arg1);
                case 12:
                    return;
            }
        }
    }
}
