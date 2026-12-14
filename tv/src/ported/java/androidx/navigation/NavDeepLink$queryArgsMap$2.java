package androidx.navigation;

/** NavDeepLink.kt */
final class NavDeepLink$queryArgsMap$2 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.navigation.NavDeepLink this$0;

    public NavDeepLink$queryArgsMap$2(androidx.navigation.NavDeepLink navDeepLink) {
        super(0);
        this.this$0 = navDeepLink;
    }

    public Object invoke() {
        java.util.Map map = this.invokeTyped();
        return map;
    }

    public final java.util.Map invokeTyped() {
        androidx.navigation.NavDeepLink navDeepLink = this.this$0;
        return androidx.navigation.NavDeepLink.access$parseQuery(navDeepLink);
    }
}
