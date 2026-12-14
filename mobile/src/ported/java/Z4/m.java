package Z4;

/** NavigationTelemetryTrackingFragment.kt */
public abstract class m extends Z4.k implements com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant {
    public final e7.g j;

    public m() {
        super();
        v3.d item = v3.d.a;
        Z4.m$a item2 = new Z4.m$a((String) null);
        e7.g item3 = e7.h.b((t7.a) item2);
        this.j = item3;
    }

    private final m3.e w() {
        e7.g item = this.j;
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
        m3.e item = this.w();
        com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.e((com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant) this, (androidx.lifecycle.LifecycleOwner) this, item, (J3.k) null, 2, (Object) null);
    }
}
