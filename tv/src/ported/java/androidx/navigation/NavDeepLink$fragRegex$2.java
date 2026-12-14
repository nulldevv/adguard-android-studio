package androidx.navigation;

/** NavDeepLink.kt */
final class NavDeepLink$fragRegex$2 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.navigation.NavDeepLink this$0;

    public NavDeepLink$fragRegex$2(androidx.navigation.NavDeepLink navDeepLink) {
        super(0);
        this.this$0 = navDeepLink;
    }

    public Object invoke() {
        String text = this.invokeTyped();
        return text;
    }

    public final String invokeTyped() {
        androidx.navigation.NavDeepLink navDeepLink = this.this$0;
        m6.n item = androidx.navigation.NavDeepLink.access$getFragArgsAndRegex(navDeepLink);
        if (item == null) {
            return null;
        }
        Object object = item.d();
        String text = (String) object;
        return text;
    }
}
