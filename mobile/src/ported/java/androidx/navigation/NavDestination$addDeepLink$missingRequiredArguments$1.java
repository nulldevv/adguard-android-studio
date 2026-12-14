package androidx.navigation;

/** NavDestination.kt */
final class NavDestination$addDeepLink$missingRequiredArguments$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.navigation.NavDeepLink $navDeepLink;

    public NavDestination$addDeepLink$missingRequiredArguments$1(androidx.navigation.NavDeepLink navDeepLink) {
        super(1);
        this.$navDeepLink = navDeepLink;
    }

    public final Boolean invoke(String key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        androidx.navigation.NavDeepLink navDeepLink = this.$navDeepLink;
        java.util.List list = navDeepLink.getArgumentsNames$navigation_common_release();
        boolean flag = list.contains((Object) key);
        boolean flag2 = (flag ^ true);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
