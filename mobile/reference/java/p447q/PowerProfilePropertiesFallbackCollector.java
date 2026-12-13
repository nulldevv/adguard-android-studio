package p447q;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: q.b, reason: use source file name */
/* JADX INFO: compiled from: PowerProfilePropertiesFallbackCollector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\n\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\t\u0010\u0007R\u001a\u0010\r\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\u000f"}, m34209d2 = {"Lq/b;", "Lq/a;", "<init>", "()V", "", "a", "D", "()D", "batteryCapacity", "b", "cpuActive", "c", DateTokenConverter.CONVERTER_KEY, "radioActive", "wifiActive", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PowerProfilePropertiesFallbackCollector implements PowerProfilePropertiesCollector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double batteryCapacity = 2000.0d;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final double cpuActive = 100.0d;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final double radioActive = 300.0d;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final double wifiActive = 31.0d;

    @Override // p447q.PowerProfilePropertiesCollector
    /* JADX INFO: renamed from: a, reason: from getter */
    public double getBatteryCapacity() {
        return this.batteryCapacity;
    }

    @Override // p447q.PowerProfilePropertiesCollector
    /* JADX INFO: renamed from: b, reason: from getter */
    public double getCpuActive() {
        return this.cpuActive;
    }

    @Override // p447q.PowerProfilePropertiesCollector
    /* JADX INFO: renamed from: c, reason: from getter */
    public double getWifiActive() {
        return this.wifiActive;
    }

    @Override // p447q.PowerProfilePropertiesCollector
    /* JADX INFO: renamed from: d, reason: from getter */
    public double getRadioActive() {
        return this.radioActive;
    }
}
