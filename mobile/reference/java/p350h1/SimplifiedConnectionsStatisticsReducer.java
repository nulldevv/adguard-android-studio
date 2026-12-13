package p350h1;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p116L5.TruncateUnit;
import p116L5.TruncateUnit2;
import p116L5.TruncateUnit3;
import p116L5.TruncateUnit4;
import p116L5.TruncateUnit5;
import p288c1.StatisticsData;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p339g1.ReduceStrategy;
import p339g1.ReduceStrategyExtensions;
import p488t7.InterfaceC10177a;
import p528x3.MapExtensions;
import p552z7.PrimitiveRanges3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: h1.c, reason: use source file name */
/* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\u0018\u0000 22\u00020\u0001:\u0002\u001e$B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJg\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJO\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010#J'\u0010'\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*Jo\u00102\u001a\u00020\u001d*\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0,\u0012\u0004\u0012\u00020\u00180+2\u001e\u0010-\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0,\u0012\u0004\u0012\u00020\u00180+2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0017\u001a\u00020\u00052\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000500H\u0002¢\u0006\u0004\b2\u00103J3\u00105\u001a\u00020\u001d*\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0,\u0012\u0004\u0012\u00020\u0018042\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u001d*\b\u0012\u0004\u0012\u00020\u0018072\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010:R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010;R\"\u0010A\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010BR\u0014\u0010D\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010B¨\u0006E"}, m34209d2 = {"Lh1/c;", "Lg1/b;", "Lh1/b;", "statisticsBundle", "Lkotlin/Function0;", "", "clock", "<init>", "(Lh1/b;Lt7/a;)V", IntegerTokenConverter.CONVERTER_KEY, "()Lh1/b;", "", "dnsData", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "bytesSent", "bytesReceived", "bytesSaved", "blockedAds", "blockedThreats", "blockedTrackers", "totalRequests", "averageTime", "now", "Lh1/a;", "j", "(ZLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJ)Lh1/a;", "Lc1/k;", "data", "Le7/E;", "b", "(Lc1/k;)V", DateTokenConverter.CONVERTER_KEY, "(Lc1/k;JJJJJJJ)V", "a", "()V", "c", "bundle", "Lh1/c$c;", "e", "(JJLh1/b;)Lh1/c$c;", "k", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lh1/a;", "", "Le7/n;", "statisticsToShift", "LL5/n;", "truncateUnit", "Lkotlin/Function1;", "timeTransformer", "f", "(Ljava/util/Map;Ljava/util/Map;LL5/n;JLkotlin/jvm/functions/Function1;)V", "", "m", "(Ljava/util/Map;J)V", "", "g", "(Ljava/util/List;J)V", "Lh1/b;", "Lt7/a;", "Z", "h", "()Z", "l", "(Z)V", "inflated", "J", "hourInMs", "dayInMs", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SimplifiedConnectionsStatisticsReducer extends ReduceStrategy {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f32631g = LoggerFactory.f756a.m1215b(Reflection.m34216b(SimplifiedConnectionsStatisticsReducer.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SimplifiedConnectionsStatisticsBundle statisticsBundle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<Long> clock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public volatile boolean inflated;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long hourInMs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long dayInMs;

    /* JADX INFO: renamed from: h1.c$a */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC10177a<Long> {

        /* JADX INFO: renamed from: e */
        public static final a f32637e = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: h1.c$c, reason: from toString */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012@\u0010\u000e\u001a<\u00128\u00126\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tj\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f`\r0\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JJ\u0010\u0017\u001a<\u00128\u00126\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tj\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f`\r0\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010\u0016RQ\u0010\u000e\u001a<\u00128\u00126\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tj\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f`\r0\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010)\u001a\u0004\b*\u0010\u0018¨\u0006+"}, m34209d2 = {"Lh1/c$c;", "", "", "averageTime", "Lz7/k;", "timeRange", "LL5/n;", "truncateUnit", "Lkotlin/Function0;", "Ljava/util/HashMap;", "Le7/n;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lh1/a;", "Lkotlin/collections/HashMap;", "getBundle", "<init>", "(JLz7/k;LL5/n;Lt7/a;)V", "a", "()J", "b", "()Lz7/k;", "c", "()LL5/n;", DateTokenConverter.CONVERTER_KEY, "()Lt7/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getAverageTime", "Lz7/k;", "getTimeRange", "LL5/n;", "getTruncateUnit", "Lt7/a;", "getGetBundle", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class StatisticsRecordChronometricData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long averageTime;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 timeRange;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final TruncateUnit5 truncateUnit;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final InterfaceC10177a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> getBundle;

        /* JADX WARN: Multi-variable type inference failed */
        public StatisticsRecordChronometricData(long j10, PrimitiveRanges3 timeRange, TruncateUnit5 truncateUnit, InterfaceC10177a<? extends HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> getBundle) {
            Intrinsics3.m34267g(timeRange, "timeRange");
            Intrinsics3.m34267g(truncateUnit, "truncateUnit");
            Intrinsics3.m34267g(getBundle, "getBundle");
            this.averageTime = j10;
            this.timeRange = timeRange;
            this.truncateUnit = truncateUnit;
            this.getBundle = getBundle;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getAverageTime() {
            return this.averageTime;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PrimitiveRanges3 getTimeRange() {
            return this.timeRange;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final TruncateUnit5 getTruncateUnit() {
            return this.truncateUnit;
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC10177a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> m29501d() {
            return this.getBundle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StatisticsRecordChronometricData)) {
                return false;
            }
            StatisticsRecordChronometricData statisticsRecordChronometricData = (StatisticsRecordChronometricData) other;
            return this.averageTime == statisticsRecordChronometricData.averageTime && Intrinsics3.m34262b(this.timeRange, statisticsRecordChronometricData.timeRange) && Intrinsics3.m34262b(this.truncateUnit, statisticsRecordChronometricData.truncateUnit) && Intrinsics3.m34262b(this.getBundle, statisticsRecordChronometricData.getBundle);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.averageTime) * 31) + this.timeRange.hashCode()) * 31) + this.truncateUnit.hashCode()) * 31) + this.getBundle.hashCode();
        }

        public String toString() {
            return "StatisticsRecordChronometricData(averageTime=" + this.averageTime + ", timeRange=" + this.timeRange + ", truncateUnit=" + this.truncateUnit + ", getBundle=" + this.getBundle + ")";
        }
    }

    /* JADX INFO: renamed from: h1.c$d */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32642a;

        static {
            int[] iArr = new int[NetworkType.values().length];
            try {
                iArr[NetworkType.Cellular.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkType.WiFi.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkType.Any.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NetworkType.None.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f32642a = iArr;
        }
    }

    /* JADX INFO: renamed from: h1.c$e */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u0000j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Ljava/util/HashMap;", "Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lh1/a;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<HashMap<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimplifiedConnectionsStatisticsBundle f32643e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle) {
            super(0);
            this.f32643e = simplifiedConnectionsStatisticsBundle;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> invoke() {
            return this.f32643e.m29483g();
        }
    }

    /* JADX INFO: renamed from: h1.c$f */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u0000j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Ljava/util/HashMap;", "Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lh1/a;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<HashMap<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimplifiedConnectionsStatisticsBundle f32644e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle) {
            super(0);
            this.f32644e = simplifiedConnectionsStatisticsBundle;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> invoke() {
            return this.f32644e.m29481e();
        }
    }

    /* JADX INFO: renamed from: h1.c$g */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u0000j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Ljava/util/HashMap;", "Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lh1/a;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<HashMap<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimplifiedConnectionsStatisticsBundle f32645e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle) {
            super(0);
            this.f32645e = simplifiedConnectionsStatisticsBundle;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> invoke() {
            return this.f32645e.m29482f();
        }
    }

    /* JADX INFO: renamed from: h1.c$h */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u0000j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Ljava/util/HashMap;", "Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lh1/a;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<HashMap<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimplifiedConnectionsStatisticsBundle f32646e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle) {
            super(0);
            this.f32646e = simplifiedConnectionsStatisticsBundle;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> invoke() {
            return this.f32646e.m29484h();
        }
    }

    /* JADX INFO: renamed from: h1.c$i */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "averageTimeToNetworkType", "Lh1/a;", "<anonymous parameter 1>", "", "a", "(Le7/n;Lh1/a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PrimitiveRanges3 f32647e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SimplifiedConnectionStatistics f32648i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(PrimitiveRanges3 primitiveRanges3, SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            super(2);
            this.f32647e = primitiveRanges3;
            this.f32648i = simplifiedConnectionStatistics;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(Tuples<Long, ? extends NetworkType> averageTimeToNetworkType, SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            Intrinsics3.m34267g(averageTimeToNetworkType, "averageTimeToNetworkType");
            Intrinsics3.m34267g(simplifiedConnectionStatistics, "<anonymous parameter 1>");
            long first = this.f32647e.getFirst();
            long last = this.f32647e.getLast();
            long jLongValue = averageTimeToNetworkType.m27666c().longValue();
            return Boolean.valueOf(first <= jLongValue && jLongValue <= last && this.f32648i.getNetworkType() == averageTimeToNetworkType.m27667d());
        }
    }

    /* JADX INFO: renamed from: h1.c$j */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "averageTimeToNetworkType", "Lh1/a;", "stats", "", "a", "(Le7/n;Lh1/a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PrimitiveRanges3 f32649e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkType f32650i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(PrimitiveRanges3 primitiveRanges3, NetworkType networkType) {
            super(2);
            this.f32649e = primitiveRanges3;
            this.f32650i = networkType;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(Tuples<Long, ? extends NetworkType> averageTimeToNetworkType, SimplifiedConnectionStatistics stats) {
            Intrinsics3.m34267g(averageTimeToNetworkType, "averageTimeToNetworkType");
            Intrinsics3.m34267g(stats, "stats");
            long first = this.f32649e.getFirst();
            long last = this.f32649e.getLast();
            long jLongValue = averageTimeToNetworkType.m27666c().longValue();
            return Boolean.valueOf(first <= jLongValue && jLongValue <= last && stats.getNetworkType() == this.f32650i);
        }
    }

    /* JADX INFO: renamed from: h1.c$k */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(J)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Long, Long> {
        public k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Long m29508a(long j10) {
            return Long.valueOf(ReduceStrategyExtensions.m28812c(SimplifiedConnectionsStatisticsReducer.this, j10, -24, true));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l10) {
            return m29508a(l10.longValue());
        }
    }

    /* JADX INFO: renamed from: h1.c$l */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(J)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Long, Long> {
        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Long m29509a(long j10) {
            return Long.valueOf(ReduceStrategyExtensions.m28810a(SimplifiedConnectionsStatisticsReducer.this, j10, -7, true));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l10) {
            return m29509a(l10.longValue());
        }
    }

    /* JADX INFO: renamed from: h1.c$m */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "it", "a", "(J)Ljava/lang/Long;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<Long, Long> {
        public m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Long m29510a(long j10) {
            return Long.valueOf(ReduceStrategyExtensions.m28810a(SimplifiedConnectionsStatisticsReducer.this, j10, -30, true));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l10) {
            return m29510a(l10.longValue());
        }
    }

    /* JADX INFO: renamed from: h1.c$n */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"Le7/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "averageTimeToNetworkType", "Lh1/a;", "<anonymous parameter 1>", "", "a", "(Le7/n;Lh1/a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function2<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PrimitiveRanges3 f32654e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Tuples<Long, NetworkType> f32655i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(PrimitiveRanges3 primitiveRanges3, Tuples<Long, ? extends NetworkType> tuples) {
            super(2);
            this.f32654e = primitiveRanges3;
            this.f32655i = tuples;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo40893invoke(Tuples<Long, ? extends NetworkType> averageTimeToNetworkType, SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            Intrinsics3.m34267g(averageTimeToNetworkType, "averageTimeToNetworkType");
            Intrinsics3.m34267g(simplifiedConnectionStatistics, "<anonymous parameter 1>");
            long first = this.f32654e.getFirst();
            long last = this.f32654e.getLast();
            long jLongValue = averageTimeToNetworkType.m27666c().longValue();
            return Boolean.valueOf(first <= jLongValue && jLongValue <= last && this.f32655i.m27667d() == averageTimeToNetworkType.m27667d());
        }
    }

    public /* synthetic */ SimplifiedConnectionsStatisticsReducer(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle, InterfaceC10177a interfaceC10177a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(simplifiedConnectionsStatisticsBundle, (i10 & 2) != 0 ? a.f32637e : interfaceC10177a);
    }

    @Override // p339g1.ReduceStrategy
    /* JADX INFO: renamed from: a */
    public void mo28797a() {
        synchronized (this) {
            Logger2 logger2 = f32631g;
            logger2.info("Request 'process data clear' received");
            this.statisticsBundle.m29479c();
            logger2.info("Request 'process data clear' processed");
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p339g1.ReduceStrategy
    /* JADX INFO: renamed from: b */
    public void mo28798b(StatisticsData data) {
        Intrinsics3.m34267g(data, "data");
        synchronized (this) {
            try {
                boolean zM34262b = Intrinsics3.m34262b(data.getPackageName(), "com.adguard.dns");
                SimplifiedConnectionStatistics simplifiedConnectionStatisticsM29494k = m29494k(data.getNetworkType());
                if (simplifiedConnectionStatisticsM29494k != null) {
                    simplifiedConnectionStatisticsM29494k.m29474q(data.getBlockedAds(), data.getBlockedTrackers(), data.getBlockedThreats(), data.getBytesSaved(), data.getBytesSent(), data.getBytesReceived(), zM34262b ? data.getBytesSent() : 0L, zM34262b ? data.getBytesReceived() : 0L, zM34262b ? data.getBytesSaved() : 0L, zM34262b ? data.getTotalRequests() : 0L, zM34262b ? data.getBlockedAds() : 0L, zM34262b ? data.getBlockedTrackers() : 0L, data.getTotalRequests());
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p339g1.ReduceStrategy
    /* JADX INFO: renamed from: c */
    public void mo28799c() {
        synchronized (this) {
            Logger2 logger2 = f32631g;
            logger2.info("Request 'process data flush' received");
            long jLongValue = this.clock.invoke().longValue();
            HashMap map = new HashMap();
            m29489f(this.statisticsBundle.m29483g(), map, TruncateUnit2.f6675a, jLongValue, new k());
            HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> mapM29481e = this.statisticsBundle.m29481e();
            TruncateUnit truncateUnit = TruncateUnit.f6674a;
            m29489f(mapM29481e, map, truncateUnit, jLongValue, new l());
            m29489f(this.statisticsBundle.m29482f(), map, truncateUnit, jLongValue, new m());
            m29496m(map, jLongValue);
            m29490g(Collections4.m28627p(this.statisticsBundle.getTempCellularStatistics(), this.statisticsBundle.getTempWiFiStatistics(), this.statisticsBundle.getTempAnyStatistics()), jLongValue);
            this.statisticsBundle.getTempWiFiStatistics().m29458a();
            this.statisticsBundle.getTempCellularStatistics().m29458a();
            this.statisticsBundle.getTempAnyStatistics().m29458a();
            this.statisticsBundle.getTempCellularStatistics().m29476s(jLongValue);
            this.statisticsBundle.getTempWiFiStatistics().m29476s(jLongValue);
            this.statisticsBundle.getTempAnyStatistics().m29476s(jLongValue);
            logger2.info("Request 'process data flush' processed");
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p339g1.ReduceStrategy
    /* JADX INFO: renamed from: d */
    public void mo28800d(StatisticsData data, long blockedAds, long blockedTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived, long bytesSaved) {
        Intrinsics3.m34267g(data, "data");
        synchronized (this) {
            boolean zM34262b = Intrinsics3.m34262b(data.getPackageName(), "com.adguard.dns");
            SimplifiedConnectionStatistics simplifiedConnectionStatisticsM29494k = m29494k(data.getNetworkType());
            if (simplifiedConnectionStatisticsM29494k != null) {
                simplifiedConnectionStatisticsM29494k.m29474q(blockedAds, blockedTrackers, blockedThreats, bytesSaved, bytesSent, bytesReceived, zM34262b ? bytesSent : 0L, zM34262b ? bytesReceived : 0L, zM34262b ? bytesSaved : 0L, zM34262b ? totalRequests : 0L, zM34262b ? blockedAds : 0L, zM34262b ? blockedTrackers : 0L, totalRequests);
            }
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: e */
    public final StatisticsRecordChronometricData m29488e(long averageTime, long now, SimplifiedConnectionsStatisticsBundle bundle) {
        PrimitiveRanges3 primitiveRanges3 = new PrimitiveRanges3(now - this.dayInMs, now);
        long first = primitiveRanges3.getFirst();
        if (averageTime <= primitiveRanges3.getLast() && first <= averageTime) {
            TruncateUnit2 truncateUnit2 = TruncateUnit2.f6675a;
            long jMo7713a = truncateUnit2.mo7713a(averageTime);
            return new StatisticsRecordChronometricData(jMo7713a, new PrimitiveRanges3(jMo7713a, ReduceStrategyExtensions.m28813d(this, jMo7713a, 0, false, 6, null)), truncateUnit2, new e(bundle));
        }
        PrimitiveRanges3 primitiveRanges4 = new PrimitiveRanges3(now - (((long) 7) * this.dayInMs), now);
        long first2 = primitiveRanges4.getFirst();
        if (averageTime <= primitiveRanges4.getLast() && first2 <= averageTime) {
            TruncateUnit4 truncateUnit4 = TruncateUnit4.f6677a;
            long jMo7713a2 = truncateUnit4.mo7713a(averageTime);
            return new StatisticsRecordChronometricData(jMo7713a2, new PrimitiveRanges3(jMo7713a2, ReduceStrategyExtensions.m28817h(this, jMo7713a2, 0, false, 6, null)), truncateUnit4, new f(bundle));
        }
        PrimitiveRanges3 primitiveRanges5 = new PrimitiveRanges3(now - (((long) 30) * this.dayInMs), now);
        long first3 = primitiveRanges5.getFirst();
        if (averageTime > primitiveRanges5.getLast() || first3 > averageTime) {
            TruncateUnit3 truncateUnit3 = TruncateUnit3.f6676a;
            long jMo7713a3 = truncateUnit3.mo7713a(averageTime);
            return new StatisticsRecordChronometricData(jMo7713a3, new PrimitiveRanges3(jMo7713a3, ReduceStrategyExtensions.m28815f(this, jMo7713a3, 0, false, 6, null)), truncateUnit3, new h(bundle));
        }
        TruncateUnit truncateUnit = TruncateUnit.f6674a;
        long jMo7713a4 = truncateUnit.mo7713a(averageTime);
        return new StatisticsRecordChronometricData(jMo7713a4, new PrimitiveRanges3(jMo7713a4, ReduceStrategyExtensions.m28811b(this, jMo7713a4, 0, false, 6, null)), truncateUnit, new g(bundle));
    }

    /* JADX INFO: renamed from: f */
    public final void m29489f(Map<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> map, Map<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> map2, TruncateUnit5 truncateUnit5, long j10, Function1<? super Long, Long> function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> entry : map.entrySet()) {
            if (entry.getKey().m27666c().longValue() < truncateUnit5.mo7713a(function1.invoke(Long.valueOf(j10)).longValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator<Map.Entry<? extends Tuples<Long, NetworkType>, ? extends SimplifiedConnectionStatistics>> it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            map.remove(it.next().getKey());
        }
        map2.putAll(linkedHashMap);
    }

    /* JADX INFO: renamed from: g */
    public final void m29490g(List<SimplifiedConnectionStatistics> list, long j10) {
        SimplifiedConnectionStatistics simplifiedConnectionStatistics;
        for (SimplifiedConnectionStatistics simplifiedConnectionStatistics2 : list) {
            StatisticsRecordChronometricData statisticsRecordChronometricDataM29488e = m29488e(simplifiedConnectionStatistics2.getTime(), j10, this.statisticsBundle);
            long averageTime = statisticsRecordChronometricDataM29488e.getAverageTime();
            PrimitiveRanges3 timeRange = statisticsRecordChronometricDataM29488e.getTimeRange();
            InterfaceC10177a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> interfaceC10177aM29501d = statisticsRecordChronometricDataM29488e.m29501d();
            Map.Entry entryM39827a = MapExtensions.m39827a(interfaceC10177aM29501d.invoke(), new i(timeRange, simplifiedConnectionStatistics2));
            if (entryM39827a == null || (simplifiedConnectionStatistics = (SimplifiedConnectionStatistics) entryM39827a.getValue()) == null) {
                HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> mapInvoke = interfaceC10177aM29501d.invoke();
                Tuples<Long, NetworkType> tuplesM27680a = Tuples3.m27680a(Long.valueOf(averageTime), simplifiedConnectionStatistics2.getNetworkType());
                SimplifiedConnectionStatistics simplifiedConnectionStatistics3 = new SimplifiedConnectionStatistics(averageTime, simplifiedConnectionStatistics2.getNetworkType(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
                simplifiedConnectionStatistics3.m29475r(simplifiedConnectionStatistics2);
                Unit unit = Unit.f31232a;
                mapInvoke.put(tuplesM27680a, simplifiedConnectionStatistics3);
            } else {
                simplifiedConnectionStatistics.m29475r(simplifiedConnectionStatistics2);
            }
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getInflated() {
        return this.inflated;
    }

    /* JADX INFO: renamed from: i */
    public final SimplifiedConnectionsStatisticsBundle m29492i() {
        SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle;
        synchronized (this) {
            simplifiedConnectionsStatisticsBundle = this.statisticsBundle;
        }
        return simplifiedConnectionsStatisticsBundle;
    }

    /* JADX INFO: renamed from: j */
    public final SimplifiedConnectionStatistics m29493j(boolean dnsData, NetworkType networkType, long bytesSent, long bytesReceived, long bytesSaved, long blockedAds, long blockedThreats, long blockedTrackers, long totalRequests, long averageTime, long now) {
        SimplifiedConnectionStatistics simplifiedConnectionStatisticsPut;
        Intrinsics3.m34267g(networkType, "networkType");
        synchronized (this) {
            try {
                StatisticsRecordChronometricData statisticsRecordChronometricDataM29488e = m29488e(averageTime, now, this.statisticsBundle);
                long averageTime2 = statisticsRecordChronometricDataM29488e.getAverageTime();
                PrimitiveRanges3 timeRange = statisticsRecordChronometricDataM29488e.getTimeRange();
                statisticsRecordChronometricDataM29488e.getTruncateUnit();
                InterfaceC10177a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> interfaceC10177aM29501d = statisticsRecordChronometricDataM29488e.m29501d();
                Map.Entry entryM39827a = MapExtensions.m39827a(interfaceC10177aM29501d.invoke(), new j(timeRange, networkType));
                if (entryM39827a == null || (simplifiedConnectionStatisticsPut = (SimplifiedConnectionStatistics) entryM39827a.getValue()) == null) {
                    HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> mapInvoke = interfaceC10177aM29501d.invoke();
                    Tuples<Long, NetworkType> tuplesM27680a = Tuples3.m27680a(Long.valueOf(averageTime2), networkType);
                    SimplifiedConnectionStatistics simplifiedConnectionStatistics = new SimplifiedConnectionStatistics(averageTime2, networkType, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
                    simplifiedConnectionStatistics.m29474q(blockedAds, blockedTrackers, blockedThreats, bytesSaved, bytesSent, bytesReceived, dnsData ? bytesSent : 0L, dnsData ? bytesReceived : 0L, dnsData ? bytesSaved : 0L, dnsData ? totalRequests : 0L, dnsData ? blockedAds : 0L, dnsData ? blockedTrackers : 0L, totalRequests);
                    Unit unit = Unit.f31232a;
                    simplifiedConnectionStatisticsPut = mapInvoke.put(tuplesM27680a, simplifiedConnectionStatistics);
                } else {
                    simplifiedConnectionStatisticsPut.m29474q(blockedAds, blockedTrackers, blockedThreats, bytesSaved, bytesSent, bytesReceived, dnsData ? bytesSent : 0L, dnsData ? bytesReceived : 0L, dnsData ? bytesSaved : 0L, dnsData ? totalRequests : 0L, dnsData ? blockedAds : 0L, dnsData ? blockedTrackers : 0L, totalRequests);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return simplifiedConnectionStatisticsPut;
    }

    /* JADX INFO: renamed from: k */
    public final SimplifiedConnectionStatistics m29494k(NetworkType networkType) {
        int i10 = d.f32642a[networkType.ordinal()];
        if (i10 == 1) {
            return this.statisticsBundle.getTempCellularStatistics();
        }
        if (i10 == 2) {
            return this.statisticsBundle.getTempWiFiStatistics();
        }
        if (i10 == 3) {
            return this.statisticsBundle.getTempAnyStatistics();
        }
        if (i10 == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: l */
    public final void m29495l(boolean z9) {
        this.inflated = z9;
    }

    /* JADX INFO: renamed from: m */
    public final void m29496m(Map<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> map, long j10) {
        SimplifiedConnectionStatistics simplifiedConnectionStatistics;
        for (Map.Entry<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> entry : map.entrySet()) {
            Tuples<Long, NetworkType> key = entry.getKey();
            SimplifiedConnectionStatistics value = entry.getValue();
            StatisticsRecordChronometricData statisticsRecordChronometricDataM29488e = m29488e(key.m27666c().longValue(), j10, this.statisticsBundle);
            long averageTime = statisticsRecordChronometricDataM29488e.getAverageTime();
            PrimitiveRanges3 timeRange = statisticsRecordChronometricDataM29488e.getTimeRange();
            InterfaceC10177a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> interfaceC10177aM29501d = statisticsRecordChronometricDataM29488e.m29501d();
            Map.Entry entryM39827a = MapExtensions.m39827a(interfaceC10177aM29501d.invoke(), new n(timeRange, key));
            if (entryM39827a == null || (simplifiedConnectionStatistics = (SimplifiedConnectionStatistics) entryM39827a.getValue()) == null) {
                HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> mapInvoke = interfaceC10177aM29501d.invoke();
                Tuples<Long, NetworkType> tuplesM27680a = Tuples3.m27680a(Long.valueOf(averageTime), value.getNetworkType());
                SimplifiedConnectionStatistics simplifiedConnectionStatistics2 = new SimplifiedConnectionStatistics(averageTime, value.getNetworkType(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
                simplifiedConnectionStatistics2.m29475r(value);
                Unit unit = Unit.f31232a;
                mapInvoke.put(tuplesM27680a, simplifiedConnectionStatistics2);
            } else {
                simplifiedConnectionStatistics.m29475r(value);
            }
        }
    }

    public SimplifiedConnectionsStatisticsReducer(SimplifiedConnectionsStatisticsBundle statisticsBundle, InterfaceC10177a<Long> clock) {
        Intrinsics3.m34267g(statisticsBundle, "statisticsBundle");
        Intrinsics3.m34267g(clock, "clock");
        this.statisticsBundle = statisticsBundle;
        this.clock = clock;
        this.hourInMs = CoreConstants.MILLIS_IN_ONE_HOUR;
        this.dayInMs = ((long) 24) * CoreConstants.MILLIS_IN_ONE_HOUR;
    }
}
