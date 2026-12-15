package lowered.f2;

/** OpenedTabsFragment.kt (f2.w$b$a) */
public final class OpenedTabsFragment$b$a {
    /** Lf2/w; */
    public Object e;
    /** Landroid/graphics/drawable/Drawable; */
    public Object i;
    public String j;
    public String k;
    public String l;

    /** <init>(Lf2/w;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.f2.OpenedTabsFragment$b$a) self).e = arg1;
        ((api.f2.OpenedTabsFragment$b$a) self).i = arg2;
        ((api.f2.OpenedTabsFragment$b$a) self).j = arg3;
        ((api.f2.OpenedTabsFragment$b$a) self).k = arg4;
        ((api.f2.OpenedTabsFragment$b$a) self).l = arg5;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lf2/w;Ljava/lang/String;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.f2.OpenedTabsFragment$b$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lf2/w;Ljava/lang/String;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$sessionId";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        arg1 = api.f2.OpenedTabsFragment.E(arg1);
        ((api.com.adguard.android.ui.viewmodel.browser.BrowserViewModel) arg1).L0(arg2);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA3 = 0;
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
                    arg1 = ((api.f2.OpenedTabsFragment$b$a) self).e;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getResources();
                    iA3 = api.e.d.b;
                    i2 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(iA3);
                    o0 = ((api.f2.OpenedTabsFragment$b$a) self).i;
                    iA1 = 0;
                    arg1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    i1 = i2;
                    arg3 = api.androidx.core.graphics.drawable.DrawableKt.toBitmap$default(o0, i1, i2, o3, i4, o5);
                    block = 3; continue;
                case 2:
                    arg3 = arg1;
                case 3:
                    o0 = ((api.f2.OpenedTabsFragment$b$a) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(o0);
                    o0 = ((api.f2.OpenedTabsFragment$b$a) self).k;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(o0);
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.f2.OpenedTabsFragment$b$a) self).e;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).getResources();
                    o1 = "getResources(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.android.graphics.drawable.BitmapDrawable.$allocate();
                    ((api.android.graphics.drawable.BitmapDrawable) o1).$init(o0, arg3);
                    block = 6; continue;
                case 5:
                    arg3 = ((api.android.view.View) arg2).getContext();
                    i0 = api.e.e.i3;
                    o1 = api.androidx.core.content.ContextCompat.getDrawable(arg3, i0);
                case 6:
                    iA3 = 0;
                    arg3 = null;
                    i0 = 2;
                    api.p5.StartImage$a.b(arg2, o1, iA3, i0, arg1);
                    i1 = api.e.e.U0;
                    api.p5.EndImage$a.a(arg2, i1, iA3, i0, arg1);
                    iA1 = api.e.l.P;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setEndImageTalkback(iA1);
                    arg1 = api.f2.OpenedTabsFragment$b$a$a.$allocate();
                    arg3 = ((api.f2.OpenedTabsFragment$b$a) self).e;
                    o0 = ((api.f2.OpenedTabsFragment$b$a) self).l;
                    ((api.f2.OpenedTabsFragment$b$a$a) arg1).$init(arg3, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setEndIconClickListener(arg1);
                    arg1 = ((api.f2.OpenedTabsFragment$b$a) self).e;
                    arg3 = ((api.f2.OpenedTabsFragment$b$a) self).l;
                    o0 = api.f2.x.$allocate();
                    ((api.f2.x) o0).$init(arg1, arg3);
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
        ((api.f2.OpenedTabsFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
