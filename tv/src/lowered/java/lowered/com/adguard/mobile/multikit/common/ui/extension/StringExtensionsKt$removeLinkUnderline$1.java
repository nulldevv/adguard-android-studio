package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** com.adguard.mobile.multikit.common.ui.extension.StringExtensionsKt$removeLinkUnderline$1 */
public final class StringExtensionsKt$removeLinkUnderline$1 {

    /** updateDrawState(Landroid/text/TextPaint;)V */
    public static void updateDrawState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "textPaint";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.android.text.style.ClickableSpan) self).$parent$updateDrawState(arg1);
        i0 = 0;
        o0 = null;
        ((api.android.graphics.Paint) arg1).setUnderlineText(i0);
        return;
    }
}
