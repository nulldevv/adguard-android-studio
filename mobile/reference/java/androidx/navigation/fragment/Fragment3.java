package androidx.navigation.fragment;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.navigation.fragment.FragmentKt, reason: use source file name */
/* JADX INFO: compiled from: Fragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m34209d2 = {"findNavController", "Landroidx/navigation/NavController;", "Landroidx/fragment/app/Fragment;", "navigation-fragment_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class Fragment3 {
    public static final NavController findNavController(Fragment fragment) {
        Intrinsics3.m34267g(fragment, "<this>");
        return NavHostFragment.INSTANCE.findNavController(fragment);
    }
}
