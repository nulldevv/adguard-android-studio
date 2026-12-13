package p339g1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import p288c1.StatisticsData;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.Threading;
import p407m3.ThrottleDebouncer;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: g1.a, reason: use source file name */
/* JADX INFO: compiled from: CurrentProtectionSessionStrategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJO\u0010\u0015\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R\"\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b)\u0010!\"\u0004\b*\u0010#¨\u0006+"}, m34209d2 = {"Lg1/a;", "Lg1/b;", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Lm3/e;Lm3/N;)V", "Lc1/k;", "data", "Le7/E;", "b", "(Lc1/k;)V", "", "blockedAds", "blockedTrackers", "blockedThreats", "totalRequests", "bytesSent", "bytesReceived", "bytesSaved", DateTokenConverter.CONVERTER_KEY, "(Lc1/k;JJJJJJJ)V", "c", "()V", "a", "j", "Lm3/e;", "Lm3/O;", "Lm3/O;", "notifications", "J", "f", "()J", "setBlockedAds", "(J)V", "h", "setBlockedTrackers", "e", IntegerTokenConverter.CONVERTER_KEY, "setBytesSaved", "g", "setBlockedThreats", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CurrentProtectionSessionStrategy extends ReduceStrategy {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ThrottleDebouncer notifications;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long blockedAds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long blockedTrackers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long bytesSaved;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long blockedThreats;

    /* JADX INFO: renamed from: g1.a$a, reason: from toString */
    /* JADX INFO: compiled from: CurrentProtectionSessionStrategy.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001d\u0010\u0017¨\u0006\u001e"}, m34209d2 = {"Lg1/a$a;", "Ljava/io/Serializable;", "", "blockedAdsCount", "blockedTrackersCount", "blockedThreatsCount", "saved", "<init>", "(JJJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "J", "a", "()J", IntegerTokenConverter.CONVERTER_KEY, "c", "j", "b", "k", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class DataChanged implements Serializable {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final long blockedAdsCount;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long blockedTrackersCount;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final long blockedThreatsCount;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final long saved;

        public DataChanged(long j10, long j11, long j12, long j13) {
            this.blockedAdsCount = j10;
            this.blockedTrackersCount = j11;
            this.blockedThreatsCount = j12;
            this.saved = j13;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getBlockedAdsCount() {
            return this.blockedAdsCount;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getBlockedThreatsCount() {
            return this.blockedThreatsCount;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getBlockedTrackersCount() {
            return this.blockedTrackersCount;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getSaved() {
            return this.saved;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataChanged)) {
                return false;
            }
            DataChanged dataChanged = (DataChanged) other;
            return this.blockedAdsCount == dataChanged.blockedAdsCount && this.blockedTrackersCount == dataChanged.blockedTrackersCount && this.blockedThreatsCount == dataChanged.blockedThreatsCount && this.saved == dataChanged.saved;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.blockedAdsCount) * 31) + Long.hashCode(this.blockedTrackersCount)) * 31) + Long.hashCode(this.blockedThreatsCount)) * 31) + Long.hashCode(this.saved);
        }

        public String toString() {
            return "DataChanged(blockedAdsCount=" + this.blockedAdsCount + ", blockedTrackersCount=" + this.blockedTrackersCount + ", blockedThreatsCount=" + this.blockedThreatsCount + ", saved=" + this.saved + ")";
        }
    }

    /* JADX INFO: renamed from: g1.a$b */
    /* JADX INFO: compiled from: CurrentProtectionSessionStrategy.kt */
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
            CurrentProtectionSessionStrategy.this.bus.mo35001a(Reflection.m34216b(DataChanged.class), new DataChanged(CurrentProtectionSessionStrategy.this.getBlockedAds(), CurrentProtectionSessionStrategy.this.getBlockedTrackers(), CurrentProtectionSessionStrategy.this.getBlockedThreats(), CurrentProtectionSessionStrategy.this.getBytesSaved()));
        }
    }

    public CurrentProtectionSessionStrategy(Bus bus, Threading threading) {
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.bus = bus;
        this.notifications = new ThrottleDebouncer(threading.getBackground(), 60000L, 60000L);
    }

    @Override // p339g1.ReduceStrategy
    /* JADX INFO: renamed from: a */
    public void mo28797a() {
        this.blockedAds = 0L;
        this.blockedTrackers = 0L;
        this.bytesSaved = 0L;
        m28805j();
    }

    @Override // p339g1.ReduceStrategy
    /* JADX INFO: renamed from: b */
    public void mo28798b(StatisticsData data) {
        Intrinsics3.m34267g(data, "data");
        this.blockedAds += data.getBlockedAds();
        this.blockedTrackers += data.getBlockedTrackers();
        this.bytesSaved += data.getBytesSaved();
        this.blockedThreats += data.getBlockedThreats();
        m28805j();
    }

    @Override // p339g1.ReduceStrategy
    /* JADX INFO: renamed from: d */
    public void mo28800d(StatisticsData data, long blockedAds, long blockedTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived, long bytesSaved) {
        Intrinsics3.m34267g(data, "data");
        this.blockedAds += blockedAds;
        this.blockedTrackers += blockedTrackers;
        this.bytesSaved += bytesSaved;
        m28805j();
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getBlockedAds() {
        return this.blockedAds;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getBlockedThreats() {
        return this.blockedThreats;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getBlockedTrackers() {
        return this.blockedTrackers;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getBytesSaved() {
        return this.bytesSaved;
    }

    /* JADX INFO: renamed from: j */
    public final void m28805j() {
        this.notifications.m34975t(new b());
    }

    @Override // p339g1.ReduceStrategy
    /* JADX INFO: renamed from: c */
    public void mo28799c() {
    }
}
