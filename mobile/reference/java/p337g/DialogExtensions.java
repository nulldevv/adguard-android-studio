package p337g;

import android.app.Activity;
import android.view.View;
import androidx.annotation.StringRes;
import p315e.C7990f;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.f, reason: use source file name */
/* JADX INFO: compiled from: DialogExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0006\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0003\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Ly4/d;", "", "messageId", "actionId", "errorId", "Le7/E;", "a", "(Ly4/d;III)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DialogExtensions {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m28735a(DialogInterface<?> dialogInterface, @StringRes int i10, @StringRes int i11, @StringRes int i12) {
        View viewFindViewById;
        Intrinsics3.m34267g(dialogInterface, "<this>");
        Activity activity = dialogInterface instanceof Activity ? (Activity) dialogInterface : null;
        if (activity == null || (viewFindViewById = activity.findViewById(C7990f.f27976l6)) == null) {
            return;
        }
        ViewExtensions.m28769e(viewFindViewById, i10, i11, i12);
    }
}
