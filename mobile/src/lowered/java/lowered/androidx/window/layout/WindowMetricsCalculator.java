package lowered.androidx.window.layout;

/** WindowMetricsCalculator.kt (androidx.window.layout.WindowMetricsCalculator) */
public abstract class WindowMetricsCalculator {
    /** Landroidx/window/layout/WindowMetricsCalculator$Companion; */
    public static Object Companion;

    /** computeCurrentWindowMetrics(Landroid/app/Activity;)Landroidx/window/layout/WindowMetrics; */
    public abstract Object computeCurrentWindowMetrics(Object activity);

    /** computeMaximumWindowMetrics(Landroid/app/Activity;)Landroidx/window/layout/WindowMetrics; */
    public abstract Object computeMaximumWindowMetrics(Object activity);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowMetricsCalculator$Companion.$$INSTANCE;
        api.androidx.window.layout.WindowMetricsCalculator.Companion = o0;
        return;
    }

    /** getOrCreate()Landroidx/window/layout/WindowMetricsCalculator; */
    public static Object getOrCreate() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowMetricsCalculator.Companion;
        o0 = ((api.androidx.window.layout.WindowMetricsCalculator$Companion) o0).getOrCreate();
        return o0;
    }

    /** overrideDecorator(Landroidx/window/layout/WindowMetricsCalculatorDecorator;)V */
    public static void overrideDecorator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowMetricsCalculator.Companion;
        ((api.androidx.window.layout.WindowMetricsCalculator$Companion) o0).overrideDecorator(arg1);
        return;
    }

    /** reset()V */
    public static void reset() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowMetricsCalculator.Companion;
        ((api.androidx.window.layout.WindowMetricsCalculator$Companion) o0).reset();
        return;
    }
}
