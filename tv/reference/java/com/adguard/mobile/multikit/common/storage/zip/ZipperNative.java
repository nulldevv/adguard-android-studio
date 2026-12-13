package com.adguard.mobile.multikit.common.storage.zip;

import java.lang.reflect.Method;
import p097K6.ReflectJvmMapping;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ZipperNative.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0082 ¢\u0006\u0004\b\u0010\u0010\u0011J5\u0010\u0012\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;", "", "<init>", "()V", "", "Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;", "entries", "", "compression", "Lcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;", "writeCallback", "Ljava/lang/reflect/Method;", "writeMethod", "Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;", "progressCallback", "progressMethod", "nativeZipStreamingWithMethod", "([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Ljava/lang/reflect/Method;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;Ljava/lang/reflect/Method;)I", "a", "([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;)I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ZipperNative {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.zip.ZipperNative$b */
    /* JADX INFO: compiled from: ZipperNative.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4211b extends FunctionReferenceImpl implements Function1<Double, Unit> {
        public C4211b(Object obj) {
            super(1, obj, ZipperNative4.class, "onProgress", "onProgress(D)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Double d9) {
            m11863t(d9.doubleValue());
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m11863t(double d9) {
            ((ZipperNative4) this.receiver).onProgress(d9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.zip.ZipperNative$c */
    /* JADX INFO: compiled from: ZipperNative.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4212c extends FunctionReferenceImpl implements Function2<byte[], Integer, Unit> {
        public C4212c(Object obj) {
            super(2, obj, ZipperNative5.class, "write", "write([BI)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(byte[] bArr, Integer num) {
            m11864t(bArr, num.intValue());
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m11864t(byte[] p9, int i9) {
            Intrinsics.m19859f(p9, "p0");
            ((ZipperNative5) this.receiver).write(p9, i9);
        }
    }

    private final native int nativeZipStreamingWithMethod(NativeZipEntry[] entries, int compression, ZipperNative5 writeCallback, Method writeMethod, ZipperNative4 progressCallback, Method progressMethod);

    /* JADX INFO: renamed from: a */
    public final int m11862a(NativeZipEntry[] entries, int compression, ZipperNative5 writeCallback, ZipperNative4 progressCallback) {
        Intrinsics.m19859f(entries, "entries");
        Intrinsics.m19859f(writeCallback, "writeCallback");
        Method methodM3382f = ReflectJvmMapping.m3382f(new C4212c(writeCallback));
        if (methodM3382f == null) {
            return 4;
        }
        return nativeZipStreamingWithMethod(entries, compression, writeCallback, methodM3382f, progressCallback, progressCallback != null ? ReflectJvmMapping.m3382f(new C4211b(progressCallback)) : null);
    }
}
