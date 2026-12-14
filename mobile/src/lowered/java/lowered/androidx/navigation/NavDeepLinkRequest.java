package lowered.androidx.navigation;

/** androidx.navigation.NavDeepLinkRequest */
public final class NavDeepLinkRequest {
    public String action;
    public String mimeType;
    /** Landroid/net/Uri; */
    public Object uri;

    /** <init>(Landroid/content/Intent;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "intent";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.android.content.Intent) arg1).getData();
        o1 = ((api.android.content.Intent) arg1).getAction();
        arg1 = ((api.android.content.Intent) arg1).getType();
        ((api.androidx.navigation.NavDeepLinkRequest) self).$init(o0, o1, arg1);
        return;
    }

    /** <init>(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.navigation.NavDeepLinkRequest) self).uri = arg1;
        ((api.androidx.navigation.NavDeepLinkRequest) self).action = arg2;
        ((api.androidx.navigation.NavDeepLinkRequest) self).mimeType = arg3;
        return;
    }

    /** getAction()Ljava/lang/String; */
    public static Object getAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLinkRequest) self).action;
        return o0;
    }

    /** getMimeType()Ljava/lang/String; */
    public static Object getMimeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLinkRequest) self).mimeType;
        return o0;
    }

    /** getUri()Landroid/net/Uri; */
    public static Object getUri(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLinkRequest) self).uri;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "NavDeepLinkRequest";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "{";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDeepLinkRequest) self).getUri();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = " uri=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDeepLinkRequest) self).getUri();
                    o1 = api.java.lang.String.valueOf(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 2:
                    o1 = ((api.androidx.navigation.NavDeepLinkRequest) self).getAction();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = " action=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDeepLinkRequest) self).getAction();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 4:
                    o1 = ((api.androidx.navigation.NavDeepLinkRequest) self).getMimeType();
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = " mimetype=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.NavDeepLinkRequest) self).getMimeType();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 6:
                    o1 = " }";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    return o0;
            }
        }
    }
}
