package com.adguard.filter;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface NativeNetworkFilter extends Closeable {
    NativeFilterRule match(String str, String str2);
}
