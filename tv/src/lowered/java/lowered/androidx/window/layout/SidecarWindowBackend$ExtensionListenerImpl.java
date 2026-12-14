package lowered.androidx.window.layout;

/** androidx.window.layout.SidecarWindowBackend$ExtensionListenerImpl */
public final class SidecarWindowBackend$ExtensionListenerImpl {
    /** Landroidx/window/layout/SidecarWindowBackend; */
    public Object this$0;

    /** <init>(Landroidx/window/layout/SidecarWindowBackend;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.androidx.window.layout.SidecarWindowBackend$ExtensionListenerImpl) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onWindowLayoutChanged(Landroid/app/Activity;Landroidx/window/layout/WindowLayoutInfo;)V */
    public static void onWindowLayoutChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "newLayout";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = ((api.androidx.window.layout.SidecarWindowBackend$ExtensionListenerImpl) self).this$0;
                    o0 = ((api.androidx.window.layout.SidecarWindowBackend) o0).getWindowLayoutChangeCallbacks();
                    o0 = ((api.java.util.concurrent.CopyOnWriteArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper.class);
                    o2 = ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o1).getActivity();
                    i2 = api.kotlin.jvm.internal.p.a(o2, arg1);
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    ((api.androidx.window.layout.SidecarWindowBackend$WindowLayoutChangeCallbackWrapper) o1).accept(arg2);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }
}
