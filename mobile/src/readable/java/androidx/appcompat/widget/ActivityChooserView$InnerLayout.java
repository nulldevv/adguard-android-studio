package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/** ActivityChooserView.java */
public class ActivityChooserView$InnerLayout extends LinearLayout {
    private static final int[] TINT_ATTRS = new int[]{16842964};

    public ActivityChooserView$InnerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TintTypedArray tintTypedArray = TintTypedArray.obtainStyledAttributes(context, attributeSet, TINT_ATTRS);
        this.setBackgroundDrawable(tintTypedArray.getDrawable(0));
        tintTypedArray.recycle();
    }
}
