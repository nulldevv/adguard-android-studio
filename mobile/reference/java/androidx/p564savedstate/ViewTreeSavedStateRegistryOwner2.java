package androidx.p564savedstate;

import android.view.View;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.savedstate.ViewTreeSavedStateRegistryOwner$findViewTreeSavedStateRegistryOwner$1, reason: use source file name */
/* JADX INFO: compiled from: ViewTreeSavedStateRegistryOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "Landroid/view/View;", "view", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class ViewTreeSavedStateRegistryOwner2 extends Lambda implements Function1<View, View> {
    public static final ViewTreeSavedStateRegistryOwner2 INSTANCE = new ViewTreeSavedStateRegistryOwner2();

    public ViewTreeSavedStateRegistryOwner2() {
        super(1);
    }

    @Override // p568kotlin.jvm.functions.Function1
    public final View invoke(View view) {
        Intrinsics3.m34267g(view, "view");
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }
}
