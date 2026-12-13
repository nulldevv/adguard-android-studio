package p305f5;

import java.util.concurrent.atomic.AtomicReference;
import p335i5.MonitoringClient;
import p335i5.MonitoringKeysetInfo;

/* JADX INFO: renamed from: f5.g, reason: use source file name */
/* JADX INFO: compiled from: MutableMonitoringRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MutableMonitoringRegistry {

    /* JADX INFO: renamed from: b */
    public static final MutableMonitoringRegistry f13184b = new MutableMonitoringRegistry();

    /* JADX INFO: renamed from: c */
    public static final b f13185c = new b();

    /* JADX INFO: renamed from: a */
    public final AtomicReference<MonitoringClient> f13186a = new AtomicReference<>();

    /* JADX INFO: renamed from: f5.g$b */
    /* JADX INFO: compiled from: MutableMonitoringRegistry.java */
    public static class b implements MonitoringClient {
        public b() {
        }

        @Override // p335i5.MonitoringClient
        /* JADX INFO: renamed from: a */
        public MonitoringClient.a mo14860a(MonitoringKeysetInfo monitoringKeysetInfo, String str, String str2) {
            return MonitoringUtil.f13182a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static MutableMonitoringRegistry m14858b() {
        return f13184b;
    }

    /* JADX INFO: renamed from: a */
    public MonitoringClient m14859a() {
        MonitoringClient monitoringClient = this.f13186a.get();
        return monitoringClient == null ? f13185c : monitoringClient;
    }
}
