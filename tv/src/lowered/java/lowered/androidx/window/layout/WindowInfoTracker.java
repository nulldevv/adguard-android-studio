package lowered.androidx.window.layout;

/** WindowInfoTracker.kt (androidx.window.layout.WindowInfoTracker) */
public abstract class WindowInfoTracker {
    /** Landroidx/window/layout/WindowInfoTracker$Companion; */
    public static Object Companion;

    /** windowLayoutInfo(Landroid/app/Activity;)La8/e; */
    public abstract Object windowLayoutInfo(Object activity);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowInfoTracker$Companion.$$INSTANCE;
        api.androidx.window.layout.WindowInfoTracker.Companion = o0;
        return;
    }

    /** getOrCreate(Landroid/content/Context;)Landroidx/window/layout/WindowInfoTracker; */
    public static Object getOrCreate(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowInfoTracker.Companion;
        arg1 = ((api.androidx.window.layout.WindowInfoTracker$Companion) o0).getOrCreate(arg1);
        return arg1;
    }

    /** overrideDecorator(Landroidx/window/layout/WindowInfoTrackerDecorator;)V */
    public static void overrideDecorator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowInfoTracker.Companion;
        ((api.androidx.window.layout.WindowInfoTracker$Companion) o0).overrideDecorator(arg1);
        return;
    }

    /** reset()V */
    public static void reset() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowInfoTracker.Companion;
        ((api.androidx.window.layout.WindowInfoTracker$Companion) o0).reset();
        return;
    }
}
