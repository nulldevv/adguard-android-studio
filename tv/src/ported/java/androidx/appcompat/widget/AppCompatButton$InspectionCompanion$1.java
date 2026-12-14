package androidx.appcompat.widget;

/** AppCompatButton$InspectionCompanion.java */
class AppCompatButton$InspectionCompanion$1 implements java.util.function.IntFunction {
    final androidx.appcompat.widget.AppCompatButton$InspectionCompanion this$0;

    public AppCompatButton$InspectionCompanion$1(androidx.appcompat.widget.AppCompatButton$InspectionCompanion inspectionCompanion) {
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
