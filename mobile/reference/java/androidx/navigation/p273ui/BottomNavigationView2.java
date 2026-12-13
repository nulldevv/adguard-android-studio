package androidx.navigation.p273ui;

import androidx.navigation.NavController;
import com.google.android.material.navigation.NavigationBarView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.navigation.ui.BottomNavigationViewKt, reason: use source file name */
/* JADX INFO: compiled from: BottomNavigationView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/google/android/material/navigation/NavigationBarView;", "Landroidx/navigation/NavController;", "navController", "Le7/E;", "setupWithNavController", "(Lcom/google/android/material/navigation/NavigationBarView;Landroidx/navigation/NavController;)V", "navigation-ui_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class BottomNavigationView2 {
    public static final void setupWithNavController(NavigationBarView navigationBarView, NavController navController) {
        Intrinsics3.m34267g(navigationBarView, "<this>");
        Intrinsics3.m34267g(navController, "navController");
        NavigationUI.setupWithNavController(navigationBarView, navController);
    }
}
