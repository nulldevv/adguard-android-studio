package androidx.navigation.fragment;

import android.view.View;
import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.navigation.fragment.FragmentNavigatorExtrasKt, reason: use source file name */
/* JADX INFO: compiled from: FragmentNavigatorExtras.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0006\u001a\u00020\u00052*\u0010\u0004\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000\"\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"", "Le7/n;", "Landroid/view/View;", "", "sharedElements", "Landroidx/navigation/fragment/FragmentNavigator$Extras;", "FragmentNavigatorExtras", "([Le7/n;)Landroidx/navigation/fragment/FragmentNavigator$Extras;", "navigation-fragment_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class FragmentNavigatorExtras {
    public static final FragmentNavigator.Extras FragmentNavigatorExtras(Tuples<? extends View, String>... sharedElements) {
        Intrinsics3.m34267g(sharedElements, "sharedElements");
        FragmentNavigator.Extras.Builder builder = new FragmentNavigator.Extras.Builder();
        for (Tuples<? extends View, String> tuples : sharedElements) {
            builder.addSharedElement(tuples.m27664a(), tuples.m27665b());
        }
        return builder.build();
    }
}
