package androidx.window.layout;

/** WindowMetricsCalculator.kt */
public interface WindowMetricsCalculatorDecorator {
    androidx.window.layout.WindowMetricsCalculator decorate(androidx.window.layout.WindowMetricsCalculator windowMetricsCalculator);
}
