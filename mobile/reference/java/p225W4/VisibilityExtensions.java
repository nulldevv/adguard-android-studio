package p225W4;

import android.view.View;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.r, reason: use source file name */
/* JADX INFO: compiled from: VisibilityExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Landroid/view/View;", "", "totally", "Le7/E;", "a", "(Landroid/view/View;Z)V", "c", "(Landroid/view/View;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class VisibilityExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m13034a(View view, boolean z9) {
        Intrinsics3.m34267g(view, "<this>");
        view.setVisibility(z9 ? 8 : 4);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m13035b(View view, boolean z9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z9 = true;
        }
        m13034a(view, z9);
    }

    /* JADX INFO: renamed from: c */
    public static final void m13036c(View view) {
        Intrinsics3.m34267g(view, "<this>");
        view.setVisibility(0);
    }
}
