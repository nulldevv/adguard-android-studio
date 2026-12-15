package lowered.androidx.navigation;

/** NavDeepLink.kt (androidx.navigation.NavDeepLink$Builder) */
public final class NavDeepLink$Builder {
    /** Landroidx/navigation/NavDeepLink$Builder$Companion; */
    public static Object Companion;
    public String action;
    public String mimeType;
    public String uriPattern;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavDeepLink$Builder$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLink$Builder$Companion) o0).$init(o1);
        api.androidx.navigation.NavDeepLink$Builder.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** fromAction(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object fromAction(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDeepLink$Builder.Companion;
        arg1 = ((api.androidx.navigation.NavDeepLink$Builder$Companion) o0).fromAction(arg1);
        return arg1;
    }

    /** fromMimeType(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object fromMimeType(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDeepLink$Builder.Companion;
        arg1 = ((api.androidx.navigation.NavDeepLink$Builder$Companion) o0).fromMimeType(arg1);
        return arg1;
    }

    /** fromUriPattern(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object fromUriPattern(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDeepLink$Builder.Companion;
        arg1 = ((api.androidx.navigation.NavDeepLink$Builder$Companion) o0).fromUriPattern(arg1);
        return arg1;
    }

    /** build()Landroidx/navigation/NavDeepLink; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.navigation.NavDeepLink.$allocate();
        o1 = ((api.androidx.navigation.NavDeepLink$Builder) self).uriPattern;
        o2 = ((api.androidx.navigation.NavDeepLink$Builder) self).action;
        o3 = ((api.androidx.navigation.NavDeepLink$Builder) self).mimeType;
        ((api.androidx.navigation.NavDeepLink) o0).$init(o1, o2, o3);
        return o0;
    }

    /** setAction(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object setAction(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavDeepLink$Builder) self).action = arg1;
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The NavDeepLink cannot have an empty action.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setMimeType(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object setMimeType(Object self, Object mimeType) throws Throwable {
        Object o0 = null;
        o0 = "mimeType";
        api.kotlin.jvm.internal.Intrinsics.f(mimeType, o0);
        ((api.androidx.navigation.NavDeepLink$Builder) self).mimeType = mimeType;
        return self;
    }

    /** setUriPattern(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object setUriPattern(Object self, Object uriPattern) throws Throwable {
        Object o0 = null;
        o0 = "uriPattern";
        api.kotlin.jvm.internal.Intrinsics.f(uriPattern, o0);
        ((api.androidx.navigation.NavDeepLink$Builder) self).uriPattern = uriPattern;
        return self;
    }
}
