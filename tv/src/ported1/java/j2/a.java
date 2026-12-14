package j2;

/** BundleKey.kt */
public enum a {
    IsCoreFunctionalityWorking("is_core_functionality_working"),
    IntegrationEnabled("integration_enabled"),
    IntegrationSyncLastTime("integration_sync_last_time"),
    PackageName("package_name"),
    ProxyPort("proxy_port"),
    ProxyUsername("proxy_username"),
    ProxyPassword("proxy_password"),
    WorkState("work_state");

    private static final u6.a $ENTRIES = u6.b.a(values());
    private final String key;

    a(String key) {
        this.key = key;
    }

    public static u6.a getEntries() {
        return j2.a.$ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }
}
