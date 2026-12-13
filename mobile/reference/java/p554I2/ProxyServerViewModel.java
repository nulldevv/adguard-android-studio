package p554I2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p026C5.OptionalHolder;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.V, reason: use source file name */
/* JADX INFO: compiled from: ProxyServerViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(¨\u0006*"}, m34209d2 = {"LI2/V;", "Landroidx/lifecycle/ViewModel;", "LI0/d;", "outboundProxyManager", "Lm3/N;", "threading", "<init>", "(LI0/d;Lm3/N;)V", "Le7/E;", "e", "()V", DateTokenConverter.CONVERTER_KEY, "", "enabled", "j", "(Z)V", "LI0/c;", "outboundProxy", "h", "(LI0/c;)V", IntegerTokenConverter.CONVERTER_KEY, "", "f", "(LI0/c;)I", "position", "g", "(LI0/c;I)V", "a", "LI0/d;", "Lg5/l;", "LC5/b;", "LI2/V$a;", "b", "Lg5/l;", "c", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxyServerViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<a>> configurationLiveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OptionalHolder<a> configurationHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.V$a */
    /* JADX INFO: compiled from: ProxyServerViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"LI2/V$a;", "", "", "outboundProxyEnabled", "", "LI0/c;", "proxies", "selectedProxy", "LX4/a;", "colorStrategy", "<init>", "(ZLjava/util/List;LI0/c;LX4/a;)V", "a", "Z", "b", "()Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "LI0/c;", DateTokenConverter.CONVERTER_KEY, "()LI0/c;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean outboundProxyEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<OutboundProxy> proxies;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final OutboundProxy selectedProxy;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        public a(boolean z9, List<OutboundProxy> proxies, OutboundProxy outboundProxy, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(proxies, "proxies");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.outboundProxyEnabled = z9;
            this.proxies = proxies;
            this.selectedProxy = outboundProxy;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getOutboundProxyEnabled() {
            return this.outboundProxyEnabled;
        }

        /* JADX INFO: renamed from: c */
        public final List<OutboundProxy> m5276c() {
            return this.proxies;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final OutboundProxy getSelectedProxy() {
            return this.selectedProxy;
        }
    }

    /* JADX INFO: renamed from: I2.V$b */
    /* JADX INFO: compiled from: ProxyServerViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerViewModel.this.m5266e();
        }
    }

    /* JADX INFO: renamed from: I2.V$c */
    /* JADX INFO: compiled from: ProxyServerViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OutboundProxy f4154e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProxyServerViewModel f4155i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(OutboundProxy outboundProxy, ProxyServerViewModel proxyServerViewModel) {
            super(0);
            this.f4154e = outboundProxy;
            this.f4155i = proxyServerViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            int iIntValue;
            Integer id = this.f4154e.getId();
            if (id != null) {
                ProxyServerViewModel proxyServerViewModel = this.f4155i;
                proxyServerViewModel.outboundProxyManager.mo4582n9(id.intValue());
                iIntValue = id.intValue();
            } else {
                iIntValue = -1;
            }
            return Integer.valueOf(iIntValue);
        }
    }

    /* JADX INFO: renamed from: I2.V$d */
    /* JADX INFO: compiled from: ProxyServerViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OutboundProxy f4157i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f4158j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(OutboundProxy outboundProxy, int i10) {
            super(0);
            this.f4157i = outboundProxy;
            this.f4158j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerViewModel.this.outboundProxyManager.mo4568O6(this.f4157i, this.f4158j);
        }
    }

    /* JADX INFO: renamed from: I2.V$e */
    /* JADX INFO: compiled from: ProxyServerViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OutboundProxy f4160i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(OutboundProxy outboundProxy) {
            super(0);
            this.f4160i = outboundProxy;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerViewModel.this.outboundProxyManager.mo4585w1(this.f4160i.getId());
        }
    }

    /* JADX INFO: renamed from: I2.V$f */
    /* JADX INFO: compiled from: ProxyServerViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OutboundProxy f4162i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(OutboundProxy outboundProxy) {
            super(0);
            this.f4162i = outboundProxy;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerViewModel.this.outboundProxyManager.mo4585w1(this.f4162i.getId());
            ProxyServerViewModel.this.m5266e();
        }
    }

    /* JADX INFO: renamed from: I2.V$g */
    /* JADX INFO: compiled from: ProxyServerViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4164i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f4164i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerViewModel.this.outboundProxyManager.mo4584s8(this.f4164i);
            ProxyServerViewModel.this.m5268d();
        }
    }

    public ProxyServerViewModel(OutboundProxyManager outboundProxyManager, Threading threading) {
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(threading, "threading");
        this.outboundProxyManager = outboundProxyManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("proxy-server-view-model");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m5266e() {
        boolean zMo4575f0 = this.outboundProxyManager.mo4575f0();
        this.configurationHolder.m1367e(new a(zMo4575f0, this.outboundProxyManager.mo4583p2(), this.outboundProxyManager.mo4578h5(), ViewColorStrategyExtensions.m13529j(zMo4575f0)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: c */
    public final RealTimeLiveData<OptionalHolder<a>> m5267c() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: d */
    public final void m5268d() {
        this.singleThread.mo34931d(new b());
    }

    /* JADX INFO: renamed from: f */
    public final int m5269f(OutboundProxy outboundProxy) {
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        return ((Number) WorkExecutor2.m34992a(this.singleThread, new c(outboundProxy, this)).m35048c()).intValue();
    }

    /* JADX INFO: renamed from: g */
    public final void m5270g(OutboundProxy outboundProxy, int position) {
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        this.singleThread.mo34931d(new d(outboundProxy, position));
    }

    /* JADX INFO: renamed from: h */
    public final void m5271h(OutboundProxy outboundProxy) {
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        this.singleThread.mo34931d(new e(outboundProxy));
    }

    /* JADX INFO: renamed from: i */
    public final void m5272i(OutboundProxy outboundProxy) {
        Intrinsics3.m34267g(outboundProxy, "outboundProxy");
        this.singleThread.mo34931d(new f(outboundProxy));
    }

    /* JADX INFO: renamed from: j */
    public final void m5273j(boolean enabled) {
        this.singleThread.mo34931d(new g(enabled));
    }
}
