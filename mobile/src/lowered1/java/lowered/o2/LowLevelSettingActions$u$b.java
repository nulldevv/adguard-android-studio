package lowered.o2;

/** LowLevelSettingActions.kt (o2.O$u$b) */
public final class LowLevelSettingActions$u$b {
    public String e;
    /** Lkotlin/jvm/internal/D; */
    public Object i;
    /** Lkotlin/jvm/internal/D; */
    public Object j;
    /** Lkotlin/jvm/internal/D; */
    public Object k;
    public int l;
    public int m;

    /** <init>(Ljava/lang/String;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;Lkotlin/jvm/internal/D;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        ((api.o2.LowLevelSettingActions$u$b) self).e = arg1;
        ((api.o2.LowLevelSettingActions$u$b) self).i = arg2;
        ((api.o2.LowLevelSettingActions$u$b) self).j = arg3;
        ((api.o2.LowLevelSettingActions$u$b) self).k = arg4;
        ((api.o2.LowLevelSettingActions$u$b) self).l = arg5;
        ((api.o2.LowLevelSettingActions$u$b) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.g.T;
        ((api.F4.DefaultActPackager) arg1).k(i0);
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.Eo;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.F4.DefaultActPackager) arg1).h();
        o1 = api.o2.LowLevelSettingActions$u$b$a.$allocate();
        o2 = ((api.o2.LowLevelSettingActions$u$b) self).e;
        ((api.o2.LowLevelSettingActions$u$b$a) o1).$init(o2);
        ((api.C4.MessageViewPackager$f) o0).i(o1);
        i0 = api.e.g.q5;
        o1 = api.o2.LowLevelSettingActions$u$b$b.$allocate();
        o2 = ((api.o2.LowLevelSettingActions$u$b) self).i;
        o3 = ((api.o2.LowLevelSettingActions$u$b) self).j;
        ((api.o2.LowLevelSettingActions$u$b$b) o1).$init(o2, o3);
        ((api.F4.DefaultActPackager) arg1).e(i0, o1);
        o0 = api.o2.LowLevelSettingActions$u$b$c.$allocate();
        o1 = ((api.o2.LowLevelSettingActions$u$b) self).k;
        o2 = ((api.o2.LowLevelSettingActions$u$b) self).i;
        i3 = ((api.o2.LowLevelSettingActions$u$b) self).l;
        i4 = ((api.o2.LowLevelSettingActions$u$b) self).m;
        ((api.o2.LowLevelSettingActions$u$b$c) o0).$init(o1, o2, i3, i4);
        ((api.F4.DefaultActPackager) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.o2.LowLevelSettingActions$u$b) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
