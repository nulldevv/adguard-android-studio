package p063G2;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import p266a5.Snack;
import p343g5.Clipboard;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G2.a, reason: use source file name */
/* JADX INFO: compiled from: ClipboardExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lg5/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/view/View;", "anchorView", "", "text", "", "messageTextId", "Le7/E;", "a", "(Lg5/a;Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ClipboardExtensions {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m3745a(Clipboard clipboard, Context context, View anchorView, CharSequence charSequence, @StringRes int i10) {
        Intrinsics3.m34267g(clipboard, "<this>");
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(anchorView, "anchorView");
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, charSequence));
            ((Snack) ((Snack) new Snack(anchorView).m14352f(anchorView)).m14362r(i10)).m14369y();
        }
    }
}
