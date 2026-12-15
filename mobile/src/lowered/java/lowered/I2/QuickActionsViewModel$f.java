package lowered.I2;

/** QuickActionsViewModel.kt (I2.W$f) */
public final class QuickActionsViewModel$f {
    /** LH/C; */
    public Object activity;
    public long timeStamp;
    /** Ljava/util/List; */
    public Object appNames;
    public String packageName;
    /** LI2/W$c; */
    public Object firewallState;
    /** LX4/a; */
    public Object colorStrategy;
    public boolean notificationEnabled;
    public boolean isTemporaryAllowed;

    /** <init>(LH/C;JLjava/util/List;Ljava/lang/String;LI2/W$c;LX4/a;ZZ)V */
    public static void initialize(Object self, Object activity, long timeStamp, Object appNames, Object packageName, Object firewallState, Object colorStrategy, int notificationEnabled, int isTemporaryAllowed) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "appNames";
        api.kotlin.jvm.internal.Intrinsics.g(appNames, o0);
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = "firewallState";
        api.kotlin.jvm.internal.Intrinsics.g(firewallState, o0);
        o0 = "colorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(colorStrategy, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.QuickActionsViewModel$f) self).activity = activity;
        ((api.I2.QuickActionsViewModel$f) self).timeStamp = timeStamp;
        ((api.I2.QuickActionsViewModel$f) self).appNames = appNames;
        ((api.I2.QuickActionsViewModel$f) self).packageName = packageName;
        ((api.I2.QuickActionsViewModel$f) self).firewallState = firewallState;
        ((api.I2.QuickActionsViewModel$f) self).colorStrategy = colorStrategy;
        ((api.I2.QuickActionsViewModel$f) self).notificationEnabled = notificationEnabled;
        ((api.I2.QuickActionsViewModel$f) self).isTemporaryAllowed = isTemporaryAllowed;
        return;
    }

    /** a()LH/C; */
    public static Object getActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.QuickActionsViewModel$f) self).activity;
        return o0;
    }

    /** b()Ljava/util/List; */
    public static Object getAppNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.QuickActionsViewModel$f) self).appNames;
        return o0;
    }

    /** c()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.QuickActionsViewModel$f) self).colorStrategy;
        return o0;
    }

    /** d()LI2/W$c; */
    public static Object getFirewallState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.QuickActionsViewModel$f) self).firewallState;
        return o0;
    }

    /** e()Z */
    public static int getNotificationEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.QuickActionsViewModel$f) self).notificationEnabled;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.I2.QuickActionsViewModel$f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I2.QuickActionsViewModel$f.class);
                    o1 = ((api.I2.QuickActionsViewModel$f) self).activity;
                    o3 = ((api.I2.QuickActionsViewModel$f) other).activity;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    l3 = ((api.I2.QuickActionsViewModel$f) self).timeStamp;
                    l5 = ((api.I2.QuickActionsViewModel$f) other).timeStamp;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.QuickActionsViewModel$f) self).appNames;
                    o3 = ((api.I2.QuickActionsViewModel$f) other).appNames;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.QuickActionsViewModel$f) self).packageName;
                    o3 = ((api.I2.QuickActionsViewModel$f) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I2.QuickActionsViewModel$f) self).firewallState;
                    o3 = ((api.I2.QuickActionsViewModel$f) other).firewallState;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.I2.QuickActionsViewModel$f) self).colorStrategy;
                    o3 = ((api.I2.QuickActionsViewModel$f) other).colorStrategy;
                    if (o1 == o3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.QuickActionsViewModel$f) self).notificationEnabled;
                    i3 = ((api.I2.QuickActionsViewModel$f) other).notificationEnabled;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.QuickActionsViewModel$f) self).isTemporaryAllowed;
                    iA1 = ((api.I2.QuickActionsViewModel$f) other).isTemporaryAllowed;
                    if (i1 == iA1) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.QuickActionsViewModel$f) self).packageName;
        return o0;
    }

    /** g()J */
    public static long getTimeStamp(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.I2.QuickActionsViewModel$f) self).timeStamp;
        return l0;
    }

    /** h()Z */
    public static int isTemporaryAllowed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.QuickActionsViewModel$f) self).isTemporaryAllowed;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        o0 = ((api.I2.QuickActionsViewModel$f) self).activity;
        i0 = ((api.H.NetworkActivityEvent) o0).$hashCode();
        i0 = i0 * 31;
        l1 = ((api.I2.QuickActionsViewModel$f) self).timeStamp;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.QuickActionsViewModel$f) self).appNames;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.QuickActionsViewModel$f) self).packageName;
        i1 = ((api.java.lang.String) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.QuickActionsViewModel$f) self).firewallState;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.I2.QuickActionsViewModel$f) self).colorStrategy;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.QuickActionsViewModel$f) self).notificationEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.QuickActionsViewModel$f) self).isTemporaryAllowed;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null, o10 = null;
        int i7 = 0, i8 = 0;
        long l1 = 0L;
        o0 = ((api.I2.QuickActionsViewModel$f) self).activity;
        l1 = ((api.I2.QuickActionsViewModel$f) self).timeStamp;
        o3 = ((api.I2.QuickActionsViewModel$f) self).appNames;
        o4 = ((api.I2.QuickActionsViewModel$f) self).packageName;
        o5 = ((api.I2.QuickActionsViewModel$f) self).firewallState;
        o6 = ((api.I2.QuickActionsViewModel$f) self).colorStrategy;
        i7 = ((api.I2.QuickActionsViewModel$f) self).notificationEnabled;
        i8 = ((api.I2.QuickActionsViewModel$f) self).isTemporaryAllowed;
        o9 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o9).$init();
        o10 = "QuickActionCardInfo(activity=";
        ((api.java.lang.StringBuilder) o9).append(o10);
        ((api.java.lang.StringBuilder) o9).append$2(o0);
        o0 = ", timeStamp=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(l1);
        o0 = ", appNames=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o3);
        o0 = ", packageName=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append(o4);
        o0 = ", firewallState=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o5);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o6);
        o0 = ", notificationEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i7);
        o0 = ", isTemporaryAllowed=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i8);
        o0 = ")";
        ((api.java.lang.StringBuilder) o9).append(o0);
        o0 = ((api.java.lang.StringBuilder) o9).$toString();
        return o0;
    }
}
