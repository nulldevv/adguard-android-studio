package com.adguard.mobile.multikit.common.storage.ipc;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;", "Lcom/adguard/mobile/multikit/common/storage/ipc/a;", "Ll4/c;", "fsAdapter", "<init>", "(Ll4/c;)V", "", "path", "", "nativeLock", "(Ljava/lang/String;)I", "fd", "nativeUnlock", "(I)I", "Le7/E;", "b", "(I)V", "Ll4/e;", "url", "c", "(Ll4/e;)Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IpcLockerAndroidImpl extends IpcLockerCommonImpl {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f25080e = LoggerFactory.f756a.m1215b(Reflection.m34216b(IpcLockerAndroidImpl.class));

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$b */
    /* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6793b extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC9496e f25081e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6793b(InterfaceC9496e interfaceC9496e) {
            super(0);
            this.f25081e = interfaceC9496e;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Failed to acquire lock for url " + this.f25081e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$c */
    /* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6794c extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC9496e f25082e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f25083i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6794c(InterfaceC9496e interfaceC9496e, int i10) {
            super(0);
            this.f25082e = interfaceC9496e;
            this.f25083i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Successfully acquired lock for url " + this.f25082e + ", fd: " + this.f25083i;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$d */
    /* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6795d extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f25084e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6795d(int i10) {
            super(0);
            this.f25084e = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Successfully released lock for fd: " + this.f25084e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$e */
    /* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6796e extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f25085e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6796e(int i10) {
            super(0);
            this.f25085e = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "Failed to release lock for fd: " + this.f25085e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IpcLockerAndroidImpl(InterfaceC9494c fsAdapter) {
        super(fsAdapter);
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
    }

    private final native int nativeLock(String path);

    private final native int nativeUnlock(int fd);

    @Override // p408m4.IpcLocker
    /* JADX INFO: renamed from: b */
    public void mo23782b(int fd) {
        if (nativeUnlock(fd) == 0) {
            f25080e.mo1123d(new C6795d(fd));
        } else {
            f25080e.mo1124e(new C6796e(fd));
        }
    }

    @Override // com.adguard.mobile.multikit.common.storage.ipc.IpcLockerCommonImpl
    /* JADX INFO: renamed from: c */
    public Integer mo23783c(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        int iNativeLock = nativeLock(url.mo34366a());
        if (iNativeLock == -1) {
            f25080e.mo1124e(new C6793b(url));
            return null;
        }
        f25080e.mo1123d(new C6794c(url, iNativeLock));
        return Integer.valueOf(iNativeLock);
    }
}
