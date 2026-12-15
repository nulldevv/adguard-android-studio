package lowered.androidx.work.impl.model;

/** WorkSpec.kt (androidx.work.impl.model.WorkSpec$WorkInfoPojo) */
public final class WorkSpec$WorkInfoPojo {
    public long backoffDelayDuration;
    /** Landroidx/work/BackoffPolicy; */
    public Object backoffPolicy;
    /** Landroidx/work/Constraints; */
    public Object constraints;
    public long flexDuration;
    public int generation;
    public String id;
    public long initialDelay;
    public long intervalDuration;
    public long lastEnqueueTime;
    public long nextScheduleTimeOverride;
    /** Landroidx/work/Data; */
    public Object output;
    public int periodCount;
    /** Ljava/util/List; */
    public Object progress;
    public int runAttemptCount;
    /** Landroidx/work/WorkInfo$State; */
    public Object state;
    public int stopReason;
    /** Ljava/util/List; */
    public Object tags;

    /** <init>(Ljava/lang/String;Landroidx/work/WorkInfo$State;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJIIJILjava/util/List;Ljava/util/List;)V */
    public static void initialize(Object self, Object id, Object state, Object output, long initialDelay, long intervalDuration, long flexDuration, Object constraints, int runAttemptCount, Object backoffPolicy, long backoffDelayDuration, long lastEnqueueTime, int periodCount, int generation, long nextScheduleTimeOverride, int stopReason, Object tags, Object progress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = self;
        o1 = id;
        o2 = state;
        o3 = output;
        o4 = constraints;
        o5 = backoffPolicy;
        o6 = tags;
        o7 = progress;
        o8 = "id";
        api.kotlin.jvm.internal.Intrinsics.f(id, o8);
        o8 = "state";
        api.kotlin.jvm.internal.Intrinsics.f(state, o8);
        o8 = "output";
        api.kotlin.jvm.internal.Intrinsics.f(output, o8);
        o8 = "constraints";
        api.kotlin.jvm.internal.Intrinsics.f(o4, o8);
        o8 = "backoffPolicy";
        api.kotlin.jvm.internal.Intrinsics.f(o5, o8);
        o8 = "tags";
        api.kotlin.jvm.internal.Intrinsics.f(o6, o8);
        o8 = "progress";
        api.kotlin.jvm.internal.Intrinsics.f(o7, o8);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).id = o1;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).state = o2;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).output = o3;
        l1 = initialDelay;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).initialDelay = l1;
        l1 = intervalDuration;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).intervalDuration = l1;
        l1 = flexDuration;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).flexDuration = l1;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).constraints = o4;
        i1 = runAttemptCount;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).runAttemptCount = i1;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).backoffPolicy = o5;
        l1 = backoffDelayDuration;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).backoffDelayDuration = l1;
        l1 = lastEnqueueTime;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).lastEnqueueTime = l1;
        i1 = periodCount;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).periodCount = i1;
        i1 = generation;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).generation = i1;
        l1 = nextScheduleTimeOverride;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).nextScheduleTimeOverride = l1;
        i1 = stopReason;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).stopReason = i1;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).tags = o6;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).progress = o7;
        return;
    }

    /** <init>(Ljava/lang/String;Landroidx/work/WorkInfo$State;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJIIJILjava/util/List;Ljava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, long arg4, long arg5, long arg6, Object arg7, int arg8, Object arg9, long arg10, long arg11, int arg12, int arg13, long arg14, int arg15, Object arg16, Object arg17, int arg18, Object arg19) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o14 = null, o16 = null, o26 = null, o27 = null;
        int i0 = 0, i1 = 0, i15 = 0, i21 = 0, i22 = 0, i25 = 0;
        long l2 = 0L, l4 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l17 = 0L, l19 = 0L, l23 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg18;
                    i1 = i0 & 8;
                    l2 = 0L;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    l8 = l2;
                    block = 3; continue;
                case 2:
                    l8 = arg4;
                case 3:
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    l10 = l2;
                    block = 6; continue;
                case 5:
                    l10 = arg5;
                case 6:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    l12 = l2;
                    block = 9; continue;
                case 8:
                    l12 = arg6;
                case 9:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.androidx.work.BackoffPolicy.EXPONENTIAL;
                    o16 = o1;
                    block = 12; continue;
                case 11:
                    o16 = arg9;
                case 12:
                    i1 = i0 & 512;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    l4 = 30000L;
                    l17 = l4;
                    block = 15; continue;
                case 14:
                    l17 = arg10;
                case 15:
                    i1 = i0 & 1024;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    l19 = l2;
                    block = 18; continue;
                case 17:
                    l19 = arg11;
                case 18:
                    i0 = i0 & 2048;
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    i0 = 0;
                    o0 = null;
                    i21 = i0;
                    block = 21; continue;
                case 20:
                    i21 = arg12;
                case 21:
                    o4 = self;
                    o5 = arg1;
                    o6 = arg2;
                    o7 = arg3;
                    o14 = arg7;
                    i15 = arg8;
                    i22 = arg13;
                    l23 = arg14;
                    i25 = arg15;
                    o26 = arg16;
                    o27 = arg17;
                    ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o4).$init(o5, o6, o7, l8, l10, l12, o14, i15, o16, l17, l19, i21, i22, l23, i25, o26, o27);
                    return;
            }
        }
    }

    /** calculateNextRunTimeMillis()J */
    public static long calculateNextRunTimeMillis(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i4 = 0, i5 = 0, i11 = 0, i12 = 0;
        long l1 = 0L, l7 = 0L, l9 = 0L, l13 = 0L, l15 = 0L, l17 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).state;
                    o2 = api.androidx.work.WorkInfo$State.ENQUEUED;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    o3 = api.androidx.work.impl.model.WorkSpec.Companion;
                    i4 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).isBackedOff();
                    i5 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).runAttemptCount;
                    o6 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).backoffPolicy;
                    l7 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).backoffDelayDuration;
                    l9 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).lastEnqueueTime;
                    i11 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).periodCount;
                    i12 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).isPeriodic();
                    l13 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).initialDelay;
                    l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).flexDuration;
                    l15 = l1;
                    l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).intervalDuration;
                    l17 = l1;
                    l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).nextScheduleTimeOverride;
                    l19 = l1;
                    l1 = ((api.androidx.work.impl.model.WorkSpec$Companion) o3).calculateNextRunTime(i4, i5, o6, l7, l9, i11, i12, l13, l15, l17, l19);
                    block = 3; continue;
                case 2:
                    l1 = 9223372036854775807L;
                case 3:
                    return l1;
            }
        }
    }

    /** copy$default(Landroidx/work/impl/model/WorkSpec$WorkInfoPojo;Ljava/lang/String;Landroidx/work/WorkInfo$State;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJIIJILjava/util/List;Ljava/util/List;ILjava/lang/Object;)Landroidx/work/impl/model/WorkSpec$WorkInfoPojo; */
    public static Object copy$default(Object arg1, Object arg2, Object arg3, Object arg4, long arg5, long arg6, long arg7, Object arg8, int arg9, Object arg10, long arg11, long arg12, int arg13, int arg14, long arg15, int arg16, Object arg17, Object arg18, int arg19, Object arg20) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o11 = null, o13 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l5 = 0L, l7 = 0L, l9 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg19;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).id;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).state;
                    block = 6; continue;
                case 5:
                    o3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).output;
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    i5 = i1 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    l5 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).initialDelay;
                    block = 12; continue;
                case 11:
                    l5 = arg5;
                case 12:
                    i7 = i1 & 16;
                    if (i7 == 0) { block = 14; continue; }
                case 13:
                    l7 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).intervalDuration;
                    block = 15; continue;
                case 14:
                    l7 = arg6;
                case 15:
                    i9 = i1 & 32;
                    if (i9 == 0) { block = 17; continue; }
                case 16:
                    l9 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).flexDuration;
                    block = 18; continue;
                case 17:
                    l9 = arg7;
                case 18:
                    i11 = i1 & 64;
                    if (i11 == 0) { block = 20; continue; }
                case 19:
                    o11 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).constraints;
                    block = 21; continue;
                case 20:
                    o11 = arg8;
                case 21:
                    i12 = i1 & 128;
                    if (i12 == 0) { block = 23; continue; }
                case 22:
                    i12 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).runAttemptCount;
                    block = 24; continue;
                case 23:
                    i12 = arg9;
                case 24:
                    i13 = i1 & 256;
                    if (i13 == 0) { block = 26; continue; }
                case 25:
                    o13 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).backoffPolicy;
                    block = 27; continue;
                case 26:
                    o13 = arg10;
                case 27:
                    i14 = i1 & 512;
                    if (i14 == 0) { block = 29; continue; }
                case 28:
                    l14 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).backoffDelayDuration;
                    block = 30; continue;
                case 29:
                    l14 = arg11;
                case 30:
                    arg11 = l14;
                    i14 = i1 & 1024;
                    if (i14 == 0) { block = 32; continue; }
                case 31:
                    l14 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).lastEnqueueTime;
                    block = 33; continue;
                case 32:
                    l14 = arg12;
                case 33:
                    arg12 = l14;
                    i14 = i1 & 2048;
                    if (i14 == 0) { block = 35; continue; }
                case 34:
                    i14 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).periodCount;
                    block = 36; continue;
                case 35:
                    i14 = arg13;
                case 36:
                    i15 = i1 & 4096;
                    if (i15 == 0) { block = 38; continue; }
                case 37:
                    i15 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).generation;
                    block = 39; continue;
                case 38:
                    i15 = arg14;
                case 39:
                    arg14 = i15;
                    i15 = i1 & 8192;
                    arg13 = i14;
                    if (i15 == 0) { block = 41; continue; }
                case 40:
                    l14 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).nextScheduleTimeOverride;
                    block = 42; continue;
                case 41:
                    l14 = arg15;
                case 42:
                    arg15 = l14;
                    i14 = i1 & 16384;
                    if (i14 == 0) { block = 44; continue; }
                case 43:
                    i14 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).stopReason;
                    block = 45; continue;
                case 44:
                    i14 = arg16;
                case 45:
                    i15 = 32768;
                    i15 = i15 & i1;
                    if (i15 == 0) { block = 47; continue; }
                case 46:
                    o15 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).tags;
                    block = 48; continue;
                case 47:
                    o15 = arg17;
                case 48:
                    i16 = 0x10000;
                    i1 = i1 & i16;
                    if (i1 == 0) { block = 50; continue; }
                case 49:
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).progress;
                    block = 51; continue;
                case 50:
                    o1 = arg18;
                case 51:
                    arg2 = o2;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = l5;
                    arg6 = l7;
                    arg7 = l9;
                    arg8 = o11;
                    arg9 = i12;
                    arg10 = o13;
                    arg16 = i14;
                    arg17 = o15;
                    arg18 = o1;
                    o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) arg1).copy(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18);
                    return o0;
            }
        }
    }

    /** getPeriodicityOrNull()Landroidx/work/WorkInfo$PeriodicityInfo; */
    public static Object getPeriodicityOrNull(Object self) throws Throwable {
        Object o2 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).intervalDuration;
                    l2 = 0L;
                    i2 = Long.compare(l0, l2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.androidx.work.WorkInfo$PeriodicityInfo.$allocate();
                    l3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).flexDuration;
                    ((api.androidx.work.WorkInfo$PeriodicityInfo) o2).$init(l0, l3);
                    block = 3; continue;
                case 2:
                    i2 = 0;
                    o2 = null;
                case 3:
                    return o2;
            }
        }
    }

    /** component1()Ljava/lang/String; */
    public static Object component1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).id;
        return o0;
    }

    /** component10()J */
    public static long component10(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffDelayDuration;
        return l0;
    }

    /** component11()J */
    public static long component11(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).lastEnqueueTime;
        return l0;
    }

    /** component12()I */
    public static int component12(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).periodCount;
        return i0;
    }

    /** component13()I */
    public static int component13(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).generation;
        return i0;
    }

    /** component14()J */
    public static long component14(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).nextScheduleTimeOverride;
        return l0;
    }

    /** component15()I */
    public static int component15(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).stopReason;
        return i0;
    }

    /** component16()Ljava/util/List; */
    public static Object component16(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).tags;
        return o0;
    }

    /** component17()Ljava/util/List; */
    public static Object component17(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).progress;
        return o0;
    }

    /** component2()Landroidx/work/WorkInfo$State; */
    public static Object component2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).state;
        return o0;
    }

    /** component3()Landroidx/work/Data; */
    public static Object component3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).output;
        return o0;
    }

    /** component4()J */
    public static long component4(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).initialDelay;
        return l0;
    }

    /** component5()J */
    public static long component5(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).intervalDuration;
        return l0;
    }

    /** component6()J */
    public static long component6(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).flexDuration;
        return l0;
    }

    /** component7()Landroidx/work/Constraints; */
    public static Object component7(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).constraints;
        return o0;
    }

    /** component8()I */
    public static int component8(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).runAttemptCount;
        return i0;
    }

    /** component9()Landroidx/work/BackoffPolicy; */
    public static Object component9(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffPolicy;
        return o0;
    }

    /** copy(Ljava/lang/String;Landroidx/work/WorkInfo$State;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJIIJILjava/util/List;Ljava/util/List;)Landroidx/work/impl/model/WorkSpec$WorkInfoPojo; */
    public static Object copy(Object self, Object id, Object state, Object output, long initialDelay, long intervalDuration, long flexDuration, Object constraints, int runAttemptCount, Object backoffPolicy, long backoffDelayDuration, long lastEnqueueTime, int periodCount, int generation, long nextScheduleTimeOverride, int stopReason, Object tags, Object progress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null, o12 = null, o22 = null, o23 = null, o24 = null, o25 = null;
        int i11 = 0, i17 = 0, i18 = 0, i21 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L, l13 = 0L, l15 = 0L, l19 = 0L;
        o1 = id;
        o2 = state;
        o3 = output;
        l4 = initialDelay;
        l6 = intervalDuration;
        l8 = flexDuration;
        o10 = constraints;
        i11 = runAttemptCount;
        o12 = backoffPolicy;
        l13 = backoffDelayDuration;
        l15 = lastEnqueueTime;
        i17 = periodCount;
        i18 = generation;
        l19 = nextScheduleTimeOverride;
        i21 = stopReason;
        o22 = tags;
        o23 = progress;
        o0 = "id";
        o24 = o1;
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "state";
        o1 = state;
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "output";
        o1 = output;
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "constraints";
        o1 = constraints;
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "backoffPolicy";
        o1 = backoffPolicy;
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "tags";
        o1 = tags;
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o0 = "progress";
        o1 = progress;
        api.kotlin.jvm.internal.Intrinsics.f(o1, o0);
        o25 = api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.$allocate();
        o0 = o25;
        o1 = o24;
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).$init(o1, o2, o3, l4, l6, l8, o10, i11, o12, l13, l15, i17, i18, l19, i21, o22, o23);
        return o25;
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
                    i1 = (other instanceof api.androidx.work.impl.model.WorkSpec$WorkInfoPojo ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.class);
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).id;
                    o3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).id;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).state;
                    o3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).state;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).output;
                    o3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).output;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    l3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).initialDelay;
                    l5 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).initialDelay;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    l3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).intervalDuration;
                    l5 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).intervalDuration;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    l3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).flexDuration;
                    l5 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).flexDuration;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).constraints;
                    o3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).constraints;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).runAttemptCount;
                    i3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).runAttemptCount;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffPolicy;
                    o3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).backoffPolicy;
                    if (o1 == o3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    l3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffDelayDuration;
                    l5 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).backoffDelayDuration;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    l3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).lastEnqueueTime;
                    l5 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).lastEnqueueTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).periodCount;
                    i3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).periodCount;
                    if (i1 == i3) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).generation;
                    i3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).generation;
                    if (i1 == i3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    l3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).nextScheduleTimeOverride;
                    l5 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).nextScheduleTimeOverride;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).stopReason;
                    i3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).stopReason;
                    if (i1 == i3) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).tags;
                    o3 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).tags;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).progress;
                    other = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) other).progress;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    return i0;
            }
        }
    }

    /** getBackoffDelayDuration()J */
    public static long getBackoffDelayDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffDelayDuration;
        return l0;
    }

    /** getBackoffPolicy()Landroidx/work/BackoffPolicy; */
    public static Object getBackoffPolicy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffPolicy;
        return o0;
    }

    /** getConstraints()Landroidx/work/Constraints; */
    public static Object getConstraints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).constraints;
        return o0;
    }

    /** getFlexDuration()J */
    public static long getFlexDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).flexDuration;
        return l0;
    }

    /** getGeneration()I */
    public static int getGeneration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).generation;
        return i0;
    }

    /** getId()Ljava/lang/String; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).id;
        return o0;
    }

    /** getInitialDelay()J */
    public static long getInitialDelay(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).initialDelay;
        return l0;
    }

    /** getIntervalDuration()J */
    public static long getIntervalDuration(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).intervalDuration;
        return l0;
    }

    /** getLastEnqueueTime()J */
    public static long getLastEnqueueTime(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).lastEnqueueTime;
        return l0;
    }

    /** getNextScheduleTimeOverride()J */
    public static long getNextScheduleTimeOverride(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).nextScheduleTimeOverride;
        return l0;
    }

    /** getOutput()Landroidx/work/Data; */
    public static Object getOutput(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).output;
        return o0;
    }

    /** getPeriodCount()I */
    public static int getPeriodCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).periodCount;
        return i0;
    }

    /** getProgress()Ljava/util/List; */
    public static Object getProgress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).progress;
        return o0;
    }

    /** getRunAttemptCount()I */
    public static int getRunAttemptCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).runAttemptCount;
        return i0;
    }

    /** getState()Landroidx/work/WorkInfo$State; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).state;
        return o0;
    }

    /** getStopReason()I */
    public static int getStopReason(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).stopReason;
        return i0;
    }

    /** getTags()Ljava/util/List; */
    public static Object getTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).tags;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).id;
        i0 = ((api.java.lang.String) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).state;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).output;
        i1 = ((api.androidx.work.Data) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).initialDelay;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).intervalDuration;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).flexDuration;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).constraints;
        i1 = ((api.androidx.work.Constraints) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).runAttemptCount;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffPolicy;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffDelayDuration;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).lastEnqueueTime;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).periodCount;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).generation;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).nextScheduleTimeOverride;
        i1 = api.java.lang.Long.$hashCode(l1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).stopReason;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).tags;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).progress;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** isBackedOff()Z */
    public static int isBackedOff(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).state;
                    o1 = api.androidx.work.WorkInfo$State.ENQUEUED;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).runAttemptCount;
                    if (i0 <= 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** isPeriodic()Z */
    public static int isPeriodic(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).intervalDuration;
                    l2 = 0L;
                    i0 = Long.compare(l0, l2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** setBackoffDelayDuration(J)V */
    public static void setBackoffDelayDuration(Object self, long arg1) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffDelayDuration = arg1;
        return;
    }

    /** setBackoffPolicy(Landroidx/work/BackoffPolicy;)V */
    public static void setBackoffPolicy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffPolicy = arg1;
        return;
    }

    /** setLastEnqueueTime(J)V */
    public static void setLastEnqueueTime(Object self, long arg1) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).lastEnqueueTime = arg1;
        return;
    }

    /** setPeriodCount(I)V */
    public static void setPeriodCount(Object self, int arg1) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).periodCount = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "WorkInfoPojo(id=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).id;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", state=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).state;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", output=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).output;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", initialDelay=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).initialDelay;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", intervalDuration=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).intervalDuration;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", flexDuration=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).flexDuration;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", constraints=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).constraints;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", runAttemptCount=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).runAttemptCount;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", backoffPolicy=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffPolicy;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", backoffDelayDuration=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).backoffDelayDuration;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", lastEnqueueTime=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).lastEnqueueTime;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", periodCount=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).periodCount;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", generation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).generation;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", nextScheduleTimeOverride=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).nextScheduleTimeOverride;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", stopReason=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).stopReason;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", tags=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).tags;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", progress=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).progress;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** toWorkInfo()Landroidx/work/WorkInfo; */
    public static Object toWorkInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o10 = null, o13 = null;
        int i1 = 0, i2 = 0, i8 = 0, i9 = 0, i16 = 0;
        long l11 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).progress;
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    i1 = i1 ^ 1;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).progress;
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.java.util.List) o1).get(i2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.Data.class);
                case 2:
                    o7 = o1;
                    block = 4; continue;
                case 3:
                    o1 = api.androidx.work.Data.EMPTY;
                    block = 2; continue;
                case 4:
                    o1 = api.androidx.work.WorkInfo.$allocate();
                    o2 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).id;
                    o3 = api.java.util.UUID.fromString(o2);
                    o2 = "fromString(id)";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o2);
                    o4 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).state;
                    o5 = api.java.util.HashSet.$allocate();
                    o2 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).tags;
                    ((api.java.util.HashSet) o5).$init(o2);
                    o6 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).output;
                    o2 = "progress";
                    api.kotlin.jvm.internal.Intrinsics.e(o7, o2);
                    i8 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).runAttemptCount;
                    i9 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).generation;
                    o10 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).constraints;
                    l11 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).initialDelay;
                    o13 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).getPeriodicityOrNull();
                    l14 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) self).calculateNextRunTimeMillis();
                    i2 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o0).stopReason;
                    i16 = i2;
                    o2 = o1;
                    ((api.androidx.work.WorkInfo) o2).$init(o3, o4, o5, o6, o7, i8, i9, o10, l11, o13, l14, i16);
                    return o1;
            }
        }
    }
}
