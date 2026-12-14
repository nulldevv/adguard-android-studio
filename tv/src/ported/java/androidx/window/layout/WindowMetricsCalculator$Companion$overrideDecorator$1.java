package androidx.window.layout;

/** WindowMetricsCalculator.kt */
final class WindowMetricsCalculator$Companion$overrideDecorator$1 extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function1 {
    public WindowMetricsCalculator$Companion$overrideDecorator$1(Object object) {
        super(1, object, androidx.window.layout.WindowMetricsCalculatorDecorator.class, "decorate", "decorate(Landroidx/window/layout/WindowMetricsCalculator;)Landroidx/window/layout/WindowMetricsCalculator;", 0);
    }

    public final androidx.window.layout.WindowMetricsCalculator invoke(androidx.window.layout.WindowMetricsCalculator p0) {
        kotlin.jvm.internal.p.f((Object) p0, "p0");
        Object object = this.receiver;
        androidx.window.layout.WindowMetricsCalculatorDecorator windowMetricsCalculatorDecorator = (androidx.window.layout.WindowMetricsCalculatorDecorator) object;
        return windowMetricsCalculatorDecorator.decorate(p0);
    }

    public Object invoke(Object object) {
        androidx.window.layout.WindowMetricsCalculator windowMetricsCalculator = (androidx.window.layout.WindowMetricsCalculator) object;
        androidx.window.layout.WindowMetricsCalculator windowMetricsCalculator2 = this.invoke(windowMetricsCalculator);
        return windowMetricsCalculator2;
    }
}
