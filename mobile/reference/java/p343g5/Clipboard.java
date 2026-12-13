package p343g5;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import p266a5.Snack;
import p363i3.C8501h;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g5.a, reason: use source file name */
/* JADX INFO: compiled from: Clipboard.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lg5/a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/view/View;", "view", "", "text", "", "messageTextId", "Le7/E;", "a", "(Landroid/content/Context;Landroid/view/View;Ljava/lang/CharSequence;I)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Clipboard {

    /* JADX INFO: renamed from: a */
    public static final Clipboard f32337a = new Clipboard();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m28999b(Clipboard clipboard, Context context, View view, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = C8501h.f33306f;
        }
        clipboard.m29000a(context, view, charSequence, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m29000a(Context context, View view, CharSequence text, @StringRes int messageTextId) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(view, "view");
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, text));
            ((Snack) new Snack(view).m14362r(messageTextId)).m14369y();
        }
    }
}
