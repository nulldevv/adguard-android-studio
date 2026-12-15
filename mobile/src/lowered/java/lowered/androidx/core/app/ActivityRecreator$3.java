package lowered.androidx.core.app;

/** ActivityRecreator.java (androidx.core.app.ActivityRecreator$3) */
public final class ActivityRecreator$3 {
    /** Ljava/lang/Object; */
    public Object val$activityThread;
    /** Ljava/lang/Object; */
    public Object val$token;

    /** <init>(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.app.ActivityRecreator$3) self).val$activityThread = arg1;
        ((api.androidx.core.app.ActivityRecreator$3) self).val$token = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.core.app.ActivityRecreator.performStopActivity3ParamsMethod;
                        if (o0 == null) { block = 4; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        o1 = ((api.androidx.core.app.ActivityRecreator$3) self).val$activityThread;
                        o2 = ((api.androidx.core.app.ActivityRecreator$3) self).val$token;
                        o3 = api.java.lang.Boolean.FALSE;
                        o4 = "AppCompat recreation";
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3, (api.java.lang.Object) o4};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, o2);
                        block = 12; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 6; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        o0 = api.androidx.core.app.ActivityRecreator.performStopActivity2ParamsMethod;
                        o1 = ((api.androidx.core.app.ActivityRecreator$3) self).val$activityThread;
                        o2 = ((api.androidx.core.app.ActivityRecreator$3) self).val$token;
                        o3 = api.java.lang.Boolean.FALSE;
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2, (api.java.lang.Object) o3};
                        ((api.java.lang.reflect.Method) o0).invoke(o1, o2);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    block = 12; continue;
                case 6:
                    o1 = "ActivityRecreator";
                    o2 = "Exception while invoking performStopActivity";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, o2, o0);
                    block = 12; continue;
                case 7:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o2 = api.java.lang.RuntimeException.class;
                    if (o1 != o2) { block = 12; continue; }
                case 8:
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    if (o1 == null) { block = 12; continue; }
                case 9:
                    o1 = ((api.java.lang.Throwable) o0).getMessage();
                    o2 = "Unable to stop";
                    i1 = ((api.java.lang.String) o1).startsWith(o2);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    throw (Throwable) o0;
                case 12:
                    return;
            }
        }
    }
}
