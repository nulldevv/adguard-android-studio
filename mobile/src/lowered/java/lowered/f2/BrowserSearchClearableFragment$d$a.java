package lowered.f2;

/** BrowserSearchClearableFragment.kt (f2.l$d$a) */
public final class BrowserSearchClearableFragment$d$a {
    public String e;
    /** Lf2/l; */
    public Object i;

    /** <init>(Ljava/lang/String;Lf2/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.f2.BrowserSearchClearableFragment$d$a) self).e = arg1;
        ((api.f2.BrowserSearchClearableFragment$d$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/String;Lf2/l;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.BrowserSearchClearableFragment$d$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Ljava/lang/String;Lf2/l;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg3 = ((api.f2.BrowserSearchClearableFragment) arg2).getSearch();
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) arg3).clearFocus();
                case 3:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(arg2);
                    ((api.f2.BrowserSearchClearableFragment) arg2).J(arg1);
                case 4:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        arg1 = ((api.f2.BrowserSearchClearableFragment$d$a) self).e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
        iA1 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitleSingleLine(iA1);
        iA1 = api.e.e.C2;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.f2.BrowserSearchClearableFragment$d$a) self).e;
        arg3 = ((api.f2.BrowserSearchClearableFragment$d$a) self).i;
        o0 = api.f2.o.$allocate();
        ((api.f2.o) o0).$init(arg1, arg3);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.f2.BrowserSearchClearableFragment$d$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
