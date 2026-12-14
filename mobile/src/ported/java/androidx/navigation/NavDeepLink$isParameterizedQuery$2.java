package androidx.navigation;

/** NavDeepLink.kt */
final class NavDeepLink$isParameterizedQuery$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.navigation.NavDeepLink this$0;

    public NavDeepLink$isParameterizedQuery$2(androidx.navigation.NavDeepLink navDeepLink) {
        super(0);
        this.this$0 = navDeepLink;
    }

    public final Boolean invokeTyped() {
        androidx.navigation.NavDeepLink navDeepLink = this.this$0;
        String text = navDeepLink.getUriPattern();
        if (text == null) {
            return Boolean.valueOf(false);
        }
        androidx.navigation.NavDeepLink navDeepLink2 = this.this$0;
        String text2 = navDeepLink2.getUriPattern();
        android.net.Uri uri = android.net.Uri.parse(text2);
        String text3 = uri.getQuery();
        if (text3 == null) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
