package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import androidx.appcompat.R.styleable;

/** AlertController.java */
public class AlertController$RecycleListView extends ListView {
    private final int mPaddingBottomNoButtons;
    private final int mPaddingTopNoTitle;

    public AlertController$RecycleListView(Context context) {
        this(context, null);
    }

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.RecycleListView);
        this.mPaddingBottomNoButtons = typedArray.getDimensionPixelOffset(styleable.RecycleListView_paddingBottomNoButtons, -1);
        this.mPaddingTopNoTitle = typedArray.getDimensionPixelOffset(styleable.RecycleListView_paddingTopNoTitle, -1);
    }

    public void setHasDecor(boolean flag, boolean flag2) {
        if (!flag2 || !flag) {
            int paddingLeft = this.getPaddingLeft();
            int mPaddingTopNoTitle;
            if (flag) {
                mPaddingTopNoTitle = this.getPaddingTop();
            } else {
                mPaddingTopNoTitle = this.mPaddingTopNoTitle;
            }

            int paddingRight = this.getPaddingRight();
            int mPaddingBottomNoButtons;
            if (flag2) {
                mPaddingBottomNoButtons = this.getPaddingBottom();
            } else {
                mPaddingBottomNoButtons = this.mPaddingBottomNoButtons;
            }

            this.setPadding(paddingLeft, mPaddingTopNoTitle, paddingRight, mPaddingBottomNoButtons);
        }
    }
}
