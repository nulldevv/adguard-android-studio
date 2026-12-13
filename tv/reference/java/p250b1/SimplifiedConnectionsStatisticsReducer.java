package p250b1;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p003A2.MapExtensions;
import p016B6.InterfaceC0107a;
import p068H4.TruncateUnit;
import p068H4.TruncateUnit2;
import p068H4.TruncateUnit3;
import p068H4.TruncateUnit4;
import p068H4.TruncateUnit5;
import p070H6.PrimitiveRanges3;
import p199W0.StatisticsData;
import p236a1.ReduceStrategy;
import p236a1.ReduceStrategyExtensions;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b1.c, reason: use source file name */
/* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000e\u0018\u0000 22\u00020\u0001:\u0002\u001e$B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJg\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJO\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010#J'\u0010'\u001a\u00020&2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*Jo\u00102\u001a\u00020\u001d*\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0,\u0012\u0004\u0012\u00020\u00180+2\u001e\u0010-\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0,\u0012\u0004\u0012\u00020\u00180+2\u0006\u0010/\u001a\u00020.2\u0006\u0010\u0017\u001a\u00020\u00052\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000500H\u0002¢\u0006\u0004\b2\u00103J3\u00105\u001a\u00020\u001d*\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0,\u0012\u0004\u0012\u00020\u0018042\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\u001d*\b\u0012\u0004\u0012\u00020\u0018072\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010:R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010;R\"\u0010A\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010BR\u0014\u0010D\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010B¨\u0006E"}, m19802d2 = {"Lb1/c;", "La1/b;", "Lb1/b;", "statisticsBundle", "Lkotlin/Function0;", "", "clock", "<init>", "(Lb1/b;LB6/a;)V", IntegerTokenConverter.CONVERTER_KEY, "()Lb1/b;", "", "dnsData", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "networkType", "bytesSent", "bytesReceived", "bytesSaved", "blockedAds", "blockedThreats", "blockedTrackers", "totalRequests", "averageTime", "now", "Lb1/a;", "j", "(ZLcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;JJJJJJJJJ)Lb1/a;", "LW0/a;", "data", "Lm6/E;", "b", "(LW0/a;)V", DateTokenConverter.CONVERTER_KEY, "(LW0/a;JJJJJJJ)V", "a", "()V", "c", "bundle", "Lb1/c$c;", "e", "(JJLb1/b;)Lb1/c$c;", "k", "(Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;)Lb1/a;", "", "Lm6/n;", "statisticsToShift", "LH4/n;", "truncateUnit", "Lkotlin/Function1;", "timeTransformer", "f", "(Ljava/util/Map;Ljava/util/Map;LH4/n;JLkotlin/jvm/functions/Function1;)V", "", "m", "(Ljava/util/Map;J)V", "", "g", "(Ljava/util/List;J)V", "Lb1/b;", "LB6/a;", "Z", "h", "()Z", "l", "(Z)V", "inflated", "J", "hourInMs", "dayInMs", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SimplifiedConnectionsStatisticsReducer extends ReduceStrategy {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f7794g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(SimplifiedConnectionsStatisticsReducer.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SimplifiedConnectionsStatisticsBundle statisticsBundle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0107a<Long> clock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public volatile boolean inflated;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long hourInMs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long dayInMs;

    /* JADX INFO: renamed from: b1.c$a */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC0107a<Long> {

        /* JADX INFO: renamed from: e */
        public static final a f7800e = new a();

        public a() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: b1.c$c, reason: from toString */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012@\u0010\u000e\u001a<\u00128\u00126\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tj\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f`\r0\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JJ\u0010\u0017\u001a<\u00128\u00126\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tj\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f`\r0\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010\u0016RQ\u0010\u000e\u001a<\u00128\u00126\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f0\tj\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\f`\r0\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010)\u001a\u0004\b*\u0010\u0018¨\u0006+"}, m19802d2 = {"Lb1/c$c;", "", "", "averageTime", "LH6/k;", "timeRange", "LH4/n;", "truncateUnit", "Lkotlin/Function0;", "Ljava/util/HashMap;", "Lm6/n;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lb1/a;", "Lkotlin/collections/HashMap;", "getBundle", "<init>", "(JLH6/k;LH4/n;LB6/a;)V", "a", "()J", "b", "()LH6/k;", "c", "()LH4/n;", DateTokenConverter.CONVERTER_KEY, "()LB6/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getAverageTime", "LH6/k;", "getTimeRange", "LH4/n;", "getTruncateUnit", "LB6/a;", "getGetBundle", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class StatisticsRecordChronometricData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long averageTime;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final PrimitiveRanges3 timeRange;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final TruncateUnit5 truncateUnit;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final InterfaceC0107a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> getBundle;

        /* JADX WARN: Multi-variable type inference failed */
        public StatisticsRecordChronometricData(long j9, PrimitiveRanges3 timeRange, TruncateUnit5 truncateUnit, InterfaceC0107a<? extends HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> getBundle) {
            Intrinsics.m19859f(timeRange, "timeRange");
            Intrinsics.m19859f(truncateUnit, "truncateUnit");
            Intrinsics.m19859f(getBundle, "getBundle");
            this.averageTime = j9;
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
        public final InterfaceC0107a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> m9618d() {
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
            return this.averageTime == statisticsRecordChronometricData.averageTime && Intrinsics.m19854a(this.timeRange, statisticsRecordChronometricData.timeRange) && Intrinsics.m19854a(this.truncateUnit, statisticsRecordChronometricData.truncateUnit) && Intrinsics.m19854a(this.getBundle, statisticsRecordChronometricData.getBundle);
        }

        public int hashCode() {
            return (((((Long.hashCode(this.averageTime) * 31) + this.timeRange.hashCode()) * 31) + this.truncateUnit.hashCode()) * 31) + this.getBundle.hashCode();
        }

        public String toString() {
            return "StatisticsRecordChronometricData(averageTime=" + this.averageTime + ", timeRange=" + this.timeRange + ", truncateUnit=" + this.truncateUnit + ", getBundle=" + this.getBundle + ")";
        }
    }

    /* JADX INFO: renamed from: b1.c$d */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7805a;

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
            f7805a = iArr;
        }
    }

    /* JADX INFO: renamed from: b1.c$e */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u0000j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Ljava/util/HashMap;", "Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lb1/a;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<HashMap<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimplifiedConnectionsStatisticsBundle f7806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle) {
            super(0);
            this.f7806e = simplifiedConnectionsStatisticsBundle;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> invoke() {
            return this.f7806e.m9600g();
        }
    }

    /* JADX INFO: renamed from: b1.c$f */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u0000j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Ljava/util/HashMap;", "Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lb1/a;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<HashMap<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimplifiedConnectionsStatisticsBundle f7807e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle) {
            super(0);
            this.f7807e = simplifiedConnectionsStatisticsBundle;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> invoke() {
            return this.f7807e.m9598e();
        }
    }

    /* JADX INFO: renamed from: b1.c$g */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u0000j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Ljava/util/HashMap;", "Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lb1/a;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<HashMap<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimplifiedConnectionsStatisticsBundle f7808e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle) {
            super(0);
            this.f7808e = simplifiedConnectionsStatisticsBundle;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> invoke() {
            return this.f7808e.m9599f();
        }
    }

    /* JADX INFO: renamed from: b1.c$h */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a6\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u00040\u0000j\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m19802d2 = {"Ljava/util/HashMap;", "Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "Lb1/a;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<HashMap<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SimplifiedConnectionsStatisticsBundle f7809e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle) {
            super(0);
            this.f7809e = simplifiedConnectionsStatisticsBundle;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> invoke() {
            return this.f7809e.m9601h();
        }
    }

    /* JADX INFO: renamed from: b1.c$i */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "averageTimeToNetworkType", "Lb1/a;", "<anonymous parameter 1>", "", "a", "(Lm6/n;Lb1/a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PrimitiveRanges3 f7810e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SimplifiedConnectionStatistics f7811i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(PrimitiveRanges3 primitiveRanges3, SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            super(2);
            this.f7810e = primitiveRanges3;
            this.f7811i = simplifiedConnectionStatistics;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(Tuples<Long, ? extends NetworkType> averageTimeToNetworkType, SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            Intrinsics.m19859f(averageTimeToNetworkType, "averageTimeToNetworkType");
            Intrinsics.m19859f(simplifiedConnectionStatistics, "<anonymous parameter 1>");
            long first = this.f7810e.getFirst();
            long last = this.f7810e.getLast();
            long jLongValue = averageTimeToNetworkType.m21610c().longValue();
            return Boolean.valueOf(first <= jLongValue && jLongValue <= last && this.f7811i.getNetworkType() == averageTimeToNetworkType.m21611d());
        }
    }

    /* JADX INFO: renamed from: b1.c$j */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "averageTimeToNetworkType", "Lb1/a;", "stats", "", "a", "(Lm6/n;Lb1/a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements Function2<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PrimitiveRanges3 f7812e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ NetworkType f7813i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(PrimitiveRanges3 primitiveRanges3, NetworkType networkType) {
            super(2);
            this.f7812e = primitiveRanges3;
            this.f7813i = networkType;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(Tuples<Long, ? extends NetworkType> averageTimeToNetworkType, SimplifiedConnectionStatistics stats) {
            Intrinsics.m19859f(averageTimeToNetworkType, "averageTimeToNetworkType");
            Intrinsics.m19859f(stats, "stats");
            long first = this.f7812e.getFirst();
            long last = this.f7812e.getLast();
            long jLongValue = averageTimeToNetworkType.m21610c().longValue();
            return Boolean.valueOf(first <= jLongValue && jLongValue <= last && stats.getNetworkType() == this.f7813i);
        }
    }

    /* JADX INFO: renamed from: b1.c$k */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "it", "a", "(J)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements Function1<Long, Long> {
        public k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Long m9625a(long j9) {
            return Long.valueOf(ReduceStrategyExtensions.m8698c(SimplifiedConnectionsStatisticsReducer.this, j9, -24, true));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l9) {
            return m9625a(l9.longValue());
        }
    }

    /* JADX INFO: renamed from: b1.c$l */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "it", "a", "(J)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Long, Long> {
        public l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Long m9626a(long j9) {
            return Long.valueOf(ReduceStrategyExtensions.m8696a(SimplifiedConnectionsStatisticsReducer.this, j9, -7, true));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l9) {
            return m9626a(l9.longValue());
        }
    }

    /* JADX INFO: renamed from: b1.c$m */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "it", "a", "(J)Ljava/lang/Long;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements Function1<Long, Long> {
        public m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final Long m9627a(long j9) {
            return Long.valueOf(ReduceStrategyExtensions.m8696a(SimplifiedConnectionsStatisticsReducer.this, j9, -30, true));
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Long invoke(Long l9) {
            return m9627a(l9.longValue());
        }
    }

    /* JADX INFO: renamed from: b1.c$n */
    /* JADX INFO: compiled from: SimplifiedConnectionsStatisticsReducer.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"Lm6/n;", "", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "averageTimeToNetworkType", "Lb1/a;", "<anonymous parameter 1>", "", "a", "(Lm6/n;Lb1/a;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class n extends Lambda implements Function2<Tuples<? extends Long, ? extends NetworkType>, SimplifiedConnectionStatistics, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PrimitiveRanges3 f7817e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Tuples<Long, NetworkType> f7818i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public n(PrimitiveRanges3 primitiveRanges3, Tuples<Long, ? extends NetworkType> tuples) {
            super(2);
            this.f7817e = primitiveRanges3;
            this.f7818i = tuples;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean mo26418invoke(Tuples<Long, ? extends NetworkType> averageTimeToNetworkType, SimplifiedConnectionStatistics simplifiedConnectionStatistics) {
            Intrinsics.m19859f(averageTimeToNetworkType, "averageTimeToNetworkType");
            Intrinsics.m19859f(simplifiedConnectionStatistics, "<anonymous parameter 1>");
            long first = this.f7817e.getFirst();
            long last = this.f7817e.getLast();
            long jLongValue = averageTimeToNetworkType.m21610c().longValue();
            return Boolean.valueOf(first <= jLongValue && jLongValue <= last && this.f7818i.m21611d() == averageTimeToNetworkType.m21611d());
        }
    }

    public /* synthetic */ SimplifiedConnectionsStatisticsReducer(SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle, InterfaceC0107a interfaceC0107a, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(simplifiedConnectionsStatisticsBundle, (i9 & 2) != 0 ? a.f7800e : interfaceC0107a);
    }

    @Override // p236a1.ReduceStrategy
    /* JADX INFO: renamed from: a */
    public void mo8683a() {
        synchronized (this) {
            Logger2 logger2 = f7794g;
            logger2.info("Request 'process data clear' received");
            this.statisticsBundle.m9596c();
            logger2.info("Request 'process data clear' processed");
            Unit unit = Unit.f18551a;
        }
    }

    @Override // p236a1.ReduceStrategy
    /* JADX INFO: renamed from: b */
    public void mo8684b(StatisticsData data) {
        Intrinsics.m19859f(data, "data");
        synchronized (this) {
            try {
                boolean zM19854a = Intrinsics.m19854a(data.getPackageName(), "com.adguard.dns");
                SimplifiedConnectionStatistics simplifiedConnectionStatisticsM9611k = m9611k(data.getNetworkType());
                if (simplifiedConnectionStatisticsM9611k != null) {
                    simplifiedConnectionStatisticsM9611k.m9591i(data.getBlockedAds(), data.getBlockedTrackers(), data.getBlockedThreats(), data.getBytesSaved(), data.getBytesSent(), data.getBytesReceived(), zM19854a ? data.getBytesSent() : 0L, zM19854a ? data.getBytesReceived() : 0L, zM19854a ? data.getBytesSaved() : 0L, zM19854a ? data.getTotalRequests() : 0L, zM19854a ? data.getBlockedAds() : 0L, zM19854a ? data.getBlockedTrackers() : 0L, data.getTotalRequests());
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p236a1.ReduceStrategy
    /* JADX INFO: renamed from: c */
    public void mo8685c() {
        synchronized (this) {
            Logger2 logger2 = f7794g;
            logger2.info("Request 'process data flush' received");
            long jLongValue = this.clock.invoke().longValue();
            HashMap map = new HashMap();
            m9606f(this.statisticsBundle.m9600g(), map, TruncateUnit2.f1874a, jLongValue, new k());
            HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> mapM9598e = this.statisticsBundle.m9598e();
            TruncateUnit truncateUnit = TruncateUnit.f1873a;
            m9606f(mapM9598e, map, truncateUnit, jLongValue, new l());
            m9606f(this.statisticsBundle.m9599f(), map, truncateUnit, jLongValue, new m());
            m9613m(map, jLongValue);
            m9607g(Collections5.m22328p(this.statisticsBundle.getTempCellularStatistics(), this.statisticsBundle.getTempWiFiStatistics(), this.statisticsBundle.getTempAnyStatistics()), jLongValue);
            this.statisticsBundle.getTempWiFiStatistics().m9583a();
            this.statisticsBundle.getTempCellularStatistics().m9583a();
            this.statisticsBundle.getTempAnyStatistics().m9583a();
            this.statisticsBundle.getTempCellularStatistics().m9593k(jLongValue);
            this.statisticsBundle.getTempWiFiStatistics().m9593k(jLongValue);
            this.statisticsBundle.getTempAnyStatistics().m9593k(jLongValue);
            logger2.info("Request 'process data flush' processed");
            Unit unit = Unit.f18551a;
        }
    }

    @Override // p236a1.ReduceStrategy
    /* JADX INFO: renamed from: d */
    public void mo8686d(StatisticsData data, long blockedAds, long blockedTrackers, long blockedThreats, long totalRequests, long bytesSent, long bytesReceived, long bytesSaved) {
        Intrinsics.m19859f(data, "data");
        synchronized (this) {
            boolean zM19854a = Intrinsics.m19854a(data.getPackageName(), "com.adguard.dns");
            SimplifiedConnectionStatistics simplifiedConnectionStatisticsM9611k = m9611k(data.getNetworkType());
            if (simplifiedConnectionStatisticsM9611k != null) {
                simplifiedConnectionStatisticsM9611k.m9591i(blockedAds, blockedTrackers, blockedThreats, bytesSaved, bytesSent, bytesReceived, zM19854a ? bytesSent : 0L, zM19854a ? bytesReceived : 0L, zM19854a ? bytesSaved : 0L, zM19854a ? totalRequests : 0L, zM19854a ? blockedAds : 0L, zM19854a ? blockedTrackers : 0L, totalRequests);
            }
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: e */
    public final StatisticsRecordChronometricData m9605e(long averageTime, long now, SimplifiedConnectionsStatisticsBundle bundle) {
        PrimitiveRanges3 primitiveRanges3 = new PrimitiveRanges3(now - this.dayInMs, now);
        long first = primitiveRanges3.getFirst();
        if (averageTime <= primitiveRanges3.getLast() && first <= averageTime) {
            TruncateUnit2 truncateUnit2 = TruncateUnit2.f1874a;
            long jMo2199a = truncateUnit2.mo2199a(averageTime);
            return new StatisticsRecordChronometricData(jMo2199a, new PrimitiveRanges3(jMo2199a, ReduceStrategyExtensions.m8699d(this, jMo2199a, 0, false, 6, null)), truncateUnit2, new e(bundle));
        }
        PrimitiveRanges3 primitiveRanges4 = new PrimitiveRanges3(now - (((long) 7) * this.dayInMs), now);
        long first2 = primitiveRanges4.getFirst();
        if (averageTime <= primitiveRanges4.getLast() && first2 <= averageTime) {
            TruncateUnit4 truncateUnit4 = TruncateUnit4.f1876a;
            long jMo2199a2 = truncateUnit4.mo2199a(averageTime);
            return new StatisticsRecordChronometricData(jMo2199a2, new PrimitiveRanges3(jMo2199a2, ReduceStrategyExtensions.m8703h(this, jMo2199a2, 0, false, 6, null)), truncateUnit4, new f(bundle));
        }
        PrimitiveRanges3 primitiveRanges5 = new PrimitiveRanges3(now - (((long) 30) * this.dayInMs), now);
        long first3 = primitiveRanges5.getFirst();
        if (averageTime > primitiveRanges5.getLast() || first3 > averageTime) {
            TruncateUnit3 truncateUnit3 = TruncateUnit3.f1875a;
            long jMo2199a3 = truncateUnit3.mo2199a(averageTime);
            return new StatisticsRecordChronometricData(jMo2199a3, new PrimitiveRanges3(jMo2199a3, ReduceStrategyExtensions.m8701f(this, jMo2199a3, 0, false, 6, null)), truncateUnit3, new h(bundle));
        }
        TruncateUnit truncateUnit = TruncateUnit.f1873a;
        long jMo2199a4 = truncateUnit.mo2199a(averageTime);
        return new StatisticsRecordChronometricData(jMo2199a4, new PrimitiveRanges3(jMo2199a4, ReduceStrategyExtensions.m8697b(this, jMo2199a4, 0, false, 6, null)), truncateUnit, new g(bundle));
    }

    /* JADX INFO: renamed from: f */
    public final void m9606f(Map<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> map, Map<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> map2, TruncateUnit5 truncateUnit5, long j9, Function1<? super Long, Long> function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> entry : map.entrySet()) {
            if (entry.getKey().m21610c().longValue() < truncateUnit5.mo2199a(function1.invoke(Long.valueOf(j9)).longValue())) {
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
    public final void m9607g(List<SimplifiedConnectionStatistics> list, long j9) {
        SimplifiedConnectionStatistics simplifiedConnectionStatistics;
        for (SimplifiedConnectionStatistics simplifiedConnectionStatistics2 : list) {
            StatisticsRecordChronometricData statisticsRecordChronometricDataM9605e = m9605e(simplifiedConnectionStatistics2.getTime(), j9, this.statisticsBundle);
            long averageTime = statisticsRecordChronometricDataM9605e.getAverageTime();
            PrimitiveRanges3 timeRange = statisticsRecordChronometricDataM9605e.getTimeRange();
            InterfaceC0107a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> interfaceC0107aM9618d = statisticsRecordChronometricDataM9605e.m9618d();
            Map.Entry entryM97a = MapExtensions.m97a(interfaceC0107aM9618d.invoke(), new i(timeRange, simplifiedConnectionStatistics2));
            if (entryM97a == null || (simplifiedConnectionStatistics = (SimplifiedConnectionStatistics) entryM97a.getValue()) == null) {
                HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> mapInvoke = interfaceC0107aM9618d.invoke();
                Tuples<Long, NetworkType> tuplesM21624a = Tuples3.m21624a(Long.valueOf(averageTime), simplifiedConnectionStatistics2.getNetworkType());
                SimplifiedConnectionStatistics simplifiedConnectionStatistics3 = new SimplifiedConnectionStatistics(averageTime, simplifiedConnectionStatistics2.getNetworkType(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
                simplifiedConnectionStatistics3.m9592j(simplifiedConnectionStatistics2);
                Unit unit = Unit.f18551a;
                mapInvoke.put(tuplesM21624a, simplifiedConnectionStatistics3);
            } else {
                simplifiedConnectionStatistics.m9592j(simplifiedConnectionStatistics2);
            }
        }
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getInflated() {
        return this.inflated;
    }

    /* JADX INFO: renamed from: i */
    public final SimplifiedConnectionsStatisticsBundle m9609i() {
        SimplifiedConnectionsStatisticsBundle simplifiedConnectionsStatisticsBundle;
        synchronized (this) {
            simplifiedConnectionsStatisticsBundle = this.statisticsBundle;
        }
        return simplifiedConnectionsStatisticsBundle;
    }

    /* JADX INFO: renamed from: j */
    public final SimplifiedConnectionStatistics m9610j(boolean dnsData, NetworkType networkType, long bytesSent, long bytesReceived, long bytesSaved, long blockedAds, long blockedThreats, long blockedTrackers, long totalRequests, long averageTime, long now) {
        SimplifiedConnectionStatistics simplifiedConnectionStatisticsPut;
        Intrinsics.m19859f(networkType, "networkType");
        synchronized (this) {
            try {
                StatisticsRecordChronometricData statisticsRecordChronometricDataM9605e = m9605e(averageTime, now, this.statisticsBundle);
                long averageTime2 = statisticsRecordChronometricDataM9605e.getAverageTime();
                PrimitiveRanges3 timeRange = statisticsRecordChronometricDataM9605e.getTimeRange();
                statisticsRecordChronometricDataM9605e.getTruncateUnit();
                InterfaceC0107a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> interfaceC0107aM9618d = statisticsRecordChronometricDataM9605e.m9618d();
                Map.Entry entryM97a = MapExtensions.m97a(interfaceC0107aM9618d.invoke(), new j(timeRange, networkType));
                if (entryM97a == null || (simplifiedConnectionStatisticsPut = (SimplifiedConnectionStatistics) entryM97a.getValue()) == null) {
                    HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> mapInvoke = interfaceC0107aM9618d.invoke();
                    Tuples<Long, NetworkType> tuplesM21624a = Tuples3.m21624a(Long.valueOf(averageTime2), networkType);
                    SimplifiedConnectionStatistics simplifiedConnectionStatistics = new SimplifiedConnectionStatistics(averageTime2, networkType, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
                    simplifiedConnectionStatistics.m9591i(blockedAds, blockedTrackers, blockedThreats, bytesSaved, bytesSent, bytesReceived, dnsData ? bytesSent : 0L, dnsData ? bytesReceived : 0L, dnsData ? bytesSaved : 0L, dnsData ? totalRequests : 0L, dnsData ? blockedAds : 0L, dnsData ? blockedTrackers : 0L, totalRequests);
                    Unit unit = Unit.f18551a;
                    simplifiedConnectionStatisticsPut = mapInvoke.put(tuplesM21624a, simplifiedConnectionStatistics);
                } else {
                    simplifiedConnectionStatisticsPut.m9591i(blockedAds, blockedTrackers, blockedThreats, bytesSaved, bytesSent, bytesReceived, dnsData ? bytesSent : 0L, dnsData ? bytesReceived : 0L, dnsData ? bytesSaved : 0L, dnsData ? totalRequests : 0L, dnsData ? blockedAds : 0L, dnsData ? blockedTrackers : 0L, totalRequests);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return simplifiedConnectionStatisticsPut;
    }

    /* JADX INFO: renamed from: k */
    public final SimplifiedConnectionStatistics m9611k(NetworkType networkType) {
        int i9 = d.f7805a[networkType.ordinal()];
        if (i9 == 1) {
            return this.statisticsBundle.getTempCellularStatistics();
        }
        if (i9 == 2) {
            return this.statisticsBundle.getTempWiFiStatistics();
        }
        if (i9 == 3) {
            return this.statisticsBundle.getTempAnyStatistics();
        }
        if (i9 == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: l */
    public final void m9612l(boolean z9) {
        this.inflated = z9;
    }

    /* JADX INFO: renamed from: m */
    public final void m9613m(Map<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> map, long j9) {
        SimplifiedConnectionStatistics simplifiedConnectionStatistics;
        for (Map.Entry<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> entry : map.entrySet()) {
            Tuples<Long, NetworkType> key = entry.getKey();
            SimplifiedConnectionStatistics value = entry.getValue();
            StatisticsRecordChronometricData statisticsRecordChronometricDataM9605e = m9605e(key.m21610c().longValue(), j9, this.statisticsBundle);
            long averageTime = statisticsRecordChronometricDataM9605e.getAverageTime();
            PrimitiveRanges3 timeRange = statisticsRecordChronometricDataM9605e.getTimeRange();
            InterfaceC0107a<HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics>> interfaceC0107aM9618d = statisticsRecordChronometricDataM9605e.m9618d();
            Map.Entry entryM97a = MapExtensions.m97a(interfaceC0107aM9618d.invoke(), new n(timeRange, key));
            if (entryM97a == null || (simplifiedConnectionStatistics = (SimplifiedConnectionStatistics) entryM97a.getValue()) == null) {
                HashMap<Tuples<Long, NetworkType>, SimplifiedConnectionStatistics> mapInvoke = interfaceC0107aM9618d.invoke();
                Tuples<Long, NetworkType> tuplesM21624a = Tuples3.m21624a(Long.valueOf(averageTime), value.getNetworkType());
                SimplifiedConnectionStatistics simplifiedConnectionStatistics2 = new SimplifiedConnectionStatistics(averageTime, value.getNetworkType(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 32764, null);
                simplifiedConnectionStatistics2.m9592j(value);
                Unit unit = Unit.f18551a;
                mapInvoke.put(tuplesM21624a, simplifiedConnectionStatistics2);
            } else {
                simplifiedConnectionStatistics.m9592j(value);
            }
        }
    }

    public SimplifiedConnectionsStatisticsReducer(SimplifiedConnectionsStatisticsBundle statisticsBundle, InterfaceC0107a<Long> clock) {
        Intrinsics.m19859f(statisticsBundle, "statisticsBundle");
        Intrinsics.m19859f(clock, "clock");
        this.statisticsBundle = statisticsBundle;
        this.clock = clock;
        this.hourInMs = CoreConstants.MILLIS_IN_ONE_HOUR;
        this.dayInMs = ((long) 24) * CoreConstants.MILLIS_IN_ONE_HOUR;
    }
}
