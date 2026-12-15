package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.TextUtils.TruncateAt;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import androidx.appcompat.R.attr;
import androidx.appcompat.app.ActionBar$Tab;

/** ScrollingTabContainerView.java */
class ScrollingTabContainerView$TabView extends LinearLayout {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.app.ActionBar$Tab";
    private final int[] BG_ATTRS;
    private View mCustomView;
    private ImageView mIconView;
    private ActionBar$Tab mTab;
    private TextView mTextView;
    final ScrollingTabContainerView this$0;

    public ScrollingTabContainerView$TabView(ScrollingTabContainerView this$0, Context context, ActionBar$Tab mTab, boolean flag) {
        super(context, null, attr.actionBarTabStyle);
        this.this$0 = this$0;
        int[] indices = new int[]{16842964};
        this.BG_ATTRS = indices;
        this.mTab = mTab;
        TintTypedArray tintTypedArray = TintTypedArray.obtainStyledAttributes(context, null, indices, attr.actionBarTabStyle, 0);
        if (tintTypedArray.hasValue(0)) {
            this.setBackgroundDrawable(tintTypedArray.getDrawable(0));
        }

        tintTypedArray.recycle();
        if (flag) {
            this.setGravity(8388627);
        }

        this.update();
    }

    public void bindTab(ActionBar$Tab mTab) {
        this.mTab = mTab;
        this.update();
    }

    public ActionBar$Tab getTab() {
        return this.mTab;
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
    }

    public void onMeasure(int number, int number2) {
        super.onMeasure(number, number2);
        if (this.this$0.mMaxTabWidth > 0) {
            int measuredWidth = this.getMeasuredWidth();
            number = this.this$0.mMaxTabWidth;
            if (measuredWidth > number) {
                super.onMeasure(MeasureSpec.makeMeasureSpec(number, 1073741824), number2);
            }
        }
    }

    public void setSelected(boolean flag) {
        boolean flag2 = this.isSelected() != flag;

        super.setSelected(flag);
        if (flag2 && flag) {
            this.sendAccessibilityEvent(4);
        }
    }

    public void update() {
        ActionBar$Tab mTab = this.mTab;
        View mCustomView = mTab.getCustomView();
        CharSequence contentDescription = null;
        if (mCustomView != null) {
            ViewParent parent = mCustomView.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup)parent).removeView(mCustomView);
                }

                this.addView(mCustomView);
            }

            this.mCustomView = mCustomView;
            TextView mTextView = this.mTextView;
            if (mTextView != null) {
                mTextView.setVisibility(8);
            }

            ImageView mIconView = this.mIconView;
            if (mIconView != null) {
                mIconView.setVisibility(8);
                this.mIconView.setImageDrawable(null);
            }
        } else {
            mCustomView = this.mCustomView;
            if (mCustomView != null) {
                this.removeView(mCustomView);
                this.mCustomView = null;
            }

            Drawable icon = mTab.getIcon();
            CharSequence text = mTab.getText();
            if (icon != null) {
                if (this.mIconView == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(this.getContext());
                    LayoutParams layoutParams = new LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    this.addView(appCompatImageView, 0);
                    this.mIconView = appCompatImageView;
                }

                this.mIconView.setImageDrawable(icon);
                this.mIconView.setVisibility(0);
            } else {
                ImageView mIconView2 = this.mIconView;
                if (mIconView2 != null) {
                    mIconView2.setVisibility(8);
                    this.mIconView.setImageDrawable(null);
                }
            }

            boolean flag = TextUtils.isEmpty(text) ^ true;
            if (flag) {
                if (this.mTextView == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(this.getContext(), null, attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TruncateAt.END);
                    LayoutParams layoutParams2 = new LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    this.addView(appCompatTextView);
                    this.mTextView = appCompatTextView;
                }

                this.mTextView.setText(text);
                this.mTextView.setVisibility(0);
            } else {
                TextView mTextView2 = this.mTextView;
                if (mTextView2 != null) {
                    mTextView2.setVisibility(8);
                    this.mTextView.setText(null);
                }
            }

            ImageView mIconView3 = this.mIconView;
            if (mIconView3 != null) {
                mIconView3.setContentDescription(mTab.getContentDescription());
            }

            if (!flag) {
                contentDescription = mTab.getContentDescription();
            }

            TooltipCompat.setTooltipText(this, contentDescription);
        }
    }
}
