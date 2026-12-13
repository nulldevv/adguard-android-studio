package p017B7;

import p016B6.InterfaceC0107a;
import p071H7.LockBasedStorageManager;
import p071H7.StorageManager;
import p071H7.storage5;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: B7.g, reason: use source file name */
/* JADX INFO: compiled from: LazyScopeAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyScopeAdapter extends AbstractScopeAdapter {

    /* JADX INFO: renamed from: b */
    public final storage5<MemberScope3> f330b;

    /* JADX INFO: renamed from: B7.g$a */
    /* JADX INFO: compiled from: LazyScopeAdapter.kt */
    public static final class a extends Lambda implements InterfaceC0107a<MemberScope3> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<MemberScope3> f331e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC0107a<? extends MemberScope3> interfaceC0107a) {
            super(0);
            this.f331e = interfaceC0107a;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MemberScope3 invoke() {
            MemberScope3 memberScope3Invoke = this.f331e.invoke();
            return memberScope3Invoke instanceof AbstractScopeAdapter ? ((AbstractScopeAdapter) memberScope3Invoke).m389h() : memberScope3Invoke;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyScopeAdapter(InterfaceC0107a<? extends MemberScope3> getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        Intrinsics.m19859f(getScope, "getScope");
    }

    @Override // p017B7.AbstractScopeAdapter
    /* JADX INFO: renamed from: i */
    public MemberScope3 mo390i() {
        return this.f330b.invoke();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LazyScopeAdapter(StorageManager NO_LOCKS, InterfaceC0107a interfaceC0107a, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i9 & 1) != 0) {
            NO_LOCKS = LockBasedStorageManager.f1949e;
            Intrinsics.m19858e(NO_LOCKS, "NO_LOCKS");
        }
        this(NO_LOCKS, interfaceC0107a);
    }

    public LazyScopeAdapter(StorageManager storageManager, InterfaceC0107a<? extends MemberScope3> getScope) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(getScope, "getScope");
        this.f330b = storageManager.mo2302a(new a(getScope));
    }
}
