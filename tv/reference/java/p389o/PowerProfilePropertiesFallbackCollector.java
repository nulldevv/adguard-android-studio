package p389o;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: o.b, reason: use source file name */
/* JADX INFO: compiled from: PowerProfilePropertiesFallbackCollector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000f\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u001a\u0010\u0012\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b¨\u0006\u0013"}, m19802d2 = {"Lo/b;", "Lo/a;", "<init>", "()V", "", "a", "D", "getBatteryCapacity", "()D", "batteryCapacity", "b", "getCpuActive", "cpuActive", "c", "getRadioActive", "radioActive", DateTokenConverter.CONVERTER_KEY, "getWifiActive", "wifiActive", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PowerProfilePropertiesFallbackCollector implements PowerProfilePropertiesCollector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double batteryCapacity = 2000.0d;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final double cpuActive = 100.0d;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final double radioActive = 300.0d;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final double wifiActive = 31.0d;
}
