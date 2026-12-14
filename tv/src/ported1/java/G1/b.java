package G1;
import m6.E;
import e.g;
import G3.d;
import G3.c;
import G1.a;

/** RelatedToTvLicenseExtensions.kt */
public final class b {
    private b() {}

    public static final c a(a item, android.app.Activity activity, androidx.lifecycle.Lifecycle lifecycle, android.view.View sourceView) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        kotlin.jvm.internal.p.f((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.f((Object) sourceView, "sourceView");
        int value = g.h;
        return d.d("Already purchased key", activity, lifecycle, value, 0, (android.os.Bundle) null, sourceView, 48, (Object) null);
    }

    public static final c b(a item, android.app.Activity activity, androidx.lifecycle.Lifecycle lifecycle, android.view.View sourceView) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        kotlin.jvm.internal.p.f((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.f((Object) sourceView, "sourceView");
        int value = g.o;
        return d.d("License key", activity, lifecycle, value, 0, (android.os.Bundle) null, sourceView, 48, (Object) null);
    }

    public static final c c(a item, android.app.Activity activity, androidx.lifecycle.Lifecycle lifecycle, android.view.View sourceView) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        kotlin.jvm.internal.p.f((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.f((Object) sourceView, "sourceView");
        int value = g.r;
        android.os.Bundle bundle = new android.os.Bundle();
        P1.b item2 = P1.b.All;
        bundle.putSerializable("STRATEGY_KEY", (java.io.Serializable) item2);
        E item3 = E.a;
        return d.d("Log in", activity, lifecycle, value, 0, bundle, sourceView, 16, (Object) null);
    }

    public static final c d(a item, android.app.Activity activity, androidx.lifecycle.Lifecycle lifecycle, android.view.View sourceView) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        kotlin.jvm.internal.p.f((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.f((Object) sourceView, "sourceView");
        int value = g.q;
        return d.d("TV purchase dialog", activity, lifecycle, value, 0, (android.os.Bundle) null, sourceView, 48, (Object) null);
    }

    public static final c e(a item, android.app.Activity activity, androidx.lifecycle.Lifecycle lifecycle, android.view.View sourceView) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        kotlin.jvm.internal.p.f((Object) lifecycle, "lifecycle");
        kotlin.jvm.internal.p.f((Object) sourceView, "sourceView");
        int value = g.t;
        return d.d("TV renew dialog", activity, lifecycle, value, 0, (android.os.Bundle) null, sourceView, 48, (Object) null);
    }
}
