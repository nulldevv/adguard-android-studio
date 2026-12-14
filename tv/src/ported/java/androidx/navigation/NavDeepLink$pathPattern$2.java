package androidx.navigation;

/** NavDeepLink.kt */
final class NavDeepLink$pathPattern$2 extends kotlin.jvm.internal.r implements B6.a {
    final androidx.navigation.NavDeepLink this$0;

    public NavDeepLink$pathPattern$2(androidx.navigation.NavDeepLink navDeepLink) {
        super(0);
        this.this$0 = navDeepLink;
    }

    public Object invoke() {
        java.util.regex.Pattern pattern = this.invokeTyped();
        return pattern;
    }

    public final java.util.regex.Pattern invokeTyped() {
        androidx.navigation.NavDeepLink navDeepLink = this.this$0;
        String text = androidx.navigation.NavDeepLink.access$getPathRegex$p(navDeepLink);
        if (text == null) {
            return null;
        }
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(text, 2);
        return pattern;
    }
}
