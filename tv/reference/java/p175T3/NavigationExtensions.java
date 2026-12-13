package p175T3;

import android.view.View;
import androidx.navigation.NavController;
import androidx.navigation.ViewKt;
import com.adguard.mobile.multikit.common.p274ui.extension.Commons3;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: T3.g, reason: use source file name */
/* JADX INFO: compiled from: NavigationExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Landroid/view/View;", "Landroidx/navigation/NavController;", "a", "(Landroid/view/View;)Landroidx/navigation/NavController;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class NavigationExtensions {
    /* JADX INFO: renamed from: a */
    public static final NavController m6318a(View view) {
        Intrinsics.m19859f(view, "<this>");
        try {
            return ViewKt.findNavController(view);
        } catch (IllegalStateException e9) {
            Commons3.m12037a().error("The error occurred while finding the navigation controller", e9);
            return null;
        }
    }
}
