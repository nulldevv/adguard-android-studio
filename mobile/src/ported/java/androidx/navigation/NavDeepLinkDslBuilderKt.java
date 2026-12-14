package androidx.navigation;

/** NavDeepLinkDslBuilder.kt */
public final class NavDeepLinkDslBuilderKt {
    private NavDeepLinkDslBuilderKt() {}

    public static final androidx.navigation.NavDeepLink navDeepLink(kotlin.jvm.functions.Function1 deepLinkBuilder) {
        kotlin.jvm.internal.p.g((Object) deepLinkBuilder, "deepLinkBuilder");
        androidx.navigation.NavDeepLinkDslBuilder navDeepLinkDslBuilder = new androidx.navigation.NavDeepLinkDslBuilder();
        deepLinkBuilder.invoke((Object) navDeepLinkDslBuilder);
        return navDeepLinkDslBuilder.build$navigation_common_release();
    }
}
