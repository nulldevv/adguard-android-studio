package androidx.navigation;

import androidx.annotation.IdRes;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.navigation.ActivityKt, reason: use source file name */
/* JADX INFO: compiled from: Activity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m34209d2 = {"findNavController", "Landroidx/navigation/NavController;", "Landroid/app/Activity;", "viewId", "", "navigation-runtime_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class Activity {
    public static final NavController findNavController(android.app.Activity activity, @IdRes int i10) {
        Intrinsics3.m34267g(activity, "<this>");
        return Navigation.findNavController(activity, i10);
    }
}
