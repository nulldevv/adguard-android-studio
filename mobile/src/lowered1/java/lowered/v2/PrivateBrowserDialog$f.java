package lowered.v2;

/** PrivateBrowserDialog.kt (v2.p$f) */
public final class PrivateBrowserDialog$f {
    /** Landroid/webkit/WebView; */
    public Object view;
    /** Lkotlin/jvm/functions/Function1; */
    public Object handler;
    public String host;

    /** <init>(Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V */
    public static void initialize(Object self, Object view, Object handler, Object host) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "handler";
        api.kotlin.jvm.internal.Intrinsics.g(handler, o0);
        i0 = 0;
        o0 = null;
        ((api.v2.PrivateBrowserDialog) self).$init(o0);
        ((api.v2.PrivateBrowserDialog$f) self).view = view;
        ((api.v2.PrivateBrowserDialog$f) self).handler = handler;
        ((api.v2.PrivateBrowserDialog$f) self).host = host;
        return;
    }

    /** a()Lkotlin/jvm/functions/Function1; */
    public static Object getHandler(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v2.PrivateBrowserDialog$f) self).handler;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getHost(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v2.PrivateBrowserDialog$f) self).host;
        return o0;
    }

    /** c()Landroid/webkit/WebView; */
    public static Object getView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v2.PrivateBrowserDialog$f) self).view;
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
                    i1 = (other instanceof api.v2.PrivateBrowserDialog$f ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.v2.PrivateBrowserDialog$f.class);
                    o1 = ((api.v2.PrivateBrowserDialog$f) self).view;
                    o3 = ((api.v2.PrivateBrowserDialog$f) other).view;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.v2.PrivateBrowserDialog$f) self).handler;
                    o3 = ((api.v2.PrivateBrowserDialog$f) other).handler;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.v2.PrivateBrowserDialog$f) self).host;
                    other = ((api.v2.PrivateBrowserDialog$f) other).host;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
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
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v2.PrivateBrowserDialog$f) self).view;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.v2.PrivateBrowserDialog$f) self).handler;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.v2.PrivateBrowserDialog$f) self).host;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.v2.PrivateBrowserDialog$f) self).view;
        o1 = ((api.v2.PrivateBrowserDialog$f) self).handler;
        o2 = ((api.v2.PrivateBrowserDialog$f) self).host;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "LogIn(view=";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(o0);
        o0 = ", handler=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o0 = ", host=";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o0 = ")";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
