package lowered.w3;

/** w3.m$b */
public final class m$b {
    /** Lw3/m; */
    public Object a;

    /** <init>(Lw3/m;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.w3.m$b) self).a = arg1;
        ((api.android.net.ConnectivityManager$NetworkCallback) self).$init();
        return;
    }

    /** onLinkPropertiesChanged(Landroid/net/Network;Landroid/net/LinkProperties;)V */
    public static void onLinkPropertiesChanged(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "network";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "linkProperties";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.android.net.ConnectivityManager$NetworkCallback) self).$parent$onLinkPropertiesChanged(arg1, arg2);
                    o0 = ((api.w3.m$b) self).a;
                    arg2 = api.w3.m.d(o0, arg2);
                    arg1 = api.w3.m.b(o0, arg1, arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.w3.m$b) self).a;
                    api.w3.m.c(arg2, arg1);
                case 2:
                    return;
            }
        }
    }

    /** onLost(Landroid/net/Network;)V */
    public static void onLost(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "network";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    ((api.android.net.ConnectivityManager$NetworkCallback) self).$parent$onLost(arg1);
                    o0 = ((api.w3.m$b) self).a;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.w3.m.b(o0, arg1, o1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.w3.m$b) self).a;
                    api.w3.m.c(o0, arg1);
                case 2:
                    return;
            }
        }
    }
}
