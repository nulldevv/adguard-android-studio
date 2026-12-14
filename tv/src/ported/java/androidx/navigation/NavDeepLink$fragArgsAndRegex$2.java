package androidx.navigation;

/** NavDeepLink.kt */
final class NavDeepLink$fragArgsAndRegex$2 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.navigation.NavDeepLink this$0;

    public NavDeepLink$fragArgsAndRegex$2(androidx.navigation.NavDeepLink navDeepLink) {
        super(0);
        this.this$0 = navDeepLink;
    }

    public Object invoke() {
        m6.n item = this.invokeTyped();
        return item;
    }

    public final m6.n invokeTyped() {
        androidx.navigation.NavDeepLink navDeepLink = this.this$0;
        return androidx.navigation.NavDeepLink.access$parseFragment(navDeepLink);
    }
}
