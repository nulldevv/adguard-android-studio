package p112L1;

import p320e4.StorageKey;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: L1.J, reason: use source file name */
/* JADX INFO: compiled from: StorageKey_N93_3707ec4543.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"LL1/J;", "", "Le4/c;", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "FiltersList", "FiltersMeta", "DnsFiltersList", "DnsFiltersMeta", "FilteringPermissionsList", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum StorageKey_N93_3707ec4543 implements StorageKey {
    FiltersList("filters_list"),
    FiltersMeta("filters_list_meta"),
    DnsFiltersList("dns_filters_list"),
    DnsFiltersMeta("dns_filters_meta"),
    FilteringPermissionsList("filtering_permissions_list");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private final String value;

    StorageKey_N93_3707ec4543(String str) {
        this.value = str;
    }

    public static EnumEntries<StorageKey_N93_3707ec4543> getEntries() {
        return $ENTRIES;
    }

    @Override // p320e4.StorageKey
    public String getValue() {
        return this.value;
    }
}
