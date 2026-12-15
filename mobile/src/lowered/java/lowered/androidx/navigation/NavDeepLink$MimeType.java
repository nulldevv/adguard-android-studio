package lowered.androidx.navigation;

/** NavDeepLink.kt (androidx.navigation.NavDeepLink$MimeType) */
public final class NavDeepLink$MimeType {
    public String subType;
    public String type;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object mimeType) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "mimeType";
                    api.kotlin.jvm.internal.Intrinsics.g(mimeType, o0);
                    ((api.java.lang.Object) self).$init();
                    o0 = api.N8.Regex$k.$allocate();
                    o1 = "/";
                    ((api.N8.Regex$k) o0).$init(o1);
                    i1 = 0;
                    o1 = null;
                    mimeType = ((api.N8.Regex$k) o0).i(mimeType, i1);
                    i0 = ((api.java.util.List) mimeType).isEmpty();
                    i2 = 1;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.util.List) mimeType).size();
                    o0 = ((api.java.util.List) mimeType).listIterator(i0);
                case 2:
                    i3 = ((api.java.util.ListIterator) o0).hasPrevious();
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    o3 = ((api.java.util.ListIterator) o0).previous();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    i0 = ((api.java.util.ListIterator) o0).nextIndex();
                    i0 = i0 + i2;
                    mimeType = api.f7.q.U0(mimeType, i0);
                    block = 7; continue;
                case 6:
                    mimeType = api.f7.q.m();
                case 7:
                    o0 = ((api.java.util.List) mimeType).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.androidx.navigation.NavDeepLink$MimeType) self).type = o0;
                    mimeType = ((api.java.util.List) mimeType).get(i2);
                    mimeType = bridge.Runtime.cast(mimeType, api.java.lang.String.class);
                    ((api.androidx.navigation.NavDeepLink$MimeType) self).subType = mimeType;
                    return;
            }
        }
    }

    /** compareTo(Landroidx/navigation/NavDeepLink$MimeType;)I */
    public static int compareTo(Object self, Object other) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "other";
                    api.kotlin.jvm.internal.Intrinsics.g(other, o0);
                    o0 = ((api.androidx.navigation.NavDeepLink$MimeType) self).type;
                    o1 = ((api.androidx.navigation.NavDeepLink$MimeType) other).type;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.androidx.navigation.NavDeepLink$MimeType) self).subType;
                    other = ((api.androidx.navigation.NavDeepLink$MimeType) other).subType;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    i0 = i0 + 1;
                case 5:
                    return i0;
            }
        }
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.NavDeepLink$MimeType.class);
        iA1 = ((api.androidx.navigation.NavDeepLink$MimeType) self).compareTo(arg1);
        return iA1;
    }

    /** getSubType()Ljava/lang/String; */
    public static Object getSubType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink$MimeType) self).subType;
        return o0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.navigation.NavDeepLink$MimeType) self).type;
        return o0;
    }

    /** setSubType(Ljava/lang/String;)V */
    public static void setSubType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.androidx.navigation.NavDeepLink$MimeType) self).subType = arg1;
        return;
    }

    /** setType(Ljava/lang/String;)V */
    public static void setType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.androidx.navigation.NavDeepLink$MimeType) self).type = arg1;
        return;
    }
}
