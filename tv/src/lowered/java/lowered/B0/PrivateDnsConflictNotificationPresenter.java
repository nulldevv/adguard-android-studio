package lowered.B0;

/** PrivateDnsConflictNotificationPresenter.kt (B0.d) */
public final class PrivateDnsConflictNotificationPresenter {
    /** LB0/c; */
    public Object notificationManager;

    /** <init>(LB0/c;)V */
    public static void initialize(Object self, Object notificationManager) throws Throwable {
        Object o0 = null;
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.f(notificationManager, o0);
        ((api.java.lang.Object) self).$init();
        ((api.B0.PrivateDnsConflictNotificationPresenter) self).notificationManager = notificationManager;
        return;
    }

    /** a(Lz2/c;)V */
    public static void a(Object self, Object conflict) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "conflict";
                    api.kotlin.jvm.internal.Intrinsics.f(conflict, o0);
                    i0 = (conflict instanceof api.z2.PrivateDnsConflict$c ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.B0.PrivateDnsConflictNotificationPresenter) self).dismiss();
                    return;
                case 2:
                    i0 = (conflict instanceof api.z2.PrivateDnsConflict$b ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 3:
                    conflict = bridge.Runtime.cast(conflict, api.z2.PrivateDnsConflict$b.class);
                    conflict = ((api.z2.PrivateDnsConflict$b) conflict).b();
                    i0 = (conflict instanceof api.z2.PrivateDnsState$c ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.j.q1;
                    block = 7; continue;
                case 5:
                    i0 = (conflict instanceof api.z2.PrivateDnsState$b ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    iA1 = api.e.j.p1;
                case 7:
                    o0 = ((api.B0.PrivateDnsConflictNotificationPresenter) self).notificationManager;
                    o1 = api.B0.ChannelInfo.Protection;
                    o2 = api.B0.NotificationManager$b.b;
                    o3 = api.B0.PrivateDnsConflictNotificationPresenter$a.$allocate();
                    ((api.B0.PrivateDnsConflictNotificationPresenter$a) o3).$init(iA1);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    api.P3.NotificationManager$a.c(o0, o1, o2, o3, o4, i5, o6);
                    return;
                case 8:
                    iA1 = (conflict instanceof api.z2.PrivateDnsState$a ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    ((api.B0.PrivateDnsConflictNotificationPresenter) self).dismiss();
                    return;
                case 10:
                    conflict = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) conflict).$init();
                    throw (Throwable) conflict;
                case 11:
                    conflict = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) conflict).$init();
                    throw (Throwable) conflict;
            }
        }
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.B0.PrivateDnsConflictNotificationPresenter) self).notificationManager;
        o1 = api.B0.NotificationManager$b.b;
        ((api.P3.BaseNotificationManager) o0).k(o1);
        return;
    }
}
