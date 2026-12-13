package androidx.p562lifecycle;

import android.view.View;
import androidx.p562lifecycle.runtime.C3563R;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2, reason: use source file name */
/* JADX INFO: compiled from: ViewTreeLifecycleOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m34209d2 = {"<anonymous>", "Landroidx/lifecycle/LifecycleOwner;", "viewParent", "Landroid/view/View;", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class ViewTreeLifecycleOwner3 extends Lambda implements Function1<View, LifecycleOwner> {
    public static final ViewTreeLifecycleOwner3 INSTANCE = new ViewTreeLifecycleOwner3();

    public ViewTreeLifecycleOwner3() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final LifecycleOwner invoke(View viewParent) {
        Intrinsics3.m34267g(viewParent, "viewParent");
        Object tag = viewParent.getTag(C3563R.id.view_tree_lifecycle_owner);
        if (tag instanceof LifecycleOwner) {
            return (LifecycleOwner) tag;
        }
        return null;
    }
}
