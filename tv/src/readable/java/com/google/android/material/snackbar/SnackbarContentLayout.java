package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.snackbar.ContentViewCallback;

public class SnackbarContentLayout extends LinearLayout implements ContentViewCallback {
    private Button actionView;
    private final TimeInterpolator contentInterpolator;
    private int maxInlineActionWidth;
    private TextView messageView;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.contentInterpolator = MotionUtils.resolveThemeInterpolator((Context)context, (int)R.attr.motionEasingEmphasizedInterpolator, (TimeInterpolator)AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
    }

    private static void updateTopBottomPadding(View view, int n3, int n4) {
        if (ViewCompat.isPaddingRelative(view)) {
            ViewCompat.setPaddingRelative(view, ViewCompat.getPaddingStart(view), n3, ViewCompat.getPaddingEnd(view), n4);
        } else {
            view.setPadding(view.getPaddingLeft(), n3, view.getPaddingRight(), n4);
        }
    }

    private boolean updateViewsWithinLayout(int n3, int n4, int n5) {
        boolean bl;
        int n6 = this.getOrientation();
        boolean bl2 = true;
        if (n3 != n6) {
            this.setOrientation(n3);
            bl = true;
        } else {
            bl = false;
        }
        if (this.messageView.getPaddingTop() != n4 || this.messageView.getPaddingBottom() != n5) {
            SnackbarContentLayout.updateTopBottomPadding((View)this.messageView, n4, n5);
            bl = bl2;
        }
        return bl;
    }

    public void animateContentIn(int n3, int n4) {
        this.messageView.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimator = this.messageView.animate().alpha(1.0f);
        long l3 = n4;
        viewPropertyAnimator = viewPropertyAnimator.setDuration(l3).setInterpolator(this.contentInterpolator);
        long l4 = n3;
        viewPropertyAnimator.setStartDelay(l4).start();
        if (this.actionView.getVisibility() == 0) {
            this.actionView.setAlpha(0.0f);
            this.actionView.animate().alpha(1.0f).setDuration(l3).setInterpolator(this.contentInterpolator).setStartDelay(l4).start();
        }
    }

    public void animateContentOut(int n3, int n4) {
        this.messageView.setAlpha(1.0f);
        ViewPropertyAnimator viewPropertyAnimator = this.messageView.animate().alpha(0.0f);
        long l3 = n4;
        viewPropertyAnimator = viewPropertyAnimator.setDuration(l3).setInterpolator(this.contentInterpolator);
        long l4 = n3;
        viewPropertyAnimator.setStartDelay(l4).start();
        if (this.actionView.getVisibility() == 0) {
            this.actionView.setAlpha(1.0f);
            this.actionView.animate().alpha(0.0f).setDuration(l3).setInterpolator(this.contentInterpolator).setStartDelay(l4).start();
        }
    }

    public Button getActionView() {
        return this.actionView;
    }

    public TextView getMessageView() {
        return this.messageView;
    }

    public void onFinishInflate() {
        super.onFinishInflate();
        this.messageView = (TextView)this.findViewById(R.id.snackbar_text);
        this.actionView = (Button)this.findViewById(R.id.snackbar_action);
    }

    public void onMeasure(int n3, int n4) {
        super.onMeasure(n3, n4);
        if (this.getOrientation() == 1) {
            return;
        }
        int n5 = this.getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int n6 = this.getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout2 = this.messageView.getLayout();
        int n7 = layout2 != null && layout2.getLineCount() > 1 ? 1 : 0;
        if (n7 != 0 && this.maxInlineActionWidth > 0 && this.actionView.getMeasuredWidth() > this.maxInlineActionWidth ? this.updateViewsWithinLayout(1, n5, n5 - n6) : this.updateViewsWithinLayout(0, n7 = n7 != 0 ? n5 : n6, n7)) {
            super.onMeasure(n3, n4);
        }
    }

    public void setMaxInlineActionWidth(int n3) {
        this.maxInlineActionWidth = n3;
    }

    public void updateActionTextColorAlphaIfNeeded(float f3) {
        if (f3 != 1.0f) {
            int n3 = this.actionView.getCurrentTextColor();
            n3 = MaterialColors.layer((int)MaterialColors.getColor((View)this, (int)R.attr.colorSurface), (int)n3, (float)f3);
            this.actionView.setTextColor(n3);
        }
    }
}
