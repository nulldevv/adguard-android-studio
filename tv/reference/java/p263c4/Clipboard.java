package p263c4;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import p211X3.Snack;
import p362l2.C6507g;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c4.a, reason: use source file name */
/* JADX INFO: compiled from: Clipboard.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lc4/a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/view/View;", "view", "", "text", "", "messageTextId", "Lm6/E;", "a", "(Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Clipboard {

    /* JADX INFO: renamed from: a */
    public static final Clipboard f8510a = new Clipboard();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m10250b(Clipboard clipboard, Context context, View view, CharSequence charSequence, int i9, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            i9 = C6507g.f17101c;
        }
        clipboard.m10251a(context, view, charSequence, i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m10251a(Context context, View view, CharSequence text, @StringRes int messageTextId) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(view, "view");
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, text));
            ((Snack) new Snack(view).m7525q(messageTextId)).m7528t();
        }
    }
}
