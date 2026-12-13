package p501u9;

import ch.qos.logback.core.CoreConstants;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* JADX INFO: renamed from: u9.N, reason: use source file name */
/* JADX INFO: compiled from: LOCRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class LOCRecord extends Record {

    /* JADX INFO: renamed from: s */
    public static NumberFormat f40377s;

    /* JADX INFO: renamed from: t */
    public static NumberFormat f40378t;

    /* JADX INFO: renamed from: m */
    public long f40379m;

    /* JADX INFO: renamed from: n */
    public long f40380n;

    /* JADX INFO: renamed from: o */
    public long f40381o;

    /* JADX INFO: renamed from: p */
    public long f40382p;

    /* JADX INFO: renamed from: q */
    public long f40383q;

    /* JADX INFO: renamed from: r */
    public long f40384r;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f40377s = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(2);
        DecimalFormat decimalFormat2 = new DecimalFormat();
        f40378t = decimalFormat2;
        decimalFormat2.setMinimumIntegerDigits(3);
    }

    /* JADX INFO: renamed from: I */
    public static long m38541I(int i10) throws WireParseException {
        long j10 = i10 >> 4;
        int i11 = i10 & 15;
        if (j10 > 9 || i11 > 9) {
            throw new WireParseException("Invalid LOC Encoding");
        }
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                return j10;
            }
            j10 *= 10;
            i11 = i12;
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38749l(0);
        dNSOutput.m38749l(m38544L(this.f40379m));
        dNSOutput.m38749l(m38544L(this.f40380n));
        dNSOutput.m38749l(m38544L(this.f40381o));
        dNSOutput.m38748k(this.f40382p);
        dNSOutput.m38748k(this.f40383q);
        dNSOutput.m38748k(this.f40384r);
    }

    /* JADX INFO: renamed from: J */
    public final String m38542J(long j10, char c10, char c11) {
        StringBuffer stringBuffer = new StringBuffer();
        long j11 = j10 - 2147483648L;
        if (j11 < 0) {
            j11 = -j11;
            c10 = c11;
        }
        stringBuffer.append(j11 / CoreConstants.MILLIS_IN_ONE_HOUR);
        long j12 = j11 % CoreConstants.MILLIS_IN_ONE_HOUR;
        stringBuffer.append(" ");
        stringBuffer.append(j12 / 60000);
        stringBuffer.append(" ");
        m38543K(stringBuffer, f40378t, j12 % 60000, 1000L);
        stringBuffer.append(" ");
        stringBuffer.append(c10);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: K */
    public final void m38543K(StringBuffer stringBuffer, NumberFormat numberFormat, long j10, long j11) {
        stringBuffer.append(j10 / j11);
        long j12 = j10 % j11;
        if (j12 != 0) {
            stringBuffer.append(".");
            stringBuffer.append(numberFormat.format(j12));
        }
    }

    /* JADX INFO: renamed from: L */
    public final int m38544L(long j10) {
        byte b10 = 0;
        while (j10 > 9) {
            b10 = (byte) (b10 + 1);
            j10 /= 10;
        }
        return (int) ((j10 << 4) + ((long) b10));
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new LOCRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        if (dNSInput.m38721j() != 0) {
            throw new WireParseException("Invalid LOC version");
        }
        this.f40379m = m38541I(dNSInput.m38721j());
        this.f40380n = m38541I(dNSInput.m38721j());
        this.f40381o = m38541I(dNSInput.m38721j());
        this.f40382p = dNSInput.m38720i();
        this.f40383q = dNSInput.m38720i();
        this.f40384r = dNSInput.m38720i();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m38542J(this.f40382p, 'N', 'S'));
        stringBuffer.append(" ");
        stringBuffer.append(m38542J(this.f40383q, 'E', 'W'));
        stringBuffer.append(" ");
        m38543K(stringBuffer, f40377s, this.f40384r - 10000000, 100L);
        stringBuffer.append("m ");
        m38543K(stringBuffer, f40377s, this.f40379m, 100L);
        stringBuffer.append("m ");
        m38543K(stringBuffer, f40377s, this.f40380n, 100L);
        stringBuffer.append("m ");
        m38543K(stringBuffer, f40377s, this.f40381o, 100L);
        stringBuffer.append("m");
        return stringBuffer.toString();
    }
}
