package lowered.com.adguard.mobile.multikit.common.ui.view.tv;

/** com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a */
public final class TvNavigationDrawerView$a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object a;
    /** Landroid/view/View; */
    public Object b;
    /** Ljava/lang/Integer; */
    public Object c;

    /** <init>(Lkotlin/jvm/functions/Function1;Landroid/view/View;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "payload";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "sideBarView";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).a = arg1;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).b = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).c = arg3;
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).c;
        return o0;
    }

    /** b()Lkotlin/jvm/functions/Function1; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).a;
        return o0;
    }

    /** c()Landroid/view/View; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).b;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a.class);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).a;
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) arg1).a;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).b;
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) arg1).b;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).c;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) arg1).c;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).a;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).b;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).c;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).a;
        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).b;
        o2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).c;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "NavMenuItem(payload=";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(o0);
        o0 = ", sideBarView=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o0 = ", destination=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o2);
        o0 = ")";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
