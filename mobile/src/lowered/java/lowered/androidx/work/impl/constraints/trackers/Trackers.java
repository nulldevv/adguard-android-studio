package lowered.androidx.work.impl.constraints.trackers;

/** Trackers.kt (androidx.work.impl.constraints.trackers.Trackers) */
public final class Trackers {
    /** Landroidx/work/impl/constraints/trackers/ConstraintTracker; */
    public Object batteryChargingTracker;
    /** Landroidx/work/impl/constraints/trackers/BatteryNotLowTracker; */
    public Object batteryNotLowTracker;
    /** Landroidx/work/impl/constraints/trackers/ConstraintTracker; */
    public Object networkStateTracker;
    /** Landroidx/work/impl/constraints/trackers/ConstraintTracker; */
    public Object storageNotLowTracker;

    /** <init>(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "taskExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i8 = 60;
        i9 = 0;
        o9 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.androidx.work.impl.constraints.trackers.Trackers) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "taskExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "batteryChargingTracker";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        i8 = 56;
        i9 = 0;
        o9 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        ((api.androidx.work.impl.constraints.trackers.Trackers) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/constraints/trackers/ConstraintTracker;Landroidx/work/impl/constraints/trackers/BatteryNotLowTracker;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "taskExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "batteryChargingTracker";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "batteryNotLowTracker";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        i8 = 48;
        i9 = 0;
        o9 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        ((api.androidx.work.impl.constraints.trackers.Trackers) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/constraints/trackers/ConstraintTracker;Landroidx/work/impl/constraints/trackers/BatteryNotLowTracker;Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "taskExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "batteryChargingTracker";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "batteryNotLowTracker";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "networkStateTracker";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        i8 = 32;
        i9 = 0;
        o9 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        ((api.androidx.work.impl.constraints.trackers.Trackers) o1).$init(o2, o3, o4, o5, o6, o7, i8, o9);
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/constraints/trackers/ConstraintTracker;Landroidx/work/impl/constraints/trackers/BatteryNotLowTracker;Landroidx/work/impl/constraints/trackers/ConstraintTracker;Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V */
    public static void initialize$5(Object self, Object context, Object taskExecutor, Object batteryChargingTracker, Object batteryNotLowTracker, Object networkStateTracker, Object storageNotLowTracker) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o0);
        context = "taskExecutor";
        api.kotlin.jvm.internal.Intrinsics.g(taskExecutor, context);
        context = "batteryChargingTracker";
        api.kotlin.jvm.internal.Intrinsics.g(batteryChargingTracker, context);
        context = "batteryNotLowTracker";
        api.kotlin.jvm.internal.Intrinsics.g(batteryNotLowTracker, context);
        context = "networkStateTracker";
        api.kotlin.jvm.internal.Intrinsics.g(networkStateTracker, context);
        context = "storageNotLowTracker";
        api.kotlin.jvm.internal.Intrinsics.g(storageNotLowTracker, context);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.constraints.trackers.Trackers) self).batteryChargingTracker = batteryChargingTracker;
        ((api.androidx.work.impl.constraints.trackers.Trackers) self).batteryNotLowTracker = batteryNotLowTracker;
        ((api.androidx.work.impl.constraints.trackers.Trackers) self).networkStateTracker = networkStateTracker;
        ((api.androidx.work.impl.constraints.trackers.Trackers) self).storageNotLowTracker = storageNotLowTracker;
        return;
    }

    /** <init>(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/constraints/trackers/ConstraintTracker;Landroidx/work/impl/constraints/trackers/BatteryNotLowTracker;Landroidx/work/impl/constraints/trackers/ConstraintTracker;Landroidx/work/impl/constraints/trackers/ConstraintTracker;ILkotlin/jvm/internal/h;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg7 & 4;
                    o1 = "context.applicationContext";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.work.impl.constraints.trackers.BatteryChargingTracker.$allocate();
                    o3 = ((api.android.content.Context) arg1).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o1);
                    ((api.androidx.work.impl.constraints.trackers.BatteryChargingTracker) o0).$init(o3, arg2);
                    o3 = o0;
                    block = 3; continue;
                case 2:
                    o3 = arg3;
                case 3:
                    i0 = arg7 & 8;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.work.impl.constraints.trackers.BatteryNotLowTracker.$allocate();
                    o4 = ((api.android.content.Context) arg1).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o1);
                    ((api.androidx.work.impl.constraints.trackers.BatteryNotLowTracker) o0).$init(o4, arg2);
                    o4 = o0;
                    block = 6; continue;
                case 5:
                    o4 = arg4;
                case 6:
                    i0 = arg7 & 16;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.android.content.Context) arg1).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = api.androidx.work.impl.constraints.trackers.NetworkStateTrackerKt.NetworkStateTracker(o0, arg2);
                    o5 = o0;
                    block = 9; continue;
                case 8:
                    o5 = arg5;
                case 9:
                    i0 = arg7 & 32;
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.androidx.work.impl.constraints.trackers.StorageNotLowTracker.$allocate();
                    o6 = ((api.android.content.Context) arg1).getApplicationContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o1);
                    ((api.androidx.work.impl.constraints.trackers.StorageNotLowTracker) o0).$init(o6, arg2);
                    o6 = o0;
                    block = 12; continue;
                case 11:
                    o6 = arg6;
                case 12:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.androidx.work.impl.constraints.trackers.Trackers) o0).$init(o1, o2, o3, o4, o5, o6);
                    return;
            }
        }
    }

    /** getBatteryChargingTracker()Landroidx/work/impl/constraints/trackers/ConstraintTracker; */
    public static Object getBatteryChargingTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.constraints.trackers.Trackers) self).batteryChargingTracker;
        return o0;
    }

    /** getBatteryNotLowTracker()Landroidx/work/impl/constraints/trackers/BatteryNotLowTracker; */
    public static Object getBatteryNotLowTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.constraints.trackers.Trackers) self).batteryNotLowTracker;
        return o0;
    }

    /** getNetworkStateTracker()Landroidx/work/impl/constraints/trackers/ConstraintTracker; */
    public static Object getNetworkStateTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.constraints.trackers.Trackers) self).networkStateTracker;
        return o0;
    }

    /** getStorageNotLowTracker()Landroidx/work/impl/constraints/trackers/ConstraintTracker; */
    public static Object getStorageNotLowTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.constraints.trackers.Trackers) self).storageNotLowTracker;
        return o0;
    }
}
