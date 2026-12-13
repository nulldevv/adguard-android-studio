package p489t8;

import p488t7.InterfaceC10177a;
import p553z8.LockBasedStorageManager;
import p553z8.StorageManager;
import p553z8.storage5;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t8.g, reason: use source file name */
/* JADX INFO: compiled from: LazyScopeAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LazyScopeAdapter extends AbstractScopeAdapter {

    /* JADX INFO: renamed from: b */
    public final storage5<MemberScope3> f40047b;

    /* JADX INFO: renamed from: t8.g$a */
    /* JADX INFO: compiled from: LazyScopeAdapter.kt */
    public static final class a extends Lambda implements InterfaceC10177a<MemberScope3> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<MemberScope3> f40048e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC10177a<? extends MemberScope3> interfaceC10177a) {
            super(0);
            this.f40048e = interfaceC10177a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MemberScope3 invoke() {
            MemberScope3 memberScope3Invoke = this.f40048e.invoke();
            return memberScope3Invoke instanceof AbstractScopeAdapter ? ((AbstractScopeAdapter) memberScope3Invoke).m38180h() : memberScope3Invoke;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyScopeAdapter(InterfaceC10177a<? extends MemberScope3> getScope) {
        this(null, getScope, 1, 0 == true ? 1 : 0);
        Intrinsics3.m34267g(getScope, "getScope");
    }

    @Override // p489t8.AbstractScopeAdapter
    /* JADX INFO: renamed from: i */
    public MemberScope3 mo38181i() {
        return this.f40047b.invoke();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LazyScopeAdapter(StorageManager NO_LOCKS, InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            NO_LOCKS = LockBasedStorageManager.f42524e;
            Intrinsics3.m34266f(NO_LOCKS, "NO_LOCKS");
        }
        this(NO_LOCKS, interfaceC10177a);
    }

    public LazyScopeAdapter(StorageManager storageManager, InterfaceC10177a<? extends MemberScope3> getScope) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(getScope, "getScope");
        this.f40047b = storageManager.mo40849f(new a(getScope));
    }
}
