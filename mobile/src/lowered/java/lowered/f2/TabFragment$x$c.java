package lowered.f2;

/** TabFragment.kt (f2.L$x$c) */
public final class TabFragment$x$c {
    /** Landroid/graphics/drawable/Drawable; */
    public Object e;
    public String i;
    /** Lkotlin/jvm/internal/G; */
    public Object j;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object k;
    /** Lf2/L; */
    public Object l;
    /** Ls1/d; */
    public Object m;

    /** <init>(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Lkotlin/jvm/internal/G;Landroidx/fragment/app/FragmentActivity;Lf2/L;Ls1/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$x$c) self).e = arg1;
        ((api.f2.TabFragment$x$c) self).i = arg2;
        ((api.f2.TabFragment$x$c) self).j = arg3;
        ((api.f2.TabFragment$x$c) self).k = arg4;
        ((api.f2.TabFragment$x$c) self).l = arg5;
        ((api.f2.TabFragment$x$c) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i2 = 0, i9 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o0).$init();
        o8 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o8).$init();
        i1 = api.e.g.u2;
        o2 = api.f2.TabFragment$x$c$a.$allocate();
        o3 = ((api.f2.TabFragment$x$c) self).e;
        ((api.f2.TabFragment$x$c$a) o2).$init(o0, o3);
        ((api.F4.DefaultActPackager) arg1).l(i1, o2);
        o1 = ((api.F4.DefaultActPackager) arg1).j();
        i2 = api.e.l.Hz;
        ((api.i5.TextLambdaHolder) o1).h(i2);
        o1 = ((api.F4.DefaultActPackager) arg1).h();
        o2 = api.f2.TabFragment$x$c$b.$allocate();
        o3 = ((api.f2.TabFragment$x$c) self).i;
        ((api.f2.TabFragment$x$c$b) o2).$init(o3);
        ((api.C4.MessageViewPackager$f) o1).i(o2);
        i9 = api.e.g.j;
        o10 = api.f2.TabFragment$x$c$c.$allocate();
        o3 = ((api.f2.TabFragment$x$c) self).i;
        o4 = ((api.f2.TabFragment$x$c) self).j;
        o6 = ((api.f2.TabFragment$x$c) self).e;
        o7 = ((api.f2.TabFragment$x$c) self).k;
        o1 = o10;
        o2 = o8;
        o5 = o0;
        ((api.f2.TabFragment$x$c$c) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.F4.DefaultActPackager) arg1).e(i9, o10);
        o9 = api.f2.TabFragment$x$c$d.$allocate();
        o2 = ((api.f2.TabFragment$x$c) self).l;
        o4 = ((api.f2.TabFragment$x$c) self).i;
        o6 = ((api.f2.TabFragment$x$c) self).e;
        o7 = ((api.f2.TabFragment$x$c) self).m;
        o1 = o9;
        o3 = o8;
        ((api.f2.TabFragment$x$c$d) o1).$init(o2, o3, o4, o5, o6, o7);
        ((api.F4.DefaultActPackager) arg1).d(o9);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.f2.TabFragment$x$c) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
