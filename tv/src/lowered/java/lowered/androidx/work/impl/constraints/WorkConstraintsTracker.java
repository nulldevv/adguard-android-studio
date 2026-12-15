package lowered.androidx.work.impl.constraints;

/** WorkConstraintsTracker.kt (androidx.work.impl.constraints.WorkConstraintsTracker) */
public final class WorkConstraintsTracker {
    /** Ljava/util/List; */
    public Object controllers;

    /** <init>(Landroidx/work/impl/constraints/trackers/Trackers;)V */
    public static void initialize(Object self, Object trackers) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i7 = 0, iA1 = 0;
        o0 = "trackers";
        api.kotlin.jvm.internal.Intrinsics.f(trackers, o0);
        o0 = api.androidx.work.impl.constraints.controllers.BatteryChargingController.$allocate();
        o1 = ((api.androidx.work.impl.constraints.trackers.Trackers) trackers).getBatteryChargingTracker();
        ((api.androidx.work.impl.constraints.controllers.BatteryChargingController) o0).$init(o1);
        o1 = api.androidx.work.impl.constraints.controllers.BatteryNotLowController.$allocate();
        o2 = ((api.androidx.work.impl.constraints.trackers.Trackers) trackers).getBatteryNotLowTracker();
        ((api.androidx.work.impl.constraints.controllers.BatteryNotLowController) o1).$init(o2);
        o2 = api.androidx.work.impl.constraints.controllers.StorageNotLowController.$allocate();
        o3 = ((api.androidx.work.impl.constraints.trackers.Trackers) trackers).getStorageNotLowTracker();
        ((api.androidx.work.impl.constraints.controllers.StorageNotLowController) o2).$init(o3);
        o3 = api.androidx.work.impl.constraints.controllers.NetworkConnectedController.$allocate();
        o4 = ((api.androidx.work.impl.constraints.trackers.Trackers) trackers).getNetworkStateTracker();
        ((api.androidx.work.impl.constraints.controllers.NetworkConnectedController) o3).$init(o4);
        o4 = api.androidx.work.impl.constraints.controllers.NetworkUnmeteredController.$allocate();
        o5 = ((api.androidx.work.impl.constraints.trackers.Trackers) trackers).getNetworkStateTracker();
        ((api.androidx.work.impl.constraints.controllers.NetworkUnmeteredController) o4).$init(o5);
        o5 = api.androidx.work.impl.constraints.controllers.NetworkNotRoamingController.$allocate();
        o6 = ((api.androidx.work.impl.constraints.trackers.Trackers) trackers).getNetworkStateTracker();
        ((api.androidx.work.impl.constraints.controllers.NetworkNotRoamingController) o5).$init(o6);
        o6 = api.androidx.work.impl.constraints.controllers.NetworkMeteredController.$allocate();
        trackers = ((api.androidx.work.impl.constraints.trackers.Trackers) trackers).getNetworkStateTracker();
        ((api.androidx.work.impl.constraints.controllers.NetworkMeteredController) o6).$init(trackers);
        iA1 = 7;
        trackers = new api.androidx.work.impl.constraints.controllers.ConstraintController[iA1];
        i7 = 0;
        o7 = null;
        ((Object[]) trackers)[i7] = o0;
        i0 = 1;
        ((Object[]) trackers)[i0] = o1;
        i0 = 2;
        ((Object[]) trackers)[i0] = o2;
        i0 = 3;
        ((Object[]) trackers)[i0] = o3;
        i0 = 4;
        ((Object[]) trackers)[i0] = o4;
        i0 = 5;
        ((Object[]) trackers)[i0] = o5;
        i0 = 6;
        ((Object[]) trackers)[i0] = o6;
        trackers = api.n6.q.p(trackers);
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker) self).$init$2(trackers);
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$2(Object self, Object controllers) throws Throwable {
        Object o0 = null;
        o0 = "controllers";
        api.kotlin.jvm.internal.Intrinsics.f(controllers, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.constraints.WorkConstraintsTracker) self).controllers = controllers;
        return;
    }

    /** areAllConstraintsMet(Landroidx/work/impl/model/WorkSpec;)Z */
    public static int areAllConstraintsMet(Object self, Object workSpec) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "workSpec";
                    api.kotlin.jvm.internal.Intrinsics.f(workSpec, o0);
                    o0 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker) self).controllers;
                    o10 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o10).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.androidx.work.impl.constraints.controllers.ConstraintController.class);
                    i2 = ((api.androidx.work.impl.constraints.controllers.ConstraintController) o2).isConstrained(workSpec);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o10).add(o1);
                    block = 1; continue;
                case 4:
                    i0 = ((api.java.util.Collection) o10).isEmpty();
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.work.Logger.get();
                    o11 = api.androidx.work.impl.constraints.WorkConstraintsTrackerKt.access$getTAG$p();
                    o12 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o12).$init();
                    o1 = "Work ";
                    ((api.java.lang.StringBuilder) o12).append(o1);
                    workSpec = ((api.androidx.work.impl.model.WorkSpec) workSpec).id;
                    ((api.java.lang.StringBuilder) o12).append(workSpec);
                    workSpec = " constrained by ";
                    ((api.java.lang.StringBuilder) o12).append(workSpec);
                    o7 = api.androidx.work.impl.constraints.WorkConstraintsTracker$areAllConstraintsMet$1.INSTANCE;
                    i8 = 31;
                    i9 = 0;
                    o9 = null;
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
                    o1 = o10;
                    workSpec = api.n6.q.v0(o1, o2, o3, o4, i5, o6, o7, i8, o9);
                    ((api.java.lang.StringBuilder) o12).append(workSpec);
                    workSpec = ((api.java.lang.StringBuilder) o12).$toString();
                    ((api.androidx.work.Logger) o0).debug(o11, workSpec);
                case 6:
                    iA1 = ((api.java.util.List) o10).isEmpty();
                    return iA1;
            }
        }
    }

    /** track(Landroidx/work/impl/model/WorkSpec;)La8/e; */
    public static Object track(Object self, Object spec) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "spec";
                    api.kotlin.jvm.internal.Intrinsics.f(spec, o0);
                    o0 = ((api.androidx.work.impl.constraints.WorkConstraintsTracker) self).controllers;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.androidx.work.impl.constraints.controllers.ConstraintController.class);
                    i3 = ((api.androidx.work.impl.constraints.controllers.ConstraintController) o3).hasConstraint(spec);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    spec = api.java.util.ArrayList.$allocate();
                    i0 = 10;
                    i0 = api.n6.q.x(o1, i0);
                    ((api.java.util.ArrayList) spec).$init(i0);
                    o0 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.work.impl.constraints.controllers.ConstraintController.class);
                    o1 = ((api.androidx.work.impl.constraints.controllers.ConstraintController) o1).track();
                    ((api.java.util.Collection) spec).add(o1);
                    block = 5; continue;
                case 7:
                    spec = api.n6.q.Z0(spec);
                    i0 = 0;
                    o0 = null;
                    o0 = new api.a8.Flow$e[i0];
                    spec = ((api.java.util.Collection) spec).toArray(o0);
                    spec = bridge.Runtime.cast(spec, api.a8.Flow$e[].class);
                    o0 = api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1.$allocate();
                    ((api.androidx.work.impl.constraints.WorkConstraintsTracker$track$$inlined$combine$1) o0).$init(spec);
                    spec = api.a8.g.d(o0);
                    return spec;
            }
        }
    }
}
