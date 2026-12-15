package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.appcompat.app.ActionBar$LayoutParams;

/** Toolbar.java */
public class Toolbar$LayoutParams extends ActionBar$LayoutParams {
    static final int CUSTOM = 0;
    static final int EXPANDED = 2;
    static final int SYSTEM = 1;
    int mViewType = 0;

    public Toolbar$LayoutParams(int number) {
        this(-2, -1, number);
    }

    public Toolbar$LayoutParams(int number, int number2) {
        super(number, number2);
        super.gravity = 8388627;
    }

    public Toolbar$LayoutParams(int number, int number2, int number3) {
        super(number, number2);
        super.gravity = number3;
    }

    public Toolbar$LayoutParams(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Toolbar$LayoutParams(android.view.ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
    }

    public Toolbar$LayoutParams(MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.copyMarginsFromCompat(marginLayoutParams);
    }

    public Toolbar$LayoutParams(ActionBar$LayoutParams layoutParams) {
        super(layoutParams);
    }

    public Toolbar$LayoutParams(Toolbar$LayoutParams layoutParams) {
        super(layoutParams);
        this.mViewType = layoutParams.mViewType;
    }

    public void copyMarginsFromCompat(MarginLayoutParams marginLayoutParams) {
        super.leftMargin = marginLayoutParams.leftMargin;
        super.topMargin = marginLayoutParams.topMargin;
        super.rightMargin = marginLayoutParams.rightMargin;
        super.bottomMargin = marginLayoutParams.bottomMargin;
    }
}
