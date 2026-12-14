package lowered.androidx.window.layout;

/** androidx.window.layout.SidecarCompat */
public final class SidecarCompat {
    /** Landroidx/window/layout/SidecarCompat$Companion; */
    public static Object Companion;
    public static final String TAG = "SidecarCompat";
    /** Ljava/util/Map; */
    public Object componentCallbackMap;
    /** Landroidx/window/layout/ExtensionInterfaceCompat$ExtensionCallbackInterface; */
    public Object extensionCallback;
    /** Landroidx/window/sidecar/SidecarInterface; */
    public Object sidecar;
    /** Landroidx/window/layout/SidecarAdapter; */
    public Object sidecarAdapter;
    /** Ljava/util/Map; */
    public Object windowListenerRegisteredContexts;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.window.layout.SidecarCompat$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.window.layout.SidecarCompat$Companion) o0).$init(o1);
        api.androidx.window.layout.SidecarCompat.Companion = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.androidx.window.layout.SidecarCompat.Companion;
        arg1 = ((api.androidx.window.layout.SidecarCompat$Companion) o0).getSidecarCompat$window_release(arg1);
        o0 = api.androidx.window.layout.SidecarAdapter.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 1;
        ((api.androidx.window.layout.SidecarAdapter) o0).$init(o1, i2, o1);
        ((api.androidx.window.layout.SidecarCompat) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroidx/window/sidecar/SidecarInterface;Landroidx/window/layout/SidecarAdapter;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "sidecarAdapter";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.SidecarCompat) self).sidecar = arg1;
        ((api.androidx.window.layout.SidecarCompat) self).sidecarAdapter = arg2;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.androidx.window.layout.SidecarCompat) self).windowListenerRegisteredContexts = arg1;
        arg1 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) arg1).$init();
        ((api.androidx.window.layout.SidecarCompat) self).componentCallbackMap = arg1;
        return;
    }

    /** access$getExtensionCallback$p(Landroidx/window/layout/SidecarCompat;)Landroidx/window/layout/ExtensionInterfaceCompat$ExtensionCallbackInterface; */
    public static Object access$getExtensionCallback$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.window.layout.SidecarCompat) arg1).extensionCallback;
        return arg1;
    }

    /** access$getSidecarAdapter$p(Landroidx/window/layout/SidecarCompat;)Landroidx/window/layout/SidecarAdapter; */
    public static Object access$getSidecarAdapter$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.window.layout.SidecarCompat) arg1).sidecarAdapter;
        return arg1;
    }

    /** access$getWindowListenerRegisteredContexts$p(Landroidx/window/layout/SidecarCompat;)Ljava/util/Map; */
    public static Object access$getWindowListenerRegisteredContexts$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.window.layout.SidecarCompat) arg1).windowListenerRegisteredContexts;
        return arg1;
    }

    /** registerConfigurationChangeListener(Landroid/app/Activity;)V */
    public static void registerConfigurationChangeListener(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.window.layout.SidecarCompat) self).componentCallbackMap;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.window.layout.SidecarCompat$registerConfigurationChangeListener$configChangeObserver$1.$allocate();
                    ((api.androidx.window.layout.SidecarCompat$registerConfigurationChangeListener$configChangeObserver$1) o0).$init(self, arg1);
                    o1 = ((api.androidx.window.layout.SidecarCompat) self).componentCallbackMap;
                    ((api.java.util.Map) o1).put(arg1, o0);
                    ((api.android.app.Activity) arg1).registerComponentCallbacks(o0);
                case 2:
                    return;
            }
        }
    }

    /** unregisterComponentCallback(Landroid/app/Activity;)V */
    public static void unregisterComponentCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SidecarCompat) self).componentCallbackMap;
        o0 = ((api.java.util.Map) o0).get(arg1);
        o0 = bridge.Runtime.cast(o0, api.android.content.ComponentCallbacks.class);
        ((api.android.app.Activity) arg1).unregisterComponentCallbacks(o0);
        o0 = ((api.androidx.window.layout.SidecarCompat) self).componentCallbackMap;
        ((api.java.util.Map) o0).remove(arg1);
        return;
    }

    /** getSidecar()Landroidx/window/sidecar/SidecarInterface; */
    public static Object getSidecar(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
        return o0;
    }

    /** getWindowLayoutInfo(Landroid/app/Activity;)Landroidx/window/layout/WindowLayoutInfo; */
    public static Object getWindowLayoutInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.window.layout.SidecarCompat.Companion;
                    arg1 = ((api.androidx.window.layout.SidecarCompat$Companion) o0).getActivityWindowToken$window_release(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.window.layout.WindowLayoutInfo.$allocate();
                    o0 = api.f7.q.m();
                    ((api.androidx.window.layout.WindowLayoutInfo) arg1).$init(o0);
                    return arg1;
                case 2:
                    o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    arg1 = o1;
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.window.sidecar.SidecarInterface) o0).getWindowLayoutInfo(arg1);
                case 5:
                    o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecarAdapter;
                    o2 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o1 = ((api.androidx.window.sidecar.SidecarInterface) o2).getDeviceState();
                case 8:
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = api.androidx.window.sidecar.SidecarDeviceState.$allocate();
                    ((api.androidx.window.sidecar.SidecarDeviceState) o1).$init();
                case 10:
                    arg1 = ((api.androidx.window.layout.SidecarAdapter) o0).translate$2(arg1, o1);
                    return arg1;
            }
        }
    }

    /** onWindowLayoutChangeListenerAdded(Landroid/app/Activity;)V */
    public static void onWindowLayoutChangeListenerAdded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.window.layout.SidecarCompat.Companion;
                    o0 = ((api.androidx.window.layout.SidecarCompat$Companion) o0).getActivityWindowToken$window_release(arg1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.window.layout.SidecarCompat) self).register(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.window.layout.SidecarCompat$FirstAttachAdapter.$allocate();
                    ((api.androidx.window.layout.SidecarCompat$FirstAttachAdapter) o0).$init(self, arg1);
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    arg1 = ((api.android.view.Window) arg1).getDecorView();
                    ((api.android.view.View) arg1).addOnAttachStateChangeListener(o0);
                case 3:
                    return;
            }
        }
    }

    /** onWindowLayoutChangeListenerRemoved(Landroid/app/Activity;)V */
    public static void onWindowLayoutChangeListenerRemoved(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.window.layout.SidecarCompat.Companion;
                    o0 = ((api.androidx.window.layout.SidecarCompat$Companion) o0).getActivityWindowToken$window_release(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    ((api.androidx.window.sidecar.SidecarInterface) o1).onWindowLayoutChangeListenerRemoved(o0);
                case 5:
                    ((api.androidx.window.layout.SidecarCompat) self).unregisterComponentCallback(arg1);
                    arg1 = ((api.androidx.window.layout.SidecarCompat) self).windowListenerRegisteredContexts;
                    iA1 = ((api.java.util.Map) arg1).size();
                    i1 = 1;
                    if (iA1 != i1) { block = 7; continue; }
                case 6:
                    iA1 = i1;
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                case 8:
                    o2 = ((api.androidx.window.layout.SidecarCompat) self).windowListenerRegisteredContexts;
                    ((api.java.util.Map) o2).remove(o0);
                    if (iA1 == 0) { block = 12; continue; }
                case 9:
                    arg1 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    ((api.androidx.window.sidecar.SidecarInterface) arg1).onDeviceStateListenersChanged(i1);
                case 12:
                    return;
            }
        }
    }

    /** register(Landroid/os/IBinder;Landroid/app/Activity;)V */
    public static void register(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "windowToken";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.androidx.window.layout.SidecarCompat) self).windowListenerRegisteredContexts;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.androidx.window.sidecar.SidecarInterface) o0).onWindowLayoutChangeListenerAdded(arg1);
                case 3:
                    arg1 = ((api.androidx.window.layout.SidecarCompat) self).windowListenerRegisteredContexts;
                    iA1 = ((api.java.util.Map) arg1).size();
                    i0 = 1;
                    if (iA1 != i0) { block = 7; continue; }
                case 4:
                    arg1 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.window.sidecar.SidecarInterface) arg1).onDeviceStateListenersChanged(i0);
                case 7:
                    arg1 = ((api.androidx.window.layout.SidecarCompat) self).extensionCallback;
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o0 = ((api.androidx.window.layout.SidecarCompat) self).getWindowLayoutInfo(arg2);
                    ((api.androidx.window.layout.ExtensionInterfaceCompat$ExtensionCallbackInterface) arg1).onWindowLayoutChanged(arg2, o0);
                case 10:
                    ((api.androidx.window.layout.SidecarCompat) self).registerConfigurationChangeListener(arg2);
                    return;
            }
        }
    }

    /** setExtensionCallback(Landroidx/window/layout/ExtensionInterfaceCompat$ExtensionCallbackInterface;)V */
    public static void setExtensionCallback(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "extensionCallback";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.androidx.window.layout.SidecarCompat$DistinctElementCallback.$allocate();
                    ((api.androidx.window.layout.SidecarCompat$DistinctElementCallback) o0).$init(arg1);
                    ((api.androidx.window.layout.SidecarCompat) self).extensionCallback = o0;
                    arg1 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback.$allocate();
                    o1 = ((api.androidx.window.layout.SidecarCompat) self).sidecarAdapter;
                    o2 = api.androidx.window.layout.SidecarCompat$TranslatingCallback.$allocate();
                    ((api.androidx.window.layout.SidecarCompat$TranslatingCallback) o2).$init(self);
                    o2 = bridge.Runtime.cast(o2, api.androidx.window.sidecar.SidecarInterface$SidecarCallback.class);
                    ((api.androidx.window.layout.SidecarCompat$DistinctSidecarElementCallback) o0).$init(o1, o2);
                    o0 = bridge.Runtime.cast(o0, api.androidx.window.sidecar.SidecarInterface$SidecarCallback.class);
                    ((api.androidx.window.sidecar.SidecarInterface) arg1).setSidecarCallback(o0);
                case 3:
                    return;
            }
        }
    }

    /** validateExtensionInterface()Z */
    public static int validateExtensionInterface(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                        i1 = 0;
                        o1 = null;
                        if (o0 != null) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 1:
                    try {
                        o0 = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.java.lang.Object) o0).$getClass();
                        if (o0 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 3:
                    try {
                        block = 1; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 4:
                    try {
                        o2 = "setSidecarCallback";
                        o3 = api.androidx.window.sidecar.SidecarInterface$SidecarCallback.class;
                        o3 = new api.java.lang.Class[] {(api.java.lang.Class) o3};
                        o0 = ((api.java.lang.Class) o0).getMethod(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 5:
                    try {
                        if (o0 != null) { block = 7; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 6:
                    try {
                        o0 = o1;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 7:
                    try {
                        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 8:
                    try {
                        o2 = api.java.lang.Void.TYPE;
                        i3 = api.kotlin.jvm.internal.p.b(o0, o2);
                        if (i3 == 0) { block = 62; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 9:
                    try {
                        o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                        if (o0 != null) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 10:
                    try {
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 11:
                    try {
                        ((api.androidx.window.sidecar.SidecarInterface) o0).getDeviceState();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 12:
                    try {
                        o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                        i3 = 1;
                        if (o0 != null) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 13:
                    try {
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 14:
                    try {
                        ((api.androidx.window.sidecar.SidecarInterface) o0).onDeviceStateListenersChanged(i3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 15:
                    try {
                        o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 16:
                    o4 = api.android.os.IBinder.class;
                    if (o0 != null) { block = 18; continue; }
                case 17:
                    o0 = o1;
                    block = 21; continue;
                case 18:
                    try {
                        o0 = ((api.java.lang.Object) o0).$getClass();
                        if (o0 != null) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 19:
                    try {
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 20:
                    try {
                        o5 = "getWindowLayoutInfo";
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o0 = ((api.java.lang.Class) o0).getMethod(o5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 21:
                    try {
                        if (o0 != null) { block = 23; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 22:
                    try {
                        o0 = o1;
                        block = 24; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 23:
                    try {
                        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 24:
                    try {
                        o5 = api.androidx.window.sidecar.SidecarWindowLayoutInfo.class;
                        i5 = api.kotlin.jvm.internal.p.b(o0, o5);
                        if (i5 == 0) { block = 61; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 25:
                    try {
                        o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                        if (o0 != null) { block = 27; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 26:
                    try {
                        o0 = o1;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 27:
                    try {
                        o0 = ((api.java.lang.Object) o0).$getClass();
                        if (o0 != null) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 28:
                    try {
                        block = 26; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 29:
                    try {
                        o5 = "onWindowLayoutChangeListenerAdded";
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o0 = ((api.java.lang.Class) o0).getMethod(o5, o6);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 30:
                    try {
                        if (o0 != null) { block = 32; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 31:
                    try {
                        o0 = o1;
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 32:
                    try {
                        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 33:
                    try {
                        i5 = api.kotlin.jvm.internal.p.b(o0, o2);
                        if (i5 == 0) { block = 60; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 34:
                    try {
                        o0 = ((api.androidx.window.layout.SidecarCompat) self).sidecar;
                        if (o0 != null) { block = 36; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 35:
                    try {
                        o0 = o1;
                        block = 39; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 36:
                    try {
                        o0 = ((api.java.lang.Object) o0).$getClass();
                        if (o0 != null) { block = 38; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 37:
                    try {
                        block = 35; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 38:
                    try {
                        o5 = "onWindowLayoutChangeListenerRemoved";
                        o4 = new api.java.lang.Class[] {(api.java.lang.Class) o4};
                        o0 = ((api.java.lang.Class) o0).getMethod(o5, o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 39:
                    try {
                        if (o0 != null) { block = 41; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 40:
                    try {
                        o0 = o1;
                        block = 42; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 41:
                    try {
                        o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 42:
                    try {
                        i2 = api.kotlin.jvm.internal.p.b(o0, o2);
                        if (i2 == 0) { block = 59; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 43:
                    try {
                        o0 = api.androidx.window.sidecar.SidecarDeviceState.$allocate();
                        ((api.androidx.window.sidecar.SidecarDeviceState) o0).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 44:
                    i2 = 3;
                case 45:
                    try {
                        ((api.androidx.window.sidecar.SidecarDeviceState) o0).posture = i2;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 47; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 46:
                    block = 49; continue;
                case 47:
                    try {
                        o4 = api.androidx.window.sidecar.SidecarDeviceState.class;
                        o5 = "setPosture";
                        o6 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o4 = ((api.java.lang.Class) o4).getMethod(o5, o6);
                        o5 = api.java.lang.Integer.valueOf(i2);
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                        ((api.java.lang.reflect.Method) o4).invoke(o0, o5);
                        o4 = api.androidx.window.sidecar.SidecarDeviceState.class;
                        o5 = "getPosture";
                        o4 = ((api.java.lang.Class) o4).getMethod(o5, o1);
                        o0 = ((api.java.lang.reflect.Method) o4).invoke(o0, o1);
                        if (o0 == null) { block = 58; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 48:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                        i0 = ((api.java.lang.Integer) o0).intValue();
                        if (i0 != i2) { block = 57; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 49:
                    try {
                        o0 = api.androidx.window.sidecar.SidecarDisplayFeature.$allocate();
                        ((api.androidx.window.sidecar.SidecarDisplayFeature) o0).$init();
                        o2 = ((api.androidx.window.sidecar.SidecarDisplayFeature) o0).getRect();
                        o4 = "displayFeature.rect";
                        api.kotlin.jvm.internal.p.f(o2, o4);
                        ((api.androidx.window.sidecar.SidecarDisplayFeature) o0).setRect(o2);
                        ((api.androidx.window.sidecar.SidecarDisplayFeature) o0).getType();
                        ((api.androidx.window.sidecar.SidecarDisplayFeature) o0).setType(i3);
                        o2 = api.androidx.window.sidecar.SidecarWindowLayoutInfo.$allocate();
                        ((api.androidx.window.sidecar.SidecarWindowLayoutInfo) o2).$init();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 50:
                    try {
                        o0 = ((api.androidx.window.sidecar.SidecarWindowLayoutInfo) o2).displayFeatures;
                    } catch (caught.api.java.lang.NoSuchFieldError error) {
                        caughtError = error;
                        block = 52; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 51:
                    block = 64; continue;
                case 52:
                    try {
                        o4 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o4).$init();
                        ((api.java.util.List) o4).add(o0);
                        o0 = api.androidx.window.sidecar.SidecarWindowLayoutInfo.class;
                        o5 = "setDisplayFeatures";
                        o6 = api.java.util.List.class;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o0 = ((api.java.lang.Class) o0).getMethod(o5, o6);
                        o5 = new api.java.lang.Object[] {(api.java.lang.Object) o4};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o5);
                        o0 = api.androidx.window.sidecar.SidecarWindowLayoutInfo.class;
                        o5 = "getDisplayFeatures";
                        o0 = ((api.java.lang.Class) o0).getMethod(o5, o1);
                        o0 = ((api.java.lang.reflect.Method) o0).invoke(o2, o1);
                        if (o0 == null) { block = 56; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 53:
                    try {
                        o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                        i0 = api.kotlin.jvm.internal.p.b(o4, o0);
                        if (i0 == 0) { block = 55; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 54:
                    try {
                        block = 64; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 55:
                    try {
                        o0 = api.java.lang.Exception.$allocate();
                        o1 = "Invalid display feature getter/setter";
                        ((api.java.lang.Exception) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 56:
                    try {
                        o0 = api.java.lang.NullPointerException.$allocate();
                        o1 = "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>";
                        ((api.java.lang.NullPointerException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 57:
                    try {
                        o0 = api.java.lang.Exception.$allocate();
                        o1 = "Invalid device posture getter/setter";
                        ((api.java.lang.Exception) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 58:
                    try {
                        o0 = api.java.lang.NullPointerException.$allocate();
                        o1 = "null cannot be cast to non-null type kotlin.Int";
                        ((api.java.lang.NullPointerException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 59:
                    try {
                        o1 = api.java.lang.NoSuchMethodException.$allocate();
                        o2 = "Illegal return type for \'onWindowLayoutChangeListenerRemoved\': ";
                        o0 = api.kotlin.jvm.internal.p.p(o2, o0);
                        ((api.java.lang.NoSuchMethodException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 60:
                    try {
                        o1 = api.java.lang.NoSuchMethodException.$allocate();
                        o2 = "Illegal return type for \'onWindowLayoutChangeListenerAdded\': ";
                        o0 = api.kotlin.jvm.internal.p.p(o2, o0);
                        ((api.java.lang.NoSuchMethodException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 61:
                    try {
                        o1 = api.java.lang.NoSuchMethodException.$allocate();
                        o2 = "Illegal return type for \'getWindowLayoutInfo\': ";
                        o0 = api.kotlin.jvm.internal.p.p(o2, o0);
                        ((api.java.lang.NoSuchMethodException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 62:
                    try {
                        o1 = api.java.lang.NoSuchMethodException.$allocate();
                        o2 = "Illegal return type for \'setSidecarCallback\': ";
                        o0 = api.kotlin.jvm.internal.p.p(o2, o0);
                        ((api.java.lang.NoSuchMethodException) o1).$init(o0);
                        throw (Throwable) o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 63; continue;
                    }
                case 63:
                    i3 = 0;
                    o3 = null;
                case 64:
                    return i3;
            }
        }
    }
}
