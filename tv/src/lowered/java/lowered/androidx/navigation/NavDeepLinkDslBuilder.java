package lowered.androidx.navigation;

/** NavDeepLinkDslBuilder.kt (androidx.navigation.NavDeepLinkDslBuilder) */
public final class NavDeepLinkDslBuilder {
    public String action;
    /** Landroidx/navigation/NavDeepLink$Builder; */
    public Object builder;
    public String mimeType;
    public String uriPattern;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.navigation.NavDeepLink$Builder.$allocate();
        ((api.androidx.navigation.NavDeepLink$Builder) o0).$init();
        ((api.androidx.navigation.NavDeepLinkDslBuilder) self).builder = o0;
        return;
    }

    /** build$navigation_common_release()Landroidx/navigation/NavDeepLink; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).builder;
                    o1 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).uriPattern;
                    if (o1 != null) { block = 5; continue; }
                case 1:
                    o2 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).action;
                    if (o2 != null) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).mimeType;
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "The NavDeepLink must have an uri, action, and/or mimeType.";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.androidx.navigation.NavDeepLink$Builder) o0).setUriPattern(o1);
                case 7:
                    o1 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).action;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.androidx.navigation.NavDeepLink$Builder) o0).setAction(o1);
                case 9:
                    o1 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).mimeType;
                    if (o1 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.navigation.NavDeepLink$Builder) o0).setMimeType(o1);
                case 11:
                    o0 = ((api.androidx.navigation.NavDeepLink$Builder) o0).build();
                    return o0;
            }
        }
    }

    /** getAction()Ljava/lang/String; */
    public static Object getAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).action;
        return o0;
    }

    /** getMimeType()Ljava/lang/String; */
    public static Object getMimeType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).mimeType;
        return o0;
    }

    /** getUriPattern()Ljava/lang/String; */
    public static Object getUriPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLinkDslBuilder) self).uriPattern;
        return o0;
    }

    /** setAction(Ljava/lang/String;)V */
    public static void setAction(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The NavDeepLink cannot have an empty action.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    ((api.androidx.navigation.NavDeepLinkDslBuilder) self).action = arg1;
                    return;
            }
        }
    }

    /** setMimeType(Ljava/lang/String;)V */
    public static void setMimeType(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDeepLinkDslBuilder) self).mimeType = arg1;
        return;
    }

    /** setUriPattern(Ljava/lang/String;)V */
    public static void setUriPattern(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDeepLinkDslBuilder) self).uriPattern = arg1;
        return;
    }
}
