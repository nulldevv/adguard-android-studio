package p151P0;

import androidx.core.app.NotificationCompat;
import java.util.Set;
import p191T0.ProtectionManager;
import p191T0.StateInfo;
import p241Y0.ProtectionSettingsManager;
import p320e4.StorageChanged;
import p323e7.Unit;
import p334f7.Sets2;
import p334f7._Collections;
import p407m3.Bus;
import p407m3.Threading;
import p517w3.PrivateDnsConflictManagerImpl2;
import p517w3.PrivateDnsConflictPresenter;
import p517w3.PrivateDnsWatcher2;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: P0.a, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m34209d2 = {"LP0/a;", "Lw3/h;", "Lw3/l;", "watcher", "LT0/g;", "protectionManager", "LY0/c;", "protectionSettingsManager", "Lw3/i;", "presenter", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Lw3/l;LT0/g;LY0/c;Lw3/i;Lm3/e;Lm3/N;)V", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "k", "(Le4/b;)V", "j", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateDnsConflictManagerImpl extends PrivateDnsConflictManagerImpl2 {

    /* JADX INFO: renamed from: k */
    public static final Set<StorageKey2> f7996k = Sets2.m28326i(StorageKey2.DnsEnabled, StorageKey2.RoutingMode);

    /* JADX INFO: renamed from: P0.a$a */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LT0/i;", "it", "Le7/E;", "a", "(LT0/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<StateInfo, Unit> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m9428a(StateInfo it) {
            Intrinsics3.m34267g(it, "it");
            PrivateDnsConflictManagerImpl.this.m39513i();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m9428a(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: P0.a$b */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
        public b(Object obj) {
            super(1, obj, PrivateDnsConflictManagerImpl.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m9429b(StorageChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((PrivateDnsConflictManagerImpl) this.receiver).m9427k(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
            m9429b(storageChanged);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateDnsConflictManagerImpl(PrivateDnsWatcher2 watcher, ProtectionManager protectionManager, ProtectionSettingsManager protectionSettingsManager, PrivateDnsConflictPresenter presenter, Bus bus, Threading threading) {
        super(watcher, protectionManager, protectionSettingsManager, presenter, bus, threading);
        Intrinsics3.m34267g(watcher, "watcher");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(presenter, "presenter");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new a());
        bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new b(this));
        m39513i();
    }

    /* JADX INFO: renamed from: k */
    public final void m9427k(StorageChanged event) {
        if (_Collections.m28197b0(f7996k, event.getStorageKey())) {
            m39513i();
        }
    }
}
