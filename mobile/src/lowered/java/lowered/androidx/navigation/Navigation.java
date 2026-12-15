package lowered.androidx.navigation;

/** Navigation.kt (androidx.navigation.Navigation) */
public final class Navigation {
    /** Landroidx/navigation/Navigation; */
    public static Object INSTANCE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.Navigation.$allocate();
        ((api.androidx.navigation.Navigation) o0).$init();
        api.androidx.navigation.Navigation.INSTANCE = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroidx/navigation/NavDirections;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.androidx.navigation.Navigation.createNavigateOnClickListener$lambda$1(arg1, arg2);
        return;
    }

    /** access$getViewNavController(Landroidx/navigation/Navigation;Landroid/view/View;)Landroidx/navigation/NavController; */
    public static Object access$getViewNavController(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.navigation.Navigation) arg1).getViewNavController(arg2);
        return arg1;
    }

    /** b(ILandroid/os/Bundle;Landroid/view/View;)V */
    public static void b(int arg1, Object arg2, Object arg3) throws Throwable {
        api.androidx.navigation.Navigation.createNavigateOnClickListener$lambda$0(arg1, arg2, arg3);
        return;
    }

    /** createNavigateOnClickListener(I)Landroid/view/View$OnClickListener; */
    public static Object createNavigateOnClickListener(int arg1) throws Throwable {
        Object o0 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 2;
        oA0 = api.androidx.navigation.Navigation.createNavigateOnClickListener$default(arg1, o0, i1, o0);
        return oA0;
    }

    /** createNavigateOnClickListener(ILandroid/os/Bundle;)Landroid/view/View$OnClickListener; */
    public static Object createNavigateOnClickListener2(int resId, Object args) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.c.$allocate();
        ((api.androidx.navigation.c) o0).$init(resId, args);
        return o0;
    }

    /** createNavigateOnClickListener(Landroidx/navigation/NavDirections;)Landroid/view/View$OnClickListener; */
    public static Object createNavigateOnClickListener3(Object directions) throws Throwable {
        Object o0 = null;
        o0 = "directions";
        api.kotlin.jvm.internal.Intrinsics.g(directions, o0);
        o0 = api.androidx.navigation.b.$allocate();
        ((api.androidx.navigation.b) o0).$init(directions);
        return o0;
    }

    /** createNavigateOnClickListener$default(ILandroid/os/Bundle;ILjava/lang/Object;)Landroid/view/View$OnClickListener; */
    public static Object createNavigateOnClickListener$default(int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    oA0 = api.androidx.navigation.Navigation.createNavigateOnClickListener(arg1, arg2);
                    return oA0;
            }
        }
    }

    /** createNavigateOnClickListener$lambda$0(ILandroid/os/Bundle;Landroid/view/View;)V */
    public static void createNavigateOnClickListener$lambda$0(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        arg3 = api.androidx.navigation.Navigation.findNavController(arg3);
        ((api.androidx.navigation.NavController) arg3).navigate(arg1, arg2);
        return;
    }

    /** createNavigateOnClickListener$lambda$1(Landroidx/navigation/NavDirections;Landroid/view/View;)V */
    public static void createNavigateOnClickListener$lambda$1(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "$directions";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg2 = api.androidx.navigation.Navigation.findNavController(arg2);
        ((api.androidx.navigation.NavController) arg2).navigate2(arg1);
        return;
    }

    /** findNavController(Landroid/app/Activity;I)Landroidx/navigation/NavController; */
    public static Object findNavController(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.androidx.core.app.ActivityCompat.requireViewById(arg1, arg2);
                    o1 = "requireViewById<View>(activity, viewId)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.androidx.navigation.Navigation.INSTANCE;
                    o0 = ((api.androidx.navigation.Navigation) o1).findViewNavController(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Activity ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = " does not have a NavController set on ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** findNavController(Landroid/view/View;)Landroidx/navigation/NavController; */
    public static Object findNavController2(Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = api.androidx.navigation.Navigation.INSTANCE;
                    o0 = ((api.androidx.navigation.Navigation) o0).findViewNavController(view);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "View ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(view);
                    view = " does not have a NavController set";
                    ((api.java.lang.StringBuilder) o1).append(view);
                    view = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(view);
                    throw (Throwable) o0;
            }
        }
    }

    /** findViewNavController(Landroid/view/View;)Landroidx/navigation/NavController; */
    public static Object findViewNavController(Object self, Object view) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.Navigation$findViewNavController$1.INSTANCE;
        view = api.M8.k.h(view, o0);
        o0 = api.androidx.navigation.Navigation$findViewNavController$2.INSTANCE;
        view = api.M8.k.z(view, o0);
        view = api.M8.k.r(view);
        view = bridge.Runtime.cast(view, api.androidx.navigation.NavController.class);
        return view;
    }

    /** getViewNavController(Landroid/view/View;)Landroidx/navigation/NavController; */
    public static Object getViewNavController(Object self, Object view) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.navigation.R$id.nav_controller_view_tag;
                    view = ((api.android.view.View) view).getTag(i0);
                    i0 = (view instanceof api.java.lang.ref.WeakReference ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    view = bridge.Runtime.cast(view, api.java.lang.ref.WeakReference.class);
                    view = ((api.java.lang.ref.Reference) view).get();
                    view = bridge.Runtime.cast(view, api.androidx.navigation.NavController.class);
                    block = 5; continue;
                case 2:
                    i0 = (view instanceof api.androidx.navigation.NavController ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    view = bridge.Runtime.cast(view, api.androidx.navigation.NavController.class);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    view = null;
                case 5:
                    return view;
            }
        }
    }

    /** setViewNavController(Landroid/view/View;Landroidx/navigation/NavController;)V */
    public static void setViewNavController(Object view, Object controller) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        i0 = api.androidx.navigation.R$id.nav_controller_view_tag;
        ((api.android.view.View) view).setTag(i0, controller);
        return;
    }
}
