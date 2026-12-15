package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.view.View.MeasureSpec;
import android.view.WindowManager.LayoutParams;
import android.widget.TextView;
import androidx.appcompat.R.dimen;
import androidx.appcompat.R.id;
import androidx.appcompat.R.layout;
import androidx.appcompat.R.style;
import io.sentry.android.core.w0;

class TooltipPopup {
    private static final String TAG = "TooltipPopup";
    private final View mContentView;
    private final Context mContext;
    private final LayoutParams mLayoutParams;
    private final TextView mMessageView;
    private final int[] mTmpAnchorPos;
    private final int[] mTmpAppPos;
    private final Rect mTmpDisplayFrame;

    public TooltipPopup(Context mContext) {
        LayoutParams layoutParams = new LayoutParams();
        this.mLayoutParams = layoutParams;
        this.mTmpDisplayFrame = new Rect();
        this.mTmpAnchorPos = new int[2];
        this.mTmpAppPos = new int[2];
        this.mContext = mContext;
        View view = LayoutInflater.from(mContext).inflate(layout.abc_tooltip, null);
        this.mContentView = view;
        this.mMessageView = (TextView)view.findViewById(id.message);
        layoutParams.setTitle(this.getClass().getSimpleName());
        layoutParams.packageName = mContext.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = style.Animation_AppCompat_Tooltip;
        layoutParams.flags = 24;
    }

    private void computePosition(View view, int width, int height, boolean flag, LayoutParams layoutParams) {
        layoutParams.token = view.getApplicationWindowToken();
        int resources = this.mContext.getResources().getDimensionPixelOffset(dimen.tooltip_precise_anchor_threshold);
        if (view.getWidth() < resources) {
            width = view.getWidth() / 2;
        }

        if (view.getHeight() >= resources) {
            int resources2 = this.mContext.getResources().getDimensionPixelOffset(dimen.tooltip_precise_anchor_extra_offset);
            resources = height + resources2;
            resources2 = height - resources2;
            height = resources;
            resources = resources2;
        } else {
            height = view.getHeight();
            resources = 0;
        }

        layoutParams.gravity = 49;
        Resources resources3 = this.mContext.getResources();
        int identifier;
        if (flag) {
            identifier = dimen.tooltip_y_offset_touch;
        } else {
            identifier = dimen.tooltip_y_offset_non_touch;
        }

        int dimensionPixelOffset = resources3.getDimensionPixelOffset(identifier);
        View view2 = getAppRootView(view);
        if (view2 == null) {
            w0.d("TooltipPopup", "Cannot find app view");
        } else {
            view2.getWindowVisibleDisplayFrame(this.mTmpDisplayFrame);
            Rect mTmpDisplayFrame = this.mTmpDisplayFrame;
            if (mTmpDisplayFrame.left < 0 && mTmpDisplayFrame.top < 0) {
                Resources resources4 = this.mContext.getResources();
                identifier = resources4.getIdentifier("status_bar_height", "dimen", "android");
                if (identifier != 0) {
                    identifier = resources4.getDimensionPixelSize(identifier);
                } else {
                    identifier = 0;
                }

                DisplayMetrics displayMetrics = resources4.getDisplayMetrics();
                this.mTmpDisplayFrame.set(0, identifier, displayMetrics.widthPixels, displayMetrics.heightPixels);
            }

            view2.getLocationOnScreen(this.mTmpAppPos);
            view.getLocationOnScreen(this.mTmpAnchorPos);
            int[] mTmpAnchorPos = this.mTmpAnchorPos;
            identifier = mTmpAnchorPos[0];
            int[] mTmpAppPos = this.mTmpAppPos;
            identifier -= mTmpAppPos[0];
            mTmpAnchorPos[0] = identifier;
            mTmpAnchorPos[1] -= mTmpAppPos[1];
            layoutParams.x = identifier + width - view2.getWidth() / 2;
            width = MeasureSpec.makeMeasureSpec(0, 0);
            this.mContentView.measure(width, width);
            width = this.mContentView.getMeasuredHeight();
            identifier = this.mTmpAnchorPos[1];
            resources = resources + identifier - dimensionPixelOffset - width;
            height = identifier + height + dimensionPixelOffset;
            if (flag) {
                if (resources >= 0) {
                    layoutParams.y = resources;
                } else {
                    layoutParams.y = height;
                }
            } else if (width + height <= this.mTmpDisplayFrame.height()) {
                layoutParams.y = height;
            } else {
                layoutParams.y = resources;
            }
        }
    }

    private static View getAppRootView(View view) {
        View rootView = view.getRootView();
        android.view.ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (layoutParams instanceof LayoutParams && ((LayoutParams)layoutParams).type == 2) {
            return rootView;
        } else {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper)context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity)context).getWindow().getDecorView();
                }
            }

            return rootView;
        }
    }

    public void hide() {
        if (this.isShowing()) {
            ((WindowManager)this.mContext.getSystemService("window")).removeView(this.mContentView);
        }
    }

    public boolean isShowing() {
        boolean flag = this.mContentView.getParent() != null;

        return flag;
    }

    public void show(View view, int number, int number2, boolean flag, CharSequence charSequence) {
        if (this.isShowing()) {
            this.hide();
        }

        this.mMessageView.setText(charSequence);
        this.computePosition(view, number, number2, flag, this.mLayoutParams);
        ((WindowManager)this.mContext.getSystemService("window")).addView(this.mContentView, this.mLayoutParams);
    }
}
