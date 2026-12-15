package lowered.o2;

/** RowDynamic.kt (o2.p0) */
public final class RowDynamic {
    /** Lt7/a; */
    public Object summary;
    /** Lt7/a; */
    public Object note;
    /** Lkotlin/jvm/functions/Function1; */
    public Object colorStrategy;
    /** Lt7/a; */
    public Object snack;
    /** Lt7/a; */
    public Object customContent;
    /** Ljava/util/Set; */
    public Object deps;
    /** Ljava/util/Set; */
    public Object storageKeys;
    /** Ljava/util/Set; */
    public Object events;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        i9 = 255;
        i10 = 0;
        o10 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        o0 = self;
        ((api.o2.RowDynamic) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, i9, o10);
        return;
    }

    /** <init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V */
    public static void initialize$2(Object self, Object summary, Object note, Object colorStrategy, Object snack, Object customContent, Object deps, Object storageKeys, Object events) throws Throwable {
        Object o0 = null;
        o0 = "deps";
        api.kotlin.jvm.internal.Intrinsics.g(deps, o0);
        o0 = "storageKeys";
        api.kotlin.jvm.internal.Intrinsics.g(storageKeys, o0);
        o0 = "events";
        api.kotlin.jvm.internal.Intrinsics.g(events, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o2.RowDynamic) self).summary = summary;
        ((api.o2.RowDynamic) self).note = note;
        ((api.o2.RowDynamic) self).colorStrategy = colorStrategy;
        ((api.o2.RowDynamic) self).snack = snack;
        ((api.o2.RowDynamic) self).customContent = customContent;
        ((api.o2.RowDynamic) self).deps = deps;
        ((api.o2.RowDynamic) self).storageKeys = storageKeys;
        ((api.o2.RowDynamic) self).events = events;
        return;
    }

    /** <init>(Lt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9;
                    i1 = i0 & 1;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = o2;
                    block = 3; continue;
                case 2:
                    o1 = arg1;
                case 3:
                    i3 = i0 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = o2;
                    block = 6; continue;
                case 5:
                    o3 = arg2;
                case 6:
                    i4 = i0 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = o2;
                    block = 9; continue;
                case 8:
                    o4 = arg3;
                case 9:
                    i5 = i0 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = o2;
                    block = 12; continue;
                case 11:
                    o5 = arg4;
                case 12:
                    i6 = i0 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    o2 = arg5;
                case 15:
                    i6 = i0 & 32;
                    if (i6 == 0) { block = 17; continue; }
                case 16:
                    o6 = api.f7.V.d();
                    block = 18; continue;
                case 17:
                    o6 = arg6;
                case 18:
                    i7 = i0 & 64;
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    o7 = api.f7.V.d();
                    block = 21; continue;
                case 20:
                    o7 = arg7;
                case 21:
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = api.f7.V.d();
                    block = 24; continue;
                case 23:
                    o0 = arg8;
                case 24:
                    arg1 = self;
                    arg2 = o1;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o2;
                    arg7 = o6;
                    arg8 = o7;
                    oA9 = o0;
                    ((api.o2.RowDynamic) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, arg8, oA9);
                    return;
            }
        }
    }

    /** a()Lkotlin/jvm/functions/Function1; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowDynamic) self).colorStrategy;
        return o0;
    }

    /** b()Lt7/a; */
    public static Object getCustomContent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowDynamic) self).customContent;
        return o0;
    }

    /** c()Ljava/util/Set; */
    public static Object getDeps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowDynamic) self).deps;
        return o0;
    }

    /** d()Ljava/util/Set; */
    public static Object getEvents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowDynamic) self).events;
        return o0;
    }

    /** e()Lt7/a; */
    public static Object getNote(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowDynamic) self).note;
        return o0;
    }

    /** f()Lt7/a; */
    public static Object getSnack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowDynamic) self).snack;
        return o0;
    }

    /** g()Ljava/util/Set; */
    public static Object getStorageKeys(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowDynamic) self).storageKeys;
        return o0;
    }

    /** h()Lt7/a; */
    public static Object getSummary(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowDynamic) self).summary;
        return o0;
    }
}
