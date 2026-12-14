package lowered.androidx.core.app;

/** androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub */
public final class NotificationCompatSideChannelService$NotificationSideChannelStub {
    /** Landroidx/core/app/NotificationCompatSideChannelService; */
    public Object this$0;

    /** <init>(Landroidx/core/app/NotificationCompatSideChannelService;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub) self).this$0 = arg1;
        ((api.android.support.v4.app.a$a) self).$init();
        return;
    }

    /** cancel(Ljava/lang/String;ILjava/lang/String;)V */
    public static void cancel(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub) self).this$0;
                    i1 = api.android.os.Binder.getCallingUid();
                    ((api.androidx.core.app.NotificationCompatSideChannelService) o0).checkPermission(i1, arg1);
                    l0 = api.android.os.Binder.clearCallingIdentity();
                case 1:
                    try {
                        o2 = ((api.androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub) self).this$0;
                        ((api.androidx.core.app.NotificationCompatSideChannelService) o2).cancel(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.android.os.Binder.restoreCallingIdentity(l0);
                    return;
                case 3:
                    arg1 = caughtError;
                    api.android.os.Binder.restoreCallingIdentity(l0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** cancelAll(Ljava/lang/String;)V */
    public static void cancelAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub) self).this$0;
                    i1 = api.android.os.Binder.getCallingUid();
                    ((api.androidx.core.app.NotificationCompatSideChannelService) o0).checkPermission(i1, arg1);
                    l0 = api.android.os.Binder.clearCallingIdentity();
                case 1:
                    try {
                        o2 = ((api.androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub) self).this$0;
                        ((api.androidx.core.app.NotificationCompatSideChannelService) o2).cancelAll(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.android.os.Binder.restoreCallingIdentity(l0);
                    return;
                case 3:
                    arg1 = caughtError;
                    api.android.os.Binder.restoreCallingIdentity(l0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** notify(Ljava/lang/String;ILjava/lang/String;Landroid/app/Notification;)V */
    public static void $notify(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        long l0 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub) self).this$0;
                    i1 = api.android.os.Binder.getCallingUid();
                    ((api.androidx.core.app.NotificationCompatSideChannelService) o0).checkPermission(i1, arg1);
                    l0 = api.android.os.Binder.clearCallingIdentity();
                case 1:
                    try {
                        o2 = ((api.androidx.core.app.NotificationCompatSideChannelService$NotificationSideChannelStub) self).this$0;
                        ((api.androidx.core.app.NotificationCompatSideChannelService) o2).$notify(arg1, arg2, arg3, arg4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.android.os.Binder.restoreCallingIdentity(l0);
                    return;
                case 3:
                    arg1 = caughtError;
                    api.android.os.Binder.restoreCallingIdentity(l0);
                    throw (Throwable) arg1;
            }
        }
    }
}
