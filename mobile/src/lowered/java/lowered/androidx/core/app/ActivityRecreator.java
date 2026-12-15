package lowered.androidx.core.app;

/** ActivityRecreator.java (androidx.core.app.ActivityRecreator) */
public final class ActivityRecreator {
    public static final String LOG_TAG = "ActivityRecreator";
    /** Ljava/lang/Class; */
    public static Object activityThreadClass;
    /** Landroid/os/Handler; */
    public static Object mainHandler;
    /** Ljava/lang/reflect/Field; */
    public static Object mainThreadField;
    /** Ljava/lang/reflect/Method; */
    public static Object performStopActivity2ParamsMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object performStopActivity3ParamsMethod;
    /** Ljava/lang/reflect/Method; */
    public static Object requestRelaunchActivityMethod;
    /** Ljava/lang/reflect/Field; */
    public static Object tokenField;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.os.Handler.$allocate();
        o1 = api.android.os.Looper.getMainLooper();
        ((api.android.os.Handler) o0).$init(o1);
        api.androidx.core.app.ActivityRecreator.mainHandler = o0;
        o0 = api.androidx.core.app.ActivityRecreator.getActivityThreadClass();
        api.androidx.core.app.ActivityRecreator.activityThreadClass = o0;
        o1 = api.androidx.core.app.ActivityRecreator.getMainThreadField();
        api.androidx.core.app.ActivityRecreator.mainThreadField = o1;
        o1 = api.androidx.core.app.ActivityRecreator.getTokenField();
        api.androidx.core.app.ActivityRecreator.tokenField = o1;
        o1 = api.androidx.core.app.ActivityRecreator.getPerformStopActivity3Params(o0);
        api.androidx.core.app.ActivityRecreator.performStopActivity3ParamsMethod = o1;
        o1 = api.androidx.core.app.ActivityRecreator.getPerformStopActivity2Params(o0);
        api.androidx.core.app.ActivityRecreator.performStopActivity2ParamsMethod = o1;
        o0 = api.androidx.core.app.ActivityRecreator.getRequestRelaunchActivityMethod(o0);
        api.androidx.core.app.ActivityRecreator.requestRelaunchActivityMethod = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getActivityThreadClass()Ljava/lang/Class; */
    public static Object getActivityThreadClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "android.app.ActivityThread";
                        o0 = api.java.lang.Class.forName(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getMainThreadField()Ljava/lang/reflect/Field; */
    public static Object getMainThreadField() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.app.Activity.class;
                        o1 = "mMainThread";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        i1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getPerformStopActivity2Params(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object getPerformStopActivity2Params(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        o1 = "performStopActivity";
                        o2 = api.android.os.IBinder.class;
                        o3 = api.java.lang.Boolean.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3};
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethod(o1, o2);
                        i1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    return o0;
            }
        }
    }

    /** getPerformStopActivity3Params(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object getPerformStopActivity3Params(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    try {
                        o1 = "performStopActivity";
                        o2 = api.android.os.IBinder.class;
                        o3 = api.java.lang.Boolean.TYPE;
                        o4 = api.java.lang.String.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4};
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethod(o1, o2);
                        i1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    return o0;
            }
        }
    }

    /** getRequestRelaunchActivityMethod(Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object getRequestRelaunchActivityMethod(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.core.app.ActivityRecreator.needsRelaunchCall();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    try {
                        o0 = "requestRelaunchActivity";
                        o2 = api.android.os.IBinder.class;
                        o3 = api.java.util.List.class;
                        o4 = api.java.util.List.class;
                        o5 = api.java.lang.Integer.TYPE;
                        o10 = api.java.lang.Boolean.TYPE;
                        o7 = api.android.content.res.Configuration.class;
                        o8 = api.android.content.res.Configuration.class;
                        o6 = o10;
                        o9 = o10;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2, (api.java.lang.Class) o3, (api.java.lang.Class) o4, (api.java.lang.Class) o5, (api.java.lang.Class) o6, (api.java.lang.Class) o7, (api.java.lang.Class) o8, (api.java.lang.Class) o9, (api.java.lang.Class) o10};
                        arg1 = ((api.java.lang.Class) arg1).getDeclaredMethod(o0, o2);
                        i0 = 1;
                        ((api.java.lang.reflect.AccessibleObject) arg1).setAccessible(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return arg1;
                case 5:
                    return o1;
            }
        }
    }

    /** getTokenField()Ljava/lang/reflect/Field; */
    public static Object getTokenField() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.android.app.Activity.class;
                        o1 = "mToken";
                        o0 = ((api.java.lang.Class) o0).getDeclaredField(o1);
                        i1 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o0).setAccessible(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** needsRelaunchCall()Z */
    public static int needsRelaunchCall() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** queueOnStopIfNecessary(Ljava/lang/Object;ILandroid/app/Activity;)Z */
    public static int queueOnStopIfNecessary(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.core.app.ActivityRecreator.tokenField;
                        o1 = ((api.java.lang.reflect.Field) o1).get(arg3);
                        if (o1 != arg1) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        iA0 = ((api.java.lang.Object) arg3).$hashCode();
                        if (iA0 == arg2) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = api.androidx.core.app.ActivityRecreator.mainThreadField;
                        arg1 = ((api.java.lang.reflect.Field) arg1).get(arg3);
                        oA1 = api.androidx.core.app.ActivityRecreator.mainHandler;
                        arg3 = api.androidx.core.app.ActivityRecreator$3.$allocate();
                        ((api.androidx.core.app.ActivityRecreator$3) arg3).$init(arg1, o1);
                        ((api.android.os.Handler) oA1).postAtFrontOfQueue(arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    iA0 = 1;
                    return iA0;
                case 6:
                    arg1 = caughtError;
                    block = 8; continue;
                case 7:
                    return i0;
                case 8:
                    oA1 = "ActivityRecreator";
                    arg3 = "Exception while fetching field values";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(oA1, arg3, arg1);
                    return i0;
            }
        }
    }

    /** recreate(Landroid/app/Activity;)Z */
    public static int recreate(Object arg1) throws Throwable {
        int iA0 = 0;
        ((api.android.app.Activity) arg1).recreate();
        iA0 = 1;
        return iA0;
    }
}
