package lowered.androidx.work.impl.model;

/** WorkSpec.kt (androidx.work.impl.model.WorkSpec) */
public final class WorkSpec {
    /** Landroidx/work/impl/model/WorkSpec$Companion; */
    public static Object Companion;
    public static final long SCHEDULE_NOT_REQUESTED_YET = -1L;
    public static String TAG;
    /** Landroidx/arch/core/util/Function; */
    public static Object WORK_INFO_MAPPER;
    public long backoffDelayDuration;
    /** Landroidx/work/BackoffPolicy; */
    public Object backoffPolicy;
    /** Landroidx/work/Constraints; */
    public Object constraints;
    public boolean expedited;
    public long flexDuration;
    public int generation;
    public String id;
    public long initialDelay;
    /** Landroidx/work/Data; */
    public Object input;
    public String inputMergerClassName;
    public long intervalDuration;
    public long lastEnqueueTime;
    public long minimumRetentionDuration;
    public long nextScheduleTimeOverride;
    public int nextScheduleTimeOverrideGeneration;
    /** Landroidx/work/OutOfQuotaPolicy; */
    public Object outOfQuotaPolicy;
    /** Landroidx/work/Data; */
    public Object output;
    public int periodCount;
    public int runAttemptCount;
    public long scheduleRequestedAt;
    /** Landroidx/work/WorkInfo$State; */
    public Object state;
    public int stopReason;
    public String workerClassName;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.work.impl.model.WorkSpec$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.work.impl.model.WorkSpec$Companion) o0).$init(o1);
        api.androidx.work.impl.model.WorkSpec.Companion = o0;
        o0 = "WorkSpec";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        o1 = "tagWithPrefix(\"WorkSpec\")";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.androidx.work.impl.model.WorkSpec.TAG = o0;
        o0 = api.androidx.work.impl.model.a.$allocate();
        ((api.androidx.work.impl.model.a) o0).$init();
        api.androidx.work.impl.model.WorkSpec.WORK_INFO_MAPPER = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Landroidx/work/WorkInfo$State;Ljava/lang/String;Ljava/lang/String;Landroidx/work/Data;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJJJZLandroidx/work/OutOfQuotaPolicy;IIJII)V */
    public static void initialize(Object self, Object id, Object state, Object workerClassName, Object inputMergerClassName, Object input, Object output, long initialDelay, long intervalDuration, long flexDuration, Object constraints, int runAttemptCount, Object backoffPolicy, long backoffDelayDuration, long lastEnqueueTime, long minimumRetentionDuration, long scheduleRequestedAt, int expedited, Object outOfQuotaPolicy, int periodCount, int generation, long nextScheduleTimeOverride, int nextScheduleTimeOverrideGeneration, int stopReason) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0;
        long l1 = 0L;
        o0 = self;
        o1 = id;
        o2 = state;
        o3 = workerClassName;
        o4 = inputMergerClassName;
        o5 = input;
        o6 = output;
        o7 = constraints;
        o8 = backoffPolicy;
        o9 = outOfQuotaPolicy;
        o10 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(id, o10);
        o10 = "state";
        api.kotlin.jvm.internal.Intrinsics.g(state, o10);
        o10 = "workerClassName";
        api.kotlin.jvm.internal.Intrinsics.g(workerClassName, o10);
        o10 = "inputMergerClassName";
        api.kotlin.jvm.internal.Intrinsics.g(inputMergerClassName, o10);
        o10 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o10);
        o10 = "output";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o10);
        o10 = "constraints";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o10);
        o10 = "backoffPolicy";
        api.kotlin.jvm.internal.Intrinsics.g(o8, o10);
        o10 = "outOfQuotaPolicy";
        api.kotlin.jvm.internal.Intrinsics.g(o9, o10);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.WorkSpec) o0).id = o1;
        ((api.androidx.work.impl.model.WorkSpec) o0).state = o2;
        ((api.androidx.work.impl.model.WorkSpec) o0).workerClassName = o3;
        ((api.androidx.work.impl.model.WorkSpec) o0).inputMergerClassName = o4;
        ((api.androidx.work.impl.model.WorkSpec) o0).input = o5;
        ((api.androidx.work.impl.model.WorkSpec) o0).output = o6;
        l1 = initialDelay;
        ((api.androidx.work.impl.model.WorkSpec) o0).initialDelay = l1;
        l1 = intervalDuration;
        ((api.androidx.work.impl.model.WorkSpec) o0).intervalDuration = l1;
        l1 = flexDuration;
        ((api.androidx.work.impl.model.WorkSpec) o0).flexDuration = l1;
        ((api.androidx.work.impl.model.WorkSpec) o0).constraints = o7;
        i1 = runAttemptCount;
        ((api.androidx.work.impl.model.WorkSpec) o0).runAttemptCount = i1;
        ((api.androidx.work.impl.model.WorkSpec) o0).backoffPolicy = o8;
        l1 = backoffDelayDuration;
        ((api.androidx.work.impl.model.WorkSpec) o0).backoffDelayDuration = l1;
        l1 = lastEnqueueTime;
        ((api.androidx.work.impl.model.WorkSpec) o0).lastEnqueueTime = l1;
        l1 = minimumRetentionDuration;
        ((api.androidx.work.impl.model.WorkSpec) o0).minimumRetentionDuration = l1;
        l1 = scheduleRequestedAt;
        ((api.androidx.work.impl.model.WorkSpec) o0).scheduleRequestedAt = l1;
        i1 = expedited;
        ((api.androidx.work.impl.model.WorkSpec) o0).expedited = i1;
        ((api.androidx.work.impl.model.WorkSpec) o0).outOfQuotaPolicy = o9;
        i1 = periodCount;
        ((api.androidx.work.impl.model.WorkSpec) o0).periodCount = i1;
        i1 = generation;
        ((api.androidx.work.impl.model.WorkSpec) o0).generation = i1;
        l1 = nextScheduleTimeOverride;
        ((api.androidx.work.impl.model.WorkSpec) o0).nextScheduleTimeOverride = l1;
        i1 = nextScheduleTimeOverrideGeneration;
        ((api.androidx.work.impl.model.WorkSpec) o0).nextScheduleTimeOverrideGeneration = i1;
        i1 = stopReason;
        ((api.androidx.work.impl.model.WorkSpec) o0).stopReason = i1;
        return;
    }

    /** <init>(Ljava/lang/String;Landroidx/work/WorkInfo$State;Ljava/lang/String;Ljava/lang/String;Landroidx/work/Data;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJJJZLandroidx/work/OutOfQuotaPolicy;IIJIIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, long arg7, long arg8, long arg9, Object arg10, int arg11, Object arg12, long arg13, long arg14, long arg15, long arg16, int arg17, Object arg18, int arg19, int arg20, long arg21, int arg22, int arg23, int arg24, Object arg25) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o15 = null, o17 = null, o27 = null, o28 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i16 = 0, i26 = 0, i28 = 0, i29 = 0, i30 = 0, i32 = 0, i33 = 0;
        long l2 = 0L, l9 = 0L, l11 = 0L, l13 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l24 = 0L, l26 = 0L, l30 = 0L, l31 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg24;
                    i1 = i0 & 2;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.work.WorkInfo$State.ENQUEUED;
                    o4 = o1;
                    block = 3; continue;
                case 2:
                    o4 = arg2;
                case 3:
                    i1 = i0 & 8;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = api.androidx.work.OverwritingInputMerger.class;
                    o1 = ((api.java.lang.Class) o1).getName();
                    o2 = "OverwritingInputMerger::class.java.name";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o6 = o1;
                    block = 6; continue;
                case 5:
                    o6 = arg4;
                case 6:
                    i1 = i0 & 16;
                    o2 = "EMPTY";
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o1 = api.androidx.work.Data.EMPTY;
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o7 = o1;
                    block = 9; continue;
                case 8:
                    o7 = arg5;
                case 9:
                    i1 = i0 & 32;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = api.androidx.work.Data.EMPTY;
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o8 = o1;
                    block = 12; continue;
                case 11:
                    o8 = arg6;
                case 12:
                    i1 = i0 & 64;
                    l2 = 0L;
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    l9 = l2;
                    block = 15; continue;
                case 14:
                    l9 = arg7;
                case 15:
                    i1 = i0 & 128;
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    l11 = l2;
                    block = 18; continue;
                case 17:
                    l11 = arg8;
                case 18:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    l13 = l2;
                    block = 21; continue;
                case 20:
                    l13 = arg9;
                case 21:
                    i1 = i0 & 512;
                    if (i1 == 0) { block = 23; continue; }
                case 22:
                    o1 = api.androidx.work.Constraints.NONE;
                    o15 = o1;
                    block = 24; continue;
                case 23:
                    o15 = arg10;
                case 24:
                    i1 = i0 & 1024;
                    i5 = 0;
                    o5 = null;
                    if (i1 == 0) { block = 26; continue; }
                case 25:
                    i16 = i5;
                    block = 27; continue;
                case 26:
                    i16 = arg11;
                case 27:
                    i1 = i0 & 2048;
                    if (i1 == 0) { block = 29; continue; }
                case 28:
                    o1 = api.androidx.work.BackoffPolicy.EXPONENTIAL;
                    o17 = o1;
                    block = 30; continue;
                case 29:
                    o17 = arg12;
                case 30:
                    i1 = i0 & 4096;
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    l18 = 30000L;
                    block = 33; continue;
                case 32:
                    l18 = arg13;
                case 33:
                    i1 = i0 & 8192;
                    l20 = -1L;
                    if (i1 == 0) { block = 35; continue; }
                case 34:
                    l22 = l20;
                    block = 36; continue;
                case 35:
                    l22 = arg14;
                case 36:
                    i1 = i0 & 16384;
                    if (i1 == 0) { block = 38; continue; }
                case 37:
                    l24 = l2;
                    block = 39; continue;
                case 38:
                    l24 = arg15;
                case 39:
                    i1 = 32768;
                    i1 = i1 & i0;
                    if (i1 == 0) { block = 41; continue; }
                case 40:
                    l26 = l20;
                    block = 42; continue;
                case 41:
                    l26 = arg16;
                case 42:
                    i1 = 0x10000;
                    i1 = i1 & i0;
                    if (i1 == 0) { block = 44; continue; }
                case 43:
                    i1 = i5;
                    block = 45; continue;
                case 44:
                    i1 = arg17;
                case 45:
                    i2 = 0x20000;
                    i2 = i2 & i0;
                    if (i2 == 0) { block = 47; continue; }
                case 46:
                    o2 = api.androidx.work.OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
                    o28 = o2;
                    block = 48; continue;
                case 47:
                    o28 = arg18;
                case 48:
                    i2 = 0x40000;
                    i2 = i2 & i0;
                    if (i2 == 0) { block = 50; continue; }
                case 49:
                    i29 = i5;
                    block = 51; continue;
                case 50:
                    i29 = arg19;
                case 51:
                    i2 = 0x80000;
                    i2 = i2 & i0;
                    if (i2 == 0) { block = 53; continue; }
                case 52:
                    i30 = i5;
                    block = 54; continue;
                case 53:
                    i30 = arg20;
                case 54:
                    i2 = 0x100000;
                    i2 = i2 & i0;
                    if (i2 == 0) { block = 56; continue; }
                case 55:
                    l2 = 9223372036854775807L;
                    l31 = l2;
                    block = 57; continue;
                case 56:
                    l31 = arg21;
                case 57:
                    i2 = 0x200000;
                    i2 = i2 & i0;
                    if (i2 == 0) { block = 59; continue; }
                case 58:
                    i33 = i5;
                    block = 60; continue;
                case 59:
                    i33 = arg22;
                case 60:
                    i2 = 0x400000;
                    i0 = i0 & i2;
                    if (i0 == 0) { block = 62; continue; }
                case 61:
                    i0 = -256;
                    block = 63; continue;
                case 62:
                    i0 = arg23;
                case 63:
                    o2 = self;
                    o3 = arg1;
                    o5 = arg3;
                    l20 = l22;
                    l22 = l24;
                    l24 = l26;
                    i26 = i1;
                    o27 = o28;
                    i28 = i29;
                    i29 = i30;
                    l30 = l31;
                    i32 = i33;
                    i33 = i0;
                    ((api.androidx.work.impl.model.WorkSpec) o2).$init(o3, o4, o5, o6, o7, o8, l9, l11, l13, o15, i16, o17, l18, l20, l22, l24, i26, o27, i28, i29, l30, i32, i33);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/String;Landroidx/work/impl/model/WorkSpec;)V */
    public static void initialize$3(Object self, Object newId, Object other) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o14 = null, o15 = null, o16 = null, o26 = null, o28 = null, o34 = null, o35 = null, o36 = null;
        int i0 = 0, i1 = 0, i15 = 0, i25 = 0, i27 = 0, i28 = 0, i31 = 0, i32 = 0, i33 = 0, i34 = 0;
        long l1 = 0L, l8 = 0L, l10 = 0L, l12 = 0L, l17 = 0L, l19 = 0L, l21 = 0L, l23 = 0L, l29 = 0L;
        o0 = other;
        o1 = self;
        o2 = newId;
        o3 = "newId";
        o4 = newId;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o3);
        o3 = "other";
        api.kotlin.jvm.internal.Intrinsics.g(o0, o3);
        o4 = ((api.androidx.work.impl.model.WorkSpec) o0).workerClassName;
        o3 = ((api.androidx.work.impl.model.WorkSpec) o0).state;
        o5 = ((api.androidx.work.impl.model.WorkSpec) o0).inputMergerClassName;
        o7 = api.androidx.work.Data.$allocate();
        o6 = o7;
        o8 = ((api.androidx.work.impl.model.WorkSpec) o0).input;
        ((api.androidx.work.Data) o7).$init$2(o8);
        o8 = api.androidx.work.Data.$allocate();
        o7 = o8;
        o9 = ((api.androidx.work.impl.model.WorkSpec) o0).output;
        ((api.androidx.work.Data) o8).$init$2(o9);
        l8 = ((api.androidx.work.impl.model.WorkSpec) o0).initialDelay;
        l10 = ((api.androidx.work.impl.model.WorkSpec) o0).intervalDuration;
        l12 = ((api.androidx.work.impl.model.WorkSpec) o0).flexDuration;
        o15 = api.androidx.work.Constraints.$allocate();
        o14 = o15;
        o35 = o1;
        o1 = ((api.androidx.work.impl.model.WorkSpec) o0).constraints;
        ((api.androidx.work.Constraints) o15).$init(o1);
        i15 = ((api.androidx.work.impl.model.WorkSpec) o0).runAttemptCount;
        o1 = ((api.androidx.work.impl.model.WorkSpec) o0).backoffPolicy;
        o16 = o1;
        o36 = o2;
        l1 = ((api.androidx.work.impl.model.WorkSpec) o0).backoffDelayDuration;
        l17 = l1;
        l1 = ((api.androidx.work.impl.model.WorkSpec) o0).lastEnqueueTime;
        l19 = l1;
        l1 = ((api.androidx.work.impl.model.WorkSpec) o0).minimumRetentionDuration;
        l21 = l1;
        l1 = ((api.androidx.work.impl.model.WorkSpec) o0).scheduleRequestedAt;
        l23 = l1;
        i1 = ((api.androidx.work.impl.model.WorkSpec) o0).expedited;
        i25 = i1;
        o1 = ((api.androidx.work.impl.model.WorkSpec) o0).outOfQuotaPolicy;
        o26 = o1;
        i1 = ((api.androidx.work.impl.model.WorkSpec) o0).periodCount;
        i27 = i1;
        l1 = ((api.androidx.work.impl.model.WorkSpec) o0).nextScheduleTimeOverride;
        l29 = l1;
        i1 = ((api.androidx.work.impl.model.WorkSpec) o0).nextScheduleTimeOverrideGeneration;
        i31 = i1;
        i0 = ((api.androidx.work.impl.model.WorkSpec) o0).stopReason;
        i32 = i0;
        i33 = 0x80000;
        i34 = 0;
        o34 = null;
        i28 = 0;
        o28 = null;
        o1 = o35;
        o2 = o36;
        ((api.androidx.work.impl.model.WorkSpec) o1).$init(o2, o3, o4, o5, o6, o7, l8, l10, l12, o14, i15, o16, l17, l19, l21, l23, i25, o26, i27, i28, l29, i31, i32, i33, o34);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$4(Object self, Object id, Object workerClassName_) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o13 = null, o14 = null, o15 = null, o24 = null, o25 = null, o26 = null, o27 = null, o30 = null, o31 = null, o33 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i13 = 0, i14 = 0, i15 = 0, i24 = 0, i25 = 0, i26 = 0, i27 = 0, i30 = 0, i31 = 0, i32 = 0, i33 = 0;
        long l7 = 0L, l9 = 0L, l11 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l28 = 0L;
        o0 = self;
        o1 = id;
        o3 = workerClassName_;
        o2 = "id";
        o4 = id;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o2);
        o2 = "workerClassName_";
        o4 = workerClassName_;
        api.kotlin.jvm.internal.Intrinsics.g(o4, o2);
        i32 = 0x7ffffa;
        i33 = 0;
        o33 = null;
        i2 = 0;
        o2 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        l7 = 0L;
        l9 = 0L;
        l11 = 0L;
        i13 = 0;
        o13 = null;
        i14 = 0;
        o14 = null;
        i15 = 0;
        o15 = null;
        l16 = 0L;
        l18 = 0L;
        l20 = 0L;
        l22 = 0L;
        i24 = 0;
        o24 = null;
        i25 = 0;
        o25 = null;
        i26 = 0;
        o26 = null;
        i27 = 0;
        o27 = null;
        l28 = 0L;
        i30 = 0;
        o30 = null;
        i31 = 0;
        o31 = null;
        ((api.androidx.work.impl.model.WorkSpec) o0).$init(o1, o2, o3, o4, o5, o6, l7, l9, l11, o13, i14, o15, l16, l18, l20, l22, i24, o25, i26, i27, l28, i30, i31, i32, o33);
        return;
    }

    /** WORK_INFO_MAPPER$lambda$1(Ljava/util/List;)Ljava/util/List; */
    public static Object WORK_INFO_MAPPER$lambda$1(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.class);
                    o1 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o1).toWorkInfo();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 2; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return o0;
            }
        }
    }

    /** a(Ljava/util/List;)Ljava/util/List; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = api.androidx.work.impl.model.WorkSpec.WORK_INFO_MAPPER$lambda$1(arg1);
        return arg1;
    }

    /** copy$default(Landroidx/work/impl/model/WorkSpec;Ljava/lang/String;Landroidx/work/WorkInfo$State;Ljava/lang/String;Ljava/lang/String;Landroidx/work/Data;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJJJZLandroidx/work/OutOfQuotaPolicy;IIJIIILjava/lang/Object;)Landroidx/work/impl/model/WorkSpec; */
    public static Object copy$default(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, long arg8, long arg9, long arg10, Object arg11, int arg12, Object arg13, long arg14, long arg15, long arg16, long arg17, int arg18, Object arg19, int arg20, int arg21, long arg22, int arg23, int arg24, int arg25, Object arg26) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i12 = 0, i14 = 0, i15 = 0, i16 = 0;
        long l8 = 0L, l10 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    i1 = arg25;
                    i2 = i1 & 1;
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.androidx.work.impl.model.WorkSpec) o0).id;
                    block = 3; continue;
                case 2:
                    o2 = arg2;
                case 3:
                    i3 = i1 & 2;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.work.impl.model.WorkSpec) o0).state;
                    block = 6; continue;
                case 5:
                    o3 = arg3;
                case 6:
                    i4 = i1 & 4;
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.androidx.work.impl.model.WorkSpec) o0).workerClassName;
                    block = 9; continue;
                case 8:
                    o4 = arg4;
                case 9:
                    i5 = i1 & 8;
                    if (i5 == 0) { block = 11; continue; }
                case 10:
                    o5 = ((api.androidx.work.impl.model.WorkSpec) o0).inputMergerClassName;
                    block = 12; continue;
                case 11:
                    o5 = arg5;
                case 12:
                    i6 = i1 & 16;
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o6 = ((api.androidx.work.impl.model.WorkSpec) o0).input;
                    block = 15; continue;
                case 14:
                    o6 = arg6;
                case 15:
                    i7 = i1 & 32;
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    o7 = ((api.androidx.work.impl.model.WorkSpec) o0).output;
                    block = 18; continue;
                case 17:
                    o7 = arg7;
                case 18:
                    i8 = i1 & 64;
                    if (i8 == 0) { block = 20; continue; }
                case 19:
                    l8 = ((api.androidx.work.impl.model.WorkSpec) o0).initialDelay;
                    block = 21; continue;
                case 20:
                    l8 = arg8;
                case 21:
                    i10 = i1 & 128;
                    if (i10 == 0) { block = 23; continue; }
                case 22:
                    l10 = ((api.androidx.work.impl.model.WorkSpec) o0).intervalDuration;
                    block = 24; continue;
                case 23:
                    l10 = arg9;
                case 24:
                    i12 = i1 & 256;
                    if (i12 == 0) { block = 26; continue; }
                case 25:
                    l12 = ((api.androidx.work.impl.model.WorkSpec) o0).flexDuration;
                    block = 27; continue;
                case 26:
                    l12 = arg10;
                case 27:
                    i14 = i1 & 512;
                    if (i14 == 0) { block = 29; continue; }
                case 28:
                    o14 = ((api.androidx.work.impl.model.WorkSpec) o0).constraints;
                    block = 30; continue;
                case 29:
                    o14 = arg11;
                case 30:
                    i15 = i1 & 1024;
                    if (i15 == 0) { block = 32; continue; }
                case 31:
                    i15 = ((api.androidx.work.impl.model.WorkSpec) o0).runAttemptCount;
                    block = 33; continue;
                case 32:
                    i15 = arg12;
                case 33:
                    arg12 = i15;
                    i15 = i1 & 2048;
                    if (i15 == 0) { block = 35; continue; }
                case 34:
                    o15 = ((api.androidx.work.impl.model.WorkSpec) o0).backoffPolicy;
                    block = 36; continue;
                case 35:
                    o15 = arg13;
                case 36:
                    arg13 = o15;
                    i15 = i1 & 4096;
                    arg11 = o14;
                    if (i15 == 0) { block = 38; continue; }
                case 37:
                    l14 = ((api.androidx.work.impl.model.WorkSpec) o0).backoffDelayDuration;
                    block = 39; continue;
                case 38:
                    l14 = arg14;
                case 39:
                    arg14 = l14;
                    i14 = i1 & 8192;
                    if (i14 == 0) { block = 41; continue; }
                case 40:
                    l14 = ((api.androidx.work.impl.model.WorkSpec) o0).lastEnqueueTime;
                    block = 42; continue;
                case 41:
                    l14 = arg15;
                case 42:
                    arg15 = l14;
                    i14 = i1 & 16384;
                    if (i14 == 0) { block = 44; continue; }
                case 43:
                    l14 = ((api.androidx.work.impl.model.WorkSpec) o0).minimumRetentionDuration;
                    block = 45; continue;
                case 44:
                    l14 = arg16;
                case 45:
                    i16 = 32768;
                    i16 = i1 & i16;
                    arg16 = l14;
                    if (i16 == 0) { block = 47; continue; }
                case 46:
                    l14 = ((api.androidx.work.impl.model.WorkSpec) o0).scheduleRequestedAt;
                    block = 48; continue;
                case 47:
                    l14 = arg17;
                case 48:
                    i16 = 0x10000;
                    i16 = i1 & i16;
                    arg17 = l14;
                    if (i16 == 0) { block = 50; continue; }
                case 49:
                    i14 = ((api.androidx.work.impl.model.WorkSpec) o0).expedited;
                    block = 51; continue;
                case 50:
                    i14 = arg18;
                case 51:
                    i15 = 0x20000;
                    i15 = i15 & i1;
                    if (i15 == 0) { block = 53; continue; }
                case 52:
                    o15 = ((api.androidx.work.impl.model.WorkSpec) o0).outOfQuotaPolicy;
                    block = 54; continue;
                case 53:
                    o15 = arg19;
                case 54:
                    i16 = 0x40000;
                    i16 = i1 & i16;
                    arg19 = o15;
                    if (i16 == 0) { block = 56; continue; }
                case 55:
                    i15 = ((api.androidx.work.impl.model.WorkSpec) o0).periodCount;
                    block = 57; continue;
                case 56:
                    i15 = arg20;
                case 57:
                    i16 = 0x80000;
                    i16 = i1 & i16;
                    arg20 = i15;
                    if (i16 == 0) { block = 59; continue; }
                case 58:
                    i15 = ((api.androidx.work.impl.model.WorkSpec) o0).generation;
                    block = 60; continue;
                case 59:
                    i15 = arg21;
                case 60:
                    i16 = 0x100000;
                    i16 = i1 & i16;
                    arg18 = i14;
                    arg21 = i15;
                    if (i16 == 0) { block = 62; continue; }
                case 61:
                    l14 = ((api.androidx.work.impl.model.WorkSpec) o0).nextScheduleTimeOverride;
                    block = 63; continue;
                case 62:
                    l14 = arg22;
                case 63:
                    i16 = 0x200000;
                    i16 = i1 & i16;
                    arg22 = l14;
                    if (i16 == 0) { block = 65; continue; }
                case 64:
                    i14 = ((api.androidx.work.impl.model.WorkSpec) o0).nextScheduleTimeOverrideGeneration;
                    block = 66; continue;
                case 65:
                    i14 = arg23;
                case 66:
                    i15 = 0x400000;
                    i1 = i1 & i15;
                    if (i1 == 0) { block = 68; continue; }
                case 67:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) o0).stopReason;
                    block = 69; continue;
                case 68:
                    i1 = arg24;
                case 69:
                    arg2 = o2;
                    arg3 = o3;
                    arg4 = o4;
                    arg5 = o5;
                    arg6 = o6;
                    arg7 = o7;
                    arg8 = l8;
                    arg9 = l10;
                    arg10 = l12;
                    arg23 = i14;
                    arg24 = i1;
                    o0 = ((api.androidx.work.impl.model.WorkSpec) arg1).copy(arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18, arg19, arg20, arg21, arg22, arg23, arg24);
                    return o0;
            }
        }
    }

    /** calculateNextRunTime()J */
    public static long calculateNextRunTime(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o19 = null;
        int i2 = 0, i3 = 0, i9 = 0, i10 = 0, i20 = 0;
        long l1 = 0L, l5 = 0L, l7 = 0L, l11 = 0L, l13 = 0L, l15 = 0L, l17 = 0L;
        o0 = self;
        o1 = api.androidx.work.impl.model.WorkSpec.Companion;
        i2 = ((api.androidx.work.impl.model.WorkSpec) self).isBackedOff();
        i3 = ((api.androidx.work.impl.model.WorkSpec) o0).runAttemptCount;
        o4 = ((api.androidx.work.impl.model.WorkSpec) o0).backoffPolicy;
        l5 = ((api.androidx.work.impl.model.WorkSpec) o0).backoffDelayDuration;
        l7 = ((api.androidx.work.impl.model.WorkSpec) o0).lastEnqueueTime;
        i9 = ((api.androidx.work.impl.model.WorkSpec) o0).periodCount;
        i10 = ((api.androidx.work.impl.model.WorkSpec) self).isPeriodic();
        l11 = ((api.androidx.work.impl.model.WorkSpec) o0).initialDelay;
        l13 = ((api.androidx.work.impl.model.WorkSpec) o0).flexDuration;
        o19 = o1;
        i20 = i2;
        l1 = ((api.androidx.work.impl.model.WorkSpec) o0).intervalDuration;
        l15 = l1;
        l1 = ((api.androidx.work.impl.model.WorkSpec) o0).nextScheduleTimeOverride;
        l17 = l1;
        o1 = o19;
        i2 = i20;
        l1 = ((api.androidx.work.impl.model.WorkSpec$Companion) o1).calculateNextRunTime(i2, i3, o4, l5, l7, i9, i10, l11, l13, l15, l17);
        return l1;
    }

    /** component1()Ljava/lang/String; */
    public static Object component1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).id;
        return o0;
    }

    /** component10()Landroidx/work/Constraints; */
    public static Object component10(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).constraints;
        return o0;
    }

    /** component11()I */
    public static int component11(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).runAttemptCount;
        return i0;
    }

    /** component12()Landroidx/work/BackoffPolicy; */
    public static Object component12(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).backoffPolicy;
        return o0;
    }

    /** component13()J */
    public static long component13(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).backoffDelayDuration;
        return l0;
    }

    /** component14()J */
    public static long component14(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).lastEnqueueTime;
        return l0;
    }

    /** component15()J */
    public static long component15(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).minimumRetentionDuration;
        return l0;
    }

    /** component16()J */
    public static long component16(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).scheduleRequestedAt;
        return l0;
    }

    /** component17()Z */
    public static int component17(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).expedited;
        return i0;
    }

    /** component18()Landroidx/work/OutOfQuotaPolicy; */
    public static Object component18(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).outOfQuotaPolicy;
        return o0;
    }

    /** component19()I */
    public static int component19(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).periodCount;
        return i0;
    }

    /** component2()Landroidx/work/WorkInfo$State; */
    public static Object component2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).state;
        return o0;
    }

    /** component20()I */
    public static int component20(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).generation;
        return i0;
    }

    /** component21()J */
    public static long component21(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverride;
        return l0;
    }

    /** component22()I */
    public static int component22(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverrideGeneration;
        return i0;
    }

    /** component23()I */
    public static int component23(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).stopReason;
        return i0;
    }

    /** component3()Ljava/lang/String; */
    public static Object component3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).workerClassName;
        return o0;
    }

    /** component4()Ljava/lang/String; */
    public static Object component4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).inputMergerClassName;
        return o0;
    }

    /** component5()Landroidx/work/Data; */
    public static Object component5(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).input;
        return o0;
    }

    /** component6()Landroidx/work/Data; */
    public static Object component6(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.WorkSpec) self).output;
        return o0;
    }

    /** component7()J */
    public static long component7(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).initialDelay;
        return l0;
    }

    /** component8()J */
    public static long component8(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).intervalDuration;
        return l0;
    }

    /** component9()J */
    public static long component9(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).flexDuration;
        return l0;
    }

    /** copy(Ljava/lang/String;Landroidx/work/WorkInfo$State;Ljava/lang/String;Ljava/lang/String;Landroidx/work/Data;Landroidx/work/Data;JJJLandroidx/work/Constraints;ILandroidx/work/BackoffPolicy;JJJJZLandroidx/work/OutOfQuotaPolicy;IIJII)Landroidx/work/impl/model/WorkSpec; */
    public static Object copy(Object self, Object id, Object state, Object workerClassName, Object inputMergerClassName, Object input, Object output, long initialDelay, long intervalDuration, long flexDuration, Object constraints, int runAttemptCount, Object backoffPolicy, long backoffDelayDuration, long lastEnqueueTime, long minimumRetentionDuration, long scheduleRequestedAt, int expedited, Object outOfQuotaPolicy, int periodCount, int generation, long nextScheduleTimeOverride, int nextScheduleTimeOverrideGeneration, int stopReason) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o13 = null, o15 = null, o25 = null, o32 = null, o33 = null;
        int i14 = 0, i24 = 0, i26 = 0, i27 = 0, i30 = 0, i31 = 0;
        long l7 = 0L, l9 = 0L, l11 = 0L, l16 = 0L, l18 = 0L, l20 = 0L, l22 = 0L, l28 = 0L;
        o1 = id;
        o2 = state;
        o3 = workerClassName;
        o4 = inputMergerClassName;
        o5 = input;
        o6 = output;
        l7 = initialDelay;
        l9 = intervalDuration;
        l11 = flexDuration;
        o13 = constraints;
        i14 = runAttemptCount;
        o15 = backoffPolicy;
        l16 = backoffDelayDuration;
        l18 = lastEnqueueTime;
        l20 = minimumRetentionDuration;
        l22 = scheduleRequestedAt;
        i24 = expedited;
        o25 = outOfQuotaPolicy;
        i26 = periodCount;
        i27 = generation;
        l28 = nextScheduleTimeOverride;
        i30 = nextScheduleTimeOverrideGeneration;
        i31 = stopReason;
        o0 = "id";
        o32 = o1;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "state";
        o1 = state;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "workerClassName";
        o1 = workerClassName;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "inputMergerClassName";
        o1 = inputMergerClassName;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "input";
        o1 = input;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "output";
        o1 = output;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "constraints";
        o1 = constraints;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "backoffPolicy";
        o1 = backoffPolicy;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o0 = "outOfQuotaPolicy";
        o1 = outOfQuotaPolicy;
        api.kotlin.jvm.internal.Intrinsics.g(o1, o0);
        o33 = api.androidx.work.impl.model.WorkSpec.$allocate();
        o0 = o33;
        o1 = o32;
        ((api.androidx.work.impl.model.WorkSpec) o0).$init(o1, o2, o3, o4, o5, o6, l7, l9, l11, o13, i14, o15, l16, l18, l20, l22, i24, o25, i26, i27, l28, i30, i31);
        return o33;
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
                    i1 = (other instanceof api.androidx.work.impl.model.WorkSpec ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.androidx.work.impl.model.WorkSpec.class);
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).id;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).id;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).state;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).state;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).workerClassName;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).workerClassName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).inputMergerClassName;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).inputMergerClassName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).input;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).input;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).output;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).output;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    l3 = ((api.androidx.work.impl.model.WorkSpec) self).initialDelay;
                    l5 = ((api.androidx.work.impl.model.WorkSpec) other).initialDelay;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    l3 = ((api.androidx.work.impl.model.WorkSpec) self).intervalDuration;
                    l5 = ((api.androidx.work.impl.model.WorkSpec) other).intervalDuration;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    l3 = ((api.androidx.work.impl.model.WorkSpec) self).flexDuration;
                    l5 = ((api.androidx.work.impl.model.WorkSpec) other).flexDuration;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).constraints;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).constraints;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).runAttemptCount;
                    i3 = ((api.androidx.work.impl.model.WorkSpec) other).runAttemptCount;
                    if (i1 == i3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).backoffPolicy;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).backoffPolicy;
                    if (o1 == o3) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    l3 = ((api.androidx.work.impl.model.WorkSpec) self).backoffDelayDuration;
                    l5 = ((api.androidx.work.impl.model.WorkSpec) other).backoffDelayDuration;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    l3 = ((api.androidx.work.impl.model.WorkSpec) self).lastEnqueueTime;
                    l5 = ((api.androidx.work.impl.model.WorkSpec) other).lastEnqueueTime;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    l3 = ((api.androidx.work.impl.model.WorkSpec) self).minimumRetentionDuration;
                    l5 = ((api.androidx.work.impl.model.WorkSpec) other).minimumRetentionDuration;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    l3 = ((api.androidx.work.impl.model.WorkSpec) self).scheduleRequestedAt;
                    l5 = ((api.androidx.work.impl.model.WorkSpec) other).scheduleRequestedAt;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).expedited;
                    i3 = ((api.androidx.work.impl.model.WorkSpec) other).expedited;
                    if (i1 == i3) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).outOfQuotaPolicy;
                    o3 = ((api.androidx.work.impl.model.WorkSpec) other).outOfQuotaPolicy;
                    if (o1 == o3) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).periodCount;
                    i3 = ((api.androidx.work.impl.model.WorkSpec) other).periodCount;
                    if (i1 == i3) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).generation;
                    i3 = ((api.androidx.work.impl.model.WorkSpec) other).generation;
                    if (i1 == i3) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    l3 = ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverride;
                    l5 = ((api.androidx.work.impl.model.WorkSpec) other).nextScheduleTimeOverride;
                    i1 = Long.compare(l3, l5);
                    if (i1 == 0) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverrideGeneration;
                    i3 = ((api.androidx.work.impl.model.WorkSpec) other).nextScheduleTimeOverrideGeneration;
                    if (i1 == i3) { block = 48; continue; }
                case 47:
                    return i2;
                case 48:
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).stopReason;
                    iA1 = ((api.androidx.work.impl.model.WorkSpec) other).stopReason;
                    if (i1 == iA1) { block = 50; continue; }
                case 49:
                    return i2;
                case 50:
                    return i0;
            }
        }
    }

    /** getGeneration()I */
    public static int getGeneration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).generation;
        return i0;
    }

    /** getNextScheduleTimeOverride()J */
    public static long getNextScheduleTimeOverride(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverride;
        return l0;
    }

    /** getNextScheduleTimeOverrideGeneration()I */
    public static int getNextScheduleTimeOverrideGeneration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverrideGeneration;
        return i0;
    }

    /** getPeriodCount()I */
    public static int getPeriodCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).periodCount;
        return i0;
    }

    /** getStopReason()I */
    public static int getStopReason(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.model.WorkSpec) self).stopReason;
        return i0;
    }

    /** hasConstraints()Z */
    public static int hasConstraints(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = api.androidx.work.Constraints.NONE;
        o1 = ((api.androidx.work.impl.model.WorkSpec) self).constraints;
        i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
        i0 = i0 ^ 1;
        return i0;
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
                    o0 = ((api.androidx.work.impl.model.WorkSpec) self).id;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).state;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).workerClassName;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).inputMergerClassName;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).input;
                    i1 = ((api.androidx.work.Data) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).output;
                    i1 = ((api.androidx.work.Data) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) self).initialDelay;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) self).intervalDuration;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) self).flexDuration;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).constraints;
                    i1 = ((api.androidx.work.Constraints) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).runAttemptCount;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).backoffPolicy;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) self).backoffDelayDuration;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) self).lastEnqueueTime;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) self).minimumRetentionDuration;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) self).scheduleRequestedAt;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).expedited;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 1;
                case 2:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.WorkSpec) self).outOfQuotaPolicy;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).periodCount;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).generation;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverride;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverrideGeneration;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.androidx.work.impl.model.WorkSpec) self).stopReason;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** isBackedOff()Z */
    public static int isBackedOff(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.model.WorkSpec) self).state;
                    o1 = api.androidx.work.WorkInfo$State.ENQUEUED;
                    if (o0 != o1) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.work.impl.model.WorkSpec) self).runAttemptCount;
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
                    l0 = ((api.androidx.work.impl.model.WorkSpec) self).intervalDuration;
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
    public static void setBackoffDelayDuration(Object self, long backoffDelayDuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l0 = 0L, l3 = 0L, l5 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 18000000L;
                    i0 = Long.compare(backoffDelayDuration, l0);
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.model.WorkSpec.TAG;
                    o2 = "Backoff delay duration exceeds maximum value";
                    ((api.androidx.work.Logger) o0).warning(o1, o2);
                case 2:
                    l0 = 10000L;
                    i0 = Long.compare(backoffDelayDuration, l0);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.model.WorkSpec.TAG;
                    o2 = "Backoff delay duration less than minimum value";
                    ((api.androidx.work.Logger) o0).warning(o1, o2);
                case 4:
                    l5 = 10000L;
                    l7 = 18000000L;
                    l3 = backoffDelayDuration;
                    backoffDelayDuration = api.z7.l.k(l3, l5, l7);
                    ((api.androidx.work.impl.model.WorkSpec) self).backoffDelayDuration = backoffDelayDuration;
                    return;
            }
        }
    }

    /** setNextScheduleTimeOverride(J)V */
    public static void setNextScheduleTimeOverride(Object self, long arg1) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverride = arg1;
        return;
    }

    /** setNextScheduleTimeOverrideGeneration(I)V */
    public static void setNextScheduleTimeOverrideGeneration(Object self, int arg1) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpec) self).nextScheduleTimeOverrideGeneration = arg1;
        return;
    }

    /** setPeriodCount(I)V */
    public static void setPeriodCount(Object self, int arg1) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpec) self).periodCount = arg1;
        return;
    }

    /** setPeriodic(J)V */
    public static void setPeriodic(Object self, long intervalDuration) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 900000L;
                    i2 = Long.compare(intervalDuration, l0);
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.model.WorkSpec.TAG;
                    o4 = "Interval duration lesser than minimum allowed value; Changed to 900000";
                    ((api.androidx.work.Logger) o2).warning(o3, o4);
                case 2:
                    l2 = api.z7.l.d(intervalDuration, l0);
                    intervalDuration = api.z7.l.d(intervalDuration, l0);
                    ((api.androidx.work.impl.model.WorkSpec) self).setPeriodic(l2, intervalDuration);
                    return;
            }
        }
    }

    /** setPeriodic(JJ)V */
    public static void setPeriodic2(Object self, long intervalDuration, long flexDuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = 900000L;
                    i2 = Long.compare(intervalDuration, l0);
                    if (i2 >= 0) { block = 2; continue; }
                case 1:
                    o2 = api.androidx.work.Logger.get();
                    o3 = api.androidx.work.impl.model.WorkSpec.TAG;
                    o4 = "Interval duration lesser than minimum allowed value; Changed to 900000";
                    ((api.androidx.work.Logger) o2).warning(o3, o4);
                case 2:
                    l0 = api.z7.l.d(intervalDuration, l0);
                    ((api.androidx.work.impl.model.WorkSpec) self).intervalDuration = l0;
                    l0 = 300000L;
                    i0 = Long.compare(flexDuration, l0);
                    if (i0 >= 0) { block = 4; continue; }
                case 3:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.model.WorkSpec.TAG;
                    o2 = "Flex duration lesser than minimum allowed value; Changed to 300000";
                    ((api.androidx.work.Logger) o0).warning(o1, o2);
                case 4:
                    l0 = ((api.androidx.work.impl.model.WorkSpec) self).intervalDuration;
                    i0 = Long.compare(flexDuration, l0);
                    if (i0 <= 0) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.work.Logger.get();
                    o1 = api.androidx.work.impl.model.WorkSpec.TAG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Flex duration greater than interval duration; Changed to ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(intervalDuration);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.androidx.work.Logger) o0).warning(o1, oA1);
                case 6:
                    l4 = 300000L;
                    l6 = ((api.androidx.work.impl.model.WorkSpec) self).intervalDuration;
                    l2 = flexDuration;
                    intervalDuration = api.z7.l.k(l2, l4, l6);
                    ((api.androidx.work.impl.model.WorkSpec) self).flexDuration = intervalDuration;
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "{WorkSpec: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.WorkSpec) self).id;
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
