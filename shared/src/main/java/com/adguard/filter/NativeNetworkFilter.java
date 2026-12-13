package com.adguard.filter;

import java.io.Closeable;

public interface NativeNetworkFilter extends Closeable {
    NativeFilterRule match(String str, String str2);
}
