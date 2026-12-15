package lowered.G0;

/** PrivateDnsConflictNotificationPresenter.kt (G0.d) */
public final class PrivateDnsConflictNotificationPresenter {
    /** LG0/c; */
    public Object notificationManager;

    /** <init>(LG0/c;)V */
    public static void initialize(Object self, Object notificationManager) throws Throwable {
        Object o0 = null;
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.g(notificationManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.G0.PrivateDnsConflictNotificationPresenter) self).notificationManager = notificationManager;
        return;
    }

    /** a(Lw3/c;)V */
    public static void a(Object self, Object conflict) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "conflict";
                    api.kotlin.jvm.internal.Intrinsics.g(conflict, o0);
                    i0 = (conflict instanceof api.w3.PrivateDnsConflict$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.G0.PrivateDnsConflictNotificationPresenter) self).dismiss();
                    return;
                case 2:
                    i0 = (conflict instanceof api.w3.PrivateDnsConflict$b ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    conflict = bridge.Runtime.cast(conflict, api.w3.PrivateDnsConflict$b.class);
                    conflict = ((api.w3.PrivateDnsConflict$b) conflict).b();
                    i0 = (conflict instanceof api.w3.PrivateDnsState$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.l.dt;
                    block = 7; continue;
                case 5:
                    i0 = (conflict instanceof api.w3.PrivateDnsState$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    iA1 = api.e.l.ct;
                case 7:
                    o0 = ((api.G0.PrivateDnsConflictNotificationPresenter) self).notificationManager;
                    o1 = api.G0.ChannelInfo.Protection;
                    o2 = api.G0.NotificationManager$b.b;
                    o3 = api.G0.PrivateDnsConflictNotificationPresenter$a.$allocate();
                    ((api.G0.PrivateDnsConflictNotificationPresenter$a) o3).$init(iA1);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.S4.NotificationManager$a.c(o0, o1, o2, o3, o4, i5, o6);
                    return;
                case 8:
                    iA1 = (conflict instanceof api.w3.PrivateDnsState$a ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.G0.PrivateDnsConflictNotificationPresenter) self).dismiss();
                    return;
                case 10:
                    conflict = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) conflict).$init();
                    throw (Throwable) conflict;
                case 11:
                    conflict = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) conflict).$init();
                    throw (Throwable) conflict;
            }
        }
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.G0.PrivateDnsConflictNotificationPresenter) self).notificationManager;
        o1 = api.G0.NotificationManager$b.b;
        ((api.S4.BaseNotificationManager) o0).k(o1);
        return;
    }
}
