package androidx.navigation;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.core.app.ActivityCompat;
import java.lang.ref.WeakReference;
import p007A6.JvmPlatformAnnotations;
import p188U7.C1583n;
import p188U7._Sequences;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\t\u0010\rJ%\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u000e\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0012\u0010\u0016J!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\rJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m19802d2 = {"Landroidx/navigation/Navigation;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "viewId", "Landroidx/navigation/NavController;", "findNavController", "(Landroid/app/Activity;I)Landroidx/navigation/NavController;", "Landroid/view/View;", "view", "(Landroid/view/View;)Landroidx/navigation/NavController;", "resId", "Landroid/os/Bundle;", "args", "Landroid/view/View$OnClickListener;", "createNavigateOnClickListener", "(ILandroid/os/Bundle;)Landroid/view/View$OnClickListener;", "Landroidx/navigation/NavDirections;", "directions", "(Landroidx/navigation/NavDirections;)Landroid/view/View$OnClickListener;", "controller", "Lm6/E;", "setViewNavController", "(Landroid/view/View;Landroidx/navigation/NavController;)V", "findViewNavController", "getViewNavController", "navigation-runtime_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Navigation {
    public static final Navigation INSTANCE = new Navigation();

    /* JADX INFO: renamed from: androidx.navigation.Navigation$findViewNavController$1 */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "Landroid/view/View;", "it", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class C29061 extends Lambda implements Function1<View, View> {
        public static final C29061 INSTANCE = new C29061();

        public C29061() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final View invoke(View it) {
            Intrinsics.m19859f(it, "it");
            Object parent = it.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.Navigation$findViewNavController$2 */
    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m19802d2 = {"<anonymous>", "Landroidx/navigation/NavController;", "it", "Landroid/view/View;", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class C29072 extends Lambda implements Function1<View, NavController> {
        public static final C29072 INSTANCE = new C29072();

        public C29072() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final NavController invoke(View it) {
            Intrinsics.m19859f(it, "it");
            return Navigation.INSTANCE.getViewNavController(it);
        }
    }

    private Navigation() {
    }

    @JvmPlatformAnnotations
    public static final View.OnClickListener createNavigateOnClickListener(@IdRes int i9) {
        return createNavigateOnClickListener$default(i9, null, 2, null);
    }

    public static /* synthetic */ View.OnClickListener createNavigateOnClickListener$default(int i9, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        return createNavigateOnClickListener(i9, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createNavigateOnClickListener$lambda$0(int i9, Bundle bundle, View view) {
        Intrinsics.m19858e(view, "view");
        findNavController(view).navigate(i9, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createNavigateOnClickListener$lambda$1(NavDirections directions, View view) {
        Intrinsics.m19859f(directions, "$directions");
        Intrinsics.m19858e(view, "view");
        findNavController(view).navigate(directions);
    }

    @JvmPlatformAnnotations
    public static final NavController findNavController(Activity activity, @IdRes int viewId) {
        Intrinsics.m19859f(activity, "activity");
        View viewRequireViewById = ActivityCompat.requireViewById(activity, viewId);
        Intrinsics.m19858e(viewRequireViewById, "requireViewById<View>(activity, viewId)");
        NavController navControllerFindViewNavController = INSTANCE.findViewNavController(viewRequireViewById);
        if (navControllerFindViewNavController != null) {
            return navControllerFindViewNavController;
        }
        throw new IllegalStateException("Activity " + activity + " does not have a NavController set on " + viewId);
    }

    private final NavController findViewNavController(View view) {
        return (NavController) _Sequences.m6920r(_Sequences.m6928z(C1583n.m6903i(view, C29061.INSTANCE), C29072.INSTANCE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavController getViewNavController(View view) {
        Object tag = view.getTag(C2910R.id.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (NavController) ((WeakReference) tag).get();
        }
        if (tag instanceof NavController) {
            return (NavController) tag;
        }
        return null;
    }

    @JvmPlatformAnnotations
    public static final void setViewNavController(View view, NavController controller) {
        Intrinsics.m19859f(view, "view");
        view.setTag(C2910R.id.nav_controller_view_tag, controller);
    }

    @JvmPlatformAnnotations
    public static final View.OnClickListener createNavigateOnClickListener(@IdRes final int resId, final Bundle args) {
        return new View.OnClickListener() { // from class: androidx.navigation.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Navigation.createNavigateOnClickListener$lambda$0(resId, args, view);
            }
        };
    }

    @JvmPlatformAnnotations
    public static final View.OnClickListener createNavigateOnClickListener(final NavDirections directions) {
        Intrinsics.m19859f(directions, "directions");
        return new View.OnClickListener() { // from class: androidx.navigation.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Navigation.createNavigateOnClickListener$lambda$1(directions, view);
            }
        };
    }

    @JvmPlatformAnnotations
    public static final NavController findNavController(View view) {
        Intrinsics.m19859f(view, "view");
        NavController navControllerFindViewNavController = INSTANCE.findViewNavController(view);
        if (navControllerFindViewNavController != null) {
            return navControllerFindViewNavController;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }
}
