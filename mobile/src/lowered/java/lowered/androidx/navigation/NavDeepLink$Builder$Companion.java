package lowered.androidx.navigation;

/** NavDeepLink.kt (androidx.navigation.NavDeepLink$Builder$Companion) */
public final class NavDeepLink$Builder$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDeepLink$Builder$Companion) self).$init();
        return;
    }

    /** fromAction(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object fromAction(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.navigation.NavDeepLink$Builder.$allocate();
                    ((api.androidx.navigation.NavDeepLink$Builder) o0).$init();
                    ((api.androidx.navigation.NavDeepLink$Builder) o0).setAction(arg1);
                    return o0;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The NavDeepLink cannot have an empty action.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** fromMimeType(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object fromMimeType(Object self, Object mimeType) throws Throwable {
        Object o0 = null;
        o0 = "mimeType";
        api.kotlin.jvm.internal.Intrinsics.g(mimeType, o0);
        o0 = api.androidx.navigation.NavDeepLink$Builder.$allocate();
        ((api.androidx.navigation.NavDeepLink$Builder) o0).$init();
        ((api.androidx.navigation.NavDeepLink$Builder) o0).setMimeType(mimeType);
        return o0;
    }

    /** fromUriPattern(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder; */
    public static Object fromUriPattern(Object self, Object uriPattern) throws Throwable {
        Object o0 = null;
        o0 = "uriPattern";
        api.kotlin.jvm.internal.Intrinsics.g(uriPattern, o0);
        o0 = api.androidx.navigation.NavDeepLink$Builder.$allocate();
        ((api.androidx.navigation.NavDeepLink$Builder) o0).$init();
        ((api.androidx.navigation.NavDeepLink$Builder) o0).setUriPattern(uriPattern);
        return o0;
    }
}
