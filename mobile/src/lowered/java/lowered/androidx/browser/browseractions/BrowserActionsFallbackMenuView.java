package lowered.androidx.browser.browseractions;

/** androidx.browser.browseractions.BrowserActionsFallbackMenuView */
public final class BrowserActionsFallbackMenuView {
    public int mBrowserActionsMenuMaxWidthPx;
    public int mBrowserActionsMenuMinPaddingPx;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.android.widget.LinearLayout) self).$init(arg1, arg2);
        arg1 = ((api.android.view.View) self).getResources();
        iA2 = api.androidx.browser.R$dimen.browser_actions_context_menu_min_padding;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelOffset(iA2);
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuView) self).mBrowserActionsMenuMinPaddingPx = iA1;
        arg1 = ((api.android.view.View) self).getResources();
        iA2 = api.androidx.browser.R$dimen.browser_actions_context_menu_max_width;
        iA1 = ((api.android.content.res.Resources) arg1).getDimensionPixelOffset(iA2);
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuView) self).mBrowserActionsMenuMaxWidthPx = iA1;
        return;
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        oA1 = ((api.android.view.View) self).getResources();
        oA1 = ((api.android.content.res.Resources) oA1).getDisplayMetrics();
        arg1 = ((api.android.util.DisplayMetrics) oA1).widthPixels;
        i0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuView) self).mBrowserActionsMenuMinPaddingPx;
        i0 = i0 * 2;
        arg1 = arg1 - i0;
        i0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuView) self).mBrowserActionsMenuMaxWidthPx;
        arg1 = api.java.lang.Math.min(arg1, i0);
        i0 = 0x40000000;
        arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i0);
        ((api.android.widget.LinearLayout) self).$parent$onMeasure(arg1, arg2);
        return;
    }
}
