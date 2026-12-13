package p436p;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: p.b, reason: use source file name */
/* JADX INFO: compiled from: BatteryUsage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b#\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015\"\u0004\b\u001c\u0010\u0017R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0013\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010\u0017R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015\"\u0004\b%\u0010\u0017R\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b&\u0010\u0017R\"\u0010\u000b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0013\u001a\u0004\b\"\u0010\u0015\"\u0004\b(\u0010\u0017R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b)\u0010\u0015\"\u0004\b*\u0010\u0017R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010+\u001a\u0004\b'\u0010,\"\u0004\b-\u0010.R\"\u0010\u000f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010+\u001a\u0004\b\u001b\u0010,\"\u0004\b/\u0010.¨\u00060"}, m34209d2 = {"Lp/b;", "", "", "processBackgroundCpuTime", "processBackgroundCpuTimeSeconds", "childBackgroundCpuTime", "childBackgroundCpuTimeSeconds", "processForegroundCpuTime", "processForegroundCpuTimeSeconds", "childForegroundCpuTime", "childForegroundCpuTimeSeconds", "mobileBytesTransmitted", "wifiBytesTransmitted", "", "processBatteryUsage", "childBatteryUsage", "<init>", "(JJJJJJJJJJDD)V", "a", "J", "g", "()J", "s", "(J)V", "b", "h", "t", "c", "m", DateTokenConverter.CONVERTER_KEY, "n", "e", "j", "v", "f", "k", "w", "p", "q", IntegerTokenConverter.CONVERTER_KEY, "r", "l", "x", "D", "()D", "u", "(D)V", "o", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class BatteryUsage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long processBackgroundCpuTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long processBackgroundCpuTimeSeconds;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public long childBackgroundCpuTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public long childBackgroundCpuTimeSeconds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long processForegroundCpuTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long processForegroundCpuTimeSeconds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long childForegroundCpuTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long childForegroundCpuTimeSeconds;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long mobileBytesTransmitted;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public long wifiBytesTransmitted;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public double processBatteryUsage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public double childBatteryUsage;

    public BatteryUsage() {
        this(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0.0d, 0.0d, 4095, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChildBackgroundCpuTime() {
        return this.childBackgroundCpuTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChildBackgroundCpuTimeSeconds() {
        return this.childBackgroundCpuTimeSeconds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final double getChildBatteryUsage() {
        return this.childBatteryUsage;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getChildForegroundCpuTime() {
        return this.childForegroundCpuTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getChildForegroundCpuTimeSeconds() {
        return this.childForegroundCpuTimeSeconds;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getMobileBytesTransmitted() {
        return this.mobileBytesTransmitted;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getProcessBackgroundCpuTime() {
        return this.processBackgroundCpuTime;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getProcessBackgroundCpuTimeSeconds() {
        return this.processBackgroundCpuTimeSeconds;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final double getProcessBatteryUsage() {
        return this.processBatteryUsage;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getProcessForegroundCpuTime() {
        return this.processForegroundCpuTime;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getProcessForegroundCpuTimeSeconds() {
        return this.processForegroundCpuTimeSeconds;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getWifiBytesTransmitted() {
        return this.wifiBytesTransmitted;
    }

    /* JADX INFO: renamed from: m */
    public final void m37148m(long j10) {
        this.childBackgroundCpuTime = j10;
    }

    /* JADX INFO: renamed from: n */
    public final void m37149n(long j10) {
        this.childBackgroundCpuTimeSeconds = j10;
    }

    /* JADX INFO: renamed from: o */
    public final void m37150o(double d10) {
        this.childBatteryUsage = d10;
    }

    /* JADX INFO: renamed from: p */
    public final void m37151p(long j10) {
        this.childForegroundCpuTime = j10;
    }

    /* JADX INFO: renamed from: q */
    public final void m37152q(long j10) {
        this.childForegroundCpuTimeSeconds = j10;
    }

    /* JADX INFO: renamed from: r */
    public final void m37153r(long j10) {
        this.mobileBytesTransmitted = j10;
    }

    /* JADX INFO: renamed from: s */
    public final void m37154s(long j10) {
        this.processBackgroundCpuTime = j10;
    }

    /* JADX INFO: renamed from: t */
    public final void m37155t(long j10) {
        this.processBackgroundCpuTimeSeconds = j10;
    }

    /* JADX INFO: renamed from: u */
    public final void m37156u(double d10) {
        this.processBatteryUsage = d10;
    }

    /* JADX INFO: renamed from: v */
    public final void m37157v(long j10) {
        this.processForegroundCpuTime = j10;
    }

    /* JADX INFO: renamed from: w */
    public final void m37158w(long j10) {
        this.processForegroundCpuTimeSeconds = j10;
    }

    /* JADX INFO: renamed from: x */
    public final void m37159x(long j10) {
        this.wifiBytesTransmitted = j10;
    }

    public BatteryUsage(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, double d10, double d11) {
        this.processBackgroundCpuTime = j10;
        this.processBackgroundCpuTimeSeconds = j11;
        this.childBackgroundCpuTime = j12;
        this.childBackgroundCpuTimeSeconds = j13;
        this.processForegroundCpuTime = j14;
        this.processForegroundCpuTimeSeconds = j15;
        this.childForegroundCpuTime = j16;
        this.childForegroundCpuTimeSeconds = j17;
        this.mobileBytesTransmitted = j18;
        this.wifiBytesTransmitted = j19;
        this.processBatteryUsage = d10;
        this.childBatteryUsage = d11;
    }

    public /* synthetic */ BatteryUsage(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, double d10, double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 0L : j11, (i10 & 4) != 0 ? 0L : j12, (i10 & 8) != 0 ? 0L : j13, (i10 & 16) != 0 ? 0L : j14, (i10 & 32) != 0 ? 0L : j15, (i10 & 64) != 0 ? 0L : j16, (i10 & 128) != 0 ? 0L : j17, (i10 & 256) != 0 ? 0L : j18, (i10 & 512) == 0 ? j19 : 0L, (i10 & 1024) != 0 ? 0.0d : d10, (i10 & 2048) == 0 ? d11 : 0.0d);
    }
}
