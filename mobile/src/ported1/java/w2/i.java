package w2;

/** RelatedToLicenseExtensions.kt */
public final class i {
    private i() {}

    public static final void a(w2.d item, android.app.Activity activity, String text, String text2, String text3, M5.a item2, z.e item3, android.view.View view, t7.a item4, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        kotlin.jvm.internal.p.g((Object) text, "licenseUrl");
        kotlin.jvm.internal.p.g((Object) text2, "adBlockerUrl");
        kotlin.jvm.internal.p.g((Object) text3, "activateLicenseUrl");
        kotlin.jvm.internal.p.g((Object) item2, "telemetry");
        kotlin.jvm.internal.p.g((Object) item3, "refPage");
        kotlin.jvm.internal.p.g((Object) view, "sourceView");
        kotlin.jvm.internal.p.g((Object) item4, "onOpenBrowser");
        kotlin.jvm.internal.p.g((Object) function1, "onActivateLicense");
        w2.i$a item5 = new w2.i$a(item2, item3, item4, activity, text3, text, function1, text2);
        C4.i.b(activity, "Already purchased dialog", (y4.f) null, view, (kotlin.jvm.functions.Function1) item5, 4, (Object) null);
    }

    public static final void b(w2.d item, android.app.Activity activity, z.e refPage, t7.a onCheckLicenseState) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        kotlin.jvm.internal.p.g((Object) refPage, "refPage");
        kotlin.jvm.internal.p.g((Object) onCheckLicenseState, "onCheckLicenseState");
        w2.i$b item2 = new w2.i$b(onCheckLicenseState, activity, refPage);
        C4.i.b(activity, "Check license dialog", (y4.f) null, (android.view.View) null, (kotlin.jvm.functions.Function1) item2, 4, (Object) null);
    }
}
