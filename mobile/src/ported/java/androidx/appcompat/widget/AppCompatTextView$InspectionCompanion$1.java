package androidx.appcompat.widget;

/** AppCompatTextView$InspectionCompanion.java */
class AppCompatTextView$InspectionCompanion$1 implements java.util.function.IntFunction {
    final androidx.appcompat.widget.AppCompatTextView$InspectionCompanion this$0;

    public AppCompatTextView$InspectionCompanion$1(androidx.appcompat.widget.AppCompatTextView$InspectionCompanion inspectionCompanion) {
        this.this$0 = inspectionCompanion;
    }

    public Object apply(int value) {
        String text = this.applyTyped(value);
        return text;
    }

    public String applyTyped(int value) {
        if (value == 0) {
            return "none";
        }
        if (value == 1) {
            return "uniform";
        }
        return String.valueOf(value);
    }
}
