package lowered.com.adguard.android.ui.fragment;

/** com.adguard.android.ui.fragment.a */
public final class a {
    /** Lcom/adguard/android/ui/fragment/a$a; */
    public static Object k;
    /** Landroid/view/View; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.a$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.a$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.a.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.Z4.k) self).$init();
        return;
    }

    /** w(Lcom/adguard/android/ui/fragment/a;Landroid/view/View;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.a.z(arg1, arg2);
        return;
    }

    /** z(Lcom/adguard/android/ui/fragment/a;Landroid/view/View;)V */
    public static void z(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.a) arg1).y();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(arg1, arg2);
                    iA2 = api.e.f.n1;
                    arg1 = ((api.android.view.View) arg1).findViewById(iA2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.P1.i.$allocate();
                    ((api.P1.i) arg2).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(arg2);
                    i1 = api.e.l.a4;
                    iA2 = 0;
                    arg2 = null;
                    o2 = new api.java.lang.Object[iA2];
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    o0 = self;
                    arg2 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o0, i1, o2, o3, i4, o5);
                    ((api.android.view.View) arg1).setContentDescription(arg2);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.com.adguard.android.ui.fragment.a) self).j = arg1;
                    return;
            }
        }
    }

    /** x()Landroid/view/View; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.a) self).j;
        return o0;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.i.c(self);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.navigation.NavController) o0).getPreviousBackStackEntry();
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.NavBackStackEntry) o0).getSavedStateHandle();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "recent_list_state";
                    o0 = ((api.androidx.lifecycle.SavedStateHandle) o0).remove(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.os.Parcelable.class);
                case 4:
                    api.com.adguard.mobile.multikit.common.ui.extension.i.h(self);
                    return;
            }
        }
    }
}
