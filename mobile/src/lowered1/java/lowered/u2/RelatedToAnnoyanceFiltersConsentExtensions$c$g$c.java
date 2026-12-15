package lowered.u2;

/** RelatedToAnnoyanceFiltersConsentExtensions.kt (u2.g$c) */
public final class RelatedToAnnoyanceFiltersConsentExtensions$c$g$c {
    /** Ljava/util/List; */
    public Object e;
    public String i;
    /** Lp0/a; */
    public Object j;
    /** Lkotlin/jvm/internal/D; */
    public Object k;
    /** Lt7/a; */
    public Object l;
    /** Lt7/a; */
    public Object m;
    /** Lt7/a; */
    public Object n;

    /** <init>(Ljava/util/List;Ljava/lang/String;Lp0/a;Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).e = arg1;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).i = arg2;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).j = arg3;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).k = arg4;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).l = arg5;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).m = arg6;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lkotlin/jvm/internal/D;Lt7/a;Lt7/a;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$approved";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$onDeclined";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$onDismiss";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    iA0 = ((api.kotlin.jvm.internal.Ref$D) arg1).e;
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    ((api.t7.Functions$a) arg2).invoke();
                case 2:
                    ((api.t7.Functions$a) arg3).invoke();
                    return;
            }
        }
    }

    /** b(LC4/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.AbstractDialogPackager) arg1).v();
        i1 = api.e.l.F1;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        i0 = api.e.g.p;
        o1 = api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$a.$allocate();
        o2 = ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).e;
        o3 = ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).i;
        o4 = ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).j;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$a) o1).$init(o2, o3, o4);
        ((api.C4.DefaultDialogPackager$b) arg1).C(i0, o1);
        o0 = api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$b.$allocate();
        o1 = ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).k;
        o2 = ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).l;
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$b) o0).$init(o1, o2);
        ((api.C4.DefaultDialogPackager$b) arg1).A(o0);
        o0 = ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).k;
        o1 = ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).m;
        o2 = ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).n;
        o3 = api.u2.h.$allocate();
        ((api.u2.h) o3).$init(o0, o1, o2);
        ((api.C4.AbstractDialogPackager) arg1).w(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.u2.RelatedToAnnoyanceFiltersConsentExtensions$c$g$c) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
