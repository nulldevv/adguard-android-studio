package com.adguard.mobile.multikit.common.storage.zip;

import com.adguard.mobile.multikit.common.utils.CommonNativeJniLoader;
import java.lang.reflect.Method;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.n;

public final class ZipperNative {
    public static final a a = new a(null);
    private static final int MISSING_CALLBACK = 4;

    public static final class a extends CommonNativeJniLoader {
        public a() {}

        public a(h marker) {
            this();
        }
    }

    public static final class b extends n implements Function1 {
        public b(Object callback) {
            super(1, callback, ProgressCallback.class, "onProgress", "onProgress(D)V", 0);
        }

        public final void t(double progress) {
            ((ProgressCallback) receiver).onProgress(progress);
        }

        @Override
        public Object invoke(Object progress) {
            t(((Number) progress).doubleValue());
            return m6.E.a;
        }
    }

    public static final class c extends n implements Function2 {
        public c(Object callback) {
            super(2, callback, WriteCallback.class, "write", "write([BI)V", 0);
        }

        public final void t(byte[] buffer, int length) {
            Objects.requireNonNull(buffer, "p0");
            ((WriteCallback) receiver).write(buffer, length);
        }

        @Override
        public Object invoke(Object buffer, Object length) {
            t((byte[]) buffer, ((Number) length).intValue());
            return m6.E.a;
        }
    }

    private final native int nativeZipStreamingWithMethod(
            NativeZipEntry[] entries, int compressionLevel, WriteCallback output, Method writeMethod,
            ProgressCallback progress, Method progressMethod);

    public final int a(NativeZipEntry[] entries, int compressionLevel,
                       WriteCallback output, ProgressCallback progress) {
        Objects.requireNonNull(entries, "entries");
        Objects.requireNonNull(output, "writeCallback");
        Method writeMethod = K6.c.f(new c(output));
        if (writeMethod == null) return MISSING_CALLBACK;
        Method progressMethod = progress == null ? null : K6.c.f(new b(progress));
        return nativeZipStreamingWithMethod(entries, compressionLevel, output, writeMethod,
                progress, progressMethod);
    }
}
