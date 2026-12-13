package p136P0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import com.adguard.dnslibs.proxy.DnsMessageInfo;
import com.adguard.dnslibs.proxy.DnsProxy;
import java.io.Closeable;
import java.util.function.Consumer;
import p003A2.CloseableExtensions;
import p019C0.OutboundProxy;
import p036E.FilteringLogManager;
import p147Q2.AvailablePortFinder;
import p199W0.StatisticsManager;
import p376m6.Unit;
import p469w.DnsFilteringManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: P0.d, reason: use source file name */
/* JADX INFO: compiled from: DnsProxyWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000 ?2\u00020\u0001:\u0001@BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00160\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010%R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0017\u00106\u001a\u0002008\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b,\u00103R\u0014\u00109\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010)¨\u0006A"}, m19802d2 = {"LP0/d;", "Ljava/io/Closeable;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lw/b$d;", "paramsFromDnsFiltering", "LC0/c;", "outboundProxyConfig", "", "activeIPv6InterfaceExist", "LE/l;", "filteringLogManager", "LW0/d;", "statisticsManager", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "<init>", "(Landroid/content/Context;Lw/b$d;LC0/c;ZLE/l;LW0/d;Lcom/adguard/android/storage/RoutingMode;)V", "N", "()Z", "J", "(Lw/b$d;LC0/c;Lcom/adguard/android/storage/RoutingMode;Z)Z", "Lm6/E;", "close", "()V", "", "message", "Lkotlin/Function1;", "payload", "", "u", "([BLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lcom/adguard/dnslibs/proxy/DnsProxy;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/dnslibs/proxy/DnsProxy;", "e", "Landroid/content/Context;", "Lw/b$d;", "j", "LC0/c;", "k", "Z", "l", "LE/l;", "m", "LW0/d;", "n", "Lcom/adguard/android/storage/RoutingMode;", "", "o", "I", "()I", "listenPort", "p", "blockEchListenerPort", "q", "Ljava/lang/Object;", "sync", "r", "Lcom/adguard/dnslibs/proxy/DnsProxy;", "dnsProxy", "s", "started", "t", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DnsProxyWrapper implements Closeable {

    /* JADX INFO: renamed from: u */
    public static final Logger2 f4268u = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DnsProxyWrapper.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public OutboundProxy outboundProxyConfig;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean activeIPv6InterfaceExist;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RoutingMode routingMode;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int listenPort;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final int blockEchListenerPort;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public DnsProxy dnsProxy;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean started;

    public DnsProxyWrapper(Context context, DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering, OutboundProxy outboundProxy, boolean z9, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, RoutingMode routingMode) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(paramsFromDnsFiltering, "paramsFromDnsFiltering");
        Intrinsics.m19859f(filteringLogManager, "filteringLogManager");
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(routingMode, "routingMode");
        this.context = context;
        this.paramsFromDnsFiltering = paramsFromDnsFiltering;
        this.outboundProxyConfig = outboundProxy;
        this.activeIPv6InterfaceExist = z9;
        this.filteringLogManager = filteringLogManager;
        this.statisticsManager = statisticsManager;
        this.routingMode = routingMode;
        AvailablePortFinder availablePortFinder = AvailablePortFinder.f4700a;
        this.listenPort = availablePortFinder.m5372b();
        this.blockEchListenerPort = availablePortFinder.m5372b();
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: B */
    public static final void m5058B(Function1 payload, byte[] bArr) {
        Intrinsics.m19859f(payload, "$payload");
        Intrinsics.m19856c(bArr);
        payload.invoke(bArr);
    }

    /* JADX INFO: renamed from: J */
    public final boolean m5060J(DnsFilteringManager.ParamsForProtection paramsFromDnsFiltering, OutboundProxy outboundProxyConfig, RoutingMode routingMode, boolean activeIPv6InterfaceExist) {
        boolean z9;
        Intrinsics.m19859f(paramsFromDnsFiltering, "paramsFromDnsFiltering");
        Intrinsics.m19859f(routingMode, "routingMode");
        synchronized (this.sync) {
            Logger2 logger2 = f4268u;
            try {
                logger2.info("Request 'restart a DnsProxy' received");
                this.paramsFromDnsFiltering = paramsFromDnsFiltering;
                this.outboundProxyConfig = outboundProxyConfig;
                this.routingMode = routingMode;
                this.activeIPv6InterfaceExist = activeIPv6InterfaceExist;
                z9 = true;
                if (this.started) {
                    DnsProxy dnsProxy = this.dnsProxy;
                    if (dnsProxy != null) {
                        CloseableExtensions.m84a(dnsProxy);
                    }
                    this.dnsProxy = null;
                    this.dnsProxy = m5062i();
                    logger2.info("DnsProxy has been restarted");
                } else {
                    logger2.info("DnsProxy is not started, doing nothing");
                }
            } catch (Throwable th) {
                logger2.error("Failed to restart DnsProxy", th);
                z9 = false;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m5061N() {
        boolean z9;
        synchronized (this.sync) {
            Logger2 logger2 = f4268u;
            logger2.info("Request 'start a DnsProxy' received");
            try {
                z9 = true;
                if (this.started) {
                    logger2.info("DnsProxy is already started, do nothing");
                } else {
                    this.dnsProxy = m5062i();
                    this.started = true;
                    z9 = this.started;
                }
            } catch (Throwable th) {
                f4268u.warn("Failed to start DnsProxy", th);
            }
        }
        return z9;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.sync) {
            try {
                Logger2 logger2 = f4268u;
                logger2.info("Request 'stop a DnsProxy' received");
                if (this.started) {
                    logger2.info("Stopping DnsProxy");
                    this.started = false;
                    DnsProxy dnsProxy = this.dnsProxy;
                    if (dnsProxy != null) {
                        CloseableExtensions.m84a(dnsProxy);
                    }
                    this.dnsProxy = null;
                    logger2.info("DnsProxy has been stopped");
                } else {
                    logger2.info("DnsProxy is stopped already");
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final DnsProxy m5062i() {
        return DnsProxyCreator.f4249a.m5046c(this.context, this.listenPort, this.blockEchListenerPort, this.paramsFromDnsFiltering, this.outboundProxyConfig, this.activeIPv6InterfaceExist, this.filteringLogManager, this.statisticsManager, this.routingMode);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getBlockEchListenerPort() {
        return this.blockEchListenerPort;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getListenPort() {
        return this.listenPort;
    }

    /* JADX INFO: renamed from: u */
    public final Object m5065u(byte[] message, final Function1<? super byte[], Unit> payload) {
        Object obj;
        Unit unit;
        Intrinsics.m19859f(message, "message");
        Intrinsics.m19859f(payload, "payload");
        synchronized (this.sync) {
            try {
                obj = Boolean.FALSE;
                Logger2 logger2 = f4268u;
                try {
                    DnsProxy dnsProxy = this.dnsProxy;
                    if (dnsProxy != null) {
                        DnsMessageInfo dnsMessageInfo = new DnsMessageInfo();
                        dnsMessageInfo.transparent = true;
                        Unit unit2 = Unit.f18551a;
                        dnsProxy.handleMessageAsync(message, dnsMessageInfo, new Consumer() { // from class: P0.c
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj2) {
                                DnsProxyWrapper.m5058B(payload, (byte[]) obj2);
                            }
                        });
                        unit = Unit.f18551a;
                    } else {
                        unit = null;
                    }
                    obj = unit;
                } catch (Throwable th) {
                    logger2.error("Failed to handle Dns message", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
