package lowered.F;

/** F.y$t$a$b */
public final class y$t$a$b {
    public int e;
    public String i;
    /** Landroid/content/Context; */
    public Object j;

    /** <init>(ILjava/lang/String;Landroid/content/Context;)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        ((api.F.y$t$a$b) self).e = arg1;
        ((api.F.y$t$a$b) self).i = arg2;
        ((api.F.y$t$a$b) self).j = arg3;
        arg1 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(arg1);
        return;
    }

    /** a(LK3/a;Landroid/content/Context;)V */
    public static void a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        o0 = "$this$button";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "it";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        arg2 = ((api.K3.a) arg1).j();
        i0 = api.e.j.d0;
        ((api.e4.b) arg2).f(i0);
        arg2 = api.android.content.Intent.$allocate();
        o0 = "Allow app temporary";
        ((api.android.content.Intent) arg2).$init(o0);
        o0 = "uid";
        i1 = ((api.F.y$t$a$b) self).e;
        arg2 = ((api.android.content.Intent) arg2).putExtra$2(o0, i1);
        o0 = "package name";
        o1 = ((api.F.y$t$a$b) self).i;
        arg2 = ((api.android.content.Intent) arg2).putExtra(o0, o1);
        o0 = ((api.F.y$t$a$b) self).j;
        o0 = ((api.android.content.Context) o0).getPackageName();
        arg2 = ((api.android.content.Intent) arg2).setPackage(o0);
        ((api.K3.b) arg1).h(arg2);
        iA2 = 0x40000000;
        ((api.K3.b) arg1).g(iA2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.K3.a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.content.Context.class);
        ((api.F.y$t$a$b) self).a(arg1, arg2);
        arg1 = api.m6.E.a;
        return arg1;
    }
}
