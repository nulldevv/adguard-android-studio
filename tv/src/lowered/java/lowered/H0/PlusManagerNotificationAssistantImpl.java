package lowered.H0;

/** PlusManagerNotificationAssistantImpl.kt (H0.h) */
public final class PlusManagerNotificationAssistantImpl {
    /** LH0/h$a; */
    public static Object j;
    /** LF2/n; */
    public static Object k;
    /** Landroid/content/Context; */
    public Object context;
    /** LB0/c; */
    public Object notificationManager;
    /** Ld1/c; */
    public Object uiSettingsManager;
    /** LM2/s; */
    public Object eventsManager;
    /** LQ1/h; */
    public Object notificationIntentFactory;
    /** Lp2/K; */
    public Object singleThread;
    /** Ljava/util/HashMap; */
    public Object promoNotificationIds;
    /** Ljava/util/HashMap; */
    public Object trialExpirationNotificationIds;
    /** Ljava/util/HashMap; */
    public Object licenseExpirationNotificationIds;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.H0.PlusManagerNotificationAssistantImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.H0.PlusManagerNotificationAssistantImpl$a) o0).$init(o1);
        api.H0.PlusManagerNotificationAssistantImpl.j = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.H0.PlusManagerNotificationAssistantImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.H0.PlusManagerNotificationAssistantImpl.k = o0;
        return;
    }

    /** <init>(Landroid/content/Context;LB0/c;Ld1/c;LM2/s;LQ1/h;Lp2/M;)V */
    public static void initialize(Object self, Object context, Object notificationManager, Object uiSettingsManager, Object eventsManager, Object notificationIntentFactory, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "notificationManager";
        api.kotlin.jvm.internal.Intrinsics.f(notificationManager, o0);
        o0 = "uiSettingsManager";
        api.kotlin.jvm.internal.Intrinsics.f(uiSettingsManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.f(eventsManager, o0);
        o0 = "notificationIntentFactory";
        api.kotlin.jvm.internal.Intrinsics.f(notificationIntentFactory, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.java.lang.Object) self).$init();
        ((api.H0.PlusManagerNotificationAssistantImpl) self).context = context;
        ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationManager = notificationManager;
        ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager = uiSettingsManager;
        ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager = eventsManager;
        ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationIntentFactory = notificationIntentFactory;
        context = "plus-manager-notification-assistant";
        context = ((api.p2.Threading) threading).b(context);
        ((api.H0.PlusManagerNotificationAssistantImpl) self).singleThread = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.H0.PlusManagerNotificationAssistantImpl) self).promoNotificationIds = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.H0.PlusManagerNotificationAssistantImpl) self).trialExpirationNotificationIds = context;
        context = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) context).$init();
        ((api.H0.PlusManagerNotificationAssistantImpl) self).licenseExpirationNotificationIds = context;
        return;
    }

    /** E(LH0/h;LF0/a;ILjava/lang/Object;)V */
    public static void E(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    ((api.H0.PlusManagerNotificationAssistantImpl) arg1).D(arg2);
                    return;
            }
        }
    }

    /** c()LF2/n; */
    public static Object c() throws Throwable {
        Object o0 = null;
        o0 = api.H0.PlusManagerNotificationAssistantImpl.k;
        return o0;
    }

    /** d(LH0/h;)Ljava/util/HashMap; */
    public static Object d(Object arg1) throws Throwable {
        arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) arg1).licenseExpirationNotificationIds;
        return arg1;
    }

    /** e(LH0/h;)Ljava/util/HashMap; */
    public static Object e(Object arg1) throws Throwable {
        arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) arg1).promoNotificationIds;
        return arg1;
    }

    /** f(LH0/h;)Ljava/util/HashMap; */
    public static Object f(Object arg1) throws Throwable {
        arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) arg1).trialExpirationNotificationIds;
        return arg1;
    }

    /** g(LH0/h;LJ3/a;Landroid/content/Context;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).v(arg2, arg3);
        return;
    }

    /** h(LH0/h;LJ3/a;Lo1/j;Landroid/content/Context;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).w(arg2, arg3, arg4);
        return;
    }

    /** i(LH0/h;LJ3/a;Lcom/adguard/android/storage/PromoNotification;LF0/a;Landroid/content/Context;)V */
    public static void i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).x(arg2, arg3, arg4, arg5);
        return;
    }

    /** j(LH0/h;LJ3/a;Lo1/r;Landroid/content/Context;)V */
    public static void j(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).A(arg2, arg3, arg4);
        return;
    }

    /** k(LH0/h;)V */
    public static void k(Object arg1) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).B();
        return;
    }

    /** l(LH0/h;LH0/i$j;)V */
    public static void l(Object arg1, Object arg2) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).C(arg2);
        return;
    }

    /** m(LH0/h;LF0/a;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).D(arg2);
        return;
    }

    /** n(LH0/h;LH0/i$n;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).F(arg2);
        return;
    }

    /** o(LH0/h;LH0/i$s;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        ((api.H0.PlusManagerNotificationAssistantImpl) arg1).G(arg2);
        return;
    }

    /** A(LJ3/a;Lo1/r;Landroid/content/Context;)V */
    public static void A(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.o1.TrialExpirationNotification) arg2).d();
                    i0 = -1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = i0;
                    block = 3; continue;
                case 2:
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$c.c;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o1)[iA2];
                case 3:
                    if (iA2 == i0) { block = 15; continue; }
                case 4:
                    i0 = 1;
                    if (iA2 == i0) { block = 12; continue; }
                case 5:
                    i0 = 2;
                    if (iA2 == i0) { block = 11; continue; }
                case 6:
                    i0 = 3;
                    if (iA2 == i0) { block = 10; continue; }
                case 7:
                    i0 = 4;
                    if (iA2 == i0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.V1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    i0 = api.e.j.U1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o0 = api.M2.EventEntity.$allocate();
                    o1 = api.x.EventName.NotificationTrialExpirationExpired;
                    o1 = ((api.x.EventName) o1).getTitle();
                    o2 = api.x.EventRefererPage.Background;
                    o2 = ((api.x.EventRefererPage) o2).getTitle();
                    ((api.M2.EventEntity) o0).$init(o1, o2);
                    ((api.M2.EventsManager) arg2).b(o0);
                    block = 13; continue;
                case 10:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.X1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    i0 = api.e.j.W1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o0 = api.M2.EventEntity.$allocate();
                    o1 = api.x.EventName.NotificationTrialExpirationLessThanADay;
                    o1 = ((api.x.EventName) o1).getTitle();
                    o2 = api.x.EventRefererPage.Background;
                    o2 = ((api.x.EventRefererPage) o2).getTitle();
                    ((api.M2.EventEntity) o0).$init(o1, o2);
                    ((api.M2.EventsManager) arg2).b(o0);
                    block = 13; continue;
                case 11:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.Z1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    i0 = api.e.j.Y1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o0 = api.M2.EventEntity.$allocate();
                    o1 = api.x.EventName.NotificationOneDayTrialExpiration;
                    o1 = ((api.x.EventName) o1).getTitle();
                    o2 = api.x.EventRefererPage.Background;
                    o2 = ((api.x.EventRefererPage) o2).getTitle();
                    ((api.M2.EventEntity) o0).$init(o1, o2);
                    ((api.M2.EventsManager) arg2).b(o0);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.b2;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    i0 = api.e.j.a2;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o0 = api.M2.EventEntity.$allocate();
                    o1 = api.x.EventName.NotificationThreeDaysTrialExpiration;
                    o1 = ((api.x.EventName) o1).getTitle();
                    o2 = api.x.EventRefererPage.Background;
                    o2 = ((api.x.EventRefererPage) o2).getTitle();
                    ((api.M2.EventEntity) o0).$init(o1, o2);
                    ((api.M2.EventsManager) arg2).b(o0);
                case 13:
                    iA2 = api.e.d.b;
                    ((api.J3.NotificationBuilderPackager) arg1).w(iA2);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationIntentFactory;
                    o0 = api.Q1.NotificationRoute.AboutLicense;
                    arg2 = ((api.Q1.NotificationIntentFactory) arg2).b(arg3, o0);
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    arg3 = api.K3.PendingIntentReceiver.Activity;
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$h.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$h) o0).$init(arg2);
                    ((api.J3.NotificationBuilderPackager) arg1).q(arg3, o0);
                case 15:
                    return;
            }
        }
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$b.LicenseExpiration;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).q(o0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o0 = ((api.d1.UiSettingsManager) o0).i();
                    i0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).H(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o1 = "No needs to show \'license expired\' notification because it was shown earlier than 12 hours before";
                    ((api.F2.Logger) o0).debug(o1);
                    return;
                case 2:
                    o0 = api.com.adguard.android.storage.LicenseExpirationPeriod.AlreadyExpired;
                    o1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o1 = ((api.d1.UiSettingsManager) o1).i();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.o1.LicenseExpirationNotification) o1).d();
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    if (o1 == o0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o2;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o1 = "No needs to show \'license expired\' notification: it has been shown previously";
                    ((api.F2.Logger) o0).debug(o1);
                    i0 = 1;
                    api.H0.PlusManagerNotificationAssistantImpl.E(self, o2, i0, o2);
                    return;
                case 10:
                    o1 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o2 = "Showing \'license expired\' notification";
                    ((api.F2.Logger) o1).debug(o2);
                    o1 = api.o1.LicenseExpirationNotification.$allocate();
                    l2 = api.java.lang.System.currentTimeMillis();
                    ((api.o1.LicenseExpirationNotification) o1).$init(o0, l2);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).licenseExpirationNotificationIds;
                    o2 = api.H0.PlusManagerNotificationAssistantImpl$i.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$i) o2).$init(self, o1);
                    o3 = api.H0.PlusManagerNotificationAssistantImpl$j.e;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).J(o1, o0, o2, o3);
                    return;
            }
        }
    }

    /** C(LH0/i$j;)V */
    public static void C(Object self, Object plusState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$b.TrialExpiration;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).q(o0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o0 = ((api.d1.UiSettingsManager) o0).G();
                    i0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).I(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o0 = "No needs to show \'trial expired\' notification because it was shown earlier than 12 hours before";
                    ((api.F2.Logger) plusState).debug(o0);
                    return;
                case 2:
                    o0 = api.com.adguard.android.storage.TrialExpirationPeriod.AlreadyExpired;
                    o1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o1 = ((api.d1.UiSettingsManager) o1).G();
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.o1.TrialExpirationNotification) o1).d();
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    if (o1 == o0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o2;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o0 = "No needs to show \'trial expired\' notification: it has been shown previously";
                    ((api.F2.Logger) plusState).debug(o0);
                    return;
                case 10:
                    plusState = ((api.H0.PlusState$j) plusState).getExpirationDate();
                    if (plusState != null) { block = 12; continue; }
                case 11:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o0 = "No needs to show \'trial expired\' notification: expiration date is unknown";
                    ((api.F2.Logger) plusState).debug(o0);
                    return;
                case 12:
                    l3 = api.java.lang.System.currentTimeMillis();
                    l5 = ((api.java.util.Date) plusState).getTime();
                    iA1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).u(l3, l5);
                    i1 = 1;
                    if (iA1 <= i1) { block = 14; continue; }
                case 13:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o0 = "No needs to show \'trial expired\' notification: it\'s too late";
                    ((api.F2.Logger) plusState).debug(o0);
                    api.H0.PlusManagerNotificationAssistantImpl.E(self, o2, i1, o2);
                    return;
                case 14:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o1 = "Showing \'trial expired\' notification";
                    ((api.F2.Logger) plusState).debug(o1);
                    plusState = api.o1.TrialExpirationNotification.$allocate();
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.o1.TrialExpirationNotification) plusState).$init(o0, l1);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).trialExpirationNotificationIds;
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$k.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$k) o1).$init(self, plusState);
                    o2 = api.H0.PlusManagerNotificationAssistantImpl$l.e;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).J(plusState, o0, o1, o2);
                    return;
            }
        }
    }

    /** D(LF0/a;)V */
    public static void D(Object self, Object extTrialInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$b.Promo;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).q(o0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o0 = ((api.d1.UiSettingsManager) o0).h0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o1 = api.o1.CallToBuyLicenseNotification.$allocate();
                    l2 = api.java.lang.System.currentTimeMillis();
                    ((api.o1.CallToBuyLicenseNotification) o1).$init(l2);
                    ((api.d1.UiSettingsManager) o0).z(o1);
                case 2:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o0 = ((api.d1.UiSettingsManager) o0).h0();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    l0 = ((api.o1.CallToBuyLicenseNotification) o0).a();
                    block = 5; continue;
                case 4:
                    l0 = 0L;
                case 5:
                    l2 = api.java.lang.System.currentTimeMillis();
                    i0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).u(l2, l0);
                    i1 = 14;
                    if (i0 < i1) { block = 7; continue; }
                case 6:
                    extTrialInfo = api.o1.CallToBuyLicenseNotification.$allocate();
                    l0 = api.java.lang.System.currentTimeMillis();
                    ((api.o1.CallToBuyLicenseNotification) extTrialInfo).$init(l0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).promoNotificationIds;
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$m.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$m) o1).$init(self);
                    o2 = api.H0.PlusManagerNotificationAssistantImpl$n.e;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).J(extTrialInfo, o0, o1, o2);
                    block = 16; continue;
                case 7:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).r();
                    o1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o1 = ((api.d1.UiSettingsManager) o1).l();
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    i1 = ((api.com.adguard.android.storage.PromoNotification) o1).getDaysAfterInstallation();
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    if (o0 == null) { block = 17; continue; }
                case 11:
                    i2 = ((api.java.lang.Number) o0).intValue();
                    o3 = api.com.adguard.android.storage.PromoNotification.Companion;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    o2 = api.t4.Countable$a.ofOrNull$default(o3, i2, o5, i4, o5);
                    o2 = bridge.Runtime.cast(o2, api.com.adguard.android.storage.PromoNotification.class);
                    if (o2 == null) { block = 17; continue; }
                case 12:
                    i3 = ((api.com.adguard.android.storage.PromoNotification) o2).getDaysAfterInstallation();
                    if (i1 >= i3) { block = 14; continue; }
                case 13:
                    o5 = o2;
                case 14:
                    if (o5 == null) { block = 17; continue; }
                case 15:
                    o1 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Showing \'promo\' notification since ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = " days after installation";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).debug(o0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).promoNotificationIds;
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$o.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$o) o1).$init(self, o5, extTrialInfo);
                    extTrialInfo = api.H0.PlusManagerNotificationAssistantImpl$p.e;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).J(o5, o0, o1, extTrialInfo);
                case 16:
                    return;
                case 17:
                    extTrialInfo = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No needs to show \'promo\' notification: days after installation=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ", the last shown notification days=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) extTrialInfo).debug(o0);
                    return;
            }
        }
    }

    /** F(LH0/i$n;)V */
    public static void F(Object self, Object plusState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$b.LicenseExpiration;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).q(o0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o0 = ((api.d1.UiSettingsManager) o0).i();
                    i0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).H(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o0 = "No needs to show \'license expiration\' notification because it was shown earlier than 12 hours before";
                    ((api.F2.Logger) plusState).debug(o0);
                    return;
                case 2:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o0 = ((api.d1.UiSettingsManager) o0).h0();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    ((api.d1.UiSettingsManager) o0).z(o1);
                case 4:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).s(plusState);
                    if (o0 == null) { block = 13; continue; }
                case 5:
                    i2 = ((api.java.lang.Integer) o0).intValue();
                    i3 = ((api.java.lang.Number) o0).intValue();
                    o4 = api.com.adguard.android.storage.LicenseExpirationPeriod.TwoWeeksBeforeLicenseExpiration;
                    i4 = ((api.com.adguard.android.storage.LicenseExpirationPeriod) o4).getCode();
                    if (i3 > i4) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    plusState = api.com.adguard.android.storage.LicenseExpirationPeriod.Companion;
                    i0 = 2;
                    plusState = api.t4.Countable$a.ofOrNull$default(plusState, i2, o1, i0, o1);
                    plusState = bridge.Runtime.cast(plusState, api.com.adguard.android.storage.LicenseExpirationPeriod.class);
                    if (plusState != null) { block = 11; continue; }
                case 10:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No needs to show \'license expiration\' notification: no license expiration period found for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(i2);
                    o1 = " days before expiration";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) plusState).debug(o0);
                    return;
                case 11:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Showing \'license expiration\' notification ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " days before the license expires";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(o1);
                    o0 = api.o1.LicenseExpirationNotification.$allocate();
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.o1.LicenseExpirationNotification) o0).$init(plusState, l1);
                    plusState = ((api.H0.PlusManagerNotificationAssistantImpl) self).licenseExpirationNotificationIds;
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$s.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$s) o1).$init(self, o0);
                    o2 = api.H0.PlusManagerNotificationAssistantImpl$t.e;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).J(o0, plusState, o1, o2);
                    return;
                case 12:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    plusState = ((api.H0.PlusManagerNotificationAssistantImpl) self).s(plusState);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No needs to show \'license expiration\' notification: it\'s too early, days before expiration=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(plusState);
                    plusState = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).debug(plusState);
                    plusState = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    ((api.d1.UiSettingsManager) plusState).q(o1);
                    return;
                case 13:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o0 = "No needs to show \'license expiration\' notification: license is lifetime";
                    ((api.F2.Logger) plusState).debug(o0);
                    plusState = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    ((api.d1.UiSettingsManager) plusState).q(o1);
                    return;
            }
        }
    }

    /** G(LH0/i$s;)V */
    public static void G(Object self, Object plusState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$b.TrialExpiration;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).q(o0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o0 = ((api.d1.UiSettingsManager) o0).G();
                    i0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).I(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    plusState = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o0 = "No needs to show \'trial expiration\' notification because it was shown earlier than 12 hours before";
                    ((api.F2.Logger) plusState).debug(o0);
                    return;
                case 2:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    o0 = ((api.d1.UiSettingsManager) o0).h0();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
                    ((api.d1.UiSettingsManager) o0).z(o1);
                case 4:
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).t(plusState);
                    if (o0 == null) { block = 12; continue; }
                case 5:
                    i2 = ((api.java.lang.Number) o0).intValue();
                    o3 = api.com.adguard.android.storage.TrialExpirationPeriod.ThreeDaysBeforeExpiration;
                    i3 = ((api.com.adguard.android.storage.TrialExpirationPeriod) o3).getCode();
                    if (i2 > i3) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    if (o0 == null) { block = 12; continue; }
                case 9:
                    iA1 = ((api.java.lang.Integer) o0).intValue();
                    o0 = api.com.adguard.android.storage.TrialExpirationPeriod.Companion;
                    i2 = 2;
                    o0 = api.t4.Countable$a.ofOrNull$default(o0, iA1, o1, i2, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.storage.TrialExpirationPeriod.class);
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No needs to show \'trial expiration\' notification: no trial expiration period found for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(iA1);
                    plusState = " days before expiration";
                    ((api.java.lang.StringBuilder) o1).append(plusState);
                    plusState = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(plusState);
                    return;
                case 11:
                    o1 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Showing \'trial expiration\' notification ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(iA1);
                    plusState = " days before the trial expires";
                    ((api.java.lang.StringBuilder) o2).append(plusState);
                    plusState = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o1).debug(plusState);
                    plusState = api.o1.TrialExpirationNotification.$allocate();
                    l1 = api.java.lang.System.currentTimeMillis();
                    ((api.o1.TrialExpirationNotification) plusState).$init(o0, l1);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).trialExpirationNotificationIds;
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$u.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$u) o1).$init(self, plusState);
                    o2 = api.H0.PlusManagerNotificationAssistantImpl$v.e;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).J(plusState, o0, o1, o2);
                    return;
                case 12:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl.k;
                    plusState = ((api.H0.PlusManagerNotificationAssistantImpl) self).t(plusState);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No needs to show \'trial expiration\' notification: it\'s too early, days before expiration=";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(plusState);
                    plusState = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(plusState);
                    return;
            }
        }
    }

    /** H(Lo1/j;)Z */
    public static int H(Object self, Object licenseExpirationNotification) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    if (licenseExpirationNotification == null) { block = 2; continue; }
                case 1:
                    l2 = ((api.o1.LicenseExpirationNotification) licenseExpirationNotification).c();
                    block = 3; continue;
                case 2:
                    l2 = 0L;
                case 3:
                    l0 = l0 - l2;
                    l2 = 43200000L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 <= 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    licenseExpirationNotification = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** I(Lo1/r;)Z */
    public static int I(Object self, Object trialExpirationNotification) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = api.java.lang.System.currentTimeMillis();
                    if (trialExpirationNotification == null) { block = 2; continue; }
                case 1:
                    l2 = ((api.o1.TrialExpirationNotification) trialExpirationNotification).c();
                    block = 3; continue;
                case 2:
                    l2 = 0L;
                case 3:
                    l0 = l0 - l2;
                    l2 = 43200000L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 <= 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    trialExpirationNotification = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** J(Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V */
    public static void J(Object self, Object notification, Object notificationIds, Object inflater, Object saver) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationManager;
        o1 = api.B0.ChannelInfo.License;
        o2 = api.H0.PlusManagerNotificationAssistantImpl$w.$allocate();
        ((api.H0.PlusManagerNotificationAssistantImpl$w) o2).$init(inflater);
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        inflater = api.P3.NotificationManager$a.b(o0, o1, o2, o3, i4, o5);
        i0 = ((api.P3.NotificationId) inflater).a();
        o0 = api.java.lang.Integer.valueOf(i0);
        ((api.java.util.Map) notificationIds).put(o0, inflater);
        notificationIds = ((api.H0.PlusManagerNotificationAssistantImpl) self).uiSettingsManager;
        ((api.kotlin.jvm.functions.Function2) saver).invoke(notificationIds, notification);
        return;
    }

    /** a(I)V */
    public static void a(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).singleThread;
        o1 = api.H0.PlusManagerNotificationAssistantImpl$q.$allocate();
        ((api.H0.PlusManagerNotificationAssistantImpl$q) o1).$init(self, id);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** b(LH0/i;)V */
    public static void b(Object self, Object plusState) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "plusState";
        api.kotlin.jvm.internal.Intrinsics.f(plusState, o0);
        o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).singleThread;
        o1 = api.H0.PlusManagerNotificationAssistantImpl$r.$allocate();
        ((api.H0.PlusManagerNotificationAssistantImpl$r) o1).$init(plusState, self);
        ((api.p2.WorkExecutor$O) o0).a(o1);
        return;
    }

    /** p(Ljava/util/Map;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg1).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationManager;
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.P3.NotificationId.class);
                    ((api.P3.BaseNotificationManager) o2).k(o1);
                    block = 1; continue;
                case 3:
                    ((api.java.util.Map) arg1).clear();
                    return;
            }
        }
    }

    /** q(LH0/h$b;)V */
    public static void q(Object self, Object notificationType) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$c.d;
                    iA1 = ((api.java.lang.Enum) notificationType).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    notificationType = ((api.H0.PlusManagerNotificationAssistantImpl) self).trialExpirationNotificationIds;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).p(notificationType);
                    notificationType = ((api.H0.PlusManagerNotificationAssistantImpl) self).promoNotificationIds;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).p(notificationType);
                    block = 5; continue;
                case 4:
                    notificationType = ((api.H0.PlusManagerNotificationAssistantImpl) self).licenseExpirationNotificationIds;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).p(notificationType);
                    notificationType = ((api.H0.PlusManagerNotificationAssistantImpl) self).promoNotificationIds;
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).p(notificationType);
                case 5:
                    return;
            }
        }
    }

    /** r()Ljava/lang/Integer; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W2.PackageManagerWrapper.a;
                    o1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).context;
                    o0 = ((api.W2.PackageManagerWrapper) o0).e(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.android.content.pm.PackageInfo) o0).firstInstallTime;
                    l2 = api.java.lang.System.currentTimeMillis();
                    i0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).u(l2, l0);
                    o0 = api.java.lang.Integer.valueOf(i0);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** s(LH0/i$n;)Ljava/lang/Integer; */
    public static Object s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H0.PlusState$n) arg1).b();
                    i1 = (o0 instanceof api.H0.PlusState$l$d ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    i1 = (o0 instanceof api.H0.PlusState$l$a ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = (o0 instanceof api.H0.PlusState$l$b ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 6:
                    i0 = (o0 instanceof api.H0.PlusState$l$c ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.H0.PlusState$n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.H0.PlusState$l$c.class);
                    arg1 = ((api.H0.PlusState$l$c) arg1).a();
                    l0 = ((api.java.util.Date) arg1).getTime();
                    l2 = api.java.lang.System.currentTimeMillis();
                    iA1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).u(l0, l2);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 8:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** t(LH0/i$s;)Ljava/lang/Integer; */
    public static Object t(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.H0.PlusState$s) arg1).getExpirationDate();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    l0 = ((api.java.util.Date) arg1).getTime();
                    l2 = api.java.lang.System.currentTimeMillis();
                    iA1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).u(l0, l2);
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** u(JJ)I */
    public static int u(Object self, long endTime, long startTime) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.H4.TruncateUnit$g.a;
        startTime = ((api.H4.TruncateUnit$g) o0).a(startTime);
        endTime = ((api.H4.TruncateUnit$g) o0).a(endTime);
        endTime = endTime - startTime;
        endTime = Double.doubleToRawLongBits((double) endTime);
        startTime = 4725570615333879808L;
        endTime = Double.doubleToRawLongBits(Double.longBitsToDouble(endTime) / Double.longBitsToDouble(startTime));
        iA1 = api.D6.a.c(Double.longBitsToDouble(endTime));
        return iA1;
    }

    /** v(LJ3/a;Landroid/content/Context;)V */
    public static void v(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m6.Tuples$s.$allocate();
                    i1 = api.e.j.C;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = api.e.j.B;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o3 = api.x.EventName.CallToBuyNotificationOne;
                    ((api.m6.Tuples$s) o0).$init(o1, o2, o3);
                    o1 = api.m6.Tuples$s.$allocate();
                    i2 = api.e.j.G;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = api.e.j.F;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o4 = api.x.EventName.CallToBuyNotificationTwo;
                    ((api.m6.Tuples$s) o1).$init(o2, o3, o4);
                    o2 = api.m6.Tuples$s.$allocate();
                    i3 = api.e.j.E;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i4 = api.e.j.D;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    o5 = api.x.EventName.CallToBuyNotificationThree;
                    ((api.m6.Tuples$s) o2).$init(o3, o4, o5);
                    o3 = api.m6.Tuples$s.$allocate();
                    i4 = api.e.j.A;
                    o4 = api.java.lang.Integer.valueOf(i4);
                    i5 = api.e.j.z;
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o6 = api.x.EventName.CallToBuyNotificationFour;
                    ((api.m6.Tuples$s) o3).$init(o4, o5, o6);
                    o0 = new api.m6.Tuples$s[] {(api.m6.Tuples$s) o0, (api.m6.Tuples$s) o1, (api.m6.Tuples$s) o2, (api.m6.Tuples$s) o3};
                    o0 = api.n6.q.p(o0);
                    o0 = api.n6.q.f(o0);
                    o0 = api.n6.q.m0(o0);
                    o0 = bridge.Runtime.cast(o0, api.m6.Tuples$s.class);
                    o1 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    o2 = ((api.m6.Tuples$s) o0).d();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    ((api.e4.TextHolder) o1).f(i2);
                    o1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    o2 = ((api.m6.Tuples$s) o0).e();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Number.class);
                    i2 = ((api.java.lang.Number) o2).intValue();
                    ((api.e4.TextHolder) o1).f(i2);
                    o1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o2 = api.M2.EventEntity.$allocate();
                    o0 = ((api.m6.Tuples$s) o0).f();
                    o0 = bridge.Runtime.cast(o0, api.x.EventName.class);
                    o0 = ((api.x.EventName) o0).getTitle();
                    o3 = api.x.EventRefererPage.Background;
                    o3 = ((api.x.EventRefererPage) o3).getTitle();
                    ((api.M2.EventEntity) o2).$init(o0, o3);
                    ((api.M2.EventsManager) o1).b(o2);
                    i0 = api.e.d.b;
                    ((api.J3.NotificationBuilderPackager) arg1).w(i0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationIntentFactory;
                    o1 = api.Q1.NotificationRoute.CallToBuy;
                    arg2 = ((api.Q1.NotificationIntentFactory) o0).b(arg2, o1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o0 = api.K3.PendingIntentReceiver.Activity;
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$d.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$d) o1).$init(arg2);
                    ((api.J3.NotificationBuilderPackager) arg1).q(o0, o1);
                case 2:
                    return;
            }
        }
    }

    /** w(LJ3/a;Lo1/j;Landroid/content/Context;)V */
    public static void w(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.o1.LicenseExpirationNotification) arg2).d();
                    i0 = -1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA2 = i0;
                    block = 3; continue;
                case 2:
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$c.b;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o1)[iA2];
                case 3:
                    if (iA2 == i0) { block = 15; continue; }
                case 4:
                    i0 = 1;
                    if (iA2 == i0) { block = 12; continue; }
                case 5:
                    i0 = 2;
                    if (iA2 == i0) { block = 11; continue; }
                case 6:
                    i0 = 3;
                    if (iA2 == i0) { block = 10; continue; }
                case 7:
                    i0 = 4;
                    if (iA2 == i0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.L0;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    i0 = api.e.j.K0;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o0 = api.M2.EventEntity.$allocate();
                    o1 = api.x.EventName.NotificationExpiredLicenseExpiration;
                    o1 = ((api.x.EventName) o1).getTitle();
                    o2 = api.x.EventRefererPage.Background;
                    o2 = ((api.x.EventRefererPage) o2).getTitle();
                    ((api.M2.EventEntity) o0).$init(o1, o2);
                    ((api.M2.EventsManager) arg2).b(o0);
                    block = 13; continue;
                case 10:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.N0;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    i0 = api.e.j.M0;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o0 = api.M2.EventEntity.$allocate();
                    o1 = api.x.EventName.NotificationLicenseExpirationLessThanADay;
                    o1 = ((api.x.EventName) o1).getTitle();
                    o2 = api.x.EventRefererPage.Background;
                    o2 = ((api.x.EventRefererPage) o2).getTitle();
                    ((api.M2.EventEntity) o0).$init(o1, o2);
                    ((api.M2.EventsManager) arg2).b(o0);
                    block = 13; continue;
                case 11:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.P0;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    i0 = api.e.j.O0;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o0 = api.M2.EventEntity.$allocate();
                    o1 = api.x.EventName.NotificationLicenseExpirationOneDayTitle;
                    o1 = ((api.x.EventName) o1).getTitle();
                    o2 = api.x.EventRefererPage.Background;
                    o2 = ((api.x.EventRefererPage) o2).getTitle();
                    ((api.M2.EventEntity) o0).$init(o1, o2);
                    ((api.M2.EventsManager) arg2).b(o0);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.R0;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    i0 = api.e.j.Q0;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    o0 = api.M2.EventEntity.$allocate();
                    o1 = api.x.EventName.NotificationLicenseExpirationTwoWeeks;
                    o1 = ((api.x.EventName) o1).getTitle();
                    o2 = api.x.EventRefererPage.Background;
                    o2 = ((api.x.EventRefererPage) o2).getTitle();
                    ((api.M2.EventEntity) o0).$init(o1, o2);
                    ((api.M2.EventsManager) arg2).b(o0);
                case 13:
                    iA2 = api.e.d.b;
                    ((api.J3.NotificationBuilderPackager) arg1).w(iA2);
                    arg2 = ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationIntentFactory;
                    o0 = api.Q1.NotificationRoute.AboutLicense;
                    arg2 = ((api.Q1.NotificationIntentFactory) arg2).b(arg3, o0);
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    arg3 = api.K3.PendingIntentReceiver.Activity;
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$e.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$e) o0).$init(arg2);
                    ((api.J3.NotificationBuilderPackager) arg1).q(arg3, o0);
                case 15:
                    return;
            }
        }
    }

    /** x(LJ3/a;Lcom/adguard/android/storage/PromoNotification;LF0/a;Landroid/content/Context;)V */
    public static void x(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.F0.ExtTrialInfo) arg3).a();
                    o1 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (arg3 == null) { block = 7; continue; }
                case 4:
                    arg3 = ((api.F0.ExtTrialInfo) arg3).b();
                    if (arg3 == null) { block = 7; continue; }
                case 5:
                    i2 = ((api.java.lang.Number) arg3).intValue();
                    if (i2 <= 0) { block = 7; continue; }
                case 6:
                    o1 = arg3;
                case 7:
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    iA3 = ((api.java.lang.Integer) o1).intValue();
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).y(arg1, arg2, arg4, iA3);
                    return;
                case 10:
                    ((api.H0.PlusManagerNotificationAssistantImpl) self).z(arg1, arg2, arg4);
                    return;
            }
        }
    }

    /** y(LJ3/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;I)V */
    public static void y(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i0 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.d.b;
                    ((api.J3.NotificationBuilderPackager) arg1).w(i0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationIntentFactory;
                    o1 = api.Q1.NotificationRoute.Promo;
                    o0 = ((api.Q1.NotificationIntentFactory) o0).b(arg3, o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.K3.PendingIntentReceiver.Activity;
                    o2 = api.H0.PlusManagerNotificationAssistantImpl$f.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$f) o2).$init(o0);
                    ((api.J3.NotificationBuilderPackager) arg1).q(o1, o2);
                case 2:
                    o0 = api.H0.PlusManagerNotificationAssistantImpl$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) o0)[iA2];
                    i0 = 1;
                    if (iA2 == i0) { block = 12; continue; }
                case 3:
                    i0 = 2;
                    o1 = "getString(...)";
                    if (iA2 == i0) { block = 11; continue; }
                case 4:
                    i0 = 3;
                    if (iA2 == i0) { block = 10; continue; }
                case 5:
                    i0 = 4;
                    if (iA2 == i0) { block = 9; continue; }
                case 6:
                    i0 = 5;
                    if (iA2 == i0) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.y1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.x1;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    arg2 = ((api.android.content.Context) arg3).getString(iA2, oA4);
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o1);
                    ((api.e4.TextHolder) arg1).g(arg2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialAvailableTenDays;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    oA4 = api.x.EventRefererPage.Background;
                    oA4 = ((api.x.EventRefererPage) oA4).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, oA4);
                    ((api.M2.EventsManager) arg1).b(arg2);
                    block = 13; continue;
                case 9:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.t1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.s1;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    arg2 = ((api.android.content.Context) arg3).getString(iA2, oA4);
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o1);
                    ((api.e4.TextHolder) arg1).g(arg2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialAvailableEightDays;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    oA4 = api.x.EventRefererPage.Background;
                    oA4 = ((api.x.EventRefererPage) oA4).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, oA4);
                    ((api.M2.EventsManager) arg1).b(arg2);
                    block = 13; continue;
                case 10:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.v1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.u1;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    arg2 = ((api.android.content.Context) arg3).getString(iA2, oA4);
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o1);
                    ((api.e4.TextHolder) arg1).g(arg2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialAvailableFiveDays;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    oA4 = api.x.EventRefererPage.Background;
                    oA4 = ((api.x.EventRefererPage) oA4).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, oA4);
                    ((api.M2.EventsManager) arg1).b(arg2);
                    block = 13; continue;
                case 11:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.j.A1;
                    ((api.e4.TextHolder) arg2).f(i0);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.z1;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = new api.java.lang.Object[] {(api.java.lang.Object) oA4};
                    arg2 = ((api.android.content.Context) arg3).getString(iA2, oA4);
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o1);
                    ((api.e4.TextHolder) arg1).g(arg2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialAvailableTwoDays;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    oA4 = api.x.EventRefererPage.Background;
                    oA4 = ((api.x.EventRefererPage) oA4).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, oA4);
                    ((api.M2.EventsManager) arg1).b(arg2);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    i0 = api.e.h.a;
                    o1 = api.java.lang.Integer.valueOf(arg4);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                    i2 = 0;
                    o2 = null;
                    arg3 = api.B2.StringExtensions.b(arg3, i0, arg4, i2, o1);
                    ((api.e4.TextHolder) arg2).g(arg3);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.w1;
                    ((api.e4.TextHolder) arg1).f(iA2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialAvailableOneDay;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    oA4 = api.x.EventRefererPage.Background;
                    oA4 = ((api.x.EventRefererPage) oA4).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, oA4);
                    ((api.M2.EventsManager) arg1).b(arg2);
                case 13:
                    return;
            }
        }
    }

    /** z(LJ3/a;Lcom/adguard/android/storage/PromoNotification;Landroid/content/Context;)V */
    public static void z(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.e.d.b;
                    ((api.J3.NotificationBuilderPackager) arg1).w(i0);
                    o0 = ((api.H0.PlusManagerNotificationAssistantImpl) self).notificationIntentFactory;
                    o1 = api.Q1.NotificationRoute.Promo;
                    arg3 = ((api.Q1.NotificationIntentFactory) o0).b(arg3, o1);
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    o0 = api.K3.PendingIntentReceiver.Activity;
                    o1 = api.H0.PlusManagerNotificationAssistantImpl$g.$allocate();
                    ((api.H0.PlusManagerNotificationAssistantImpl$g) o1).$init(arg3);
                    ((api.J3.NotificationBuilderPackager) arg1).q(o0, o1);
                case 2:
                    arg3 = api.H0.PlusManagerNotificationAssistantImpl$c.a;
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    iA2 = ((int[]) arg3)[iA2];
                    iA3 = 1;
                    if (iA2 == iA3) { block = 12; continue; }
                case 3:
                    iA3 = 2;
                    if (iA2 == iA3) { block = 11; continue; }
                case 4:
                    iA3 = 3;
                    if (iA2 == iA3) { block = 10; continue; }
                case 5:
                    iA3 = 4;
                    if (iA2 == iA3) { block = 9; continue; }
                case 6:
                    iA3 = 5;
                    if (iA2 == iA3) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    iA3 = api.e.j.I1;
                    ((api.e4.TextHolder) arg2).f(iA3);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.H1;
                    ((api.e4.TextHolder) arg1).f(iA2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialUnavailableTenDays;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    o0 = api.x.EventRefererPage.Background;
                    o0 = ((api.x.EventRefererPage) o0).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, o0);
                    ((api.M2.EventsManager) arg1).b(arg2);
                    block = 13; continue;
                case 9:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    iA3 = api.e.j.C1;
                    ((api.e4.TextHolder) arg2).f(iA3);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.B1;
                    ((api.e4.TextHolder) arg1).f(iA2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialUnavailableEightDays;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    o0 = api.x.EventRefererPage.Background;
                    o0 = ((api.x.EventRefererPage) o0).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, o0);
                    ((api.M2.EventsManager) arg1).b(arg2);
                    block = 13; continue;
                case 10:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    iA3 = api.e.j.E1;
                    ((api.e4.TextHolder) arg2).f(iA3);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.D1;
                    ((api.e4.TextHolder) arg1).f(iA2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialUnavailableFiveDays;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    o0 = api.x.EventRefererPage.Background;
                    o0 = ((api.x.EventRefererPage) o0).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, o0);
                    ((api.M2.EventsManager) arg1).b(arg2);
                    block = 13; continue;
                case 11:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    iA3 = api.e.j.K1;
                    ((api.e4.TextHolder) arg2).f(iA3);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.J1;
                    ((api.e4.TextHolder) arg1).f(iA2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialUnavailableTwoDays;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    o0 = api.x.EventRefererPage.Background;
                    o0 = ((api.x.EventRefererPage) o0).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, o0);
                    ((api.M2.EventsManager) arg1).b(arg2);
                    block = 13; continue;
                case 12:
                    arg2 = ((api.J3.NotificationBuilderPackager) arg1).p();
                    iA3 = api.e.j.G1;
                    ((api.e4.TextHolder) arg2).f(iA3);
                    arg1 = ((api.J3.NotificationBuilderPackager) arg1).j();
                    iA2 = api.e.j.F1;
                    ((api.e4.TextHolder) arg1).f(iA2);
                    arg1 = ((api.H0.PlusManagerNotificationAssistantImpl) self).eventsManager;
                    arg2 = api.M2.EventEntity.$allocate();
                    arg3 = api.x.EventName.NotificationTrialUnavailableOneDay;
                    arg3 = ((api.x.EventName) arg3).getTitle();
                    o0 = api.x.EventRefererPage.Background;
                    o0 = ((api.x.EventRefererPage) o0).getTitle();
                    ((api.M2.EventEntity) arg2).$init(arg3, o0);
                    ((api.M2.EventsManager) arg1).b(arg2);
                case 13:
                    return;
            }
        }
    }
}
