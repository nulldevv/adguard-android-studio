package androidx.navigation;

import android.view.View;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m34209d2 = {"findNavController", "Landroidx/navigation/NavController;", "Landroid/view/View;", "navigation-runtime_release"}, m34210k = 2, m34211mv = {1, 8, 0}, m34213xi = 48)
public final class ViewKt {
    public static final NavController findNavController(View view) {
        Intrinsics3.m34267g(view, "<this>");
        return Navigation.findNavController(view);
    }
}
