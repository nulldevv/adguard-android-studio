package lowered.androidx.slidingpanelayout.widget;

/** FoldingFeatureObserver.kt (androidx.slidingpanelayout.widget.FoldingFeatureObserver) */
public final class FoldingFeatureObserver {
    /** Ljava/util/concurrent/Executor; */
    public Object executor;
    /** LP8/n0; */
    public Object job;
    /** Landroidx/slidingpanelayout/widget/FoldingFeatureObserver$OnFoldingFeatureChangeListener; */
    public Object onFoldingFeatureChangeListener;
    /** Landroidx/window/layout/WindowInfoTracker; */
    public Object windowInfoTracker;

    /** <init>(Landroidx/window/layout/WindowInfoTracker;Ljava/util/concurrent/Executor;)V */
    public static void initialize(Object self, Object windowInfoTracker, Object executor) throws Throwable {
        Object o0 = null;
        o0 = "windowInfoTracker";
        api.kotlin.jvm.internal.Intrinsics.g(windowInfoTracker, o0);
        o0 = "executor";
        api.kotlin.jvm.internal.Intrinsics.g(executor, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) self).windowInfoTracker = windowInfoTracker;
        ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) self).executor = executor;
        return;
    }

    /** access$getFoldingFeature(Landroidx/slidingpanelayout/widget/FoldingFeatureObserver;Landroidx/window/layout/WindowLayoutInfo;)Landroidx/window/layout/FoldingFeature; */
    public static Object access$getFoldingFeature(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) arg1).getFoldingFeature(arg2);
        return arg1;
    }

    /** access$getOnFoldingFeatureChangeListener$p(Landroidx/slidingpanelayout/widget/FoldingFeatureObserver;)Landroidx/slidingpanelayout/widget/FoldingFeatureObserver$OnFoldingFeatureChangeListener; */
    public static Object access$getOnFoldingFeatureChangeListener$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) arg1).onFoldingFeatureChangeListener;
        return arg1;
    }

    /** access$getWindowInfoTracker$p(Landroidx/slidingpanelayout/widget/FoldingFeatureObserver;)Landroidx/window/layout/WindowInfoTracker; */
    public static Object access$getWindowInfoTracker$p(Object arg1) throws Throwable {
        arg1 = ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) arg1).windowInfoTracker;
        return arg1;
    }

    /** getFoldingFeature(Landroidx/window/layout/WindowLayoutInfo;)Landroidx/window/layout/FoldingFeature; */
    public static Object getFoldingFeature(Object self, Object windowLayoutInfo) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    windowLayoutInfo = ((api.androidx.window.layout.WindowLayoutInfo) windowLayoutInfo).getDisplayFeatures();
                    windowLayoutInfo = ((api.java.lang.Iterable) windowLayoutInfo).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) windowLayoutInfo).hasNext();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) windowLayoutInfo).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.androidx.window.layout.DisplayFeature.class);
                    i2 = (o2 instanceof api.androidx.window.layout.FoldingFeature ? 1 : 0);
                    if (i2 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    iA1 = (o0 instanceof api.androidx.window.layout.FoldingFeature ? 1 : 0);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.layout.FoldingFeature.class);
                case 7:
                    return o1;
            }
        }
    }

    /** registerLayoutStateChangeCallback(Landroid/app/Activity;)V */
    public static void registerLayoutStateChangeCallback(Object self, Object activity) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(activity, o0);
                    o0 = ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) self).job;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i2 = 1;
                    api.P8.Job$a.a(o0, o1, i2, o1);
                case 3:
                    o0 = ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) self).executor;
                    o0 = api.P8.Executors$f0.a(o0);
                    o2 = api.P8.CoroutineScope$H.a(o0);
                    o5 = api.androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1.$allocate();
                    ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1) o5).$init(self, activity, o1);
                    i6 = 3;
                    i7 = 0;
                    o7 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    activity = api.P8.g.b(o2, o3, o4, o5, i6, o7);
                    ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) self).job = activity;
                    return;
            }
        }
    }

    /** setOnFoldingFeatureChangeListener(Landroidx/slidingpanelayout/widget/FoldingFeatureObserver$OnFoldingFeatureChangeListener;)V */
    public static void setOnFoldingFeatureChangeListener(Object self, Object onFoldingFeatureChangeListener) throws Throwable {
        Object o0 = null;
        o0 = "onFoldingFeatureChangeListener";
        api.kotlin.jvm.internal.Intrinsics.g(onFoldingFeatureChangeListener, o0);
        ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) self).onFoldingFeatureChangeListener = onFoldingFeatureChangeListener;
        return;
    }

    /** unregisterLayoutStateChangeCallback()V */
    public static void unregisterLayoutStateChangeCallback(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.slidingpanelayout.widget.FoldingFeatureObserver) self).job;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    api.P8.Job$a.a(o0, o2, i1, o2);
                case 3:
                    return;
            }
        }
    }
}
