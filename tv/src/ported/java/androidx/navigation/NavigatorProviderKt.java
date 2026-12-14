package androidx.navigation;

/** NavigatorProvider.kt */
public final class NavigatorProviderKt {
    private NavigatorProviderKt() {}

    public static final androidx.navigation.Navigator get(androidx.navigation.NavigatorProvider navigatorProvider, String name) {
        kotlin.jvm.internal.p.f((Object) navigatorProvider, "<this>");
        kotlin.jvm.internal.p.f((Object) name, "name");
        return navigatorProvider.getNavigator(name);
    }

    public static final androidx.navigation.Navigator get(androidx.navigation.NavigatorProvider navigatorProvider, kotlin.reflect.KClass clazz) {
        kotlin.jvm.internal.p.f((Object) navigatorProvider, "<this>");
        kotlin.jvm.internal.p.f((Object) clazz, "clazz");
        Class type = A6.a.b(clazz);
        return navigatorProvider.getNavigator(type);
    }

    public static final void plusAssign(androidx.navigation.NavigatorProvider navigatorProvider, androidx.navigation.Navigator navigator) {
        kotlin.jvm.internal.p.f((Object) navigatorProvider, "<this>");
        kotlin.jvm.internal.p.f((Object) navigator, "navigator");
        navigatorProvider.addNavigator(navigator);
    }

    public static final androidx.navigation.Navigator set(androidx.navigation.NavigatorProvider navigatorProvider, String name, androidx.navigation.Navigator navigator) {
        kotlin.jvm.internal.p.f((Object) navigatorProvider, "<this>");
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) navigator, "navigator");
        return navigatorProvider.addNavigator(name, navigator);
    }
}
