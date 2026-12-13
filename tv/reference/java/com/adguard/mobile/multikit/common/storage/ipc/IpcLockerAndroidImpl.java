package com.adguard.mobile.multikit.common.storage.ipc;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/storage/ipc/IpcLockerAndroidImpl;", "Lcom/adguard/mobile/multikit/common/storage/ipc/a;", "Lo3/a;", "fsAdapter", "<init>", "(Lo3/a;)V", "", "path", "", "nativeLock", "(Ljava/lang/String;)I", "fd", "nativeUnlock", "(I)I", "Lm6/E;", "a", "(I)V", "Lo3/c;", "url", "c", "(Lo3/c;)Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IpcLockerAndroidImpl extends IpcLockerCommonImpl {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f10764e = LoggerFactory.f1319a.m1582b(Reflection.m19809b(IpcLockerAndroidImpl.class));

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$b */
    /* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4205b extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC6792c f10765e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4205b(InterfaceC6792c interfaceC6792c) {
            super(0);
            this.f10765e = interfaceC6792c;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Failed to acquire lock for url " + this.f10765e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$c */
    /* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4206c extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC6792c f10766e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f10767i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4206c(InterfaceC6792c interfaceC6792c, int i9) {
            super(0);
            this.f10766e = interfaceC6792c;
            this.f10767i = i9;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Successfully acquired lock for url " + this.f10766e + ", fd: " + this.f10767i;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$d */
    /* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4207d extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f10768e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4207d(int i9) {
            super(0);
            this.f10768e = i9;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Successfully released lock for fd: " + this.f10768e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.IpcLockerAndroidImpl$e */
    /* JADX INFO: compiled from: IpcLockerAndroidImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4208e extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f10769e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4208e(int i9) {
            super(0);
            this.f10769e = i9;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "Failed to release lock for fd: " + this.f10769e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IpcLockerAndroidImpl(InterfaceC6790a fsAdapter) {
        super(fsAdapter);
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
    }

    private final native int nativeLock(String path);

    private final native int nativeUnlock(int fd);

    @Override // p403p3.IpcLocker
    /* JADX INFO: renamed from: a */
    public void mo11859a(int fd) {
        if (nativeUnlock(fd) == 0) {
            f10764e.mo1493e(new C4207d(fd));
        } else {
            f10764e.mo1490b(new C4208e(fd));
        }
    }

    @Override // com.adguard.mobile.multikit.common.storage.ipc.IpcLockerCommonImpl
    /* JADX INFO: renamed from: c */
    public Integer mo11860c(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        int iNativeLock = nativeLock(url.mo22545a());
        if (iNativeLock == -1) {
            f10764e.mo1490b(new C4205b(url));
            return null;
        }
        f10764e.mo1493e(new C4206c(url, iNativeLock));
        return Integer.valueOf(iNativeLock);
    }
}
