package p488x8;

import ch.qos.logback.core.CoreConstants;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* JADX INFO: renamed from: x8.N, reason: use source file name */
/* JADX INFO: compiled from: LOCRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class LOCRecord extends Record {

    /* JADX INFO: renamed from: s */
    public static NumberFormat f21469s;

    /* JADX INFO: renamed from: t */
    public static NumberFormat f21470t;

    /* JADX INFO: renamed from: m */
    public long f21471m;

    /* JADX INFO: renamed from: n */
    public long f21472n;

    /* JADX INFO: renamed from: o */
    public long f21473o;

    /* JADX INFO: renamed from: p */
    public long f21474p;

    /* JADX INFO: renamed from: q */
    public long f21475q;

    /* JADX INFO: renamed from: r */
    public long f21476r;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f21469s = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(2);
        DecimalFormat decimalFormat2 = new DecimalFormat();
        f21470t = decimalFormat2;
        decimalFormat2.setMinimumIntegerDigits(3);
    }

    /* JADX INFO: renamed from: I */
    public static long m25853I(int i9) throws WireParseException {
        long j9 = i9 >> 4;
        int i10 = i9 & 15;
        if (j9 > 9 || i10 > 9) {
            throw new WireParseException("Invalid LOC Encoding");
        }
        while (true) {
            int i11 = i10 - 1;
            if (i10 <= 0) {
                return j9;
            }
            j9 *= 10;
            i10 = i11;
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26061l(0);
        dNSOutput.m26061l(m25856L(this.f21471m));
        dNSOutput.m26061l(m25856L(this.f21472n));
        dNSOutput.m26061l(m25856L(this.f21473o));
        dNSOutput.m26060k(this.f21474p);
        dNSOutput.m26060k(this.f21475q);
        dNSOutput.m26060k(this.f21476r);
    }

    /* JADX INFO: renamed from: J */
    public final String m25854J(long j9, char c9, char c10) {
        StringBuffer stringBuffer = new StringBuffer();
        long j10 = j9 - 2147483648L;
        if (j10 < 0) {
            j10 = -j10;
            c9 = c10;
        }
        stringBuffer.append(j10 / CoreConstants.MILLIS_IN_ONE_HOUR);
        long j11 = j10 % CoreConstants.MILLIS_IN_ONE_HOUR;
        stringBuffer.append(" ");
        stringBuffer.append(j11 / 60000);
        stringBuffer.append(" ");
        m25855K(stringBuffer, f21470t, j11 % 60000, 1000L);
        stringBuffer.append(" ");
        stringBuffer.append(c9);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: K */
    public final void m25855K(StringBuffer stringBuffer, NumberFormat numberFormat, long j9, long j10) {
        stringBuffer.append(j9 / j10);
        long j11 = j9 % j10;
        if (j11 != 0) {
            stringBuffer.append(".");
            stringBuffer.append(numberFormat.format(j11));
        }
    }

    /* JADX INFO: renamed from: L */
    public final int m25856L(long j9) {
        byte b9 = 0;
        while (j9 > 9) {
            b9 = (byte) (b9 + 1);
            j9 /= 10;
        }
        return (int) ((j9 << 4) + ((long) b9));
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new LOCRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        if (dNSInput.m26033j() != 0) {
            throw new WireParseException("Invalid LOC version");
        }
        this.f21471m = m25853I(dNSInput.m26033j());
        this.f21472n = m25853I(dNSInput.m26033j());
        this.f21473o = m25853I(dNSInput.m26033j());
        this.f21474p = dNSInput.m26032i();
        this.f21475q = dNSInput.m26032i();
        this.f21476r = dNSInput.m26032i();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m25854J(this.f21474p, 'N', 'S'));
        stringBuffer.append(" ");
        stringBuffer.append(m25854J(this.f21475q, 'E', 'W'));
        stringBuffer.append(" ");
        m25855K(stringBuffer, f21469s, this.f21476r - 10000000, 100L);
        stringBuffer.append("m ");
        m25855K(stringBuffer, f21469s, this.f21471m, 100L);
        stringBuffer.append("m ");
        m25855K(stringBuffer, f21469s, this.f21472n, 100L);
        stringBuffer.append("m ");
        m25855K(stringBuffer, f21469s, this.f21473o, 100L);
        stringBuffer.append("m");
        return stringBuffer.toString();
    }
}
