package com.adguard.corelibs.network;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DnsConstants {
    public static final int DNS_PORT = 53;
    public static final String FAKE_DNS_SERVER = "198.18.53.53";
    public static final List<String> FALLBACK_DNS = Collections.unmodifiableList(Arrays.asList("94.140.14.140", "94.140.14.141", "2a10:50c0::1:ff", "2a10:50c0::2:ff"));
}
