package lowered.androidx.core.app;

/** androidx.core.app.PendingIntentCompat$Api23Impl */
public final class PendingIntentCompat$Api23Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** send(Landroid/app/PendingIntent;Landroid/content/Context;ILandroid/content/Intent;Landroid/app/PendingIntent$OnFinished;Landroid/os/Handler;Ljava/lang/String;Landroid/os/Bundle;)V */
    public static void send(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        ((api.android.app.PendingIntent) arg1).send(arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }
}
