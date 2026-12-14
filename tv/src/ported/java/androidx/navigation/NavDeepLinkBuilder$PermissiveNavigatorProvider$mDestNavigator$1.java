package androidx.navigation;

/** NavDeepLinkBuilder.kt */
public final class NavDeepLinkBuilder$PermissiveNavigatorProvider$mDestNavigator$1 extends androidx.navigation.Navigator {
    public NavDeepLinkBuilder$PermissiveNavigatorProvider$mDestNavigator$1() {
        super();
    }

    public androidx.navigation.NavDestination createDestination() {
        return new androidx.navigation.NavDestination("permissive");
    }

    public androidx.navigation.NavDestination navigate(androidx.navigation.NavDestination destination, android.os.Bundle bundle, androidx.navigation.NavOptions navOptions, androidx.navigation.Navigator$Extras extras) {
        kotlin.jvm.internal.p.f((Object) destination, "destination");
        IllegalStateException illegalStateException = new IllegalStateException("navigate is not supported");
        throw illegalStateException;
    }

    public boolean popBackStack() {
        IllegalStateException illegalStateException = new IllegalStateException("popBackStack is not supported");
        throw illegalStateException;
    }
}
