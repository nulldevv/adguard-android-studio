package p377j6;

import java.util.concurrent.atomic.AtomicReference;
import p410m6.MonitoringClient;
import p410m6.MonitoringKeysetInfo;

/* JADX INFO: renamed from: j6.g, reason: use source file name */
/* JADX INFO: compiled from: MutableMonitoringRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MutableMonitoringRegistry {

    /* JADX INFO: renamed from: b */
    public static final MutableMonitoringRegistry f36056b = new MutableMonitoringRegistry();

    /* JADX INFO: renamed from: c */
    public static final b f36057c = new b();

    /* JADX INFO: renamed from: a */
    public final AtomicReference<MonitoringClient> f36058a = new AtomicReference<>();

    /* JADX INFO: renamed from: j6.g$b */
    /* JADX INFO: compiled from: MutableMonitoringRegistry.java */
    public static class b implements MonitoringClient {
        public b() {
        }

        @Override // p410m6.MonitoringClient
        /* JADX INFO: renamed from: a */
        public MonitoringClient.a mo33090a(MonitoringKeysetInfo monitoringKeysetInfo, String str, String str2) {
            return MonitoringUtil.f36054a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static MutableMonitoringRegistry m33088b() {
        return f36056b;
    }

    /* JADX INFO: renamed from: a */
    public MonitoringClient m33089a() {
        MonitoringClient monitoringClient = this.f36058a.get();
        return monitoringClient == null ? f36057c : monitoringClient;
    }
}
