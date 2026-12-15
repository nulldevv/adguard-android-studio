package lowered.f2;

/** TabFragment.kt (f2.L$x$c$c$a) */
public final class TabFragment$x$c$c$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Landroid/graphics/drawable/Drawable; */
    public Object i;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object j;

    /** <init>(Lkotlin/jvm/internal/G;Landroid/graphics/drawable/Drawable;Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$x$c$c$a) self).e = arg1;
        ((api.f2.TabFragment$x$c$c$a) self).i = arg2;
        ((api.f2.TabFragment$x$c$c$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.f2.TabFragment$x$c$c$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ImageView.class);
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.f2.TabFragment$x$c$c$a) self).i;
                    block = 4; continue;
                case 3:
                    oA1 = ((api.f2.TabFragment$x$c$c$a) self).j;
                    i1 = api.e.e.i3;
                    oA1 = api.androidx.core.content.ContextCompat.getDrawable(oA1, i1);
                case 4:
                    ((api.android.widget.ImageView) o0).setImageDrawable(oA1);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.f2.TabFragment$x$c$c$a) self).a(iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
