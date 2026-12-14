package L1;

/** StorageKey_N93_3707ec4543.kt */
public enum J implements e4.c {
    FiltersList("filters_list"),
    FiltersMeta("filters_list_meta"),
    DnsFiltersList("dns_filters_list"),
    DnsFiltersMeta("dns_filters_meta"),
    FilteringPermissionsList("filtering_permissions_list");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String value;

    J(String value) {
        this.value = value;
    }

    public static m7.a getEntries() {
        return L1.J.$ENTRIES;
    }

    public String getValue() {
        return this.value;
    }
}
