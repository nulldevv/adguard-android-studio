package lowered.androidx.navigation;

/** NavDeepLinkRequest.kt (androidx.navigation.NavDeepLinkRequest$Builder) */
public final class NavDeepLinkRequest$Builder {
    /** Landroidx/navigation/NavDeepLinkRequest$Builder$Companion; */
    public static Object Companion;
    public String action;
    public String mimeType;
    /** Landroid/net/Uri; */
    public Object uri;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.navigation.NavDeepLinkRequest$Builder$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.navigation.NavDeepLinkRequest$Builder$Companion) o0).$init(o1);
        api.androidx.navigation.NavDeepLinkRequest$Builder.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavDeepLinkRequest$Builder) self).$init();
        return;
    }

    /** fromAction(Ljava/lang/String;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object fromAction(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDeepLinkRequest$Builder.Companion;
        arg1 = ((api.androidx.navigation.NavDeepLinkRequest$Builder$Companion) o0).fromAction(arg1);
        return arg1;
    }

    /** fromMimeType(Ljava/lang/String;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object fromMimeType(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDeepLinkRequest$Builder.Companion;
        arg1 = ((api.androidx.navigation.NavDeepLinkRequest$Builder$Companion) o0).fromMimeType(arg1);
        return arg1;
    }

    /** fromUri(Landroid/net/Uri;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object fromUri(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.navigation.NavDeepLinkRequest$Builder.Companion;
        arg1 = ((api.androidx.navigation.NavDeepLinkRequest$Builder$Companion) o0).fromUri(arg1);
        return arg1;
    }

    /** build()Landroidx/navigation/NavDeepLinkRequest; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.androidx.navigation.NavDeepLinkRequest.$allocate();
        o1 = ((api.androidx.navigation.NavDeepLinkRequest$Builder) self).uri;
        o2 = ((api.androidx.navigation.NavDeepLinkRequest$Builder) self).action;
        o3 = ((api.androidx.navigation.NavDeepLinkRequest$Builder) self).mimeType;
        ((api.androidx.navigation.NavDeepLinkRequest) o0).$init(o1, o2, o3);
        return o0;
    }

    /** setAction(Ljava/lang/String;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object setAction(Object self, Object arg1) throws Throwable {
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
                    ((api.androidx.navigation.NavDeepLinkRequest$Builder) self).action = arg1;
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The NavDeepLinkRequest cannot have an empty action.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** setMimeType(Ljava/lang/String;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object setMimeType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mimeType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.N8.Regex$k.$allocate();
                    o1 = "^[-\\w*.]+/[-\\w+*.]+$";
                    ((api.N8.Regex$k) o0).$init(o1);
                    i0 = ((api.N8.Regex$k) o0).e(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.NavDeepLinkRequest$Builder) self).mimeType = arg1;
                    return self;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "The given mimeType ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = " does not match to required \"type/subtype\" format";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** setUri(Landroid/net/Uri;)Landroidx/navigation/NavDeepLinkRequest$Builder; */
    public static Object setUri(Object self, Object uri) throws Throwable {
        Object o0 = null;
        o0 = "uri";
        api.kotlin.jvm.internal.Intrinsics.g(uri, o0);
        ((api.androidx.navigation.NavDeepLinkRequest$Builder) self).uri = uri;
        return self;
    }
}
