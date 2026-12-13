package androidx.p515activity;

import android.view.View;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2, reason: use source file name */
/* JADX INFO: compiled from: ViewTreeFullyLoadedReporterOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/activity/FullyDrawnReporterOwner;", "it", "Landroid/view/View;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class ViewTreeFullyLoadedReporterOwner3 extends Lambda implements Function1<View, FullyDrawnReporterOwner> {
    public static final ViewTreeFullyLoadedReporterOwner3 INSTANCE = new ViewTreeFullyLoadedReporterOwner3();

    public ViewTreeFullyLoadedReporterOwner3() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final FullyDrawnReporterOwner invoke(View it) {
        Intrinsics.m19859f(it, "it");
        Object tag = it.getTag(C2138R.id.report_drawn);
        if (tag instanceof FullyDrawnReporterOwner) {
            return (FullyDrawnReporterOwner) tag;
        }
        return null;
    }
}
