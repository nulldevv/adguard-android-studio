package lowered.androidx.navigation;

/** NavDeepLinkBuilder.kt (androidx.navigation.NavDeepLinkBuilder$PermissiveNavigatorProvider) */
public final class NavDeepLinkBuilder$PermissiveNavigatorProvider {
    /** Landroidx/navigation/Navigator; */
    public Object mDestNavigator;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.navigation.NavigatorProvider) self).$init();
        o0 = api.androidx.navigation.NavDeepLinkBuilder$PermissiveNavigatorProvider$mDestNavigator$1.$allocate();
        ((api.androidx.navigation.NavDeepLinkBuilder$PermissiveNavigatorProvider$mDestNavigator$1) o0).$init();
        ((api.androidx.navigation.NavDeepLinkBuilder$PermissiveNavigatorProvider) self).mDestNavigator = o0;
        o0 = api.androidx.navigation.NavGraphNavigator.$allocate();
        ((api.androidx.navigation.NavGraphNavigator) o0).$init(self);
        ((api.androidx.navigation.NavigatorProvider) self).addNavigator(o0);
        return;
    }

    /** getNavigator(Ljava/lang/String;)Landroidx/navigation/Navigator; */
    public static Object getNavigator(Object self, Object name) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(name, o0);
                case 1:
                    try {
                        name = ((api.androidx.navigation.NavigatorProvider) self).getNavigator3(name);
                    } catch (caught.api.java.lang.IllegalStateException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    name = ((api.androidx.navigation.NavDeepLinkBuilder$PermissiveNavigatorProvider) self).mDestNavigator;
                    o0 = "null cannot be cast to non-null type T of androidx.navigation.NavDeepLinkBuilder.PermissiveNavigatorProvider.getNavigator";
                    api.kotlin.jvm.internal.Intrinsics.e(name, o0);
                case 4:
                    return name;
            }
        }
    }
}
