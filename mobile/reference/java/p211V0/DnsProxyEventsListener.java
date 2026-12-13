package p211V0;

import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.dnslibs.proxy.DnsProxyEvents;
import com.adguard.dnslibs.proxy.DnsRequestProcessedEvent;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p060G.FilteringLogManager;
import p288c1.StatisticsManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: V0.b, reason: use source file name */
/* JADX INFO: compiled from: DnsProxyEventsListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00162\u00020\u0001:\u0001\u0010B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"LV0/b;", "Lcom/adguard/dnslibs/proxy/DnsProxyEvents;", "Landroid/util/SparseArray;", "", "upstreams", "LG/n;", "filteringLogManager", "Lc1/n;", "statisticsManager", "<init>", "(Landroid/util/SparseArray;LG/n;Lc1/n;)V", "Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "onRequestProcessed", "(Lcom/adguard/dnslibs/proxy/DnsRequestProcessedEvent;)V", "a", "Landroid/util/SparseArray;", "b", "LG/n;", "c", "Lc1/n;", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsProxyEventsListener implements DnsProxyEvents {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f10632e = LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsProxyEventsListener.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SparseArray<String> upstreams;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    public DnsProxyEventsListener(SparseArray<String> upstreams, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager) {
        Intrinsics3.m34267g(upstreams, "upstreams");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        this.upstreams = upstreams;
        this.filteringLogManager = filteringLogManager;
        this.statisticsManager = statisticsManager;
    }

    @Override // com.adguard.dnslibs.proxy.DnsProxyEvents
    public void onRequestProcessed(DnsRequestProcessedEvent event) {
        Logger2 logger2;
        Logger2 logger3 = f10632e;
        try {
            if (event == null) {
                logger3.warn("DNS request processed: nothing to post, received event is null");
                return;
            }
            List<String> rules = event.getRules();
            Intrinsics3.m34266f(rules, "getRules(...)");
            boolean z9 = true;
            if (!(!rules.isEmpty()) || event.isWhitelist()) {
                z9 = false;
            }
            this.statisticsManager.m16131L(this.statisticsManager.m16146a0("com.adguard.dns", event.getDomain(), (24 & 4) != 0 ? 0L : z9 ? 1L : 0L, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? 1L : 0L, (24 & 32) != 0 ? 0L : event.getBytesSent(), (24 & 64) != 0 ? 0L : event.getBytesReceived()));
            this.filteringLogManager.m3588Xb(event, this.upstreams);
            try {
                logger2 = logger3;
                try {
                    logger2.debug("DNS Request processed: [domain=" + event.getDomain() + ", type=" + event.getType() + ", startTime=" + event.getStartTime() + ", elapsed=" + event.getElapsed() + ", status=" + event.getStatus() + ", answer=" + event.getAnswer() + ", originalAnswer=" + event.getOriginalAnswer() + ", upstreamId=" + event.getUpstreamId() + ", bytesSent=" + event.getBytesSent() + ", bytesReceived=" + event.getBytesReceived() + ", rules=" + event.getRules() + ", filterListIds=" + event.getFilterListIds() + ", whitelist=" + event.isWhitelist() + ", error=" + event.getError() + ", cacheHit=" + event.isCacheHit() + ", dnssec=" + event.isDNSSEC() + ", blockingReason=" + event.getBlockingReason() + "]");
                } catch (Throwable th) {
                    th = th;
                    logger2.error("DNS request processed: " + (event != null ? event.getDomain() : null), th);
                }
            } catch (Throwable th2) {
                th = th2;
                logger2 = logger3;
            }
        } catch (Throwable th3) {
            th = th3;
            logger2 = logger3;
        }
    }
}
