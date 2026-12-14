package androidx.constraintlayout.core.widgets.analyzer;

/** BaselineDimensionDependency.java */
class BaselineDimensionDependency extends androidx.constraintlayout.core.widgets.analyzer.DimensionDependency {
    public BaselineDimensionDependency(androidx.constraintlayout.core.widgets.analyzer.WidgetRun widgetRun) {
        super(widgetRun);
    }

    public void update(androidx.constraintlayout.core.widgets.analyzer.DependencyNode dependencyNode) {
        androidx.constraintlayout.core.widgets.analyzer.WidgetRun widgetRun = this.run;
        androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun verticalWidgetRun = (androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun) widgetRun;
        androidx.constraintlayout.core.widgets.analyzer.DependencyNode dependencyNode2 = verticalWidgetRun.baseline;
        androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget = widgetRun.widget;
        int value = constraintWidget.getBaselineDistance();
        dependencyNode2.margin = value;
        this.resolved = true;
    }
}
