package lowered.androidx.lifecycle;

/** ClassesInfoCache.java (androidx.lifecycle.ClassesInfoCache$CallbackInfo) */
public final class ClassesInfoCache$CallbackInfo {
    /** Ljava/util/Map; */
    public Object mEventToHandlers;
    /** Ljava/util/Map; */
    public Object mHandlerToEvent;

    /** <init>(Ljava/util/Map;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) self).mHandlerToEvent = arg1;
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) self).mEventToHandlers = o0;
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getValue();
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.Lifecycle$Event.class);
                    o2 = ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) self).mEventToHandlers;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.util.List.class);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) self).mEventToHandlers;
                    ((api.java.util.Map) o3).put(o1, o2);
                case 4:
                    o0 = ((api.java.util.Map$Entry) o0).getKey();
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.ClassesInfoCache$MethodReference.class);
                    ((api.java.util.List) o2).add(o0);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** invokeMethodsForEvent(Ljava/util/List;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;Ljava/lang/Object;)V */
    public static void invokeMethodsForEvent(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 + -1;
                case 2:
                    if (i0 < 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.ClassesInfoCache$MethodReference.class);
                    ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) o1).invokeCallback(arg2, arg3, arg4);
                    i0 = i0 + -1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** invokeCallbacks(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;Ljava/lang/Object;)V */
    public static void invokeCallbacks(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) self).mEventToHandlers;
        o0 = ((api.java.util.Map) o0).get(arg2);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        api.androidx.lifecycle.ClassesInfoCache$CallbackInfo.invokeMethodsForEvent(o0, arg1, arg2, arg3);
        o0 = ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) self).mEventToHandlers;
        o1 = api.androidx.lifecycle.Lifecycle$Event.ON_ANY;
        o0 = ((api.java.util.Map) o0).get(o1);
        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
        api.androidx.lifecycle.ClassesInfoCache$CallbackInfo.invokeMethodsForEvent(o0, arg1, arg2, arg3);
        return;
    }
}
