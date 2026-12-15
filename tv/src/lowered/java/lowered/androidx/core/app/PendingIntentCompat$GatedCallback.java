package lowered.androidx.core.app;

/** PendingIntentCompat.java (androidx.core.app.PendingIntentCompat$GatedCallback) */
public final class PendingIntentCompat$GatedCallback {
    /** Landroid/app/PendingIntent$OnFinished; */
    public Object mCallback;
    /** Ljava/util/concurrent/CountDownLatch; */
    public Object mComplete;
    public boolean mSuccess;

    /** <init>(Landroid/app/PendingIntent$OnFinished;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.concurrent.CountDownLatch.$allocate();
        i1 = 1;
        ((api.java.util.concurrent.CountDownLatch) o0).$init(i1);
        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mComplete = o0;
        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mCallback = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mSuccess = iA1;
        return;
    }

    /** f(Landroidx/core/app/PendingIntentCompat$GatedCallback;Landroid/app/PendingIntent;Landroid/content/Intent;ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void f(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) arg1).onSendFinished(arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** onSendFinished(Landroid/app/PendingIntent;Landroid/content/Intent;ILjava/lang/String;Landroid/os/Bundle;)V */
    public static void onSendFinished(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mComplete;
                        ((api.java.util.concurrent.CountDownLatch) o1).await();
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) o0).interrupt();
                case 4:
                    o1 = ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mCallback;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o2 = arg1;
                    o3 = arg2;
                    i4 = arg3;
                    o5 = arg4;
                    o6 = arg5;
                    ((api.android.app.PendingIntent$OnFinished) o1).onSendFinished(o2, o3, i4, o5, o6);
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mCallback = arg1;
                case 6:
                    return;
                case 7:
                    arg1 = caughtError;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg2 = api.java.lang.Thread.currentThread();
                    ((api.java.lang.Thread) arg2).interrupt();
                case 9:
                    throw (Throwable) arg1;
                case 10:
                    i0 = 1;
                    block = 1; continue;
            }
        }
    }

    /** close()V */
    public static void close(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mSuccess;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mCallback = o0;
                case 2:
                    o0 = ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mComplete;
                    ((api.java.util.concurrent.CountDownLatch) o0).countDown();
                    return;
            }
        }
    }

    /** complete()V */
    public static void complete(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mSuccess = i0;
        return;
    }

    /** getCallback()Landroid/app/PendingIntent$OnFinished; */
    public static Object getCallback(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.PendingIntentCompat$GatedCallback) self).mCallback;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = api.androidx.core.app.c.$allocate();
                    ((api.androidx.core.app.c) o0).$init(self);
                    return o0;
            }
        }
    }
}
