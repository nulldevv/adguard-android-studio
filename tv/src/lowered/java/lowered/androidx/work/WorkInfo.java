package lowered.androidx.work;

/** WorkInfo.kt (androidx.work.WorkInfo) */
public final class WorkInfo {
    /** Landroidx/work/WorkInfo$Companion; */
    public static Object Companion;
    public static final int STOP_REASON_APP_STANDBY = 12;
    public static final int STOP_REASON_BACKGROUND_RESTRICTION = 11;
    public static final int STOP_REASON_CANCELLED_BY_APP = 1;
    public static final int STOP_REASON_CONSTRAINT_BATTERY_NOT_LOW = 5;
    public static final int STOP_REASON_CONSTRAINT_CHARGING = 6;
    public static final int STOP_REASON_CONSTRAINT_CONNECTIVITY = 7;
    public static final int STOP_REASON_CONSTRAINT_DEVICE_IDLE = 8;
    public static final int STOP_REASON_CONSTRAINT_STORAGE_NOT_LOW = 9;
    public static final int STOP_REASON_DEVICE_STATE = 4;
    public static final int STOP_REASON_ESTIMATED_APP_LAUNCH_TIME_CHANGED = 15;
    public static final int STOP_REASON_NOT_STOPPED = -256;
    public static final int STOP_REASON_PREEMPT = 2;
    public static final int STOP_REASON_QUOTA = 10;
    public static final int STOP_REASON_SYSTEM_PROCESSING = 14;
    public static final int STOP_REASON_TIMEOUT = 3;
    public static final int STOP_REASON_UNKNOWN = -512;
    public static final int STOP_REASON_USER = 13;
    /** Landroidx/work/Constraints; */
    public Object constraints;
    public int generation;
    /** Ljava/util/UUID; */
    public Object id;
    public long initialDelayMillis;
    public long nextScheduleTimeMillis;
    /** Landroidx/work/Data; */
    public Object outputData;
    /** Landroidx/work/WorkInfo$PeriodicityInfo; */
    public Object periodicityInfo;
    /** Landroidx/work/Data; */
    public Object progress;
    public int runAttemptCount;
    /** Landroidx/work/WorkInfo$State; */
    public Object state;
    public int stopReason;
    /** Ljava/util/Set; */
    public Object tags;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.work.WorkInfo$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.work.WorkInfo$Companion) o0).$init(o1);
        api.androidx.work.WorkInfo.Companion = o0;
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o14 = null, o16 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = "id";
        o5 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
        o4 = "state";
        o5 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
        o4 = "tags";
        o5 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o5, o4);
        i15 = 4088;
        i16 = 0;
        o16 = null;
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
        l9 = 0L;
        i11 = 0;
        o11 = null;
        l12 = 0L;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o14 = null, o16 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = "id";
        o6 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o6, o5);
        o5 = "state";
        o6 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o6, o5);
        o5 = "tags";
        o6 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o6, o5);
        o5 = "outputData";
        o6 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o6, o5);
        i15 = 4080;
        i16 = 0;
        o16 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        l9 = 0L;
        i11 = 0;
        o11 = null;
        l12 = 0L;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o14 = null, o16 = null;
        int i6 = 0, i7 = 0, i8 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = "id";
        o7 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o7, o6);
        o6 = "state";
        o7 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o7, o6);
        o6 = "tags";
        o7 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o7, o6);
        o6 = "outputData";
        o7 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o7, o6);
        o6 = "progress";
        o7 = arg5;
        api.kotlin.jvm.internal.Intrinsics.f(o7, o6);
        i15 = 4064;
        i16 = 0;
        o16 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        l9 = 0L;
        i11 = 0;
        o11 = null;
        l12 = 0L;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;I)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o11 = null, o14 = null, o16 = null;
        int i6 = 0, i7 = 0, i8 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        o7 = "id";
        o8 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o8, o7);
        o7 = "state";
        o8 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o8, o7);
        o7 = "tags";
        o8 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o8, o7);
        o7 = "outputData";
        o8 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o8, o7);
        o7 = "progress";
        o8 = arg5;
        api.kotlin.jvm.internal.Intrinsics.f(o8, o7);
        i15 = 4032;
        i16 = 0;
        o16 = null;
        i7 = 0;
        o7 = null;
        i8 = 0;
        o8 = null;
        l9 = 0L;
        i11 = 0;
        o11 = null;
        l12 = 0L;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;II)V */
    public static void initialize$5(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o11 = null, o14 = null, o16 = null;
        int i6 = 0, i7 = 0, i8 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        i7 = arg7;
        o8 = "id";
        o9 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o9, o8);
        o8 = "state";
        o9 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o9, o8);
        o8 = "tags";
        o9 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o9, o8);
        o8 = "outputData";
        o9 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o9, o8);
        o8 = "progress";
        o9 = arg5;
        api.kotlin.jvm.internal.Intrinsics.f(o9, o8);
        i15 = 3968;
        i16 = 0;
        o16 = null;
        i8 = 0;
        o8 = null;
        l9 = 0L;
        i11 = 0;
        o11 = null;
        l12 = 0L;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;IILandroidx/work/Constraints;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null, o11 = null, o14 = null, o16 = null;
        int i6 = 0, i7 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        i7 = arg7;
        o8 = arg8;
        o9 = "id";
        o10 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
        o9 = "state";
        o10 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
        o9 = "tags";
        o10 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
        o9 = "outputData";
        o10 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
        o9 = "progress";
        o10 = arg5;
        api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
        o9 = "constraints";
        o10 = arg8;
        api.kotlin.jvm.internal.Intrinsics.f(o10, o9);
        i15 = 3840;
        i16 = 0;
        o16 = null;
        l9 = 0L;
        i11 = 0;
        o11 = null;
        l12 = 0L;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;IILandroidx/work/Constraints;J)V */
    public static void initialize$7(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8, long arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o11 = null, o12 = null, o14 = null, o16 = null;
        int i6 = 0, i7 = 0, i11 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        i7 = arg7;
        o8 = arg8;
        l9 = arg9;
        o11 = "id";
        o12 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o12, o11);
        o11 = "state";
        o12 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o12, o11);
        o11 = "tags";
        o12 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o12, o11);
        o11 = "outputData";
        o12 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o12, o11);
        o11 = "progress";
        o12 = arg5;
        api.kotlin.jvm.internal.Intrinsics.f(o12, o11);
        o11 = "constraints";
        o12 = arg8;
        api.kotlin.jvm.internal.Intrinsics.f(o12, o11);
        i15 = 3584;
        i16 = 0;
        o16 = null;
        i11 = 0;
        o11 = null;
        l12 = 0L;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;IILandroidx/work/Constraints;JLandroidx/work/WorkInfo$PeriodicityInfo;)V */
    public static void initialize$8(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8, long arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i6 = 0, i7 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        i7 = arg7;
        o8 = arg8;
        l9 = arg9;
        o11 = arg10;
        o12 = "id";
        o13 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o13, o12);
        o12 = "state";
        o13 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o13, o12);
        o12 = "tags";
        o13 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o13, o12);
        o12 = "outputData";
        o13 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o13, o12);
        o12 = "progress";
        o13 = arg5;
        api.kotlin.jvm.internal.Intrinsics.f(o13, o12);
        o12 = "constraints";
        o13 = arg8;
        api.kotlin.jvm.internal.Intrinsics.f(o13, o12);
        i15 = 3072;
        i16 = 0;
        o16 = null;
        l12 = 0L;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;IILandroidx/work/Constraints;JLandroidx/work/WorkInfo$PeriodicityInfo;J)V */
    public static void initialize$9(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8, long arg9, Object arg10, long arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o11 = null, o14 = null, o15 = null, o16 = null;
        int i6 = 0, i7 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l9 = 0L, l12 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        i6 = arg6;
        i7 = arg7;
        o8 = arg8;
        l9 = arg9;
        o11 = arg10;
        l12 = arg11;
        o14 = "id";
        o15 = arg1;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o14);
        o14 = "state";
        o15 = arg2;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o14);
        o14 = "tags";
        o15 = arg3;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o14);
        o14 = "outputData";
        o15 = arg4;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o14);
        o14 = "progress";
        o15 = arg5;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o14);
        o14 = "constraints";
        o15 = arg8;
        api.kotlin.jvm.internal.Intrinsics.f(o15, o14);
        i15 = 2048;
        i16 = 0;
        o16 = null;
        i14 = 0;
        o14 = null;
        ((api.androidx.work.WorkInfo) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, l9, o11, l12, i14, i15, o16);
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;IILandroidx/work/Constraints;JLandroidx/work/WorkInfo$PeriodicityInfo;JI)V */
    public static void initialize$10(Object self, Object id, Object state, Object tags, Object outputData, Object progress, int runAttemptCount, int generation, Object constraints, long initialDelayMillis, Object periodicityInfo, long nextScheduleTimeMillis, int stopReason) throws Throwable {
        Object o0 = null;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.f(id, o0);
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.f(state, o0);
        o0 = "tags";
        api.kotlin.jvm.internal.Intrinsics.f(tags, o0);
        o0 = "outputData";
        api.kotlin.jvm.internal.Intrinsics.f(outputData, o0);
        o0 = "progress";
        api.kotlin.jvm.internal.Intrinsics.f(progress, o0);
        o0 = "constraints";
        api.kotlin.jvm.internal.Intrinsics.f(constraints, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.WorkInfo) self).id = id;
        ((api.androidx.work.WorkInfo) self).state = state;
        ((api.androidx.work.WorkInfo) self).tags = tags;
        ((api.androidx.work.WorkInfo) self).outputData = outputData;
        ((api.androidx.work.WorkInfo) self).progress = progress;
        ((api.androidx.work.WorkInfo) self).runAttemptCount = runAttemptCount;
        ((api.androidx.work.WorkInfo) self).generation = generation;
        ((api.androidx.work.WorkInfo) self).constraints = constraints;
        ((api.androidx.work.WorkInfo) self).initialDelayMillis = initialDelayMillis;
        ((api.androidx.work.WorkInfo) self).periodicityInfo = periodicityInfo;
        ((api.androidx.work.WorkInfo) self).nextScheduleTimeMillis = nextScheduleTimeMillis;
        ((api.androidx.work.WorkInfo) self).stopReason = stopReason;
        return;
    }

    /** <init>(Ljava/util/UUID;Landroidx/work/WorkInfo$State;Ljava/util/Set;Landroidx/work/Data;Landroidx/work/Data;IILandroidx/work/Constraints;JLandroidx/work/WorkInfo$PeriodicityInfo;JIILkotlin/jvm/internal/h;)V */
    public static void initialize$11(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8, long arg9, Object arg10, long arg11, int arg12, int arg13, Object arg14) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o11 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i9 = 0, i10 = 0, i17 = 0;
        long l1 = 0L, l12 = 0L, l15 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg13;
                    i1 = i0 & 8;
                    o2 = "EMPTY";
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.work.Data.EMPTY;
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o7 = o1;
                    block = 3; continue;
                case 2:
                    o7 = arg4;
                case 3:
                    i1 = i0 & 16;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.androidx.work.Data.EMPTY;
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o8 = o1;
                    block = 6; continue;
                case 5:
                    o8 = arg5;
                case 6:
                    i1 = i0 & 32;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i9 = i2;
                    block = 9; continue;
                case 8:
                    i9 = arg6;
                case 9:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i10 = i2;
                    block = 12; continue;
                case 11:
                    i10 = arg7;
                case 12:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.androidx.work.Constraints.NONE;
                    o11 = o1;
                    block = 15; continue;
                case 14:
                    o11 = arg8;
                case 15:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    l1 = 0L;
                    l12 = l1;
                    block = 18; continue;
                case 17:
                    l12 = arg9;
                case 18:
                    i1 = i0 & 512;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    i1 = 0;
                    o1 = null;
                    o14 = o1;
                    block = 21; continue;
                case 20:
                    o14 = arg10;
                case 21:
                    i1 = i0 & 1024;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    l1 = 9223372036854775807L;
                    l15 = l1;
                    block = 24; continue;
                case 23:
                    l15 = arg11;
                case 24:
                    i0 = i0 & 2048;
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    i0 = -256;
                    i17 = i0;
                    block = 27; continue;
                case 26:
                    i17 = arg12;
                case 27:
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    ((api.androidx.work.WorkInfo) o3).$init(o4, o5, o6, o7, o8, i9, i10, o11, l12, o14, l15, i17);
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (self != other) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (other == null) { block = 28; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) other).$getClass();
                    o2 = api.androidx.work.WorkInfo.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o2, o1);
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 28; continue;
                case 5:
                    other = bridge.Runtime.cast(other, api.androidx.work.WorkInfo.class);
                    i1 = ((api.androidx.work.WorkInfo) self).runAttemptCount;
                    i2 = ((api.androidx.work.WorkInfo) other).runAttemptCount;
                    if (i1 == i2) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    i1 = ((api.androidx.work.WorkInfo) self).generation;
                    i2 = ((api.androidx.work.WorkInfo) other).generation;
                    if (i1 == i2) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    o1 = ((api.androidx.work.WorkInfo) self).id;
                    o2 = ((api.androidx.work.WorkInfo) other).id;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 11; continue; }
                case 10:
                    return i0;
                case 11:
                    o1 = ((api.androidx.work.WorkInfo) self).state;
                    o2 = ((api.androidx.work.WorkInfo) other).state;
                    if (o1 == o2) { block = 13; continue; }
                case 12:
                    return i0;
                case 13:
                    o1 = ((api.androidx.work.WorkInfo) self).outputData;
                    o2 = ((api.androidx.work.WorkInfo) other).outputData;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    return i0;
                case 15:
                    o1 = ((api.androidx.work.WorkInfo) self).constraints;
                    o2 = ((api.androidx.work.WorkInfo) other).constraints;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 17; continue; }
                case 16:
                    return i0;
                case 17:
                    l1 = ((api.androidx.work.WorkInfo) self).initialDelayMillis;
                    l3 = ((api.androidx.work.WorkInfo) other).initialDelayMillis;
                    i1 = Long.compare(l1, l3);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    return i0;
                case 19:
                    o1 = ((api.androidx.work.WorkInfo) self).periodicityInfo;
                    o2 = ((api.androidx.work.WorkInfo) other).periodicityInfo;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 21; continue; }
                case 20:
                    return i0;
                case 21:
                    l1 = ((api.androidx.work.WorkInfo) self).nextScheduleTimeMillis;
                    l3 = ((api.androidx.work.WorkInfo) other).nextScheduleTimeMillis;
                    i1 = Long.compare(l1, l3);
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    return i0;
                case 23:
                    i1 = ((api.androidx.work.WorkInfo) self).stopReason;
                    i2 = ((api.androidx.work.WorkInfo) other).stopReason;
                    if (i1 == i2) { block = 25; continue; }
                case 24:
                    return i0;
                case 25:
                    o1 = ((api.androidx.work.WorkInfo) self).tags;
                    o2 = ((api.androidx.work.WorkInfo) other).tags;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o2);
                    if (i1 != 0) { block = 27; continue; }
                case 26:
                    block = 28; continue;
                case 27:
                    o0 = ((api.androidx.work.WorkInfo) self).progress;
                    other = ((api.androidx.work.WorkInfo) other).progress;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, other);
                case 28:
                    return i0;
            }
        }
    }

    /** getConstraints()Landroidx/work/Constraints; */
    public static Object getConstraints(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.WorkInfo) self).constraints;
        return o0;
    }

    /** getGeneration()I */
    public static int getGeneration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.WorkInfo) self).generation;
        return i0;
    }

    /** getId()Ljava/util/UUID; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.WorkInfo) self).id;
        return o0;
    }

    /** getInitialDelayMillis()J */
    public static long getInitialDelayMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.WorkInfo) self).initialDelayMillis;
        return l0;
    }

    /** getNextScheduleTimeMillis()J */
    public static long getNextScheduleTimeMillis(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.WorkInfo) self).nextScheduleTimeMillis;
        return l0;
    }

    /** getOutputData()Landroidx/work/Data; */
    public static Object getOutputData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.WorkInfo) self).outputData;
        return o0;
    }

    /** getPeriodicityInfo()Landroidx/work/WorkInfo$PeriodicityInfo; */
    public static Object getPeriodicityInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.WorkInfo) self).periodicityInfo;
        return o0;
    }

    /** getProgress()Landroidx/work/Data; */
    public static Object getProgress(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.WorkInfo) self).progress;
        return o0;
    }

    /** getRunAttemptCount()I */
    public static int getRunAttemptCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.WorkInfo) self).runAttemptCount;
        return i0;
    }

    /** getState()Landroidx/work/WorkInfo$State; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.WorkInfo) self).state;
        return o0;
    }

    /** getStopReason()I */
    public static int getStopReason(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.WorkInfo) self).stopReason;
        return i0;
    }

    /** getTags()Ljava/util/Set; */
    public static Object getTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.WorkInfo) self).tags;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.WorkInfo) self).id;
                    i0 = ((api.java.util.UUID) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.WorkInfo) self).state;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.WorkInfo) self).outputData;
                    i1 = ((api.androidx.work.Data) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.WorkInfo) self).tags;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.WorkInfo) self).progress;
                    i1 = ((api.androidx.work.Data) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.WorkInfo) self).runAttemptCount;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.WorkInfo) self).generation;
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.WorkInfo) self).constraints;
                    i1 = ((api.androidx.work.Constraints) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.WorkInfo) self).initialDelayMillis;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.WorkInfo) self).periodicityInfo;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.WorkInfo) self).nextScheduleTimeMillis;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.WorkInfo) self).stopReason;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "WorkInfo{id=\'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.WorkInfo) self).id;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "\', state=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.WorkInfo) self).state;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", outputData=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.WorkInfo) self).outputData;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", tags=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.WorkInfo) self).tags;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", progress=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.WorkInfo) self).progress;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", runAttemptCount=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.WorkInfo) self).runAttemptCount;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", generation=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.WorkInfo) self).generation;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", constraints=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.WorkInfo) self).constraints;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", initialDelayMillis=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.WorkInfo) self).initialDelayMillis;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = ", periodicityInfo=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.WorkInfo) self).periodicityInfo;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", nextScheduleTimeMillis=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        l1 = ((api.androidx.work.WorkInfo) self).nextScheduleTimeMillis;
        ((api.java.lang.StringBuilder) o0).append(l1);
        o1 = "}, stopReason=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.WorkInfo) self).stopReason;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
