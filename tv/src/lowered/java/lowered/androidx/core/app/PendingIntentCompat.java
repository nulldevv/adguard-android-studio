package lowered.androidx.core.app;

/** PendingIntentCompat.java (androidx.core.app.PendingIntentCompat) */
public final class PendingIntentCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** addMutabilityFlags(ZI)I */
    public static int addMutabilityFlags(int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    arg1 = api.android.os.Build$VERSION.SDK_INT;
                    i0 = 31;
                    if (arg1 < i0) { block = 5; continue; }
                case 2:
                    arg1 = 0x2000000;
                case 3:
                    arg2 = arg2 | arg1;
                    block = 5; continue;
                case 4:
                    arg1 = 0x4000000;
                    block = 3; continue;
                case 5:
                    return arg2;
            }
        }
    }

    /** getActivities(Landroid/content/Context;I[Landroid/content/Intent;ILandroid/os/Bundle;Z)Landroid/app/PendingIntent; */
    public static Object getActivities(Object arg1, int arg2, Object arg3, int arg4, Object arg5, int arg6) throws Throwable {
        arg4 = api.androidx.core.app.PendingIntentCompat.addMutabilityFlags(arg6, arg4);
        arg1 = api.android.app.PendingIntent.getActivities(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** getActivities(Landroid/content/Context;I[Landroid/content/Intent;IZ)Landroid/app/PendingIntent; */
    public static Object getActivities$2(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        arg4 = api.androidx.core.app.PendingIntentCompat.addMutabilityFlags(arg5, arg4);
        arg1 = api.android.app.PendingIntent.getActivities(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;Z)Landroid/app/PendingIntent; */
    public static Object getActivity(Object arg1, int arg2, Object arg3, int arg4, Object arg5, int arg6) throws Throwable {
        arg4 = api.androidx.core.app.PendingIntentCompat.addMutabilityFlags(arg6, arg4);
        arg1 = api.android.app.PendingIntent.getActivity(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** getActivity(Landroid/content/Context;ILandroid/content/Intent;IZ)Landroid/app/PendingIntent; */
    public static Object getActivity$2(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        arg4 = api.androidx.core.app.PendingIntentCompat.addMutabilityFlags(arg5, arg4);
        arg1 = api.android.app.PendingIntent.getActivity(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** getBroadcast(Landroid/content/Context;ILandroid/content/Intent;IZ)Landroid/app/PendingIntent; */
    public static Object getBroadcast(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        arg4 = api.androidx.core.app.PendingIntentCompat.addMutabilityFlags(arg5, arg4);
        arg1 = api.android.app.PendingIntent.getBroadcast(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** getForegroundService(Landroid/content/Context;ILandroid/content/Intent;IZ)Landroid/app/PendingIntent; */
    public static Object getForegroundService(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        arg4 = api.androidx.core.app.PendingIntentCompat.addMutabilityFlags(arg5, arg4);
        arg1 = api.androidx.core.app.PendingIntentCompat$Api26Impl.getForegroundService(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** getService(Landroid/content/Context;ILandroid/content/Intent;IZ)Landroid/app/PendingIntent; */
    public static Object getService(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        arg4 = api.androidx.core.app.PendingIntentCompat.addMutabilityFlags(arg5, arg4);
        arg1 = api.android.app.PendingIntent.getService(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** send(Landroid/app/PendingIntent;ILandroid/app/PendingIntent$OnFinished;Landroid/os/Handler;)V */
    public static void send(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.PendingIntentCompat$GatedCallback.$allocate();
                    ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).$init(arg3);
                case 1:
                    try {
                        arg3 = ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).getCallback();
                        ((api.android.app.PendingIntent) arg1).send(arg2, arg3, arg4);
                        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).complete();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).close();
                    return;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    oA1 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(oA1);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }

    /** send(Landroid/app/PendingIntent;Landroid/content/Context;ILandroid/content/Intent;Landroid/app/PendingIntent$OnFinished;Landroid/os/Handler;)V */
    public static void send$2(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i6 = 0, i7 = 0;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = arg1;
        o1 = arg2;
        i2 = arg3;
        o3 = arg4;
        o4 = arg5;
        o5 = arg6;
        api.androidx.core.app.PendingIntentCompat.send(o0, o1, i2, o3, o4, o5, o6, o7);
        return;
    }

    /** send(Landroid/app/PendingIntent;Landroid/content/Context;ILandroid/content/Intent;Landroid/app/PendingIntent$OnFinished;Landroid/os/Handler;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void send$3(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.PendingIntentCompat$GatedCallback.$allocate();
                    ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).$init(arg5);
                case 1:
                    try {
                        api.androidx.core.app.PendingIntentCompat$Api23Impl.send(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
                        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).complete();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).close();
                    return;
                case 3:
                    arg1 = caughtError;
                case 4:
                    try {
                        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) o0).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    arg2 = caughtError;
                    ((api.java.lang.Throwable) arg1).addSuppressed(arg2);
                case 7:
                    throw (Throwable) arg1;
            }
        }
    }
}
