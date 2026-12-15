package lowered.f2;

/** CreateShortcutsFragment.kt (f2.t$a) */
public final class CreateShortcutsFragment$a {
    /** Landroid/view/View; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Landroid/view/View; */
    public Object j;
    /** Lf2/t; */
    public Object k;

    /** <init>(Landroid/view/View;Landroid/view/View;Landroid/view/View;Lf2/t;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.f2.CreateShortcutsFragment$a) self).e = arg1;
        ((api.f2.CreateShortcutsFragment$a) self).i = arg2;
        ((api.f2.CreateShortcutsFragment$a) self).j = arg3;
        ((api.f2.CreateShortcutsFragment$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lf2/t;ZLandroid/view/View;Landroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.f2.CreateShortcutsFragment$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lf2/t;ZLandroid/view/View;Landroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
                    arg4 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg4 == null) { block = 3; continue; }
                case 1:
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    oA1 = api.f2.CreateShortcutsFragment$a$a.$allocate();
                    ((api.f2.CreateShortcutsFragment$a$a) oA1).$init(arg1);
                    o0 = api.f2.CreateShortcutsFragment$a$b.$allocate();
                    ((api.f2.CreateShortcutsFragment$a$b) o0).$init(arg1);
                    api.v2.RelatedToCreateShorcutXiaomiExtensions.c(arg1, arg4, arg3, oA1, o0);
                    block = 4; continue;
                case 3:
                    arg1 = api.f2.CreateShortcutsFragment.y(arg1);
                    ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).M0();
                case 4:
                    return;
            }
        }
    }

    /** b(LC5/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "holder";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.C5.OptionalHolder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.K2.BrowserHomeConfiguration.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = (arg1 instanceof api.K2.BrowserHomeConfiguration$a$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.K2.BrowserHomeConfiguration$a$b.class);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    iA1 = ((api.K2.BrowserHomeConfiguration$a$b) arg1).f();
                    i1 = 1;
                    if (iA1 != i1) { block = 8; continue; }
                case 7:
                    i0 = i1;
                case 8:
                    arg1 = ((api.f2.CreateShortcutsFragment$a) self).e;
                    o1 = ((api.f2.CreateShortcutsFragment$a) self).k;
                    o2 = api.f2.s.$allocate();
                    ((api.f2.s) o2).$init(o1, i0, arg1);
                    ((api.android.view.View) arg1).setOnClickListener(o2);
                    o3 = api.h5.Animation.a;
                    o4 = ((api.f2.CreateShortcutsFragment$a) self).i;
                    o5 = ((api.f2.CreateShortcutsFragment$a) self).j;
                    i7 = 4;
                    i8 = 0;
                    o8 = null;
                    i6 = 0;
                    o6 = null;
                    api.h5.Animation.p(o3, o4, o5, o6, i7, o8);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.f2.CreateShortcutsFragment$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
