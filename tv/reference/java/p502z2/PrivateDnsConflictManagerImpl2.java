package p502z2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: z2.h, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0001&BK\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0018\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\u0010\u0010\u0011B9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R&\u0010\u000f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010.¨\u00060"}, m19802d2 = {"Lz2/h;", "Lz2/f;", "Lz2/l;", "watcher", "Lz2/a;", "dnsProtectionStateProvider", "Lz2/b;", "routingProvider", "Lz2/i;", "presenter", "Lp2/e;", "bus", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "execute", "<init>", "(Lz2/l;Lz2/a;Lz2/b;Lz2/i;Lp2/e;Lkotlin/jvm/functions/Function1;)V", "Lp2/M;", "threading", "(Lz2/l;Lz2/a;Lz2/b;Lz2/i;Lp2/e;Lp2/M;)V", IntegerTokenConverter.CONVERTER_KEY, "()V", "", "ignoreAppState", "Lz2/c;", "a", "(Z)Lz2/c;", "Lz2/j;", "state", "h", "(Lz2/j;Z)Lz2/c;", "new", "g", "(Lz2/c;)V", "Lz2/l;", "b", "Lz2/a;", "c", "Lz2/b;", DateTokenConverter.CONVERTER_KEY, "Lz2/i;", "e", "Lp2/e;", "f", "Lkotlin/jvm/functions/Function1;", "Lz2/c;", "conflict", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class PrivateDnsConflictManagerImpl2 implements PrivateDnsConflictManager {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f21927i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PrivateDnsConflictManagerImpl2.class));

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
    public final Function1<InterfaceC0107a<Unit>, Unit> execute;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public PrivateDnsConflict conflict;

    /* JADX INFO: renamed from: z2.h$a */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<InterfaceC0107a<? extends Unit>, Unit> {
        public a(Object obj) {
            super(1, obj, SerialWorkExecutor.class, "execute", "execute(Lkotlin/jvm/functions/Function0;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m26332t(interfaceC0107a);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m26332t(InterfaceC0107a<Unit> p9) {
            Intrinsics.m19859f(p9, "p0");
            ((SerialWorkExecutor) this.receiver).mo22949a(p9);
        }
    }

    /* JADX INFO: renamed from: z2.h$b */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsState f21936i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PrivateDnsState privateDnsState) {
            super(0);
            this.f21936i = privateDnsState;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateDnsConflictManagerImpl2 privateDnsConflictManagerImpl2 = PrivateDnsConflictManagerImpl2.this;
            privateDnsConflictManagerImpl2.m26329g(privateDnsConflictManagerImpl2.m26330h(this.f21936i, false));
        }
    }

    /* JADX INFO: renamed from: z2.h$d */
    /* JADX INFO: compiled from: PrivateDnsConflictManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {
        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateDnsConflictManagerImpl2 privateDnsConflictManagerImpl2 = PrivateDnsConflictManagerImpl2.this;
            privateDnsConflictManagerImpl2.m26329g(privateDnsConflictManagerImpl2.m26330h(privateDnsConflictManagerImpl2.watcher.getState(), false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PrivateDnsConflictManagerImpl2(PrivateDnsWatcher2 privateDnsWatcher2, DnsProtectionStateProvider dnsProtectionStateProvider, LocalVpnRoutingProvider localVpnRoutingProvider, PrivateDnsConflictPresenter privateDnsConflictPresenter, Bus bus, Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        this.watcher = privateDnsWatcher2;
        this.dnsProtectionStateProvider = dnsProtectionStateProvider;
        this.routingProvider = localVpnRoutingProvider;
        this.presenter = privateDnsConflictPresenter;
        this.bus = bus;
        this.execute = function1;
        privateDnsWatcher2.mo26334a(new PrivateDnsWatcher() { // from class: z2.g
            @Override // p502z2.PrivateDnsWatcher
            /* JADX INFO: renamed from: a */
            public final void mo26323a(PrivateDnsState privateDnsState) {
                PrivateDnsConflictManagerImpl2.m26325c(this.f21925a, privateDnsState);
            }
        });
        f21927i.info("Private DNS conflict manager is initialized");
    }

    /* JADX INFO: renamed from: c */
    public static final void m26325c(PrivateDnsConflictManagerImpl2 this$0, PrivateDnsState state) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(state, "state");
        this$0.execute.invoke(this$0.new b(state));
    }

    @Override // p502z2.PrivateDnsConflictManager
    /* JADX INFO: renamed from: a */
    public final PrivateDnsConflict mo26321a(boolean ignoreAppState) {
        return m26330h(this.watcher.getState(), ignoreAppState);
    }

    /* JADX INFO: renamed from: g */
    public final void m26329g(PrivateDnsConflict privateDnsConflict) {
        PrivateDnsConflict privateDnsConflict2 = this.conflict;
        if (privateDnsConflict2 == null || !privateDnsConflict2.mo26317a(privateDnsConflict)) {
            this.conflict = privateDnsConflict;
            f21927i.debug("New Private DNS conflict state: '" + privateDnsConflict.getMessage() + "'");
            this.bus.mo23020b(Reflection.m19809b(PrivateDnsConflict2.class), new PrivateDnsConflict2(privateDnsConflict));
            if (privateDnsConflict instanceof PrivateDnsConflict.None) {
                this.presenter.dismiss();
            } else if (privateDnsConflict instanceof PrivateDnsConflict.Detected) {
                this.presenter.mo248a(privateDnsConflict);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final PrivateDnsConflict m26330h(PrivateDnsState state, boolean ignoreAppState) {
        return PrivateDnsConflictEvaluator.f21923a.m26320a(state, this.dnsProtectionStateProvider.mo4395a(), this.routingProvider.mo5961z0(), ignoreAppState);
    }

    /* JADX INFO: renamed from: i */
    public final void m26331i() {
        this.execute.invoke(new d());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivateDnsConflictManagerImpl2(PrivateDnsWatcher2 watcher, DnsProtectionStateProvider dnsProtectionStateProvider, LocalVpnRoutingProvider routingProvider, PrivateDnsConflictPresenter presenter, Bus bus, Threading threading) {
        this(watcher, dnsProtectionStateProvider, routingProvider, presenter, bus, new a(threading.mo22973b("private-dns-conflict-manager")));
        Intrinsics.m19859f(watcher, "watcher");
        Intrinsics.m19859f(dnsProtectionStateProvider, "dnsProtectionStateProvider");
        Intrinsics.m19859f(routingProvider, "routingProvider");
        Intrinsics.m19859f(presenter, "presenter");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
    }
}
