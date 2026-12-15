package lowered.f2;

/** TabFragment.kt (f2.L$r$a) */
public final class TabFragment$r$a {
    /** Lf2/L; */
    public Object e;
    /** Lv2/k; */
    public Object i;
    /** Ljava/lang/Integer; */
    public Object j;
    /** LM4/e; */
    public Object k;
    public String l;

    /** <init>(Lf2/L;Lv2/k;Ljava/lang/Integer;LM4/e;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.f2.TabFragment$r$a) self).e = arg1;
        ((api.f2.TabFragment$r$a) self).i = arg2;
        ((api.f2.TabFragment$r$a) self).j = arg3;
        ((api.f2.TabFragment$r$a) self).k = arg4;
        ((api.f2.TabFragment$r$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$constructITS";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.f2.TabFragment$r$a) self).e;
                    o1 = ((api.f2.TabFragment$r$a) self).i;
                    i3 = api.f2.TabFragment.m0(o0, o1);
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (i3 == 0) { block = 5; continue; }
                case 1:
                    o2 = ((api.f2.TabFragment$r$a) self).e;
                    i4 = api.e.l.eA;
                    o5 = ((api.f2.TabFragment$r$a) self).j;
                    if (o5 == null) { block = 3; continue; }
                case 2:
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    block = 4; continue;
                case 3:
                    i5 = i1;
                case 4:
                    o5 = api.java.lang.Integer.valueOf(i5);
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                    o2 = ((api.androidx.fragment.app.Fragment) o2).getString(i4, o5);
                    block = 6; continue;
                case 5:
                    o2 = o0;
                case 6:
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.f2.TabFragment$r$a) self).e;
                    i5 = api.e.l.dA;
                    o4 = ((api.androidx.fragment.app.Fragment) o4).getString(i5);
                    block = 9; continue;
                case 8:
                    o4 = o0;
                case 9:
                    i5 = api.e.l.cA;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleTitle(i5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleSummary2(o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).setMiddleNote(o4);
                    o2 = ((api.f2.TabFragment$r$a) self).e;
                    o4 = ((api.f2.TabFragment$r$a) self).i;
                    i4 = api.f2.TabFragment.l0(o2, o4);
                    i2 = api.f2.TabFragment.r0(o2, i4, i1);
                    i4 = 2;
                    api.p5.StartImage$a.a(arg1, i2, i1, i4, o0);
                    o0 = ((api.f2.TabFragment$r$a) self).e;
                    o1 = ((api.f2.TabFragment$r$a) self).i;
                    i0 = api.f2.TabFragment.l0(o0, o1);
                    o1 = api.f2.TabFragment$r$a$a.$allocate();
                    o5 = ((api.f2.TabFragment$r$a) self).e;
                    o6 = ((api.f2.TabFragment$r$a) self).k;
                    o7 = ((api.f2.TabFragment$r$a) self).l;
                    o2 = o1;
                    o4 = arg1;
                    ((api.f2.TabFragment$r$a$a) o2).$init(i3, o4, o5, o6, o7);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg1).w(i0, o1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        ((api.f2.TabFragment$r$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
