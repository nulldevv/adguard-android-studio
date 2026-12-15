package lowered.androidx.window.layout;

/** SidecarWindowBackend.kt (androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) */
public final class SidecarWindowBackend$WindowLayoutChangeCallbackWrapper {
    /** Landroid/app/Activity; */
    public Object activity;
    /** Landroidx/core/util/Consumer; */
    public Object callback;
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** Landroidx/window/layout/WindowLayoutInfo; */
    public Object lastInfo;

    /** <init>(Landroid/app/Activity;Ljava/util/concurrent/Executor;Landroidx/core/util/Consumer;)V */
    public static void initialize(Object self, Object activity, Object executor, Object callback) throws Throwable {
        Object o0 = null;
        o0 = "activity";
        api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
        o0 = "callback";
        api.kotlin.jvm.internal.Intrinsics.g(callback, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).activity = activity;
        ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).executor = executor;
        ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).callback = callback;
        return;
    }

    /** a(Landroidx/window/layout/SidecarWindowBackend$WindowLayoutChangeCallbackWrapper;Landroidx/window/layout/WindowLayoutInfo;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.accept$lambda$u002d0(arg1, arg2);
        return;
    }

    /** accept$lambda-0(Landroidx/window/layout/SidecarWindowBackend$WindowLayoutChangeCallbackWrapper;Landroidx/window/layout/WindowLayoutInfo;)V */
    public static void accept$lambda$u002d0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$newLayoutInfo";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) arg1).callback;
        ((api.androidx.core.util.Consumer) arg1).accept(arg2);
        return;
    }

    /** accept(Landroidx/window/layout/WindowLayoutInfo;)V */
    public static void accept(Object self, Object newLayoutInfo) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "newLayoutInfo";
        api.kotlin.jvm.internal.Intrinsics.g(newLayoutInfo, o0);
        ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).lastInfo = newLayoutInfo;
        o0 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).executor;
        o1 = api.androidx.window.layout.d.$allocate();
        ((api.androidx.window.layout.d) o1).$init(self, newLayoutInfo);
        ((api.java.util.concurrent.Executor) o0).execute(o1);
        return;
    }

    /** getActivity()Landroid/app/Activity; */
    public static Object getActivity(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).activity;
        return o0;
    }

    /** getCallback()Landroidx/core/util/Consumer; */
    public static Object getCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).callback;
        return o0;
    }

    /** getLastInfo()Landroidx/window/layout/WindowLayoutInfo; */
    public static Object getLastInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).lastInfo;
        return o0;
    }

    /** setLastInfo(Landroidx/window/layout/WindowLayoutInfo;)V */
    public static void setLastInfo(Object self, Object arg1) throws Throwable {
        ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) self).lastInfo = arg1;
        return;
    }
}
