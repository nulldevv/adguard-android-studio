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

    public static final class b extends n implements t7.p {
        public b(Object callback) {
            super(4, callback, EntryInfoCallback.class, "onEntry", "onEntry(Ljava/lang/String;JJZ)Z", 0);
        }

        public final Boolean b(String path, long compressedSize, long uncompressedSize, boolean directory) {
            Objects.requireNonNull(path, "p0");
            return ((EntryInfoCallback) receiver).onEntry(path, compressedSize, uncompressedSize, directory);
        }

        @Override
        public Object invoke(Object path, Object compressed, Object uncompressed, Object directory) {
            return b((String) path, ((Number) compressed).longValue(),
                    ((Number) uncompressed).longValue(), (Boolean) directory);
        }
    }

    public final native byte[] nativeReadEntry(int descriptor, String path);
    private final native int nativeListEntriesWithMethod(int descriptor, EntryInfoCallback callback, Method method);

    public final int a(int descriptor, EntryInfoCallback callback) {
        Objects.requireNonNull(callback, "callback");
        Method method = C7.c.f(new b(callback));
        if (method == null) return MISSING_CALLBACK;
        return nativeListEntriesWithMethod(descriptor, callback, method);
    }

    public static final class c extends n implements Function1 {
        public c(Object callback) {
            super(1, callback, ProgressCallback.class, "onProgress", "onProgress(D)V", 0);
        }

        public final void b(double progress) {
            ((ProgressCallback) receiver).onProgress(progress);
        }

        @Override
        public Object invoke(Object progress) {
            b(((Number) progress).doubleValue());
            return e7.E.a;
        }
    }

    public static final class d extends n implements Function2 {
        public d(Object callback) {
            super(2, callback, WriteCallback.class, "write", "write([BI)V", 0);
        }

        public final void b(byte[] buffer, int length) {
            Objects.requireNonNull(buffer, "p0");
            ((WriteCallback) receiver).write(buffer, length);
        }

        @Override
        public Object invoke(Object buffer, Object length) {
            b((byte[]) buffer, ((Number) length).intValue());
            return e7.E.a;
        }
    }

    private final native int nativeZipStreamingWithMethod(
            NativeZipEntry[] entries, int compressionLevel, WriteCallback output, Method writeMethod,
            ProgressCallback progress, Method progressMethod);

    public final int b(NativeZipEntry[] entries, int compressionLevel,
                       WriteCallback output, ProgressCallback progress) {
        Objects.requireNonNull(entries, "entries");
        Objects.requireNonNull(output, "writeCallback");
        Method writeMethod = C7.c.f(new d(output));
        if (writeMethod == null) return MISSING_CALLBACK;
        Method progressMethod = progress == null ? null : C7.c.f(new c(progress));
        return nativeZipStreamingWithMethod(entries, compressionLevel, output, writeMethod,
                progress, progressMethod);
    }
}
