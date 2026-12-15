package lowered.androidx.lifecycle;

/** ClassesInfoCache.java (androidx.lifecycle.ClassesInfoCache) */
public final class ClassesInfoCache {
    public static final int CALL_TYPE_NO_ARG = 0;
    public static final int CALL_TYPE_PROVIDER = 1;
    public static final int CALL_TYPE_PROVIDER_WITH_EVENT = 2;
    /** Landroidx/lifecycle/ClassesInfoCache; */
    public static Object sInstance;
    /** Ljava/util/Map; */
    public Object mCallbackMap;
    /** Ljava/util/Map; */
    public Object mHasLifecycleMethods;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.ClassesInfoCache.$allocate();
        ((api.androidx.lifecycle.ClassesInfoCache) o0).$init();
        api.androidx.lifecycle.ClassesInfoCache.sInstance = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.lifecycle.ClassesInfoCache) self).mCallbackMap = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.lifecycle.ClassesInfoCache) self).mHasLifecycleMethods = o0;
        return;
    }

    /** createInfo(Ljava/lang/Class;[Ljava/lang/reflect/Method;)Landroidx/lifecycle/ClassesInfoCache$CallbackInfo; */
    public static Object createInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getSuperclass();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.lifecycle.ClassesInfoCache) self).getInfo(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) o0).mHandlerToEvent;
                    ((api.java.util.Map) o1).putAll(o0);
                case 3:
                    o0 = ((api.java.lang.Class) arg1).getInterfaces();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 4:
                    if (i4 >= i2) { block = 9; continue; }
                case 5:
                    o5 = ((Object[]) o0)[i4];
                    o5 = ((api.androidx.lifecycle.ClassesInfoCache) self).getInfo(o5);
                    o5 = ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) o5).mHandlerToEvent;
                    o5 = ((api.java.util.Map) o5).entrySet();
                    o5 = ((api.java.util.Set) o5).iterator();
                case 6:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.java.util.Map$Entry.class);
                    o7 = ((api.java.util.Map$Entry) o6).getKey();
                    o7 = bridge.Runtime.cast(o7, api.androidx.lifecycle.ClassesInfoCache$MethodReference.class);
                    o6 = ((api.java.util.Map$Entry) o6).getValue();
                    o6 = bridge.Runtime.cast(o6, api.androidx.lifecycle.Lifecycle$Event.class);
                    ((api.androidx.lifecycle.ClassesInfoCache) self).verifyAndPutHandler(o1, o7, o6, arg1);
                    block = 6; continue;
                case 8:
                    i4 = i4 + 1;
                    block = 4; continue;
                case 9:
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg2 = ((api.androidx.lifecycle.ClassesInfoCache) self).getDeclaredMethods(arg1);
                case 12:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i2 = i3;
                    i4 = i2;
                case 13:
                    if (i2 >= i0) { block = 31; continue; }
                case 14:
                    o5 = ((Object[]) arg2)[i2];
                    o6 = api.androidx.lifecycle.OnLifecycleEvent.class;
                    o6 = ((api.java.lang.reflect.Method) o5).getAnnotation(o6);
                    o6 = bridge.Runtime.cast(o6, api.androidx.lifecycle.OnLifecycleEvent.class);
                    if (o6 != null) { block = 16; continue; }
                case 15:
                    block = 29; continue;
                case 16:
                    o4 = ((api.java.lang.reflect.Method) o5).getParameterTypes();
                    i7 = java.lang.reflect.Array.getLength(o4);
                    i8 = 1;
                    if (i7 <= 0) { block = 20; continue; }
                case 17:
                    o7 = api.androidx.lifecycle.LifecycleOwner.class;
                    o9 = ((Object[]) o4)[i3];
                    i7 = ((api.java.lang.Class) o7).isAssignableFrom(o9);
                    if (i7 == 0) { block = 19; continue; }
                case 18:
                    i7 = i8;
                    block = 21; continue;
                case 19:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "invalid parameter type. Must be one and instanceof LifecycleOwner";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 20:
                    i7 = i3;
                case 21:
                    o6 = ((api.androidx.lifecycle.OnLifecycleEvent) o6).value();
                    i9 = java.lang.reflect.Array.getLength(o4);
                    i10 = 2;
                    if (i9 <= i8) { block = 27; continue; }
                case 22:
                    o7 = api.androidx.lifecycle.Lifecycle$Event.class;
                    o9 = ((Object[]) o4)[i8];
                    i7 = ((api.java.lang.Class) o7).isAssignableFrom(o9);
                    if (i7 == 0) { block = 26; continue; }
                case 23:
                    o7 = api.androidx.lifecycle.Lifecycle$Event.ON_ANY;
                    if (o6 != o7) { block = 25; continue; }
                case 24:
                    i7 = i10;
                    block = 27; continue;
                case 25:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Second arg is supported only for ON_ANY value";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 26:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "invalid parameter type. second arg must be an event";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 27:
                    i4 = java.lang.reflect.Array.getLength(o4);
                    if (i4 > i10) { block = 30; continue; }
                case 28:
                    o4 = api.androidx.lifecycle.ClassesInfoCache$MethodReference.$allocate();
                    ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) o4).$init(i7, o5);
                    ((api.androidx.lifecycle.ClassesInfoCache) self).verifyAndPutHandler(o1, o4, o6, arg1);
                    i4 = i8;
                case 29:
                    i2 = i2 + 1;
                    block = 13; continue;
                case 30:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "cannot have more than 2 params";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 31:
                    arg2 = api.androidx.lifecycle.ClassesInfoCache$CallbackInfo.$allocate();
                    ((api.androidx.lifecycle.ClassesInfoCache$CallbackInfo) arg2).$init(o1);
                    o0 = ((api.androidx.lifecycle.ClassesInfoCache) self).mCallbackMap;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    o0 = ((api.androidx.lifecycle.ClassesInfoCache) self).mHasLifecycleMethods;
                    o1 = api.java.lang.Boolean.valueOf(i4);
                    ((api.java.util.Map) o0).put(arg1, o1);
                    return arg2;
            }
        }
    }

    /** getDeclaredMethods(Ljava/lang/Class;)[Ljava/lang/reflect/Method; */
    public static Object getDeclaredMethods(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethods();
                    } catch (caught.api.java.lang.NoClassDefFoundError error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** verifyAndPutHandler(Ljava/util/Map;Landroidx/lifecycle/ClassesInfoCache$MethodReference;Landroidx/lifecycle/Lifecycle$Event;Ljava/lang/Class;)V */
    public static void verifyAndPutHandler(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.Lifecycle$Event.class);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg3 != o0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) arg2).mMethod;
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Method ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.reflect.Method) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " in ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.Class) arg4).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " already declared with different @OnLifecycleEvent value: previous value ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    arg1 = ", new value ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append$2(arg3);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    ((api.java.util.Map) arg1).put(arg2, arg3);
                case 6:
                    return;
            }
        }
    }

    /** getInfo(Ljava/lang/Class;)Landroidx/lifecycle/ClassesInfoCache$CallbackInfo; */
    public static Object getInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.ClassesInfoCache) self).mCallbackMap;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.lifecycle.ClassesInfoCache$CallbackInfo.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.androidx.lifecycle.ClassesInfoCache) self).createInfo(arg1, o0);
                    return arg1;
            }
        }
    }

    /** hasLifecycleMethods(Ljava/lang/Class;)Z */
    public static int hasLifecycleMethods(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.lifecycle.ClassesInfoCache) self).mHasLifecycleMethods;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    return iA1;
                case 2:
                    o0 = ((api.androidx.lifecycle.ClassesInfoCache) self).getDeclaredMethods(arg1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i1) { block = 7; continue; }
                case 4:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.androidx.lifecycle.OnLifecycleEvent.class;
                    o4 = ((api.java.lang.reflect.Method) o4).getAnnotation(o5);
                    o4 = bridge.Runtime.cast(o4, api.androidx.lifecycle.OnLifecycleEvent.class);
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.lifecycle.ClassesInfoCache) self).createInfo(arg1, o0);
                    iA1 = 1;
                    return iA1;
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    o0 = ((api.androidx.lifecycle.ClassesInfoCache) self).mHasLifecycleMethods;
                    o1 = api.java.lang.Boolean.FALSE;
                    ((api.java.util.Map) o0).put(arg1, o1);
                    return i2;
            }
        }
    }
}
