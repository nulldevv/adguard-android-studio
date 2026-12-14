package lowered.androidx.lifecycle;

/** androidx.lifecycle.Lifecycling */
public final class Lifecycling {
    public static final int GENERATED_CALLBACK = 2;
    /** Landroidx/lifecycle/Lifecycling; */
    public static Object INSTANCE;
    public static final int REFLECTIVE_CALLBACK = 1;
    /** Ljava/util/Map; */
    public static Object callbackCache;
    /** Ljava/util/Map; */
    public static Object classToAdapters;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.lifecycle.Lifecycling.$allocate();
        ((api.androidx.lifecycle.Lifecycling) o0).$init();
        api.androidx.lifecycle.Lifecycling.INSTANCE = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.androidx.lifecycle.Lifecycling.callbackCache = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.androidx.lifecycle.Lifecycling.classToAdapters = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** createGeneratedAdapter(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)Landroidx/lifecycle/GeneratedAdapter; */
    public static Object createGeneratedAdapter(Object self, Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(arg2);
                        arg2 = "{\n            constructo\u2026tance(`object`)\n        }";
                        api.kotlin.jvm.internal.p.f(arg1, arg2);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.GeneratedAdapter.class);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    block = 5; continue;
                case 3:
                    arg1 = caughtError;
                    block = 6; continue;
                case 4:
                    arg1 = caughtError;
                    block = 7; continue;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
                case 6:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
                case 7:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** generatedConstructor(Ljava/lang/Class;)Ljava/lang/reflect/Constructor; */
    public static Object generatedConstructor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Class) arg1).getPackage();
                        o1 = ((api.java.lang.Class) arg1).getCanonicalName();
                        if (o0 == null) { block = 3; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o0 = ((api.java.lang.Package) o0).getName();
                        block = 4; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 13; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = "";
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o2 = "fullPackage";
                        api.kotlin.jvm.internal.p.f(o0, o2);
                        i2 = ((api.java.lang.CharSequence) o0).length();
                        i3 = 1;
                        if (i2 != 0) { block = 6; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        block = 7; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        o2 = "name";
                        api.kotlin.jvm.internal.p.f(o1, o2);
                        i2 = ((api.java.lang.String) o0).length();
                        i2 = i2 + i3;
                        o1 = ((api.java.lang.String) o1).substring(i2);
                        o2 = "this as java.lang.String).substring(startIndex)";
                        api.kotlin.jvm.internal.p.f(o1, o2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        o2 = "if (fullPackage.isEmpty(\u2026g(fullPackage.length + 1)";
                        api.kotlin.jvm.internal.p.f(o1, o2);
                        o1 = api.androidx.lifecycle.Lifecycling.getAdapterName(o1);
                        i2 = ((api.java.lang.CharSequence) o0).length();
                        if (i2 != 0) { block = 9; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        block = 10; continue;
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        i0 = 46;
                        ((api.java.lang.StringBuilder) o2).append$3(i0);
                        ((api.java.lang.StringBuilder) o2).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        o0 = api.java.lang.Class.forName(o1);
                        o1 = "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>";
                        api.kotlin.jvm.internal.p.e(o0, o1);
                        arg1 = new api.java.lang.Class[] {(api.java.lang.Class) arg1};
                        arg1 = ((api.java.lang.Class) o0).getDeclaredConstructor(arg1);
                        i0 = ((api.java.lang.reflect.AccessibleObject) arg1).isAccessible();
                        if (i0 != 0) { block = 15; continue; }
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(i3);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 14; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    block = 15; continue;
                case 13:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o0).$init$2(arg1);
                    throw (Throwable) o0;
                case 14:
                    iA1 = 0;
                    arg1 = null;
                case 15:
                    return arg1;
            }
        }
    }

    /** getAdapterName(Ljava/lang/String;)Ljava/lang/String; */
    public static Object getAdapterName(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        o0 = "className";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i5 = 4;
        i6 = 0;
        o6 = null;
        o2 = ".";
        o3 = "_";
        i4 = 0;
        o4 = null;
        o1 = arg1;
        arg1 = api.N8.o.E(o1, o2, o3, i4, i5, o6);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = "_LifecycleAdapter";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** getObserverConstructorType(Ljava/lang/Class;)I */
    public static int getObserverConstructorType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.lifecycle.Lifecycling.callbackCache;
                    o1 = ((api.java.util.Map) o0).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Integer) o1).intValue();
                    return iA1;
                case 2:
                    i1 = ((api.androidx.lifecycle.Lifecycling) self).resolveObserverCallbackType(arg1);
                    o2 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Map) o0).put(arg1, o2);
                    return i1;
            }
        }
    }

    /** isLifecycleParent(Ljava/lang/Class;)Z */
    public static int isLifecycleParent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = api.androidx.lifecycle.LifecycleObserver.class;
                    iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** lifecycleEventObserver(Ljava/lang/Object;)Landroidx/lifecycle/LifecycleEventObserver; */
    public static Object lifecycleEventObserver(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "object";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = (arg1 instanceof api.androidx.lifecycle.LifecycleEventObserver ? 1 : 0);
                    i1 = (arg1 instanceof api.androidx.lifecycle.DefaultLifecycleObserver ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.lifecycle.DefaultLifecycleObserverAdapter.$allocate();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.lifecycle.DefaultLifecycleObserver.class);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LifecycleEventObserver.class);
                    ((api.androidx.lifecycle.DefaultLifecycleObserverAdapter) o0).$init(o1, arg1);
                    return o0;
                case 3:
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.lifecycle.DefaultLifecycleObserverAdapter.$allocate();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.DefaultLifecycleObserver.class);
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.lifecycle.DefaultLifecycleObserverAdapter) o0).$init(arg1, o1);
                    return o0;
                case 5:
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.LifecycleEventObserver.class);
                    return arg1;
                case 7:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.androidx.lifecycle.Lifecycling.INSTANCE;
                    i2 = ((api.androidx.lifecycle.Lifecycling) o1).getObserverConstructorType(o0);
                    i3 = 2;
                    if (i2 != i3) { block = 14; continue; }
                case 8:
                    o2 = api.androidx.lifecycle.Lifecycling.classToAdapters;
                    o0 = ((api.java.util.Map) o2).get(o0);
                    api.kotlin.jvm.internal.p.d(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i2 = ((api.java.util.List) o0).size();
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 != i4) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.List) o0).get(i3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Constructor.class);
                    arg1 = ((api.androidx.lifecycle.Lifecycling) o1).createGeneratedAdapter(o0, arg1);
                    o0 = api.androidx.lifecycle.SingleGeneratedAdapterObserver.$allocate();
                    ((api.androidx.lifecycle.SingleGeneratedAdapterObserver) o0).$init(arg1);
                    return o0;
                case 10:
                    i1 = ((api.java.util.List) o0).size();
                    o2 = new api.androidx.lifecycle.GeneratedAdapter[i1];
                case 11:
                    if (i3 >= i1) { block = 13; continue; }
                case 12:
                    o4 = api.androidx.lifecycle.Lifecycling.INSTANCE;
                    o5 = ((api.java.util.List) o0).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.reflect.Constructor.class);
                    o4 = ((api.androidx.lifecycle.Lifecycling) o4).createGeneratedAdapter(o5, arg1);
                    ((Object[]) o2)[i3] = o4;
                    i3 = i3 + 1;
                    block = 11; continue;
                case 13:
                    arg1 = api.androidx.lifecycle.CompositeGeneratedAdaptersObserver.$allocate();
                    ((api.androidx.lifecycle.CompositeGeneratedAdaptersObserver) arg1).$init(o2);
                    return arg1;
                case 14:
                    o0 = api.androidx.lifecycle.ReflectiveGenericLifecycleObserver.$allocate();
                    ((api.androidx.lifecycle.ReflectiveGenericLifecycleObserver) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** resolveObserverCallbackType(Ljava/lang/Class;)I */
    public static int resolveObserverCallbackType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Class) arg1).getCanonicalName();
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.lifecycle.Lifecycling) self).generatedConstructor(arg1);
                    i2 = 2;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.androidx.lifecycle.Lifecycling.classToAdapters;
                    o0 = api.f7.q.e(o0);
                    ((api.java.util.Map) o1).put(arg1, o0);
                    return i2;
                case 4:
                    o0 = api.androidx.lifecycle.ClassesInfoCache.sInstance;
                    i0 = ((api.androidx.lifecycle.ClassesInfoCache) o0).hasLifecycleMethods(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    o0 = ((api.java.lang.Class) arg1).getSuperclass();
                    i3 = ((api.androidx.lifecycle.Lifecycling) self).isLifecycleParent(o0);
                    if (i3 == 0) { block = 10; continue; }
                case 7:
                    o3 = "superclass";
                    api.kotlin.jvm.internal.p.f(o0, o3);
                    i3 = ((api.androidx.lifecycle.Lifecycling) self).getObserverConstructorType(o0);
                    if (i3 != i1) { block = 9; continue; }
                case 8:
                    return i1;
                case 9:
                    o3 = api.java.util.ArrayList.$allocate();
                    o4 = api.androidx.lifecycle.Lifecycling.classToAdapters;
                    o0 = ((api.java.util.Map) o4).get(o0);
                    api.kotlin.jvm.internal.p.d(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    ((api.java.util.ArrayList) o3).$init(o0);
                    block = 11; continue;
                case 10:
                    i3 = 0;
                    o3 = null;
                case 11:
                    o0 = ((api.java.lang.Class) arg1).getInterfaces();
                    o4 = "klass.interfaces";
                    api.kotlin.jvm.internal.p.f(o0, o4);
                    i4 = java.lang.reflect.Array.getLength(o0);
                    i5 = 0;
                    o5 = null;
                case 12:
                    if (i5 >= i4) { block = 21; continue; }
                case 13:
                    o6 = ((Object[]) o0)[i5];
                    i7 = ((api.androidx.lifecycle.Lifecycling) self).isLifecycleParent(o6);
                    if (i7 != 0) { block = 15; continue; }
                case 14:
                    block = 20; continue;
                case 15:
                    o7 = "intrface";
                    api.kotlin.jvm.internal.p.f(o6, o7);
                    i7 = ((api.androidx.lifecycle.Lifecycling) self).getObserverConstructorType(o6);
                    if (i7 != i1) { block = 17; continue; }
                case 16:
                    return i1;
                case 17:
                    if (o3 != null) { block = 19; continue; }
                case 18:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                case 19:
                    o7 = api.androidx.lifecycle.Lifecycling.classToAdapters;
                    o6 = ((api.java.util.Map) o7).get(o6);
                    api.kotlin.jvm.internal.p.d(o6);
                    o6 = bridge.Runtime.cast(o6, api.java.util.Collection.class);
                    ((api.java.util.List) o3).addAll(o6);
                case 20:
                    i5 = i5 + 1;
                    block = 12; continue;
                case 21:
                    if (o3 == null) { block = 23; continue; }
                case 22:
                    o0 = api.androidx.lifecycle.Lifecycling.classToAdapters;
                    ((api.java.util.Map) o0).put(arg1, o3);
                    return i2;
                case 23:
                    return i1;
            }
        }
    }
}
