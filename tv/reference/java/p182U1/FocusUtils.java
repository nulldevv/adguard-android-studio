package p182U1;

import android.view.View;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U1.a, reason: use source file name */
/* JADX INFO: compiled from: FocusUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, m19802d2 = {"Landroid/view/View;", "Lm6/E;", "b", "(Landroid/view/View;)V", "a", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class FocusUtils {
    /* JADX INFO: renamed from: a */
    public static final void m6500a(View view) {
        Intrinsics.m19859f(view, "<this>");
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6501b(View view) {
        Intrinsics.m19859f(view, "<this>");
        m6500a(view);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        view.setNextFocusLeftId(view.getId());
        view.setNextFocusRightId(view.getId());
    }
}
