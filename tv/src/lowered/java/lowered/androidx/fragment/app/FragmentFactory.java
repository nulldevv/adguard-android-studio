package lowered.androidx.fragment.app;

/** FragmentFactory.java (androidx.fragment.app.FragmentFactory) */
public final class FragmentFactory {
    /** Landroidx/collection/SimpleArrayMap; */
    public static Object sClassCacheMap;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.collection.SimpleArrayMap.$allocate();
        ((api.androidx.collection.SimpleArrayMap) o0).$init();
        api.androidx.fragment.app.FragmentFactory.sClassCacheMap = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** isFragmentClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Z */
    public static int isFragmentClass(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = api.androidx.fragment.app.FragmentFactory.loadClass(arg1, arg2);
                        arg2 = api.androidx.fragment.app.Fragment.class;
                        iA0 = ((api.java.lang.Class) arg2).isAssignableFrom(arg1);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return iA0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** loadClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class; */
    public static Object loadClass(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.fragment.app.FragmentFactory.sClassCacheMap;
                    o1 = ((api.androidx.collection.SimpleArrayMap) o0).get(arg1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.collection.SimpleArrayMap.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.collection.SimpleArrayMap.$allocate();
                    ((api.androidx.collection.SimpleArrayMap) o1).$init();
                    ((api.androidx.collection.SimpleArrayMap) o0).put(arg1, o1);
                case 2:
                    o0 = ((api.androidx.collection.SimpleArrayMap) o1).get(arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Class.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    o0 = api.java.lang.Class.forName(arg2, i0, arg1);
                    ((api.androidx.collection.SimpleArrayMap) o1).put(arg2, o0);
                case 4:
                    return o0;
            }
        }
    }

    /** loadFragmentClass(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class; */
    public static Object loadFragmentClass(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Unable to instantiate fragment ";
                case 1:
                    try {
                        arg1 = api.androidx.fragment.app.FragmentFactory.loadClass(arg1, arg2);
                    } catch (caught.api.java.lang.ClassNotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.ClassCastException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    o1 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ": make sure class is a valid subclass of Fragment";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) o1).$init(arg2, arg1);
                    throw (Throwable) o1;
                case 4:
                    arg1 = caughtError;
                    o1 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ": make sure class name exists";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) o1).$init(arg2, arg1);
                    throw (Throwable) o1;
            }
        }
    }

    /** instantiate(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroidx/fragment/app/Fragment; */
    public static Object instantiate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ": make sure class name exists, is public, and has an empty constructor that is public";
                    o1 = "Unable to instantiate fragment ";
                case 1:
                    try {
                        arg1 = api.androidx.fragment.app.FragmentFactory.loadFragmentClass(arg1, arg2);
                        i2 = 0;
                        o2 = null;
                        arg1 = ((api.java.lang.Class) arg1).getConstructor(o2);
                        arg1 = ((api.java.lang.reflect.Constructor) arg1).newInstance(o2);
                        arg1 = bridge.Runtime.cast(arg1, api.androidx.fragment.app.Fragment.class);
                    } catch (caught.api.java.lang.InstantiationException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    arg1 = caughtError;
                    block = 8; continue;
                case 5:
                    arg1 = caughtError;
                    block = 9; continue;
                case 6:
                    arg1 = caughtError;
                    block = 10; continue;
                case 7:
                    o0 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ": calling Fragment constructor caused an exception";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) o0).$init(arg2, arg1);
                    throw (Throwable) o0;
                case 8:
                    o0 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ": could not find Fragment constructor";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) o0).$init(arg2, arg1);
                    throw (Throwable) o0;
                case 9:
                    o2 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) o2).$init(arg2, arg1);
                    throw (Throwable) o2;
                case 10:
                    o2 = api.androidx.fragment.app.Fragment$InstantiationException.$allocate();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.androidx.fragment.app.Fragment$InstantiationException) o2).$init(arg2, arg1);
                    throw (Throwable) o2;
            }
        }
    }
}
