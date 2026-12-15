package lowered.Z3;

/** StoryPlaybackLiveData.kt (Z3.i) */
public final class StoryPlaybackLiveData {
    /** Ljava/util/Map; */
    public Object observers;
    public int callbackDepth;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.lifecycle.MutableLiveData) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.Z3.StoryPlaybackLiveData) self).observers = o0;
        return;
    }

    /** a(LZ3/i;Landroidx/lifecycle/Observer;Lb4/a;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.Z3.StoryPlaybackLiveData.d(arg1, arg2, arg3);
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
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$observer";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "snapshot";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = ((api.Z3.StoryPlaybackLiveData) arg1).callbackDepth;
                    i0 = i0 + 1;
                    ((api.Z3.StoryPlaybackLiveData) arg1).callbackDepth = i0;
                case 1:
                    try {
                        ((api.androidx.lifecycle.Observer) arg2).onChanged(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    iA1 = ((api.Z3.StoryPlaybackLiveData) arg1).callbackDepth;
                    iA1 = iA1 + -1;
                    ((api.Z3.StoryPlaybackLiveData) arg1).callbackDepth = iA1;
                    return;
                case 3:
                    arg2 = caughtError;
                    iA2 = ((api.Z3.StoryPlaybackLiveData) arg1).callbackDepth;
                    iA2 = iA2 + -1;
                    ((api.Z3.StoryPlaybackLiveData) arg1).callbackDepth = iA2;
                    throw (Throwable) arg2;
            }
        }
    }

    /** b()Z */
    public static int isNotifying(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.Z3.StoryPlaybackLiveData) self).callbackDepth;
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
    public static Object c(Object self, Object observer) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.Z3.StoryPlaybackLiveData) self).observers;
                    o1 = ((api.java.util.Map) o0).get(observer);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.Z3.h.$allocate();
                    ((api.Z3.h) o1).$init(self, observer);
                    ((api.java.util.Map) o0).put(observer, o1);
                case 2:
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.Observer.class);
                    return o1;
            }
        }
    }

    /** observe(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V */
    public static void observe(Object self, Object owner, Object observer) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "owner";
                    api.kotlin.jvm.internal.Intrinsics.f(owner, o0);
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.f(observer, o0);
                    o0 = ((api.androidx.lifecycle.LifecycleOwner) owner).getLifecycle();
                    o0 = ((api.androidx.lifecycle.Lifecycle) o0).getCurrentState();
                    o1 = api.androidx.lifecycle.Lifecycle$State.DESTROYED;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    observer = ((api.Z3.StoryPlaybackLiveData) self).c(observer);
                    ((api.androidx.lifecycle.LiveData) self).$parent$observe(owner, observer);
                    return;
            }
        }
    }

    /** observeForever(Landroidx/lifecycle/Observer;)V */
    public static void observeForever(Object self, Object observer) throws Throwable {
        Object o0 = null;
        o0 = "observer";
        api.kotlin.jvm.internal.Intrinsics.f(observer, o0);
        observer = ((api.Z3.StoryPlaybackLiveData) self).c(observer);
        ((api.androidx.lifecycle.LiveData) self).$parent$observeForever(observer);
        return;
    }

    /** removeObserver(Landroidx/lifecycle/Observer;)V */
    public static void removeObserver(Object self, Object observer) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "observer";
                    api.kotlin.jvm.internal.Intrinsics.f(observer, o0);
                    o0 = ((api.Z3.StoryPlaybackLiveData) self).observers;
                    o0 = ((api.java.util.Map) o0).remove(observer);
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.Observer.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.lifecycle.LiveData) self).$parent$removeObserver(o0);
                    block = 12; continue;
                case 2:
                    o0 = ((api.Z3.StoryPlaybackLiveData) self).observers;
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
                    if (o3 != observer) { block = 3; continue; }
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
                    o0 = ((api.Z3.StoryPlaybackLiveData) self).observers;
                    ((api.java.util.Map) o0).remove(o2);
                case 11:
                    ((api.androidx.lifecycle.LiveData) self).$parent$removeObserver(observer);
                case 12:
                    return;
            }
        }
    }
}
