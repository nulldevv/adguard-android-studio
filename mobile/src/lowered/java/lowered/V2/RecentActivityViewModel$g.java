package lowered.V2;

/** RecentActivityViewModel.kt (V2.l$g) */
public final class RecentActivityViewModel$g {
    /** Ljava/util/List; */
    public Object eventsToShow;
    /** LV2/l$h; */
    public Object exportState;
    public boolean filtersCustomized;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        i4 = 7;
        i5 = 0;
        o5 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o0 = self;
        ((api.V2.RecentActivityViewModel$g) o0).$init(o1, o2, i3, i4, o5);
        return;
    }

    /** <init>(Ljava/util/List;LV2/l$h;Z)V */
    public static void initialize$2(Object self, Object eventsToShow, Object exportState, int filtersCustomized) throws Throwable {
        Object o0 = null;
        o0 = "eventsToShow";
        api.kotlin.jvm.internal.Intrinsics.g(eventsToShow, o0);
        o0 = "exportState";
        api.kotlin.jvm.internal.Intrinsics.g(exportState, o0);
        ((api.java.lang.Object) self).$init();
        ((api.V2.RecentActivityViewModel$g) self).eventsToShow = eventsToShow;
        ((api.V2.RecentActivityViewModel$g) self).exportState = exportState;
        ((api.V2.RecentActivityViewModel$g) self).filtersCustomized = filtersCustomized;
        return;
    }

    /** <init>(Ljava/util/List;LV2/l$h;ZILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA3 = null;
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                case 2:
                    iA5 = arg4 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.V2.RecentActivityViewModel$h$b.a;
                case 4:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 6; continue; }
                case 5:
                    arg3 = 0;
                    oA3 = null;
                case 6:
                    ((api.V2.RecentActivityViewModel$g) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** b(LV2/l$g;Ljava/util/List;LV2/l$h;ZILjava/lang/Object;)LV2/l$g; */
    public static Object b(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.V2.RecentActivityViewModel$g) arg1).eventsToShow;
                case 2:
                    iA5 = arg5 & 2;
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.V2.RecentActivityViewModel$g) arg1).exportState;
                case 4:
                    arg5 = arg5 & 4;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.V2.RecentActivityViewModel$g) arg1).filtersCustomized;
                case 6:
                    arg1 = ((api.V2.RecentActivityViewModel$g) arg1).a(arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** a(Ljava/util/List;LV2/l$h;Z)LV2/l$g; */
    public static Object a(Object self, Object eventsToShow, Object exportState, int filtersCustomized) throws Throwable {
        Object o0 = null;
        o0 = "eventsToShow";
        api.kotlin.jvm.internal.Intrinsics.g(eventsToShow, o0);
        o0 = "exportState";
        api.kotlin.jvm.internal.Intrinsics.g(exportState, o0);
        o0 = api.V2.RecentActivityViewModel$g.$allocate();
        ((api.V2.RecentActivityViewModel$g) o0).$init(eventsToShow, exportState, filtersCustomized);
        return o0;
    }

    /** c()Ljava/util/List; */
    public static Object getEventsToShow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel$g) self).eventsToShow;
        return o0;
    }

    /** d()LV2/l$h; */
    public static Object getExportState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V2.RecentActivityViewModel$g) self).exportState;
        return o0;
    }

    /** e()Z */
    public static int getFiltersCustomized(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.V2.RecentActivityViewModel$g) self).filtersCustomized;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.V2.RecentActivityViewModel$g ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.V2.RecentActivityViewModel$g.class);
                    o1 = ((api.V2.RecentActivityViewModel$g) self).eventsToShow;
                    o3 = ((api.V2.RecentActivityViewModel$g) other).eventsToShow;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.V2.RecentActivityViewModel$g) self).exportState;
                    o3 = ((api.V2.RecentActivityViewModel$g) other).exportState;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.V2.RecentActivityViewModel$g) self).filtersCustomized;
                    iA1 = ((api.V2.RecentActivityViewModel$g) other).filtersCustomized;
                    if (i1 == iA1) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.V2.RecentActivityViewModel$g) self).eventsToShow;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.V2.RecentActivityViewModel$g) self).exportState;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.V2.RecentActivityViewModel$g) self).filtersCustomized;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0;
        o0 = ((api.V2.RecentActivityViewModel$g) self).eventsToShow;
        o1 = ((api.V2.RecentActivityViewModel$g) self).exportState;
        i2 = ((api.V2.RecentActivityViewModel$g) self).filtersCustomized;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "Configuration(eventsToShow=";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(o0);
        o0 = ", exportState=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o0 = ", filtersCustomized=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(i2);
        o0 = ")";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
