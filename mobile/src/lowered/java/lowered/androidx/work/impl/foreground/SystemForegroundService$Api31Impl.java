package lowered.androidx.work.impl.foreground;

/** androidx.work.impl.foreground.SystemForegroundService$Api31Impl */
public final class SystemForegroundService$Api31Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** startForeground(Landroid/app/Service;ILandroid/app/Notification;I)V */
    public static void startForeground(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Unable to start foreground service";
                case 1:
                    try {
                        ((api.android.app.Service) arg1).startForeground(arg2, arg3, arg4);
                    } catch (caught.api.java.lang.SecurityException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    oA1 = api.androidx.work.Logger.get();
                    arg3 = api.androidx.work.impl.foreground.SystemForegroundService.access$000();
                    ((api.androidx.work.Logger) oA1).warning(arg3, o0, arg1);
                case 4:
                    return;
            }
        }
    }
}
