package lowered.androidx.navigation;

/** NavigatorProvider.kt (androidx.navigation.NavigatorProvider$Companion) */
public final class NavigatorProvider$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.navigation.NavigatorProvider$Companion) self).$init();
        return;
    }

    /** getNameForNavigator$navigation_common_release(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object getNameForNavigator(Object self, Object navigatorClass) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "navigatorClass";
                    api.kotlin.jvm.internal.Intrinsics.f(navigatorClass, o0);
                    o0 = api.androidx.navigation.NavigatorProvider.access$getAnnotationNames$cp();
                    o0 = ((api.java.util.Map) o0).get(navigatorClass);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    o0 = api.androidx.navigation.Navigator$Name.class;
                    o0 = ((api.java.lang.Class) navigatorClass).getAnnotation(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.navigation.Navigator$Name.class);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.navigation.Navigator$Name) o0).getValue();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    i1 = ((api.androidx.navigation.NavigatorProvider$Companion) self).validateName(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = api.androidx.navigation.NavigatorProvider.access$getAnnotationNames$cp();
                    ((api.java.util.Map) o1).put(navigatorClass, o0);
                    block = 7; continue;
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No @Navigator.Name annotation found for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    navigatorClass = ((api.java.lang.Class) navigatorClass).getSimpleName();
                    ((api.java.lang.StringBuilder) o0).append(navigatorClass);
                    navigatorClass = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    navigatorClass = ((api.java.lang.Object) navigatorClass).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(navigatorClass);
                    throw (Throwable) o0;
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    return o0;
            }
        }
    }

    /** validateName$navigation_common_release(Ljava/lang/String;)Z */
    public static int validateName(Object self, Object name) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (name == null) { block = 3; continue; }
                case 1:
                    iA1 = ((api.java.lang.CharSequence) name).length();
                    if (iA1 <= 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    name = null;
                case 4:
                    return iA1;
            }
        }
    }
}
