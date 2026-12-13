package com.adguard.mobile.multikit.common.storage.ipc;

import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p408m4.IpcLocker;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.a, reason: use source file name */
/* JADX INFO: compiled from: IpcLockerCommonImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000 \r2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/storage/ipc/a;", "Lm4/a;", "Ll4/c;", "fsAdapter", "<init>", "(Ll4/c;)V", "Ll4/e;", "url", "", "a", "(Ll4/e;)Ljava/lang/Integer;", "c", "Ll4/c;", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class IpcLockerCommonImpl implements IpcLocker {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f25087c = LoggerFactory.f756a.m1215b(Reflection.m34216b(IpcLockerCommonImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    public IpcLockerCommonImpl(InterfaceC9494c fsAdapter) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
    }

    @Override // p408m4.IpcLocker
    /* JADX INFO: renamed from: a */
    public Integer mo23784a(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        if (Strings2.m9018P(url.mo34368c(), ".", false, 2, null)) {
            this.fsAdapter.mo9410g(url);
        } else {
            this.fsAdapter.mo9409f(url);
        }
        return mo23783c(url);
    }

    /* JADX INFO: renamed from: c */
    public abstract Integer mo23783c(InterfaceC9496e url);
}
