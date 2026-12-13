package p464r5;

import android.view.View;
import androidx.annotation.DimenRes;
import p225W4.ApplyConfigExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r5.a */
/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0003\u0010\u0003\u001a\u00020\u00012\b\b\u0003\u0010\u0004\u001a\u00020\u00012\b\b\u0003\u0010\u0005\u001a\u00020\u00012\b\b\u0003\u0010\u0006\u001a\u00020\u00012\b\b\u0003\u0010\u0007\u001a\u00020\u00012\b\b\u0003\u0010\b\u001a\u00020\u00012\b\b\u0003\u0010\t\u001a\u00020\u00012\b\b\u0003\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Landroid/view/View;", "", "verticalGravity", "marginStartId", "marginEndId", "marginTopId", "marginBottomId", "paddingStartId", "paddingTopId", "paddingEndId", "paddingBottomId", "Le7/E;", "a", "(Landroid/view/View;IIIIIIIII)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C10075a {
    /* JADX INFO: renamed from: a */
    public static final void m37764a(View view, int i10, @DimenRes int i11, @DimenRes int i12, @DimenRes int i13, @DimenRes int i14, @DimenRes int i15, @DimenRes int i16, @DimenRes int i17, @DimenRes int i18) {
        Intrinsics3.m34267g(view, "<this>");
        if (i10 == 0) {
            ApplyConfigExtensions.m12973b(view, 0, 0, 0, 0, 0, 0, 0, 0, 0.0f, 255, null);
        } else if (i10 == 1) {
            ApplyConfigExtensions.m12973b(view, 0, 0, 0, 0, 0, 0, 0, 0, 0.5f, 255, null);
        } else if (i10 == 2) {
            ApplyConfigExtensions.m12973b(view, 0, 0, 0, 0, 0, 0, 0, 0, 1.0f, 255, null);
        }
        ApplyConfigExtensions.m12975d(view, i11, i13, i12, i14, i15, i16, i17, i18);
    }
}
