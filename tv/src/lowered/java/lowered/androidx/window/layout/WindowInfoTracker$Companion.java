package lowered.androidx.window.layout;

/** WindowInfoTracker.kt (androidx.window.layout.WindowInfoTracker$Companion) */
public final class WindowInfoTracker$Companion {
    /** Landroidx/window/layout/WindowInfoTracker$Companion; */
    public static Object $$INSTANCE;
    public static boolean DEBUG;
    public static String TAG;
    /** Landroidx/window/layout/WindowInfoTrackerDecorator; */
    public static Object decorator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowInfoTracker$Companion.$allocate();
        ((api.androidx.window.layout.WindowInfoTracker$Companion) o0).$init();
        api.androidx.window.layout.WindowInfoTracker$Companion.$$INSTANCE = o0;
        o0 = api.androidx.window.layout.WindowInfoTracker.class;
        o0 = api.kotlin.jvm.internal.Reflection.b(o0);
        o0 = ((api.kotlin.reflect.KClass) o0).getSimpleName();
        api.androidx.window.layout.WindowInfoTracker$Companion.TAG = o0;
        o0 = api.androidx.window.layout.EmptyDecorator.INSTANCE;
        api.androidx.window.layout.WindowInfoTracker$Companion.decorator = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getOrCreate(Landroid/content/Context;)Landroidx/window/layout/WindowInfoTracker; */
    public static Object getOrCreate(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = api.androidx.window.layout.WindowInfoTrackerImpl.$allocate();
        o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.INSTANCE;
        context = ((api.androidx.window.layout.WindowInfoTracker$Companion) self).windowBackend(context);
        ((api.androidx.window.layout.WindowInfoTrackerImpl) o0).$init(o1, context);
        context = api.androidx.window.layout.WindowInfoTracker$Companion.decorator;
        context = ((api.androidx.window.layout.WindowInfoTrackerDecorator) context).decorate(o0);
        return context;
    }

    /** overrideDecorator(Landroidx/window/layout/WindowInfoTrackerDecorator;)V */
    public static void overrideDecorator(Object self, Object overridingDecorator) throws Throwable {
        Object o0 = null;
        o0 = "overridingDecorator";
        api.kotlin.jvm.internal.Intrinsics.f(overridingDecorator, o0);
        api.androidx.window.layout.WindowInfoTracker$Companion.decorator = overridingDecorator;
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.EmptyDecorator.INSTANCE;
        api.androidx.window.layout.WindowInfoTracker$Companion.decorator = o0;
        return;
    }

    /** windowBackend$window_release(Landroid/content/Context;)Landroidx/window/layout/WindowBackend; */
    public static Object windowBackend(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.window.layout.SafeWindowLayoutComponentProvider.INSTANCE;
                        o1 = ((api.androidx.window.layout.SafeWindowLayoutComponentProvider) o1).getWindowLayoutComponent();
                        if (o1 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        block = 7; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = api.androidx.window.layout.ExtensionWindowLayoutInfoBackend.$allocate();
                        ((api.androidx.window.layout.ExtensionWindowLayoutInfoBackend) o2).$init(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    o0 = o2;
                    block = 7; continue;
                case 5:
                    i1 = api.androidx.window.layout.WindowInfoTracker$Companion.DEBUG;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = api.androidx.window.layout.WindowInfoTracker$Companion.TAG;
                    o2 = "Failed to load WindowExtensions";
                    api.android.util.Log.d(o1, o2);
                case 7:
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.androidx.window.layout.SidecarWindowBackend.Companion;
                    o0 = ((api.androidx.window.layout.SidecarWindowBackend$Companion) o0).getInstance(context);
                case 9:
                    return o0;
            }
        }
    }
}
