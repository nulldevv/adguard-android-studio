package lowered.w2;

/** RelatedToLicenseExtensions.kt (w2.i$a$b) */
public final class RelatedToLicenseExtensions$a$b {
    public String e;
    /** LM5/a; */
    public Object i;
    /** Lz/e; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    /** Landroid/app/Activity; */
    public Object l;
    public String m;
    /** Lz/e; */
    public Object n;

    /** <init>(Ljava/lang/String;LM5/a;Lz/e;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Ljava/lang/String;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.w2.RelatedToLicenseExtensions$a$b) self).e = arg1;
        ((api.w2.RelatedToLicenseExtensions$a$b) self).i = arg2;
        ((api.w2.RelatedToLicenseExtensions$a$b) self).j = arg3;
        ((api.w2.RelatedToLicenseExtensions$a$b) self).k = arg4;
        ((api.w2.RelatedToLicenseExtensions$a$b) self).l = arg5;
        ((api.w2.RelatedToLicenseExtensions$a$b) self).m = arg6;
        ((api.w2.RelatedToLicenseExtensions$a$b) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o2 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o2).$init();
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.m;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.F4.DefaultActPackager) arg1).h();
        o1 = api.w2.RelatedToLicenseExtensions$a$b$a.$allocate();
        o3 = ((api.w2.RelatedToLicenseExtensions$a$b) self).e;
        ((api.w2.RelatedToLicenseExtensions$a$b$a) o1).$init(o3);
        ((api.C4.MessageViewPackager$f) o0).i(o1);
        i0 = api.e.g.c5;
        o9 = api.w2.RelatedToLicenseExtensions$a$b$b.$allocate();
        o3 = ((api.w2.RelatedToLicenseExtensions$a$b) self).i;
        o4 = ((api.w2.RelatedToLicenseExtensions$a$b) self).j;
        o5 = ((api.w2.RelatedToLicenseExtensions$a$b) self).k;
        o6 = ((api.w2.RelatedToLicenseExtensions$a$b) self).l;
        o7 = ((api.w2.RelatedToLicenseExtensions$a$b) self).m;
        o8 = ((api.w2.RelatedToLicenseExtensions$a$b) self).n;
        o1 = o9;
        ((api.w2.RelatedToLicenseExtensions$a$b$b) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        ((api.F4.DefaultActPackager) arg1).e(i0, o9);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.w2.RelatedToLicenseExtensions$a$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
