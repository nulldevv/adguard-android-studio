package androidx.activity;

/** ViewTreeFullyLoadedReporterOwner.kt */
final class ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2 INSTANCE;

    static {
        androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2 item = new androidx.activity.ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2();
        INSTANCE = item;
    }

    public ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2() {
        super(1);
    }

    public final androidx.activity.FullyDrawnReporterOwner invoke(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        int value = androidx.activity.R.id.report_drawn;
        Object object = it.getTag(value);
        boolean flag = object instanceof androidx.activity.FullyDrawnReporterOwner;
        if (!flag) {
            return null;
        }
        androidx.activity.FullyDrawnReporterOwner fullyDrawnReporterOwner = (androidx.activity.FullyDrawnReporterOwner) object;
        return fullyDrawnReporterOwner;
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        androidx.activity.FullyDrawnReporterOwner fullyDrawnReporterOwner = this.invoke(view);
        return fullyDrawnReporterOwner;
    }
}
