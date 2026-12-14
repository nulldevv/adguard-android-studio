package o2;

/** SupportSettingsCatalog.kt */
public final class L0$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final o2.L0$d e;

    static {
        o2.L0$d item = new o2.L0$d();
        e = item;
    }

    public L0$d() {
        super(1);
    }

    public final void a(android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) bundle, "$this$$receiver");
        com.adguard.android.management.SupportManager$FeedbackType feedbackType = com.adguard.android.management.SupportManager$FeedbackType.FeatureRequest;
        int value = feedbackType.getCode();
        ((android.os.BaseBundle) bundle).putInt("feedback_type_key", value);
    }

    public Object invoke(Object object) {
        android.os.Bundle bundle = (android.os.Bundle) object;
        this.a(bundle);
        e7.E item = e7.E.a;
        return item;
    }
}
