package p501u9;

import ch.qos.logback.classic.net.SyslogAppender;
import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Arrays;
import p523w9.base16;

/* JADX INFO: renamed from: u9.v0, reason: use source file name */
/* JADX INFO: compiled from: Record.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Record implements Cloneable, Comparable, Serializable {

    /* JADX INFO: renamed from: l */
    public static final DecimalFormat f40591l;

    /* JADX INFO: renamed from: e */
    public Name3 f40592e;

    /* JADX INFO: renamed from: i */
    public int f40593i;

    /* JADX INFO: renamed from: j */
    public int f40594j;

    /* JADX INFO: renamed from: k */
    public long f40595k;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f40591l = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(3);
    }

    public Record() {
    }

    /* JADX INFO: renamed from: H */
    public static String m38752H(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\\# ");
        stringBuffer.append(bArr.length);
        stringBuffer.append(" ");
        stringBuffer.append(base16.m39718a(bArr));
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m38753c(byte[] bArr, boolean z9) {
        StringBuffer stringBuffer = new StringBuffer();
        if (z9) {
            stringBuffer.append('\"');
        }
        for (byte b10 : bArr) {
            int i10 = b10 & 255;
            if (i10 < 32 || i10 >= 127) {
                stringBuffer.append(CoreConstants.ESCAPE_CHAR);
                stringBuffer.append(f40591l.format(i10));
            } else if (i10 == 34 || i10 == 92) {
                stringBuffer.append(CoreConstants.ESCAPE_CHAR);
                stringBuffer.append((char) i10);
            } else {
                stringBuffer.append((char) i10);
            }
        }
        if (z9) {
            stringBuffer.append('\"');
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: d */
    public static Name3 m38754d(String str, Name3 name3) {
        if (name3.m38660p()) {
            return name3;
        }
        throw new RelativeNameException(name3);
    }

    /* JADX INFO: renamed from: e */
    public static int m38755e(String str, int i10) {
        if (i10 >= 0 && i10 <= 65535) {
            return i10;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" ");
        stringBuffer.append(i10);
        stringBuffer.append(" must be an unsigned 16 ");
        stringBuffer.append("bit value");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: f */
    public static long m38756f(String str, long j10) {
        if (j10 >= 0 && j10 <= 4294967295L) {
            return j10;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" ");
        stringBuffer.append(j10);
        stringBuffer.append(" must be an unsigned 32 ");
        stringBuffer.append("bit value");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: j */
    public static Record m38757j(DNSInput dNSInput, int i10, boolean z9) throws WireParseException {
        Name3 name3 = new Name3(dNSInput);
        int iM38719h = dNSInput.m38719h();
        int iM38719h2 = dNSInput.m38719h();
        if (i10 == 0) {
            return m38759t(name3, iM38719h, iM38719h2);
        }
        long jM38720i = dNSInput.m38720i();
        int iM38719h3 = dNSInput.m38719h();
        return (iM38719h3 == 0 && z9 && (i10 == 1 || i10 == 2)) ? m38760u(name3, iM38719h, iM38719h2, jM38720i) : m38761v(name3, iM38719h, iM38719h2, jM38720i, iM38719h3, dNSInput);
    }

    /* JADX INFO: renamed from: m */
    public static final Record m38758m(Name3 name3, int i10, int i11, long j10, boolean z9) {
        Record emptyRecord;
        if (z9) {
            Record recordM38587b = Type2.m38587b(i10);
            emptyRecord = recordM38587b != null ? recordM38587b.mo38486o() : new UNKRecord();
        } else {
            emptyRecord = new EmptyRecord();
        }
        emptyRecord.f40592e = name3;
        emptyRecord.f40593i = i10;
        emptyRecord.f40594j = i11;
        emptyRecord.f40595k = j10;
        return emptyRecord;
    }

    /* JADX INFO: renamed from: t */
    public static Record m38759t(Name3 name3, int i10, int i11) {
        return m38760u(name3, i10, i11, 0L);
    }

    /* JADX INFO: renamed from: u */
    public static Record m38760u(Name3 name3, int i10, int i11, long j10) {
        if (!name3.m38660p()) {
            throw new RelativeNameException(name3);
        }
        Type2.m38586a(i10);
        DClass.m38708a(i11);
        TTL.m38567a(j10);
        return m38758m(name3, i10, i11, j10, false);
    }

    /* JADX INFO: renamed from: v */
    public static Record m38761v(Name3 name3, int i10, int i11, long j10, int i12, DNSInput dNSInput) throws WireParseException {
        Record recordM38758m = m38758m(name3, i10, i11, j10, dNSInput != null);
        if (dNSInput != null) {
            if (dNSInput.m38722k() < i12) {
                throw new WireParseException("truncated record");
            }
            dNSInput.m38728q(i12);
            recordM38758m.mo38487y(dNSInput);
            if (dNSInput.m38722k() > 0) {
                throw new WireParseException("invalid record length");
            }
            dNSInput.m38712a();
        }
        return recordM38758m;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9);

    /* JADX INFO: renamed from: B */
    public boolean m38762B(Record record) {
        return m38771p() == record.m38771p() && this.f40594j == record.f40594j && this.f40592e.equals(record.f40592e);
    }

    /* JADX INFO: renamed from: C */
    public void m38763C(long j10) {
        this.f40595k = j10;
    }

    /* JADX INFO: renamed from: D */
    public void m38764D(DNSOutput dNSOutput, int i10, Compression2 compression2) {
        this.f40592e.m38668z(dNSOutput, compression2);
        dNSOutput.m38746i(this.f40593i);
        dNSOutput.m38746i(this.f40594j);
        if (i10 == 0) {
            return;
        }
        dNSOutput.m38748k(this.f40595k);
        int iM38739b = dNSOutput.m38739b();
        dNSOutput.m38746i(0);
        mo38480A(dNSOutput, compression2, false);
        dNSOutput.m38747j((dNSOutput.m38739b() - iM38739b) - 2, iM38739b);
    }

    /* JADX INFO: renamed from: E */
    public byte[] m38765E(int i10) {
        DNSOutput dNSOutput = new DNSOutput();
        m38764D(dNSOutput, i10, null);
        return dNSOutput.m38742e();
    }

    /* JADX INFO: renamed from: F */
    public final void m38766F(DNSOutput dNSOutput, boolean z9) {
        this.f40592e.m38651B(dNSOutput);
        dNSOutput.m38746i(this.f40593i);
        dNSOutput.m38746i(this.f40594j);
        if (z9) {
            dNSOutput.m38748k(0L);
        } else {
            dNSOutput.m38748k(this.f40595k);
        }
        int iM38739b = dNSOutput.m38739b();
        dNSOutput.m38746i(0);
        mo38480A(dNSOutput, null, true);
        dNSOutput.m38747j((dNSOutput.m38739b() - iM38739b) - 2, iM38739b);
    }

    /* JADX INFO: renamed from: G */
    public final byte[] m38767G(boolean z9) {
        DNSOutput dNSOutput = new DNSOutput();
        m38766F(dNSOutput, z9);
        return dNSOutput.m38742e();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Record record = (Record) obj;
        if (this == record) {
            return 0;
        }
        int iCompareTo = this.f40592e.compareTo(record.f40592e);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i10 = this.f40594j - record.f40594j;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f40593i - record.f40593i;
        if (i11 != 0) {
            return i11;
        }
        byte[] bArrM38775x = m38775x();
        byte[] bArrM38775x2 = record.m38775x();
        for (int i12 = 0; i12 < bArrM38775x.length && i12 < bArrM38775x2.length; i12++) {
            int i13 = (bArrM38775x[i12] & 255) - (bArrM38775x2[i12] & 255);
            if (i13 != 0) {
                return i13;
            }
        }
        return bArrM38775x.length - bArrM38775x2.length;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Record)) {
            Record record = (Record) obj;
            if (this.f40593i == record.f40593i && this.f40594j == record.f40594j && this.f40592e.equals(record.f40592e)) {
                return Arrays.equals(m38775x(), record.m38775x());
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = 0;
        for (byte b10 : m38767G(true)) {
            i10 += (i10 << 3) + (b10 & 255);
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    public Record m38768i() {
        try {
            return (Record) clone();
        } catch (CloneNotSupportedException unused) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: k */
    public Name3 mo38514k() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m38769l() {
        return this.f40594j;
    }

    /* JADX INFO: renamed from: n */
    public Name3 m38770n() {
        return this.f40592e;
    }

    /* JADX INFO: renamed from: o */
    public abstract Record mo38486o();

    /* JADX INFO: renamed from: p */
    public int m38771p() {
        int i10 = this.f40593i;
        return i10 == 46 ? ((RRSIGRecord) this).m38494I() : i10;
    }

    /* JADX INFO: renamed from: q */
    public long m38772q() {
        return this.f40595k;
    }

    /* JADX INFO: renamed from: r */
    public int m38773r() {
        return this.f40593i;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40592e);
        if (stringBuffer.length() < 8) {
            stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        }
        if (stringBuffer.length() < 16) {
            stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        }
        stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        if (Options2.m38704a("BINDTTL")) {
            stringBuffer.append(TTL.m38568b(this.f40595k));
        } else {
            stringBuffer.append(this.f40595k);
        }
        stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        if (this.f40594j != 1 || !Options2.m38704a("noPrintIN")) {
            stringBuffer.append(DClass.m38709b(this.f40594j));
            stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        }
        stringBuffer.append(Type2.m38589d(this.f40593i));
        String strMo38488z = mo38488z();
        if (!strMo38488z.equals("")) {
            stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
            stringBuffer.append(strMo38488z);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: w */
    public String m38774w() {
        return mo38488z();
    }

    /* JADX INFO: renamed from: x */
    public byte[] m38775x() {
        DNSOutput dNSOutput = new DNSOutput();
        mo38480A(dNSOutput, null, true);
        return dNSOutput.m38742e();
    }

    /* JADX INFO: renamed from: y */
    public abstract void mo38487y(DNSInput dNSInput);

    /* JADX INFO: renamed from: z */
    public abstract String mo38488z();

    public Record(Name3 name3, int i10, int i11, long j10) {
        if (!name3.m38660p()) {
            throw new RelativeNameException(name3);
        }
        Type2.m38586a(i10);
        DClass.m38708a(i11);
        TTL.m38567a(j10);
        this.f40592e = name3;
        this.f40593i = i10;
        this.f40594j = i11;
        this.f40595k = j10;
    }
}
