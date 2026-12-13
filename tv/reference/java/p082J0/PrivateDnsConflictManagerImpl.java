package p082J0;

import androidx.core.app.NotificationCompat;
import java.util.Set;
import p118N0.ProtectionManager;
import p118N0.StateInfo;
import p163S0.ProtectionSettingsManager;
import p323h3.StorageChanged;
import p376m6.Unit;
import p386n6.Sets2;
import p386n6._Collections;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.Threading;
import p502z2.PrivateDnsConflictManagerImpl2;
import p502z2.PrivateDnsConflictPresenter;
import p502z2.PrivateDnsWatcher2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J0.a, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m19802d2 = {"LJ0/a;", "Lz2/h;", "Lz2/l;", "watcher", "LN0/g;", "protectionManager", "LS0/a;", "protectionSettingsManager", "Lz2/i;", "presenter", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lz2/l;LN0/g;LS0/a;Lz2/i;Lp2/e;Lp2/M;)V", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "k", "(Lh3/b;)V", "j", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PrivateDnsConflictManagerImpl extends PrivateDnsConflictManagerImpl2 {

    /* JADX INFO: renamed from: k */
    public static final Set<StorageKey2> f2425k = Sets2.m22034i(StorageKey2.DnsEnabled, StorageKey2.RoutingMode);

    /* JADX INFO: renamed from: J0.a$a */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LN0/i;", "it", "Lm6/E;", "a", "(LN0/i;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<StateInfo, Unit> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m2911a(StateInfo it) {
            Intrinsics.m19859f(it, "it");
            PrivateDnsConflictManagerImpl.this.m26331i();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m2911a(stateInfo);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: J0.a$b */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public b(Object obj) {
            super(1, obj, PrivateDnsConflictManagerImpl.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m2912t(storageChanged);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m2912t(StorageChanged p9) {
            Intrinsics.m19859f(p9, "p0");
            ((PrivateDnsConflictManagerImpl) this.receiver).m2910k(p9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateDnsConflictManagerImpl(PrivateDnsWatcher2 watcher, ProtectionManager protectionManager, ProtectionSettingsManager protectionSettingsManager, PrivateDnsConflictPresenter presenter, Bus bus, Threading threading) {
        super(watcher, protectionManager, protectionSettingsManager, presenter, bus, threading);
        Intrinsics.m19859f(watcher, "watcher");
        Intrinsics.m19859f(protectionManager, "protectionManager");
        Intrinsics.m19859f(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics.m19859f(presenter, "presenter");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new a());
        bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new b(this));
        m26331i();
    }

    /* JADX INFO: renamed from: k */
    public final void m2910k(StorageChanged event) {
        if (_Collections.m21905b0(f2425k, event.getStorageKey())) {
            m26331i();
        }
    }
}
