package com.adguard.mobile.multikit.common.storage.ipc;

import p197V7.Strings2;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p403p3.IpcLocker;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.storage.ipc.a, reason: use source file name */
/* JADX INFO: compiled from: IpcLockerCommonImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000 \t2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H$¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/storage/ipc/a;", "Lp3/a;", "Lo3/a;", "fsAdapter", "<init>", "(Lo3/a;)V", "Lo3/c;", "url", "", "b", "(Lo3/c;)Ljava/lang/Integer;", "c", "a", "Lo3/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class IpcLockerCommonImpl implements IpcLocker {

    /* JADX INFO: renamed from: c */
    public static final Logger2 f10771c = LoggerFactory.f1319a.m1582b(Reflection.m19809b(IpcLockerCommonImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6790a fsAdapter;

    public IpcLockerCommonImpl(InterfaceC6790a fsAdapter) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        this.fsAdapter = fsAdapter;
    }

    @Override // p403p3.IpcLocker
    /* JADX INFO: renamed from: b */
    public Integer mo11861b(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        if (Strings2.m7164P(url.mo22547c(), ".", false, 2, null)) {
            this.fsAdapter.mo18825i(url);
        } else {
            this.fsAdapter.mo18829n(url);
        }
        return mo11860c(url);
    }

    /* JADX INFO: renamed from: c */
    public abstract Integer mo11860c(InterfaceC6792c url);
}
