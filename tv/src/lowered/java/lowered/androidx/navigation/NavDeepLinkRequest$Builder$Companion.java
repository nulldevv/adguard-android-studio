package lowered.androidx.navigation;

/** NavDeepLinkRequest.kt (androidx.navigation.NavDeepLinkRequest$Builder$Companion) */
public final class NavDeepLinkRequest$Builder$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDeepLinkRequest$Builder$Companion) self).$init();
        return;
    }

    /** fromAction(Ljava/lang/String;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object fromAction(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "action";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.navigation.NavDeepLinkRequest$Builder.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.navigation.NavDeepLinkRequest$Builder) o0).$init(o1);
                    ((api.androidx.navigation.NavDeepLinkRequest$Builder) o0).setAction(arg1);
                    return o0;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The NavDeepLinkRequest cannot have an empty action.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** fromMimeType(Ljava/lang/String;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object fromMimeType(Object self, Object mimeType) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "mimeType";
        api.kotlin.jvm.internal.Intrinsics.f(mimeType, o0);
        o0 = api.androidx.navigation.NavDeepLinkRequest$Builder.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLinkRequest$Builder) o0).$init(o1);
        ((api.androidx.navigation.NavDeepLinkRequest$Builder) o0).setMimeType(mimeType);
        return o0;
    }

    /** fromUri(Landroid/net/Uri;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object fromUri(Object self, Object uri) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.f(uri, o0);
        o0 = api.androidx.navigation.NavDeepLinkRequest$Builder.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLinkRequest$Builder) o0).$init(o1);
        ((api.androidx.navigation.NavDeepLinkRequest$Builder) o0).setUri(uri);
        return o0;
    }
}
