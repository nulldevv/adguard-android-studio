package lowered.o1;

/** PersistedFirewallNotificationRule.kt (o1.k) */
public final class PersistedFirewallNotificationRule {
    /** Ljava/util/List; */
    public Object packageNames;
    public boolean notificationEnabled;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        i2 = 0;
        o2 = null;
        ((api.o1.PersistedFirewallNotificationRule) self).$init(o2, i0, i1, o2);
        return;
    }

    /** <init>(Ljava/util/List;Z)V */
    public static void initialize$2(Object self, Object packageNames, int notificationEnabled) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.f(packageNames, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o1.PersistedFirewallNotificationRule) self).packageNames = packageNames;
        ((api.o1.PersistedFirewallNotificationRule) self).notificationEnabled = notificationEnabled;
        return;
    }

    /** <init>(Ljava/util/List;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.q.m();
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = 1;
                case 4:
                    ((api.o1.PersistedFirewallNotificationRule) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(Lf3/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.o1.PersistedFirewallNotificationRule) self).b(arg1);
        return arg1;
    }

    /** b(Lf3/a;)Lo1/k; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = "notificationEnabled";
                    o0 = ((api.f3.DeserializedJsonView) view).g(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 1;
                case 3:
                    o1 = "packageNames";
                    o2 = api.o1.PersistedFirewallNotificationRule$a.e;
                    view = ((api.f3.DeserializedJsonView) view).m(o1, o2);
                    if (view == null) { block = 6; continue; }
                case 4:
                    view = api.n6.q.j0(view);
                    if (view == null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    view = api.n6.q.m();
                case 7:
                    o1 = api.o1.PersistedFirewallNotificationRule.$allocate();
                    ((api.o1.PersistedFirewallNotificationRule) o1).$init(view, i0);
                    return o1;
            }
        }
    }

    /** c()Z */
    public static int getNotificationEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o1.PersistedFirewallNotificationRule) self).notificationEnabled;
        return i0;
    }

    /** d()Ljava/util/List; */
    public static Object getPackageNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o1.PersistedFirewallNotificationRule) self).packageNames;
        return o0;
    }

    /** e(Z)V */
    public static void setNotificationEnabled(Object self, int arg1) throws Throwable {
        ((api.o1.PersistedFirewallNotificationRule) self).notificationEnabled = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.o1.PersistedFirewallNotificationRule ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = ((api.o1.PersistedFirewallNotificationRule) self).packageNames;
                    other = bridge.Runtime.cast(other, api.o1.PersistedFirewallNotificationRule.class);
                    o3 = ((api.o1.PersistedFirewallNotificationRule) other).packageNames;
                    if (o1 != null) { block = 7; continue; }
                case 5:
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    block = 17; continue;
                case 7:
                    if (o1 == null) { block = 20; continue; }
                case 8:
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    block = 20; continue;
                case 10:
                    i4 = ((api.java.util.Collection) o1).size();
                    i5 = ((api.java.util.Collection) o3).size();
                    if (i4 == i5) { block = 12; continue; }
                case 11:
                    block = 20; continue;
                case 12:
                    o1 = api.n6.q.b1(o1);
                    o3 = ((api.java.util.Collection) o3).iterator();
                case 13:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 17; continue; }
                case 14:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i5 = ((api.java.util.List) o1).contains(o4);
                    if (i5 != 0) { block = 16; continue; }
                case 15:
                    block = 20; continue;
                case 16:
                    ((api.java.util.List) o1).remove(o4);
                    block = 13; continue;
                case 17:
                    i1 = ((api.o1.PersistedFirewallNotificationRule) self).notificationEnabled;
                    iA1 = ((api.o1.PersistedFirewallNotificationRule) other).notificationEnabled;
                    if (i1 == iA1) { block = 19; continue; }
                case 18:
                    return i2;
                case 19:
                    return i0;
                case 20:
                    return i2;
            }
        }
    }

    /** f(Ljava/util/List;)V */
    public static void setPackageNames(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.o1.PersistedFirewallNotificationRule) self).packageNames = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.o1.PersistedFirewallNotificationRule) self).packageNames;
        o0 = api.n6.q.d1(o0);
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.o1.PersistedFirewallNotificationRule) self).notificationEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(view, o0);
        o0 = ((api.o1.PersistedFirewallNotificationRule) self).packageNames;
        o1 = api.o1.PersistedFirewallNotificationRule$b.e;
        o2 = "packageNames";
        ((api.f3.SerializedJsonView) view).e(o2, o0, o1);
        i0 = ((api.o1.PersistedFirewallNotificationRule) self).notificationEnabled;
        o0 = api.java.lang.Boolean.valueOf(i0);
        o1 = "notificationEnabled";
        ((api.f3.SerializedJsonView) view).l(o1, o0);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = ((api.o1.PersistedFirewallNotificationRule) self).packageNames;
        i1 = ((api.o1.PersistedFirewallNotificationRule) self).notificationEnabled;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "PersistedFirewallNotificationRule(packageNames=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", notificationEnabled=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$3(i1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
