package androidx.constraintlayout.widget;

/** Guideline.java */
public class Guideline extends android.view.View {
    public Guideline(android.content.Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Guideline(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Guideline(android.content.Context context, android.util.AttributeSet attributeSet, int value) {
        super(context, attributeSet, value);
        super.setVisibility(8);
    }

    public Guideline(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2) {
        super(context, attributeSet, value);
        super.setVisibility(8);
    }

    public void draw(android.graphics.Canvas canvas) {

    }

    public void onMeasure(int value, int value2) {
        this.setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int value) {
        android.view.ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams2 = (androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) layoutParams;
        layoutParams2.guideBegin = value;
        this.setLayoutParams((android.view.ViewGroup.LayoutParams) layoutParams2);
    }

    public void setGuidelineEnd(int value) {
        android.view.ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams2 = (androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) layoutParams;
        layoutParams2.guideEnd = value;
        this.setLayoutParams((android.view.ViewGroup.LayoutParams) layoutParams2);
    }

    public void setGuidelinePercent(float value) {
        android.view.ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams2 = (androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) layoutParams;
        layoutParams2.guidePercent = value;
        this.setLayoutParams((android.view.ViewGroup.LayoutParams) layoutParams2);
    }

    public void setVisibility(int value) {

    }
}
