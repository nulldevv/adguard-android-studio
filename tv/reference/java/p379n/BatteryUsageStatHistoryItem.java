package p379n;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p003A2.CharSequenceExtensions;
import p197V7.StringNumberConversions;
import p197V7.Strings2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n.b, reason: use source file name */
/* JADX INFO: compiled from: BatteryUsageStatHistoryItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001b\u0018\u0000 &2\u00020\u0001:\u0001\u0011BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001d\u0010 \"\u0004\b#\u0010\"R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b\u0017\u0010 \"\u0004\b$\u0010\"R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"¨\u0006)"}, m19802d2 = {"Ln/b;", "", "", "foreground", "", "pid", "", "timestamp", "cpuTime", "childCpuTime", "mobileBytesTransmitted", "wifiBytesTransmitted", "<init>", "(ZIJJJJJ)V", "", "toString", "()Ljava/lang/String;", "a", "Z", "getForeground", "()Z", "g", "(Z)V", "b", "I", "getPid", "()I", IntegerTokenConverter.CONVERTER_KEY, "(I)V", "c", "J", DateTokenConverter.CONVERTER_KEY, "()J", "j", "(J)V", "f", "e", "getMobileBytesTransmitted", "h", "getWifiBytesTransmitted", "k", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class BatteryUsageStatHistoryItem {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final Logger2 f18663i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(BatteryUsageStatHistoryItem.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean foreground;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int pid;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long timestamp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long cpuTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long childCpuTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long mobileBytesTransmitted;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long wifiBytesTransmitted;

    /* JADX INFO: renamed from: n.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BatteryUsageStatHistoryItem.kt */
    @Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m19802d2 = {"Ln/b$a;", "", "<init>", "()V", "", "line", "Ln/b;", "a", "(Ljava/lang/String;)Ln/b;", "LF2/n;", "LOG", "LF2/n;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final BatteryUsageStatHistoryItem m21757a(String line) {
            Intrinsics.m19859f(line, "line");
            List listM82e = CharSequenceExtensions.m82e(line, " ", false, 2, null);
            if (listM82e.size() != 7) {
                BatteryUsageStatHistoryItem.f18663i.warn("Line has wrong data: " + line);
                return null;
            }
            BatteryUsageStatHistoryItem batteryUsageStatHistoryItem = new BatteryUsageStatHistoryItem(false, 0, 0L, 0L, 0L, 0L, 0L, 127, null);
            Long lM7122o = StringNumberConversions.m7122o((String) listM82e.get(0));
            if (lM7122o == null) {
                BatteryUsageStatHistoryItem.f18663i.warn("Error parse 'timestamp' field: " + listM82e.get(0));
                return null;
            }
            batteryUsageStatHistoryItem.m21755j(lM7122o.longValue());
            Integer numM7120m = StringNumberConversions.m7120m((String) listM82e.get(1));
            if (numM7120m == null) {
                BatteryUsageStatHistoryItem.f18663i.warn("Error parse 'pid' field: " + listM82e.get(1));
                return null;
            }
            batteryUsageStatHistoryItem.m21754i(numM7120m.intValue());
            Long lM7122o2 = StringNumberConversions.m7122o((String) listM82e.get(2));
            if (lM7122o2 == null) {
                BatteryUsageStatHistoryItem.f18663i.warn("Error parse 'cpuTime' field: " + listM82e.get(2));
                return null;
            }
            batteryUsageStatHistoryItem.m21751f(lM7122o2.longValue());
            Long lM7122o3 = StringNumberConversions.m7122o((String) listM82e.get(3));
            if (lM7122o3 == null) {
                BatteryUsageStatHistoryItem.f18663i.warn("Error parse 'childCpuTime' field: " + listM82e.get(3));
                return null;
            }
            batteryUsageStatHistoryItem.m21750e(lM7122o3.longValue());
            Long lM7122o4 = StringNumberConversions.m7122o((String) listM82e.get(4));
            if (lM7122o4 == null) {
                BatteryUsageStatHistoryItem.f18663i.warn("Error parse 'mobileBytesTransmitted' field: " + listM82e.get(4));
                return null;
            }
            batteryUsageStatHistoryItem.m21753h(lM7122o4.longValue());
            Long lM7122o5 = StringNumberConversions.m7122o((String) listM82e.get(5));
            if (lM7122o5 == null) {
                BatteryUsageStatHistoryItem.f18663i.warn("Error parse 'wifiBytesTransmitted' field: " + listM82e.get(5));
                return null;
            }
            batteryUsageStatHistoryItem.m21756k(lM7122o5.longValue());
            Boolean boolM7189b1 = Strings2.m7189b1((String) listM82e.get(6));
            if (boolM7189b1 != null) {
                batteryUsageStatHistoryItem.m21752g(boolM7189b1.booleanValue());
                return batteryUsageStatHistoryItem;
            }
            BatteryUsageStatHistoryItem.f18663i.warn("Error parse 'foreground' field: " + listM82e.get(6));
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public BatteryUsageStatHistoryItem() {
        this(false, 0, 0L, 0L, 0L, 0L, 0L, 127, null);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChildCpuTime() {
        return this.childCpuTime;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getCpuTime() {
        return this.cpuTime;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: e */
    public final void m21750e(long j9) {
        this.childCpuTime = j9;
    }

    /* JADX INFO: renamed from: f */
    public final void m21751f(long j9) {
        this.cpuTime = j9;
    }

    /* JADX INFO: renamed from: g */
    public final void m21752g(boolean z9) {
        this.foreground = z9;
    }

    /* JADX INFO: renamed from: h */
    public final void m21753h(long j9) {
        this.mobileBytesTransmitted = j9;
    }

    /* JADX INFO: renamed from: i */
    public final void m21754i(int i9) {
        this.pid = i9;
    }

    /* JADX INFO: renamed from: j */
    public final void m21755j(long j9) {
        this.timestamp = j9;
    }

    /* JADX INFO: renamed from: k */
    public final void m21756k(long j9) {
        this.wifiBytesTransmitted = j9;
    }

    public String toString() {
        return this.timestamp + " " + this.pid + " " + this.cpuTime + " " + this.childCpuTime + " " + this.mobileBytesTransmitted + " " + this.wifiBytesTransmitted + " " + this.foreground;
    }

    public BatteryUsageStatHistoryItem(boolean z9, int i9, long j9, long j10, long j11, long j12, long j13) {
        this.foreground = z9;
        this.pid = i9;
        this.timestamp = j9;
        this.cpuTime = j10;
        this.childCpuTime = j11;
        this.mobileBytesTransmitted = j12;
        this.wifiBytesTransmitted = j13;
    }

    public /* synthetic */ BatteryUsageStatHistoryItem(boolean z9, int i9, long j9, long j10, long j11, long j12, long j13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z9, (i10 & 2) == 0 ? i9 : 0, (i10 & 4) != 0 ? 0L : j9, (i10 & 8) != 0 ? 0L : j10, (i10 & 16) != 0 ? 0L : j11, (i10 & 32) != 0 ? 0L : j12, (i10 & 64) == 0 ? j13 : 0L);
    }
}
