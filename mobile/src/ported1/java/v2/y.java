package v2;
import z.e;
import x3.c;
import v2.x;
import J3.k;
import I2.Q;

/** RelatedToPrivateBrowserOnboardingExtensions.kt */
public final class y {
    private y() {}

    public static final void a(x item, android.app.Activity activity, Q vm, e currentPage) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) vm, "vm");
        kotlin.jvm.internal.p.g((Object) currentPage, "currentPage");
        if (activity != null) {
            vm.d();
            g5.k item2 = g5.k.a;
            android.os.Bundle bundle = new android.os.Bundle();
            android.os.Bundle bundle2 = c.i(bundle, (k) currentPage);
            Class type = com.adguard.android.ui.activity.PrivateBrowserActivity.class;
            g5.k.x(item2, (android.content.Context) activity, type, bundle2, (android.content.Intent) null, (android.net.Uri) null, 0x80000, 24, (Object) null);
            activity.finish();
            return;
        }
    }
}
