package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import com.adguard.filter.NativeNetworkFilter;
import java.io.Closeable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ProxyFilter implements Closeable {
    private long nativePtr;

    public static class FilteringState {
        public boolean filtered;
        public boolean immutable;
        public String whiteListRule;
    }

    public ProxyFilter(long j10) {
        this.nativePtr = j10;
    }

    private static native NativeNetworkFilter cloneNetworkFilter(long j10);

    private native void close(long j10);

    private static native long createProxyFilter(FilteringConfig filteringConfig, Object[] objArr);

    private static native Object[] getFilteringState(long j10, String str, String str2);

    private static native long getNativeHandle(long j10);

    private long requireHandle() {
        long j10 = this.nativePtr;
        if (j10 != 0) {
            return j10;
        }
        throw new IllegalStateException("Proxy filter is already closed");
    }

    private native long upref(long j10);

    public native String changeFilteringState(long j10, String str, boolean z9);

    public String changeFilteringState(@NonNull String str, boolean z9) {
        Objects.requireNonNull(str);
        return changeFilteringState(requireHandle(), str, z9);
    }

    public NativeNetworkFilter cloneNetworkFilter() {
        return cloneNetworkFilter(requireHandle());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j10 = this.nativePtr;
        this.nativePtr = 0L;
        if (j10 != 0) {
            close(j10);
        }
    }

    public FilteringState getFilteringState(@NonNull String str, String str2) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(str2);
        Object[] filteringState = getFilteringState(requireHandle(), str, str2);
        FilteringState filteringState2 = new FilteringState();
        filteringState2.filtered = filteringState[0] != null;
        filteringState2.immutable = filteringState[1] != null;
        filteringState2.whiteListRule = (String) filteringState[2];
        return filteringState2;
    }

    public long getNativeHandle() {
        return getNativeHandle(requireHandle());
    }

    public ProxyFilter upref() {
        return new ProxyFilter(upref(requireHandle()));
    }

    public ProxyFilter(FilteringConfig filteringConfig) {
        this(createProxyFilter(filteringConfig, filteringConfig.getFiltersJNI()));
    }
}
