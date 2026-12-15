package G2;

import a5.h;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.p;

/** ClipboardExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"},
    d2 = {"Lg5/a;", "Landroid/content/Context;", "context", "Landroid/view/View;", "anchorView", "", "text", "", "messageTextId", "Le7/E;", "a", "(Lg5/a;Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)V", "base_mobileRelease"},
    k = 2,
    mv = {1, 9, 0}
)
public final class a {
    private a() {}

    public static final void a(g5.a value, Context context, View anchorView, CharSequence charSequence, int number) {
        p.g(value, "<this>");
        p.g(context, "context");
        p.g(anchorView, "anchorView");
        ClipboardManager clipboardManager = (ClipboardManager)context.getSystemService("clipboard");
        if (clipboardManager instanceof ClipboardManager) {
            clipboardManager = clipboardManager;
        } else {
            clipboardManager = null;
        }

        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, charSequence));
            ((h)((h)new h(anchorView).f(anchorView)).r(number)).y();
        }
    }
}
