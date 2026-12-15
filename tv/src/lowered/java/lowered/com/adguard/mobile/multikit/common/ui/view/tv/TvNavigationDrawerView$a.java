package lowered.com.adguard.mobile.multikit.common.ui.view.tv;

/** TvNavigationDrawerView.kt (com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) */
public final class TvNavigationDrawerView$a {
    /** Lkotlin/jvm/functions/Function1; */
    public Object payload;
    /** Landroid/view/View; */
    public Object sideBarView;
    /** Ljava/lang/Integer; */
    public Object destination;

    /** <init>(Lkotlin/jvm/functions/Function1;Landroid/view/View;Ljava/lang/Integer;)V */
    public static void initialize(Object self, Object payload, Object sideBarView, Object destination) throws Throwable {
        Object o0 = null;
        o0 = "payload";
        api.kotlin.jvm.internal.Intrinsics.f(payload, o0);
        o0 = "sideBarView";
        api.kotlin.jvm.internal.Intrinsics.f(sideBarView, o0);
        ((api.java.lang.Object) self).$init();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).payload = payload;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).sideBarView = sideBarView;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).destination = destination;
        return;
    }

    /** a()Ljava/lang/Integer; */
    public static Object getDestination(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).destination;
        return o0;
    }

    /** b()Lkotlin/jvm/functions/Function1; */
    public static Object getPayload(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).payload;
        return o0;
    }

    /** c()Landroid/view/View; */
    public static Object getSideBarView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).sideBarView;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a.class);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).payload;
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) other).payload;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).sideBarView;
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) other).sideBarView;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).destination;
                    other = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) other).destination;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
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
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).payload;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).sideBarView;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).destination;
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
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).payload;
        o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).sideBarView;
        o2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationDrawerView$a) self).destination;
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
