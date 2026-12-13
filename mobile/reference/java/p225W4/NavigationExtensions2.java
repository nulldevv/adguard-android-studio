package p225W4;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroup2;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W4.h, reason: use source file name */
/* JADX INFO: compiled from: NavigationExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Landroid/view/ViewGroup;", "a", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)Landroid/view/ViewGroup;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class NavigationExtensions2 {
    @SuppressLint({"RestrictedApi"})
    /* JADX INFO: renamed from: a */
    public static final ViewGroup m13004a(BottomNavigationView bottomNavigationView) {
        Intrinsics3.m34267g(bottomNavigationView, "<this>");
        int childCount = bottomNavigationView.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View view = ViewGroup2.get(bottomNavigationView, i10);
            if (view instanceof BottomNavigationMenuView) {
                return (ViewGroup) view;
            }
        }
        if (bottomNavigationView.getChildCount() <= 0) {
            return bottomNavigationView;
        }
        View childAt = bottomNavigationView.getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        return viewGroup == null ? bottomNavigationView : viewGroup;
    }
}
