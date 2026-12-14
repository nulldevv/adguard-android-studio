package P1;

/** BackButtonTelemetryTrackingFragment.kt */
public abstract class j extends com.adguard.android.ui.fragment.a implements com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant {
    public final e7.g l;

    public j() {
        super();
        v3.d item = v3.d.a;
        P1.j$a item2 = new P1.j$a((String) null);
        e7.g item3 = e7.h.b((t7.a) item2);
        this.l = item3;
    }

    private final m3.e A() {
        e7.g item = this.l;
        Object object = item.getValue();
        return (m3.e) object;
    }

    public void b(androidx.lifecycle.LifecycleOwner lifecycleOwner, m3.e item, J3.k item2) {
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.d((com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant) this, lifecycleOwner, item, item2);
    }

    public J3.k c() {
        return com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.a((com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant) this);
    }

    public void i(M5.a item, J3.k item2) {
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.b((com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant) this, item, item2);
    }

    public void onViewCreated(android.view.View view, android.os.Bundle bundle) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        super.onViewCreated(view, bundle);
        m3.e item = this.A();
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.e((com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant) this, (androidx.lifecycle.LifecycleOwner) this, item, (J3.k) null, 2, (Object) null);
    }
}
