package androidx.navigation;

/** NavDeepLink.kt */
final class NavDeepLink$fragArgs$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.navigation.NavDeepLink this$0;

    public NavDeepLink$fragArgs$2(androidx.navigation.NavDeepLink navDeepLink) {
        super(0);
        this.this$0 = navDeepLink;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        androidx.navigation.NavDeepLink navDeepLink = this.this$0;
        e7.n item = androidx.navigation.NavDeepLink.access$getFragArgsAndRegex(navDeepLink);
        if (item == null) {
            java.util.ArrayList arrayList = new java.util.ArrayList();
            return arrayList;
        }
        Object object = item.c();
        java.util.List list = (java.util.List) object;
        if (list != null) {
            return list;
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList();
        return arrayList2;
    }
}
