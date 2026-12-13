package androidx.p516lifecycle;

import android.view.View;
import androidx.p516lifecycle.viewmodel.C2844R;
import p188U7.C1583n;
import p188U7._Sequences;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.ViewTreeViewModelStoreOwner, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: compiled from: ViewTreeViewModelStoreOwner.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"Landroid/view/View;", "Landroidx/lifecycle/ViewModelStoreOwner;", "viewModelStoreOwner", "Lm6/E;", "set", "(Landroid/view/View;Landroidx/lifecycle/ViewModelStoreOwner;)V", "setViewTreeViewModelStoreOwner", "get", "(Landroid/view/View;)Landroidx/lifecycle/ViewModelStoreOwner;", "findViewTreeViewModelStoreOwner", "lifecycle-viewmodel_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class C7984ViewTreeViewModelStoreOwner {
    public static final ViewModelStoreOwner get(View view) {
        Intrinsics.m19859f(view, "<this>");
        return (ViewModelStoreOwner) _Sequences.m6920r(_Sequences.m6928z(C1583n.m6903i(view, ViewTreeViewModelStoreOwner2.INSTANCE), ViewTreeViewModelStoreOwner3.INSTANCE));
    }

    public static final void set(View view, ViewModelStoreOwner viewModelStoreOwner) {
        Intrinsics.m19859f(view, "<this>");
        view.setTag(C2844R.id.view_tree_view_model_store_owner, viewModelStoreOwner);
    }
}
