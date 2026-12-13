package p225W4;

import android.view.View;
import android.view.ViewGroup;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.q, reason: use source file name */
/* JADX INFO: compiled from: ViewGroupExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0006\u0010\u0005¨\u0006\u0007"}, m34209d2 = {"Landroid/view/ViewGroup;", "", "enabled", "Le7/E;", "a", "(Landroid/view/ViewGroup;Z)V", "b", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ViewGroupExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m13032a(ViewGroup viewGroup, boolean z9) {
        Intrinsics3.m34267g(viewGroup, "<this>");
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z9);
            if (childAt instanceof ViewGroup) {
                m13033b((ViewGroup) childAt, z9);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m13033b(ViewGroup viewGroup, boolean z9) {
        viewGroup.setEnabled(z9);
        m13032a(viewGroup, z9);
    }
}
