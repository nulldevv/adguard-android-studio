package com.adguard.mobile.multikit.common.storage.zip;

import java.lang.reflect.Method;
import p028C7.ReflectJvmMapping;
import p323e7.Unit;
import p488t7.InterfaceC10192p;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: ZipperNative.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JJ\u0010\u0010\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0082 ¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000bH\u0082 ¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u0018\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0086 ¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;", "", "<init>", "()V", "", "Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;", "entries", "", "compression", "Lcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;", "writeCallback", "Ljava/lang/reflect/Method;", "writeMethod", "Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;", "progressCallback", "progressMethod", "nativeZipStreamingWithMethod", "([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Ljava/lang/reflect/Method;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;Ljava/lang/reflect/Method;)I", "fd", "Lcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;", "callback", "callbackMethod", "nativeListEntriesWithMethod", "(ILcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;Ljava/lang/reflect/Method;)I", "b", "([Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;ILcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;Lcom/adguard/mobile/multikit/common/storage/zip/ProgressCallback;)I", "a", "(ILcom/adguard/mobile/multikit/common/storage/zip/EntryInfoCallback;)I", "", "entryPath", "", "nativeReadEntry", "(ILjava/lang/String;)[B", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ZipperNative {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.zip.ZipperNative$b */
    /* JADX INFO: compiled from: ZipperNative.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6799b extends FunctionReferenceImpl implements InterfaceC10192p<String, Long, Long, Boolean, Boolean> {
        public C6799b(Object obj) {
            super(4, obj, ZipperNative2.class, "onEntry", "onEntry(Ljava/lang/String;JJZ)Z", 0);
        }

        /* JADX INFO: renamed from: b */
        public final Boolean m23787b(String p10, long j10, long j11, boolean z9) {
            Intrinsics3.m34267g(p10, "p0");
            return Boolean.valueOf(((ZipperNative2) this.receiver).onEntry(p10, j10, j11, z9));
        }

        @Override // p488t7.InterfaceC10192p
        public /* bridge */ /* synthetic */ Boolean invoke(String str, Long l10, Long l11, Boolean bool) {
            return m23787b(str, l10.longValue(), l11.longValue(), bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.zip.ZipperNative$c */
    /* JADX INFO: compiled from: ZipperNative.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6800c extends FunctionReferenceImpl implements Function1<Double, Unit> {
        public C6800c(Object obj) {
            super(1, obj, ZipperNative4.class, "onProgress", "onProgress(D)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23788b(double d10) {
            ((ZipperNative4) this.receiver).onProgress(d10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Double d10) {
            m23788b(d10.doubleValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.zip.ZipperNative$d */
    /* JADX INFO: compiled from: ZipperNative.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6801d extends FunctionReferenceImpl implements Function2<byte[], Integer, Unit> {
        public C6801d(Object obj) {
            super(2, obj, ZipperNative5.class, "write", "write([BI)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m23789b(byte[] p10, int i10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ZipperNative5) this.receiver).write(p10, i10);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(byte[] bArr, Integer num) {
            m23789b(bArr, num.intValue());
            return Unit.f31232a;
        }
    }

    private final native int nativeListEntriesWithMethod(int fd, ZipperNative2 callback, Method callbackMethod);

    private final native int nativeZipStreamingWithMethod(NativeZipEntry[] entries, int compression, ZipperNative5 writeCallback, Method writeMethod, ZipperNative4 progressCallback, Method progressMethod);

    /* JADX INFO: renamed from: a */
    public final int m23785a(int fd, ZipperNative2 callback) {
        Intrinsics3.m34267g(callback, "callback");
        Method methodM1384f = ReflectJvmMapping.m1384f(new C6799b(callback));
        if (methodM1384f == null) {
            return 4;
        }
        return nativeListEntriesWithMethod(fd, callback, methodM1384f);
    }

    /* JADX INFO: renamed from: b */
    public final int m23786b(NativeZipEntry[] entries, int compression, ZipperNative5 writeCallback, ZipperNative4 progressCallback) {
        Intrinsics3.m34267g(entries, "entries");
        Intrinsics3.m34267g(writeCallback, "writeCallback");
        Method methodM1384f = ReflectJvmMapping.m1384f(new C6801d(writeCallback));
        if (methodM1384f == null) {
            return 4;
        }
        return nativeZipStreamingWithMethod(entries, compression, writeCallback, methodM1384f, progressCallback, progressCallback != null ? ReflectJvmMapping.m1384f(new C6800c(progressCallback)) : null);
    }

    public final native byte[] nativeReadEntry(int fd, String entryPath);
}
