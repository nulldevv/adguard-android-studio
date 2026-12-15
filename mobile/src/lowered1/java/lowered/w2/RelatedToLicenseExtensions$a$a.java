package lowered.w2;

/** RelatedToLicenseExtensions.kt (w2.i$a$a) */
public final class RelatedToLicenseExtensions$a$a {
    /** LM5/a; */
    public Object e;
    /** Lz/e; */
    public Object i;
    /** Lz/e; */
    public Object j;
    public int k;
    /** Lt7/a; */
    public Object l;
    /** Landroid/app/Activity; */
    public Object m;
    public String n;

    /** <init>(LM5/a;Lz/e;Lz/e;ILt7/a;Landroid/app/Activity;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.w2.RelatedToLicenseExtensions$a$a) self).e = arg1;
        ((api.w2.RelatedToLicenseExtensions$a$a) self).i = arg2;
        ((api.w2.RelatedToLicenseExtensions$a$a) self).j = arg3;
        ((api.w2.RelatedToLicenseExtensions$a$a) self).k = arg4;
        ((api.w2.RelatedToLicenseExtensions$a$a) self).l = arg5;
        ((api.w2.RelatedToLicenseExtensions$a$a) self).m = arg6;
        ((api.w2.RelatedToLicenseExtensions$a$a) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.c;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        i0 = api.e.g.X4;
        o9 = api.w2.RelatedToLicenseExtensions$a$a$a.$allocate();
        o2 = ((api.w2.RelatedToLicenseExtensions$a$a) self).e;
        o3 = ((api.w2.RelatedToLicenseExtensions$a$a) self).i;
        o4 = ((api.w2.RelatedToLicenseExtensions$a$a) self).j;
        i5 = ((api.w2.RelatedToLicenseExtensions$a$a) self).k;
        o6 = ((api.w2.RelatedToLicenseExtensions$a$a) self).l;
        o7 = ((api.w2.RelatedToLicenseExtensions$a$a) self).m;
        o8 = ((api.w2.RelatedToLicenseExtensions$a$a) self).n;
        o1 = o9;
        ((api.w2.RelatedToLicenseExtensions$a$a$a) o1).$init(o2, o3, o4, i5, o6, o7, o8);
        ((api.F4.DefaultActPackager) arg1).e(i0, o9);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.w2.RelatedToLicenseExtensions$a$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
