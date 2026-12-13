package androidx.p516lifecycle;

import android.view.View;
import androidx.p516lifecycle.runtime.C2842R;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2, reason: use source file name */
/* JADX INFO: compiled from: ViewTreeLifecycleOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/lifecycle/LifecycleOwner;", "viewParent", "Landroid/view/View;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class ViewTreeLifecycleOwner3 extends Lambda implements Function1<View, LifecycleOwner> {
    public static final ViewTreeLifecycleOwner3 INSTANCE = new ViewTreeLifecycleOwner3();

    public ViewTreeLifecycleOwner3() {
        super(1);
    }

    @Override // p522kotlin.jvm.functions.Function1
    public final LifecycleOwner invoke(View viewParent) {
        Intrinsics.m19859f(viewParent, "viewParent");
        Object tag = viewParent.getTag(C2842R.id.view_tree_lifecycle_owner);
        if (tag instanceof LifecycleOwner) {
            return (LifecycleOwner) tag;
        }
        return null;
    }
}
