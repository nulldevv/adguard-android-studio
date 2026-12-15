package androidx.browser.browseractions;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.LinearLayout;
import androidx.browser.R.dimen;

@java.lang.Deprecated
public class BrowserActionsFallbackMenuView extends LinearLayout {
    private final int mBrowserActionsMenuMaxWidthPx;
    private final int mBrowserActionsMenuMinPaddingPx = this.getResources().getDimensionPixelOffset(dimen.browser_actions_context_menu_min_padding);

    public BrowserActionsFallbackMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBrowserActionsMenuMaxWidthPx = this.getResources().getDimensionPixelOffset(dimen.browser_actions_context_menu_max_width);
    }

    public void onMeasure(int number, int number2) {
        super.onMeasure(
            MeasureSpec.makeMeasureSpec(
                Math.min(this.getResources().getDisplayMetrics().widthPixels - this.mBrowserActionsMenuMinPaddingPx * 2, this.mBrowserActionsMenuMaxWidthPx),
                1073741824
            ),
            number2
        );
    }
}
