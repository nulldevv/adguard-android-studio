package androidx.fragment.app;

import android.view.View;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"findFragment", "F", "Landroidx/fragment/app/Fragment;", "Landroid/view/View;", "(Landroid/view/View;)Landroidx/fragment/app/Fragment;", "fragment-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class ViewKt {
    public static final <F extends Fragment> F findFragment(View view) {
        Intrinsics.m19859f(view, "<this>");
        F f9 = (F) FragmentManager.findFragment(view);
        Intrinsics.m19858e(f9, "findFragment(this)");
        return f9;
    }
}
