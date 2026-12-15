package lowered.V2;

/** RecentActivityViewModel.kt (V2.l$i) */
public final class RecentActivityViewModel$i {
    public long eventId;
    public String packageName;
    public String title;
    public String summary;
    /** LV2/l$j; */
    public Object viewState;
    public long startedTime;
    public boolean highContrastTheme;
    public boolean isFailed;

    /** <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZ)V */
    public static void initialize(Object self, long eventId, Object packageName, Object title, Object summary, Object viewState, long startedTime, int highContrastTheme, int isFailed) throws Throwable {
        Object o0 = null;
        o0 = "packageName";
        api.kotlin.jvm.internal.Intrinsics.g(packageName, o0);
        o0 = "viewState";
        api.kotlin.jvm.internal.Intrinsics.g(viewState, o0);
        ((api.java.lang.Object) self).$init();
        ((api.V2.RecentActivityViewModel$i) self).eventId = eventId;
        ((api.V2.RecentActivityViewModel$i) self).packageName = packageName;
        ((api.V2.RecentActivityViewModel$i) self).title = title;
        ((api.V2.RecentActivityViewModel$i) self).summary = summary;
        ((api.V2.RecentActivityViewModel$i) self).viewState = viewState;
        ((api.V2.RecentActivityViewModel$i) self).startedTime = startedTime;
        ((api.V2.RecentActivityViewModel$i) self).highContrastTheme = highContrastTheme;
        ((api.V2.RecentActivityViewModel$i) self).isFailed = isFailed;
        return;
    }

    /** <init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, long arg1, Object arg2, Object arg3, Object arg4, Object arg5, long arg6, int arg7, int arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i10 = 0, i11 = 0;
        long l2 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9;
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i11 = i0;
                    block = 3; continue;
                case 2:
                    i11 = arg8;
                case 3:
                    o1 = self;
                    l2 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    l8 = arg6;
                    i10 = arg7;
                    ((api.V2.RecentActivityViewModel$i) o1).$init(l2, o4, o5, o6, o7, l8, i10, i11);
                    return;
            }
        }
    }

    /** a()J */
    public static long getEventId(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.V2.RecentActivityViewModel$i) self).eventId;
        return l0;
    }

    /** b()Z */
    public static int getHighContrastTheme(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V2.RecentActivityViewModel$i) self).highContrastTheme;
        return i0;
    }

    /** c()Ljava/lang/String; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel$i) self).packageName;
        return o0;
    }

    /** d()J */
    public static long getStartedTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.V2.RecentActivityViewModel$i) self).startedTime;
        return l0;
    }

    /** e()Ljava/lang/String; */
    public static Object getSummary(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel$i) self).summary;
        return o0;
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
                    i1 = (other instanceof api.V2.RecentActivityViewModel$i ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.V2.RecentActivityViewModel$i.class);
                    l3 = ((api.V2.RecentActivityViewModel$i) self).eventId;
                    l5 = ((api.V2.RecentActivityViewModel$i) other).eventId;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.V2.RecentActivityViewModel$i) self).packageName;
                    o3 = ((api.V2.RecentActivityViewModel$i) other).packageName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.V2.RecentActivityViewModel$i) self).title;
                    o3 = ((api.V2.RecentActivityViewModel$i) other).title;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.V2.RecentActivityViewModel$i) self).summary;
                    o3 = ((api.V2.RecentActivityViewModel$i) other).summary;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.V2.RecentActivityViewModel$i) self).viewState;
                    o3 = ((api.V2.RecentActivityViewModel$i) other).viewState;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.V2.RecentActivityViewModel$i) self).startedTime;
                    l5 = ((api.V2.RecentActivityViewModel$i) other).startedTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.V2.RecentActivityViewModel$i) self).highContrastTheme;
                    i3 = ((api.V2.RecentActivityViewModel$i) other).highContrastTheme;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.V2.RecentActivityViewModel$i) self).isFailed;
                    iA1 = ((api.V2.RecentActivityViewModel$i) other).isFailed;
                    if (i1 == iA1) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel$i) self).title;
        return o0;
    }

    /** g()LV2/l$j; */
    public static Object getViewState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel$i) self).viewState;
        return o0;
    }

    /** h()Z */
    public static int isFailed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V2.RecentActivityViewModel$i) self).isFailed;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.V2.RecentActivityViewModel$i) self).eventId;
                    i0 = api.java.lang.Long.$hashCode(l0);
                    i0 = i0 * 31;
                    o1 = ((api.V2.RecentActivityViewModel$i) self).packageName;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V2.RecentActivityViewModel$i) self).title;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.String) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.V2.RecentActivityViewModel$i) self).summary;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o1).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o1 = ((api.V2.RecentActivityViewModel$i) self).viewState;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.V2.RecentActivityViewModel$i) self).startedTime;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.V2.RecentActivityViewModel$i) self).highContrastTheme;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.V2.RecentActivityViewModel$i) self).isFailed;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null;
        int i8 = 0, i9 = 0;
        long l0 = 0L, l6 = 0L;
        l0 = ((api.V2.RecentActivityViewModel$i) self).eventId;
        o2 = ((api.V2.RecentActivityViewModel$i) self).packageName;
        o3 = ((api.V2.RecentActivityViewModel$i) self).title;
        o4 = ((api.V2.RecentActivityViewModel$i) self).summary;
        o5 = ((api.V2.RecentActivityViewModel$i) self).viewState;
        l6 = ((api.V2.RecentActivityViewModel$i) self).startedTime;
        i8 = ((api.V2.RecentActivityViewModel$i) self).highContrastTheme;
        i9 = ((api.V2.RecentActivityViewModel$i) self).isFailed;
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "FilteringLogToShow(eventId=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append(l0);
        o0 = ", packageName=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o2);
        o0 = ", title=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o3);
        o0 = ", summary=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(o4);
        o0 = ", viewState=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o5);
        o0 = ", startedTime=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(l6);
        o0 = ", highContrastTheme=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i8);
        o0 = ", isFailed=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i9);
        o0 = ")";
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
