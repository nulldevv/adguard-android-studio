package lowered.f2;

/** BrowserSearchClearableFragment.kt (f2.l$c$a) */
public final class BrowserSearchClearableFragment$c$a {
    public String e;
    /** Landroid/graphics/drawable/Drawable; */
    public Object i;
    /** Lf2/l; */
    public Object j;

    /** <init>(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lf2/l;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.f2.BrowserSearchClearableFragment$c$a) self).e = arg1;
        ((api.f2.BrowserSearchClearableFragment$c$a) self).i = arg2;
        ((api.f2.BrowserSearchClearableFragment$c$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lf2/l;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.BrowserSearchClearableFragment$c$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lf2/l;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "$url";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg3 = ((api.f2.BrowserSearchClearableFragment) arg1).getSearch();
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) arg3).clearFocus();
                case 2:
                    api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.f(arg1);
                    ((api.f2.BrowserSearchClearableFragment) arg1).J(arg2);
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.f2.BrowserSearchClearableFragment$c$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
                    iA1 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitleSingleLine(iA1);
                    arg1 = ((api.f2.BrowserSearchClearableFragment$c$a) self).i;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.view.View) arg2).getContext();
                    iA3 = api.e.e.i3;
                    arg1 = api.androidx.core.content.ContextCompat.getDrawable(arg1, iA3);
                case 2:
                    iA3 = 2;
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    api.p5.StartImage$a.b(arg2, arg1, i1, iA3, o0);
                    arg1 = ((api.f2.BrowserSearchClearableFragment$c$a) self).j;
                    arg3 = ((api.f2.BrowserSearchClearableFragment$c$a) self).e;
                    o0 = api.f2.n.$allocate();
                    ((api.f2.n) o0).$init(arg1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.f2.BrowserSearchClearableFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
