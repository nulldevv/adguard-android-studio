package androidx.activity;

/** ViewTreeFullyLoadedReporterOwner.kt */
public final class ViewTreeFullyDrawnReporterOwner {
    private ViewTreeFullyDrawnReporterOwner() {}

    public static final androidx.activity.FullyDrawnReporterOwner get(android.view.View view) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$1 item = androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$1.INSTANCE;
        M8.h item2 = M8.k.h((Object) view, (kotlin.jvm.functions.Function1) item);
        androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2 item3 = androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2.INSTANCE;
        M8.h item4 = M8.k.z(item2, (kotlin.jvm.functions.Function1) item3);
        Object object = M8.k.r(item4);
        return (androidx.activity.FullyDrawnReporterOwner) object;
    }

    public static final void set(android.view.View view, androidx.activity.FullyDrawnReporterOwner fullyDrawnReporterOwner) {
        kotlin.jvm.internal.p.g((Object) view, "<this>");
        kotlin.jvm.internal.p.g((Object) fullyDrawnReporterOwner, "fullyDrawnReporterOwner");
        int value = androidx.activity.R.id.report_drawn;
        view.setTag(value, (Object) fullyDrawnReporterOwner);
    }
}
