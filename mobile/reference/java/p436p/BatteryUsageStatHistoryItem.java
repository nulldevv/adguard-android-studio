package p436p;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringNumberConversions;
import p139N8.Strings2;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: p.c, reason: use source file name */
/* JADX INFO: compiled from: BatteryUsageStatHistoryItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u001b\u0018\u0000 %2\u00020\u0001:\u0001\u0011BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001e\u001a\u0004\b\u001d\u0010 \"\u0004\b#\u0010\"R\"\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b\u0017\u0010 \"\u0004\b%\u0010\"R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b&\u0010\"R\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"¨\u0006)"}, m34209d2 = {"Lp/c;", "", "", "foreground", "", "pid", "", "timestamp", "cpuTime", "childCpuTime", "mobileBytesTransmitted", "wifiBytesTransmitted", "<init>", "(ZIJJJJJ)V", "", "toString", "()Ljava/lang/String;", "a", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "j", "(Z)V", "b", "I", "getPid", "()I", "l", "(I)V", "c", "J", "f", "()J", "m", "(J)V", IntegerTokenConverter.CONVERTER_KEY, "e", "h", "k", "g", "n", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BatteryUsageStatHistoryItem {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final Logger2 f39066i = LoggerFactory.f756a.m1215b(Reflection.m34216b(BatteryUsageStatHistoryItem.class));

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

    /* JADX INFO: renamed from: p.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: BatteryUsageStatHistoryItem.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lp/c$a;", "", "<init>", "()V", "", "line", "Lp/c;", "a", "(Ljava/lang/String;)Lp/c;", "LC3/n;", "LOG", "LC3/n;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final BatteryUsageStatHistoryItem m37174a(String line) {
            Intrinsics3.m34267g(line, "line");
            List listM39811e = CharSequenceExtensions3.m39811e(line, " ", false, 2, null);
            if (listM39811e.size() != 7) {
                BatteryUsageStatHistoryItem.f39066i.warn("Line has wrong data: " + line);
                return null;
            }
            BatteryUsageStatHistoryItem batteryUsageStatHistoryItem = new BatteryUsageStatHistoryItem(false, 0, 0L, 0L, 0L, 0L, 0L, 127, null);
            Long lM8976o = StringNumberConversions.m8976o((String) listM39811e.get(0));
            if (lM8976o == null) {
                BatteryUsageStatHistoryItem.f39066i.warn("Error parse 'timestamp' field: " + listM39811e.get(0));
                return null;
            }
            batteryUsageStatHistoryItem.m37172m(lM8976o.longValue());
            Integer numM8974m = StringNumberConversions.m8974m((String) listM39811e.get(1));
            if (numM8974m == null) {
                BatteryUsageStatHistoryItem.f39066i.warn("Error parse 'pid' field: " + listM39811e.get(1));
                return null;
            }
            batteryUsageStatHistoryItem.m37171l(numM8974m.intValue());
            Long lM8976o2 = StringNumberConversions.m8976o((String) listM39811e.get(2));
            if (lM8976o2 == null) {
                BatteryUsageStatHistoryItem.f39066i.warn("Error parse 'cpuTime' field: " + listM39811e.get(2));
                return null;
            }
            batteryUsageStatHistoryItem.m37168i(lM8976o2.longValue());
            Long lM8976o3 = StringNumberConversions.m8976o((String) listM39811e.get(3));
            if (lM8976o3 == null) {
                BatteryUsageStatHistoryItem.f39066i.warn("Error parse 'childCpuTime' field: " + listM39811e.get(3));
                return null;
            }
            batteryUsageStatHistoryItem.m37167h(lM8976o3.longValue());
            Long lM8976o4 = StringNumberConversions.m8976o((String) listM39811e.get(4));
            if (lM8976o4 == null) {
                BatteryUsageStatHistoryItem.f39066i.warn("Error parse 'mobileBytesTransmitted' field: " + listM39811e.get(4));
                return null;
            }
            batteryUsageStatHistoryItem.m37170k(lM8976o4.longValue());
            Long lM8976o5 = StringNumberConversions.m8976o((String) listM39811e.get(5));
            if (lM8976o5 == null) {
                BatteryUsageStatHistoryItem.f39066i.warn("Error parse 'wifiBytesTransmitted' field: " + listM39811e.get(5));
                return null;
            }
            batteryUsageStatHistoryItem.m37173n(lM8976o5.longValue());
            Boolean boolM9043b1 = Strings2.m9043b1((String) listM39811e.get(6));
            if (boolM9043b1 != null) {
                batteryUsageStatHistoryItem.m37169j(boolM9043b1.booleanValue());
                return batteryUsageStatHistoryItem;
            }
            BatteryUsageStatHistoryItem.f39066i.warn("Error parse 'foreground' field: " + listM39811e.get(6));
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
    public final boolean getForeground() {
        return this.foreground;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getMobileBytesTransmitted() {
        return this.mobileBytesTransmitted;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getWifiBytesTransmitted() {
        return this.wifiBytesTransmitted;
    }

    /* JADX INFO: renamed from: h */
    public final void m37167h(long j10) {
        this.childCpuTime = j10;
    }

    /* JADX INFO: renamed from: i */
    public final void m37168i(long j10) {
        this.cpuTime = j10;
    }

    /* JADX INFO: renamed from: j */
    public final void m37169j(boolean z9) {
        this.foreground = z9;
    }

    /* JADX INFO: renamed from: k */
    public final void m37170k(long j10) {
        this.mobileBytesTransmitted = j10;
    }

    /* JADX INFO: renamed from: l */
    public final void m37171l(int i10) {
        this.pid = i10;
    }

    /* JADX INFO: renamed from: m */
    public final void m37172m(long j10) {
        this.timestamp = j10;
    }

    /* JADX INFO: renamed from: n */
    public final void m37173n(long j10) {
        this.wifiBytesTransmitted = j10;
    }

    public String toString() {
        return this.timestamp + " " + this.pid + " " + this.cpuTime + " " + this.childCpuTime + " " + this.mobileBytesTransmitted + " " + this.wifiBytesTransmitted + " " + this.foreground;
    }

    public BatteryUsageStatHistoryItem(boolean z9, int i10, long j10, long j11, long j12, long j13, long j14) {
        this.foreground = z9;
        this.pid = i10;
        this.timestamp = j10;
        this.cpuTime = j11;
        this.childCpuTime = j12;
        this.mobileBytesTransmitted = j13;
        this.wifiBytesTransmitted = j14;
    }

    public /* synthetic */ BatteryUsageStatHistoryItem(boolean z9, int i10, long j10, long j11, long j12, long j13, long j14, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z9, (i11 & 2) == 0 ? i10 : 0, (i11 & 4) != 0 ? 0L : j10, (i11 & 8) != 0 ? 0L : j11, (i11 & 16) != 0 ? 0L : j12, (i11 & 32) != 0 ? 0L : j13, (i11 & 64) == 0 ? j14 : 0L);
    }
}
