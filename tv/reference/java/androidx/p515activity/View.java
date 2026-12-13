package androidx.p515activity;

import p188U7.C1583n;
import p188U7._Sequences;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.activity.ViewTreeFullyDrawnReporterOwner, reason: use source file name and from Kotlin metadata */
/* JADX INFO: compiled from: ViewTreeFullyLoadedReporterOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001b\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"Landroid/view/View;", "Landroidx/activity/FullyDrawnReporterOwner;", "fullyDrawnReporterOwner", "Lm6/E;", "set", "(Landroid/view/View;Landroidx/activity/FullyDrawnReporterOwner;)V", "setViewTreeFullyDrawnReporterOwner", "get", "(Landroid/view/View;)Landroidx/activity/FullyDrawnReporterOwner;", "findViewTreeFullyDrawnReporterOwner", "activity_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class View {
    public static final FullyDrawnReporterOwner get(android.view.View view) {
        Intrinsics.m19859f(view, "<this>");
        return (FullyDrawnReporterOwner) _Sequences.m6920r(_Sequences.m6928z(C1583n.m6903i(view, ViewTreeFullyLoadedReporterOwner2.INSTANCE), ViewTreeFullyLoadedReporterOwner3.INSTANCE));
    }

    public static final void set(android.view.View view, FullyDrawnReporterOwner fullyDrawnReporterOwner) {
        Intrinsics.m19859f(view, "<this>");
        Intrinsics.m19859f(fullyDrawnReporterOwner, "fullyDrawnReporterOwner");
        view.setTag(C2138R.id.report_drawn, fullyDrawnReporterOwner);
    }
}
