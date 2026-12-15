package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** StringExtensions.kt (com.adguard.mobile.multikit.common.ui.extension.StringExtensionsKt$removeLinkUnderline$1) */
public final class StringExtensionsKt$removeLinkUnderline$1 {

    /** updateDrawState(Landroid/text/TextPaint;)V */
    public static void updateDrawState(Object self, Object textPaint) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "textPaint";
        api.kotlin.jvm.internal.Intrinsics.g(textPaint, o0);
        ((api.android.text.style.ClickableSpan) self).$parent$updateDrawState(textPaint);
        i0 = 0;
        o0 = null;
        ((api.android.graphics.Paint) textPaint).setUnderlineText(i0);
        return;
    }
}
