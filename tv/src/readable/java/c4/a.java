package c4;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.p;
import l2.g;

/** Clipboard.kt */
@kotlin.Metadata(
    d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"},
    d2 = {"Lc4/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "view", "", "text", "", "messageTextId", "Lm6/E;", "a", "(Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class a {
    public static final a a = new a();

    public static void b(a value, Context context, View view, CharSequence charSequence, int number, int number2, Object value2) {
        if ((number2 & 8) != 0) {
            number = g.c;
        }

        value.a(context, view, charSequence, number);
    }

    public final void a(Context context, View view, CharSequence charSequence, int number) {
        p.f(context, "context");
        p.f(view, "view");
        ClipboardManager clipboardManager = (ClipboardManager)context.getSystemService("clipboard");
        if (clipboardManager instanceof ClipboardManager) {
            clipboardManager = clipboardManager;
        } else {
            clipboardManager = null;
        }

        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, charSequence));
            ((X3.g)new X3.g(view).q(number)).t();
        }
    }
}
