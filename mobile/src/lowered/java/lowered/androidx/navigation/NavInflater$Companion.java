package lowered.androidx.navigation;

/** androidx.navigation.NavInflater$Companion */
public final class NavInflater$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavInflater$Companion) self).$init();
        return;
    }

    /** checkNavType$navigation_runtime_release(Landroid/util/TypedValue;Landroidx/navigation/NavType;Landroidx/navigation/NavType;Ljava/lang/String;Ljava/lang/String;)Landroidx/navigation/NavType; */
    public static Object checkNavType$navigation_runtime_release(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "value";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "expectedNavType";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "foundType";
                    api.kotlin.jvm.internal.p.g(arg5, o0);
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    if (arg2 != arg3) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = api.org.xmlpull.v1.XmlPullParserException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Type is ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    arg4 = " but found ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    ((api.java.lang.StringBuilder) arg3).append(arg5);
                    arg4 = ": ";
                    ((api.java.lang.StringBuilder) arg3).append(arg4);
                    iA1 = ((api.android.util.TypedValue) arg1).data;
                    ((api.java.lang.StringBuilder) arg3).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.org.xmlpull.v1.XmlPullParserException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 4:
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    arg2 = arg3;
                case 6:
                    return arg2;
            }
        }
    }
}
