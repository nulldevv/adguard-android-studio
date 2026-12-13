package p342j2;

import ch.qos.logback.core.joran.action.Action;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: j2.a, reason: use source file name */
/* JADX INFO: compiled from: BundleKey.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m19802d2 = {"Lj2/a;", "", "", Action.KEY_ATTRIBUTE, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getKey", "()Ljava/lang/String;", "IsCoreFunctionalityWorking", "IntegrationEnabled", "IntegrationSyncLastTime", "PackageName", "ProxyPort", "ProxyUsername", "ProxyPassword", "WorkState", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum BundleKey {
    IsCoreFunctionalityWorking("is_core_functionality_working"),
    IntegrationEnabled("integration_enabled"),
    IntegrationSyncLastTime("integration_sync_last_time"),
    PackageName("package_name"),
    ProxyPort("proxy_port"),
    ProxyUsername("proxy_username"),
    ProxyPassword("proxy_password"),
    WorkState("work_state");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    private final String key;

    BundleKey(String str) {
        this.key = str;
    }

    public static EnumEntries<BundleKey> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }
}
