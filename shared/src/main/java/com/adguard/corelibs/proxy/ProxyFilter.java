package com.adguard.corelibs.proxy;

import androidx.annotation.NonNull;
import com.adguard.filter.NativeNetworkFilter;
import java.io.Closeable;
import java.util.Objects;

public class ProxyFilter implements Closeable {
    private long nativePtr;

    public static class FilteringState {
        public boolean filtered;
        public boolean immutable;
        public String whiteListRule;
    }

    public ProxyFilter(long nativePtr) {
        this.nativePtr = nativePtr;
    }

    private static native NativeNetworkFilter cloneNetworkFilter(long j);

    private native void close(long j);

    private static native long createProxyFilter(FilteringConfig filteringConfig, Object[] objArr);

    private static native Object[] getFilteringState(long j, String str, String str2);

    private static native long getNativeHandle(long j);

    private long requireHandle() {
        long j = this.nativePtr;
        if (j != 0) {
            return j;
        }
        throw new IllegalStateException("Proxy filter is already closed");
    }

    private native long upref(long j);

    public native String changeFilteringState(long j, String str, boolean z);

    public String changeFilteringState(@NonNull String str, boolean z) {
        Objects.requireNonNull(str);
        return changeFilteringState(requireHandle(), str, z);
    }

    public NativeNetworkFilter cloneNetworkFilter() {
        return cloneNetworkFilter(requireHandle());
    }

    @Override
    public void close() {
        long j = this.nativePtr;
        this.nativePtr = 0L;
        if (j != 0) {
            close(j);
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
