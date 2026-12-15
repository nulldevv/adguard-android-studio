package lowered.c4;

/** MarketRedirectFallback.kt (c4.d$a) */
public final class MarketRedirectFallback$a {
    public String url;
    /** Landroid/view/View; */
    public Object rootView;
    public boolean noHistory;

    /** a()Z */
    public static int getNoHistory(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.c4.MarketRedirectFallback$a) self).noHistory;
        return i0;
    }

    /** b()Landroid/view/View; */
    public static Object getRootView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c4.MarketRedirectFallback$a) self).rootView;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object getUrl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.c4.MarketRedirectFallback$a) self).url;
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
                    i1 = (other instanceof api.c4.MarketRedirectFallback$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.c4.MarketRedirectFallback$a.class);
                    o1 = ((api.c4.MarketRedirectFallback$a) self).url;
                    o3 = ((api.c4.MarketRedirectFallback$a) other).url;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.c4.MarketRedirectFallback$a) self).rootView;
                    o3 = ((api.c4.MarketRedirectFallback$a) other).rootView;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.c4.MarketRedirectFallback$a) self).noHistory;
                    iA1 = ((api.c4.MarketRedirectFallback$a) other).noHistory;
                    if (i1 == iA1) { block = 10; continue; }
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
                    o0 = ((api.c4.MarketRedirectFallback$a) self).url;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.c4.MarketRedirectFallback$a) self).rootView;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.c4.MarketRedirectFallback$a) self).noHistory;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0;
        o0 = ((api.c4.MarketRedirectFallback$a) self).url;
        o1 = ((api.c4.MarketRedirectFallback$a) self).rootView;
        i2 = ((api.c4.MarketRedirectFallback$a) self).noHistory;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "CustomTab(url=";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ", rootView=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o0 = ", noHistory=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$3(i2);
        o0 = ")";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
