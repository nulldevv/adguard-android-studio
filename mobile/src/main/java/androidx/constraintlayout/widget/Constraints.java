package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;

public class Constraints extends ViewGroup {
    public static final String TAG = "Constraints";
    ConstraintSet myConstraintSet;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.init(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.init(attributeSet);
        super.setVisibility(8);
    }

    private void init(AttributeSet attributeSet) {
        Log.v("Constraints", " ################# init");
    }

    public androidx.constraintlayout.widget.Constraints$LayoutParams generateDefaultLayoutParams() {
        return new androidx.constraintlayout.widget.Constraints$LayoutParams(-2, -2);
    }

    public LayoutParams generateLayoutParams(LayoutParams layoutParams) {
        return new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams(layoutParams);
    }

    public androidx.constraintlayout.widget.Constraints$LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new androidx.constraintlayout.widget.Constraints$LayoutParams(this.getContext(), attributeSet);
    }

    public ConstraintSet getConstraintSet() {
        if (this.myConstraintSet == null) {
            this.myConstraintSet = new ConstraintSet();
        }

        this.myConstraintSet.clone(this);
        return this.myConstraintSet;
    }

    public void onLayout(boolean flag, int number, int number2, int number3, int number4) {
    }
}
