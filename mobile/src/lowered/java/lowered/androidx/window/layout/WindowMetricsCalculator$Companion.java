package lowered.androidx.window.layout;

/** WindowMetricsCalculator.kt (androidx.window.layout.WindowMetricsCalculator$Companion) */
public final class WindowMetricsCalculator$Companion {
    /** Landroidx/window/layout/WindowMetricsCalculator$Companion; */
    public static Object $$INSTANCE;
    /** Lkotlin/jvm/functions/Function1; */
    public static Object decorator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowMetricsCalculator$Companion.$allocate();
        ((api.androidx.window.layout.WindowMetricsCalculator$Companion) o0).$init();
        api.androidx.window.layout.WindowMetricsCalculator$Companion.$$INSTANCE = o0;
        o0 = api.androidx.window.layout.WindowMetricsCalculator$Companion$decorator$1.INSTANCE;
        api.androidx.window.layout.WindowMetricsCalculator$Companion.decorator = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getOrCreate()Landroidx/window/layout/WindowMetricsCalculator; */
    public static Object getOrCreate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.window.layout.WindowMetricsCalculator$Companion.decorator;
        o1 = api.androidx.window.layout.WindowMetricsCalculatorCompat.INSTANCE;
        o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.window.layout.WindowMetricsCalculator.class);
        return o0;
    }

    /** overrideDecorator(Landroidx/window/layout/WindowMetricsCalculatorDecorator;)V */
    public static void overrideDecorator(Object self, Object overridingDecorator) throws Throwable {
        Object o0 = null;
        o0 = "overridingDecorator";
        api.kotlin.jvm.internal.Intrinsics.g(overridingDecorator, o0);
        o0 = api.androidx.window.layout.WindowMetricsCalculator$Companion$overrideDecorator$1.$allocate();
        ((api.androidx.window.layout.WindowMetricsCalculator$Companion$overrideDecorator$1) o0).$init(overridingDecorator);
        api.androidx.window.layout.WindowMetricsCalculator$Companion.decorator = o0;
        return;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.layout.WindowMetricsCalculator$Companion$reset$1.INSTANCE;
        api.androidx.window.layout.WindowMetricsCalculator$Companion.decorator = o0;
        return;
    }
}
