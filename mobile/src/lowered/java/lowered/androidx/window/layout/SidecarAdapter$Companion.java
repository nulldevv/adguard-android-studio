package lowered.androidx.window.layout;

/** androidx.window.layout.SidecarAdapter$Companion */
public final class SidecarAdapter$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.layout.SidecarAdapter$Companion) self).$init();
        return;
    }

    /** getRawSidecarDevicePosture(Landroidx/window/sidecar/SidecarDeviceState;)I */
    public static int getRawSidecarDevicePosture(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sidecarDeviceState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        iA1 = ((api.androidx.window.sidecar.SidecarDeviceState) arg1).posture;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return iA1;
                case 3:
                    try {
                        o0 = api.androidx.window.sidecar.SidecarDeviceState.class;
                        o1 = "getPosture";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o2);
                        if (arg1 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                        iA1 = ((api.java.lang.Integer) arg1).intValue();
                        return iA1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        arg1 = api.java.lang.NullPointerException.$allocate();
                        o0 = "null cannot be cast to non-null type kotlin.Int";
                        ((api.java.lang.NullPointerException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getSidecarDevicePosture$window_release(Landroidx/window/sidecar/SidecarDeviceState;)I */
    public static int getSidecarDevicePosture$window_release(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sidecarDeviceState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    iA1 = ((api.androidx.window.layout.SidecarAdapter$Companion) self).getRawSidecarDevicePosture(arg1);
                    if (iA1 < 0) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    if (iA1 <= i0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** getSidecarDisplayFeatures(Landroidx/window/sidecar/SidecarWindowLayoutInfo;)Ljava/util/List; */
    public static Object getSidecarDisplayFeatures(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        o0 = ((api.androidx.window.sidecar.SidecarWindowLayoutInfo) arg1).displayFeatures;
                        if (o0 != null) { block = 3; continue; }
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = api.f7.q.m();
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return o0;
                case 4:
                    try {
                        o0 = api.androidx.window.sidecar.SidecarWindowLayoutInfo.class;
                        o1 = "getDisplayFeatures";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o2);
                        if (arg1 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                        return arg1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg1 = api.java.lang.NullPointerException.$allocate();
                        o0 = "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>";
                        ((api.java.lang.NullPointerException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    arg1 = api.f7.q.m();
                    return arg1;
            }
        }
    }

    /** setSidecarDevicePosture(Landroidx/window/sidecar/SidecarDeviceState;I)V */
    public static void setSidecarDevicePosture(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sidecarDeviceState";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        ((api.androidx.window.sidecar.SidecarDeviceState) arg1).posture = arg2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    try {
                        o0 = api.androidx.window.sidecar.SidecarDeviceState.class;
                        o1 = "setPosture";
                        o2 = api.java.lang.Integer.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        oA2 = api.java.lang.Integer.valueOf(arg2);
                        oA2 = new api.java.lang.Object[] {(api.java.lang.Object) oA2};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, oA2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    return;
            }
        }
    }

    /** setSidecarDisplayFeatures(Landroidx/window/sidecar/SidecarWindowLayoutInfo;Ljava/util/List;)V */
    public static void setSidecarDisplayFeatures(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "info";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "displayFeatures";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                case 1:
                    try {
                        ((api.androidx.window.sidecar.SidecarWindowLayoutInfo) arg1).displayFeatures = arg2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    try {
                        o0 = api.androidx.window.sidecar.SidecarWindowLayoutInfo.class;
                        o1 = "setDisplayFeatures";
                        o2 = api.java.util.List.class;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o0 = ((api.java.lang.Class) o0).getMethod(o1, o2);
                        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg2};
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    return;
            }
        }
    }
}
