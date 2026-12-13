package com.adguard.dnslibs.proxy;

/* JADX INFO: loaded from: classes2.dex */
public enum DnsBlockingReason {
    NONE,
    MOZILLA_DOH_DETECTION,
    DDR,
    IPV6,
    QUERY_MATCHED_BY_RULE,
    CNAME_MATCHED_BY_RULE,
    IP_MATCHED_BY_RULE,
    HTTPS_MATCHED_BY_RULE
}
