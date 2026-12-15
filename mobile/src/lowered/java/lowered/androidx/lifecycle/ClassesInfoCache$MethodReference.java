package lowered.androidx.lifecycle;

/** ClassesInfoCache.java (androidx.lifecycle.ClassesInfoCache$MethodReference) */
public final class ClassesInfoCache$MethodReference {
    public int mCallType;
    /** Ljava/lang/reflect/Method; */
    public Object mMethod;

    /** <init>(ILjava/lang/reflect/Method;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mCallType = arg1;
        ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mMethod = arg2;
        arg1 = 1;
        ((api.java.lang.reflect.AccessibleObject) arg2).setAccessible(arg1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.androidx.lifecycle.ClassesInfoCache$MethodReference ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.lifecycle.ClassesInfoCache$MethodReference.class);
                    i1 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mCallType;
                    i3 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) arg1).mCallType;
                    if (i1 != i3) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mMethod;
                    o1 = ((api.java.lang.reflect.Method) o1).getName();
                    arg1 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) arg1).mMethod;
                    arg1 = ((api.java.lang.reflect.Method) arg1).getName();
                    iA1 = ((api.java.lang.String) o1).$equals(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mCallType;
        i0 = i0 * 31;
        o1 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mMethod;
        o1 = ((api.java.lang.reflect.Method) o1).getName();
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** invokeCallback(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;Ljava/lang/Object;)V */
    public static void invokeCallback(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        i0 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mCallType;
                        if (i0 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 1:
                    try {
                        i1 = 1;
                        if (i0 == i1) { block = 7; continue; }
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        i1 = 2;
                        if (i0 == i1) { block = 4; continue; }
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o0 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mMethod;
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) arg2};
                        ((api.java.lang.reflect.Method) o0).invoke(arg3, arg1);
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        arg1 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        arg2 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mMethod;
                        arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                        ((api.java.lang.reflect.Method) arg2).invoke(arg3, arg1);
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        arg1 = ((api.androidx.lifecycle.ClassesInfoCache$MethodReference) self).mMethod;
                        iA2 = 0;
                        arg2 = null;
                        ((api.java.lang.reflect.Method) arg1).invoke(arg3, arg2);
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    return;
                case 10:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) arg2).$init$2(arg1);
                    throw (Throwable) arg2;
                case 11:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = "Failed to call observer method";
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
