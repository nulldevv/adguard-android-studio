package androidx.constraintlayout.widget;

/** Group.java */
public class Group extends androidx.constraintlayout.widget.ConstraintHelper {
    public Group(android.content.Context context) {
        super(context);
    }

    public Group(android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Group(android.content.Context context, android.util.AttributeSet attributeSet, int value) {
        super(context, attributeSet, value);
    }

    public void applyLayoutFeaturesInConstraintSet(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
        this.applyLayoutFeatures(constraintLayout);
    }

    public void init(android.util.AttributeSet attributeSet) {
        super.init(attributeSet);
        this.mUseViewMeasure = false;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.applyLayoutFeatures();
    }

    public void setElevation(float value) {
        super.setElevation(value);
        this.applyLayoutFeatures();
    }

    public void setVisibility(int value) {
        super.setVisibility(value);
        this.applyLayoutFeatures();
    }

    public void updatePostLayout(androidx.constraintlayout.widget.ConstraintLayout constraintLayout) {
        android.view.ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams2 = (androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) layoutParams;
        androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget = layoutParams2.widget;
        constraintWidget.setWidth(0);
        androidx.constraintlayout.core.widgets.ConstraintWidget constraintWidget2 = layoutParams2.widget;
        constraintWidget2.setHeight(0);
    }
}
