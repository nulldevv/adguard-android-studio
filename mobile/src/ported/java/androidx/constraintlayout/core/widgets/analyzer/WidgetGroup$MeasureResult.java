package androidx.constraintlayout.core.widgets.analyzer;

/** WidgetGroup.java */
class WidgetGroup$MeasureResult {
    int baseline;
    int bottom;
    int left;
    int orientation;
    int right;
    final androidx.constraintlayout.core.widgets.analyzer.WidgetGroup this$0;
    int top;
    java.lang.ref.WeakReference widgetRef;

    public WidgetGroup$MeasureResult(androidx.constraintlayout.core.widgets.analyzer.WidgetGroup widgetGroup, androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget, androidx.constraintlayout.core.LinearSystem linearSystem, int value) {
        this.this$0 = widgetGroup;
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) constraintWidget);
        this.widgetRef = weakReference;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor = constraintWidget.mLeft;
        int value2 = linearSystem.getObjectVariableValue((Object) constraintAnchor);
        this.left = value2;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor2 = constraintWidget.mTop;
        int value3 = linearSystem.getObjectVariableValue((Object) constraintAnchor2);
        this.top = value3;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor3 = constraintWidget.mRight;
        int value4 = linearSystem.getObjectVariableValue((Object) constraintAnchor3);
        this.right = value4;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor4 = constraintWidget.mBottom;
        int value5 = linearSystem.getObjectVariableValue((Object) constraintAnchor4);
        this.bottom = value5;
        androidx.constraintlayout.core.widgets.ConstraintAnchor constraintAnchor5 = constraintWidget.mBaseline;
        int value6 = linearSystem.getObjectVariableValue((Object) constraintAnchor5);
        this.baseline = value6;
        this.orientation = value;
    }

    public void apply() {
        java.lang.ref.WeakReference weakReference = this.widgetRef;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget = (androidx.constraintlayout.core.widgets.ConstraintWidget) object;
        if (constraintWidget == null) {
            return;
        }
        int value = this.left;
        int value2 = this.top;
        int value3 = this.right;
        int value4 = this.bottom;
        int value5 = this.baseline;
        int value6 = this.orientation;
        constraintWidget.setFinalFrame(value, value2, value3, value4, value5, value6);
    }
}
