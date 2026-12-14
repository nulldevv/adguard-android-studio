package androidx.appcompat.widget;

/** LinearLayoutCompat$InspectionCompanion.java */
class LinearLayoutCompat$InspectionCompanion$1 implements java.util.function.IntFunction {
    final androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion this$0;

    public LinearLayoutCompat$InspectionCompanion$1(androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion inspectionCompanion) {
        this.this$0 = inspectionCompanion;
    }

    public Object apply(int value) {
        String text = this.applyTyped(value);
        return text;
    }

    public String applyTyped(int value) {
        if (value == 0) {
            return "horizontal";
        }
        if (value == 1) {
            return "vertical";
        }
        return String.valueOf(value);
    }
}
