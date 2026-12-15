package lowered.androidx.window.layout;

/** SidecarAdapter.kt (androidx.window.layout.SidecarAdapter) */
public final class SidecarAdapter {
    /** Landroidx/window/layout/SidecarAdapter$Companion; */
    public static Object Companion;
    public static String TAG;
    /** Landroidx/window/core/SpecificationComputer$VerificationMode; */
    public Object verificationMode;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.window.layout.SidecarAdapter$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.window.layout.SidecarAdapter$Companion) o0).$init(o1);
        api.androidx.window.layout.SidecarAdapter.Companion = o0;
        o0 = api.androidx.window.layout.SidecarAdapter.class;
        o0 = ((api.java.lang.Class) o0).getSimpleName();
        api.androidx.window.layout.SidecarAdapter.TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.androidx.window.layout.SidecarAdapter) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(Landroidx/window/core/SpecificationComputer$VerificationMode;)V */
    public static void initialize$2(Object self, Object verificationMode) throws Throwable {
        Object o0 = null;
        o0 = "verificationMode";
        api.kotlin.jvm.internal.Intrinsics.f(verificationMode, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.SidecarAdapter) self).verificationMode = verificationMode;
        return;
    }

    /** <init>(Landroidx/window/core/SpecificationComputer$VerificationMode;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.window.core.SpecificationComputer$VerificationMode.QUIET;
                case 2:
                    ((api.androidx.window.layout.SidecarAdapter) self).$init(arg1);
                    return;
            }
        }
    }

    /** isEqualSidecarDisplayFeature(Landroidx/window/sidecar/SidecarDisplayFeature;Landroidx/window/sidecar/SidecarDisplayFeature;)Z */
    public static int isEqualSidecarDisplayFeature(Object self, Object first, Object second) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(first, second);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (first != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    if (second != null) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    i1 = ((api.androidx.window.sidecar.SidecarDisplayFeature) first).getType();
                    i2 = ((api.androidx.window.sidecar.SidecarDisplayFeature) second).getType();
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    first = ((api.androidx.window.sidecar.SidecarDisplayFeature) first).getRect();
                    second = ((api.androidx.window.sidecar.SidecarDisplayFeature) second).getRect();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(first, second);
                    return iA1;
            }
        }
    }

    /** isEqualSidecarDisplayFeatures(Ljava/util/List;Ljava/util/List;)Z */
    public static int isEqualSidecarDisplayFeatures(Object self, Object first, Object second) throws Throwable {
        Object o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (first != second) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (first != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    if (second != null) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i2 = ((api.java.util.List) first).size();
                    i3 = ((api.java.util.List) second).size();
                    if (i2 == i3) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    i2 = ((api.java.util.List) first).size();
                    i3 = i1;
                case 9:
                    if (i3 >= i2) { block = 13; continue; }
                case 10:
                    i4 = i3 + 1;
                    o5 = ((api.java.util.List) first).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.androidx.window.sidecar.SidecarDisplayFeature.class);
                    o3 = ((api.java.util.List) second).get(i3);
                    o3 = bridge.Runtime.cast(o3, api.androidx.window.sidecar.SidecarDisplayFeature.class);
                    i3 = ((api.androidx.window.layout.SidecarAdapter) self).isEqualSidecarDisplayFeature(o5, o3);
                    if (i3 != 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    i3 = i4;
                    block = 9; continue;
                case 13:
                    return i0;
            }
        }
    }

    /** isEqualSidecarDeviceState(Landroidx/window/sidecar/SidecarDeviceState;Landroidx/window/sidecar/SidecarDeviceState;)Z */
    public static int isEqualSidecarDeviceState(Object self, Object first, Object second) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(first, second);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (first != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    if (second != null) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    o2 = api.androidx.window.layout.SidecarAdapter.Companion;
                    iA1 = ((api.androidx.window.layout.SidecarAdapter$Companion) o2).getSidecarDevicePosture(first);
                    iA2 = ((api.androidx.window.layout.SidecarAdapter$Companion) o2).getSidecarDevicePosture(second);
                    if (iA1 != iA2) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i0;
                case 9:
                    return i1;
            }
        }
    }

    /** isEqualSidecarWindowLayoutInfo(Landroidx/window/sidecar/SidecarWindowLayoutInfo;Landroidx/window/sidecar/SidecarWindowLayoutInfo;)Z */
    public static int isEqualSidecarWindowLayoutInfo(Object self, Object first, Object second) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(first, second);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (first != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    if (second != null) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    o0 = api.androidx.window.layout.SidecarAdapter.Companion;
                    first = ((api.androidx.window.layout.SidecarAdapter$Companion) o0).getSidecarDisplayFeatures(first);
                    second = ((api.androidx.window.layout.SidecarAdapter$Companion) o0).getSidecarDisplayFeatures(second);
                    iA1 = ((api.androidx.window.layout.SidecarAdapter) self).isEqualSidecarDisplayFeatures(first, second);
                    return iA1;
            }
        }
    }

    /** translate(Landroidx/window/sidecar/SidecarWindowLayoutInfo;Landroidx/window/sidecar/SidecarDeviceState;)Landroidx/window/layout/WindowLayoutInfo; */
    public static Object translate(Object self, Object extensionInfo, Object state) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    if (extensionInfo != null) { block = 2; continue; }
                case 1:
                    extensionInfo = api.androidx.window.layout.WindowLayoutInfo.$allocate();
                    state = api.n6.q.m();
                    ((api.androidx.window.layout.WindowLayoutInfo) extensionInfo).$init(state);
                    return extensionInfo;
                case 2:
                    o0 = api.androidx.window.sidecar.SidecarDeviceState.$allocate();
                    ((api.androidx.window.sidecar.SidecarDeviceState) o0).$init();
                    o1 = api.androidx.window.layout.SidecarAdapter.Companion;
                    iA2 = ((api.androidx.window.layout.SidecarAdapter$Companion) o1).getSidecarDevicePosture(state);
                    ((api.androidx.window.layout.SidecarAdapter$Companion) o1).setSidecarDevicePosture(o0, iA2);
                    extensionInfo = ((api.androidx.window.layout.SidecarAdapter$Companion) o1).getSidecarDisplayFeatures(extensionInfo);
                    extensionInfo = ((api.androidx.window.layout.SidecarAdapter) self).translate(extensionInfo, o0);
                    state = api.androidx.window.layout.WindowLayoutInfo.$allocate();
                    ((api.androidx.window.layout.WindowLayoutInfo) state).$init(extensionInfo);
                    return state;
            }
        }
    }

    /** translate(Ljava/util/List;Landroidx/window/sidecar/SidecarDeviceState;)Ljava/util/List; */
    public static Object translate2(Object self, Object sidecarDisplayFeatures, Object deviceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sidecarDisplayFeatures";
                    api.kotlin.jvm.internal.Intrinsics.f(sidecarDisplayFeatures, o0);
                    o0 = "deviceState";
                    api.kotlin.jvm.internal.Intrinsics.f(deviceState, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    sidecarDisplayFeatures = ((api.java.lang.Iterable) sidecarDisplayFeatures).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) sidecarDisplayFeatures).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) sidecarDisplayFeatures).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.sidecar.SidecarDisplayFeature.class);
                    o1 = ((api.androidx.window.layout.SidecarAdapter) self).translate2(o1, deviceState);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** translate$window_release(Landroidx/window/sidecar/SidecarDisplayFeature;Landroidx/window/sidecar/SidecarDeviceState;)Landroidx/window/layout/DisplayFeature; */
    public static Object translate3(Object self, Object arg1, Object deviceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "feature";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "deviceState";
                    api.kotlin.jvm.internal.Intrinsics.f(deviceState, o0);
                    o1 = api.androidx.window.core.SpecificationComputer.Companion;
                    o3 = api.androidx.window.layout.SidecarAdapter.TAG;
                    o0 = "TAG";
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o0);
                    o4 = ((api.androidx.window.layout.SidecarAdapter) self).verificationMode;
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = arg1;
                    o0 = api.androidx.window.core.SpecificationComputer$Companion.startSpecification$default(o1, o2, o3, o4, o5, i6, o7);
                    o1 = "Type must be either TYPE_FOLD or TYPE_HINGE";
                    o2 = api.androidx.window.layout.SidecarAdapter$translate$checkedFeature$1.INSTANCE;
                    o0 = ((api.androidx.window.core.SpecificationComputer) o0).require(o1, o2);
                    o1 = "Feature bounds must not be 0";
                    o2 = api.androidx.window.layout.SidecarAdapter$translate$checkedFeature$2.INSTANCE;
                    o0 = ((api.androidx.window.core.SpecificationComputer) o0).require(o1, o2);
                    o1 = "TYPE_FOLD must have 0 area";
                    o2 = api.androidx.window.layout.SidecarAdapter$translate$checkedFeature$3.INSTANCE;
                    o0 = ((api.androidx.window.core.SpecificationComputer) o0).require(o1, o2);
                    o1 = "Feature be pinned to either left or top";
                    o2 = api.androidx.window.layout.SidecarAdapter$translate$checkedFeature$4.INSTANCE;
                    o0 = ((api.androidx.window.core.SpecificationComputer) o0).require(o1, o2);
                    o0 = ((api.androidx.window.core.SpecificationComputer) o0).compute();
                    o0 = bridge.Runtime.cast(o0, api.androidx.window.sidecar.SidecarDisplayFeature.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i0 = ((api.androidx.window.sidecar.SidecarDisplayFeature) o0).getType();
                    i2 = 2;
                    i3 = 1;
                    if (i0 == i3) { block = 6; continue; }
                case 3:
                    if (i0 == i2) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    o0 = api.androidx.window.layout.HardwareFoldingFeature$Type.Companion;
                    o0 = ((api.androidx.window.layout.HardwareFoldingFeature$Type$Companion) o0).getHINGE();
                    block = 7; continue;
                case 6:
                    o0 = api.androidx.window.layout.HardwareFoldingFeature$Type.Companion;
                    o0 = ((api.androidx.window.layout.HardwareFoldingFeature$Type$Companion) o0).getFOLD();
                case 7:
                    o4 = api.androidx.window.layout.SidecarAdapter.Companion;
                    iA2 = ((api.androidx.window.layout.SidecarAdapter$Companion) o4).getSidecarDevicePosture(deviceState);
                    if (iA2 == 0) { block = 16; continue; }
                case 8:
                    if (iA2 == i3) { block = 16; continue; }
                case 9:
                    if (iA2 == i2) { block = 14; continue; }
                case 10:
                    i2 = 3;
                    if (iA2 == i2) { block = 13; continue; }
                case 11:
                    i2 = 4;
                    if (iA2 == i2) { block = 16; continue; }
                case 12:
                    deviceState = api.androidx.window.layout.FoldingFeature$State.FLAT;
                    block = 15; continue;
                case 13:
                    deviceState = api.androidx.window.layout.FoldingFeature$State.FLAT;
                    block = 15; continue;
                case 14:
                    deviceState = api.androidx.window.layout.FoldingFeature$State.HALF_OPENED;
                case 15:
                    o1 = api.androidx.window.layout.HardwareFoldingFeature.$allocate();
                    o2 = api.androidx.window.core.Bounds.$allocate();
                    arg1 = ((api.androidx.window.sidecar.SidecarDisplayFeature) arg1).getRect();
                    o3 = "feature.rect";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o3);
                    ((api.androidx.window.core.Bounds) o2).$init(arg1);
                    ((api.androidx.window.layout.HardwareFoldingFeature) o1).$init(o2, o0, deviceState);
                case 16:
                    return o1;
            }
        }
    }
}
