package p517w3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w3.h, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0001&BK\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011B9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R&\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010.¨\u00060"}, m34209d2 = {"Lw3/h;", "Lw3/f;", "Lw3/l;", "watcher", "Lw3/a;", "dnsProtectionStateProvider", "Lw3/b;", "routingProvider", "Lw3/i;", "presenter", "Lm3/e;", "bus", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "execute", "<init>", "(Lw3/l;Lw3/a;Lw3/b;Lw3/i;Lm3/e;Lkotlin/jvm/functions/Function1;)V", "Lm3/N;", "threading", "(Lw3/l;Lw3/a;Lw3/b;Lw3/i;Lm3/e;Lm3/N;)V", IntegerTokenConverter.CONVERTER_KEY, "()V", "", "ignoreAppState", "Lw3/c;", "a", "(Z)Lw3/c;", "Lw3/j;", "state", "h", "(Lw3/j;Z)Lw3/c;", "new", "g", "(Lw3/c;)V", "Lw3/l;", "b", "Lw3/a;", "c", "Lw3/b;", DateTokenConverter.CONVERTER_KEY, "Lw3/i;", "e", "Lm3/e;", "f", "Lkotlin/jvm/functions/Function1;", "Lw3/c;", "conflict", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class PrivateDnsConflictManagerImpl2 implements PrivateDnsConflictManager {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f41481i = LoggerFactory.f756a.m1215b(Reflection.m34216b(PrivateDnsConflictManagerImpl2.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PrivateDnsWatcher2 watcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsProtectionStateProvider dnsProtectionStateProvider;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final LocalVpnRoutingProvider routingProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PrivateDnsConflictPresenter presenter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> execute;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public PrivateDnsConflict conflict;

    /* JADX INFO: renamed from: w3.h$a */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC10177a<? extends Unit>, Unit> {
        public a(Object obj) {
            super(1, obj, SerialWorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m39514b(InterfaceC10177a<Unit> p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((SerialWorkExecutor) this.receiver).mo34931d(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m39514b(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: w3.h$b */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsState f41490i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PrivateDnsState privateDnsState) {
            super(0);
            this.f41490i = privateDnsState;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateDnsConflictManagerImpl2 privateDnsConflictManagerImpl2 = PrivateDnsConflictManagerImpl2.this;
            privateDnsConflictManagerImpl2.m39511g(privateDnsConflictManagerImpl2.m39512h(this.f41490i, false));
        }
    }

    /* JADX INFO: renamed from: w3.h$d */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateDnsConflictManagerImpl2 privateDnsConflictManagerImpl2 = PrivateDnsConflictManagerImpl2.this;
            privateDnsConflictManagerImpl2.m39511g(privateDnsConflictManagerImpl2.m39512h(privateDnsConflictManagerImpl2.watcher.getState(), false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrivateDnsConflictManagerImpl2(PrivateDnsWatcher2 privateDnsWatcher2, DnsProtectionStateProvider dnsProtectionStateProvider, LocalVpnRoutingProvider localVpnRoutingProvider, PrivateDnsConflictPresenter privateDnsConflictPresenter, Bus bus, Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this.watcher = privateDnsWatcher2;
        this.dnsProtectionStateProvider = dnsProtectionStateProvider;
        this.routingProvider = localVpnRoutingProvider;
        this.presenter = privateDnsConflictPresenter;
        this.bus = bus;
        this.execute = function1;
        privateDnsWatcher2.mo39516a(new PrivateDnsWatcher() { // from class: w3.g
            @Override // p517w3.PrivateDnsWatcher
            /* JADX INFO: renamed from: a */
            public final void mo39505a(PrivateDnsState privateDnsState) {
                PrivateDnsConflictManagerImpl2.m39507c(this.f41479a, privateDnsState);
            }
        });
        f41481i.info("Private DNS conflict manager is initialized");
    }

    /* JADX INFO: renamed from: c */
    public static final void m39507c(PrivateDnsConflictManagerImpl2 this$0, PrivateDnsState state) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(state, "state");
        this$0.execute.invoke(this$0.new b(state));
    }

    @Override // p517w3.PrivateDnsConflictManager
    /* JADX INFO: renamed from: a */
    public final PrivateDnsConflict mo39503a(boolean ignoreAppState) {
        return m39512h(this.watcher.getState(), ignoreAppState);
    }

    /* JADX INFO: renamed from: g */
    public final void m39511g(PrivateDnsConflict privateDnsConflict) {
        PrivateDnsConflict privateDnsConflict2 = this.conflict;
        if (privateDnsConflict2 == null || !privateDnsConflict2.mo39498a(privateDnsConflict)) {
            this.conflict = privateDnsConflict;
            f41481i.debug("New Private DNS conflict state: '" + privateDnsConflict.getMessage() + "'");
            this.bus.mo35001a(Reflection.m34216b(PrivateDnsConflict2.class), new PrivateDnsConflict2(privateDnsConflict));
            if (privateDnsConflict instanceof PrivateDnsConflict.None) {
                this.presenter.dismiss();
            } else if (privateDnsConflict instanceof PrivateDnsConflict.Detected) {
                this.presenter.mo3685a(privateDnsConflict);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final PrivateDnsConflict m39512h(PrivateDnsState state, boolean ignoreAppState) {
        return PrivateDnsConflictEvaluator.f41477a.m39501a(state, this.dnsProtectionStateProvider.mo11301b(), this.routingProvider.mo13720s0(), ignoreAppState);
    }

    /* JADX INFO: renamed from: i */
    public final void m39513i() {
        this.execute.invoke(new d());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivateDnsConflictManagerImpl2(PrivateDnsWatcher2 watcher, DnsProtectionStateProvider dnsProtectionStateProvider, LocalVpnRoutingProvider routingProvider, PrivateDnsConflictPresenter presenter, Bus bus, Threading threading) {
        this(watcher, dnsProtectionStateProvider, routingProvider, presenter, bus, new a(threading.mo34954b("private-dns-conflict-manager")));
        Intrinsics3.m34267g(watcher, "watcher");
        Intrinsics3.m34267g(dnsProtectionStateProvider, "dnsProtectionStateProvider");
        Intrinsics3.m34267g(routingProvider, "routingProvider");
        Intrinsics3.m34267g(presenter, "presenter");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
    }
}
