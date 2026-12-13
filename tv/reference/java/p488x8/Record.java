package p488x8;

import ch.qos.logback.classic.net.SyslogAppender;
import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Arrays;
import p508z8.base16;

/* JADX INFO: renamed from: x8.v0, reason: use source file name */
/* JADX INFO: compiled from: Record.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class Record implements Cloneable, Comparable, Serializable {

    /* JADX INFO: renamed from: l */
    public static final DecimalFormat f21683l;

    /* JADX INFO: renamed from: e */
    public Name3 f21684e;

    /* JADX INFO: renamed from: i */
    public int f21685i;

    /* JADX INFO: renamed from: j */
    public int f21686j;

    /* JADX INFO: renamed from: k */
    public long f21687k;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f21683l = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(3);
    }

    public Record() {
    }

    /* JADX INFO: renamed from: H */
    public static String m26064H(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\\# ");
        stringBuffer.append(bArr.length);
        stringBuffer.append(" ");
        stringBuffer.append(base16.m26408a(bArr));
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m26065d(byte[] bArr, boolean z9) {
        StringBuffer stringBuffer = new StringBuffer();
        if (z9) {
            stringBuffer.append('\"');
        }
        for (byte b9 : bArr) {
            int i9 = b9 & 255;
            if (i9 < 32 || i9 >= 127) {
                stringBuffer.append(CoreConstants.ESCAPE_CHAR);
                stringBuffer.append(f21683l.format(i9));
            } else if (i9 == 34 || i9 == 92) {
                stringBuffer.append(CoreConstants.ESCAPE_CHAR);
                stringBuffer.append((char) i9);
            } else {
                stringBuffer.append((char) i9);
            }
        }
        if (z9) {
            stringBuffer.append('\"');
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: e */
    public static Name3 m26066e(String str, Name3 name3) {
        if (name3.m25972q()) {
            return name3;
        }
        throw new RelativeNameException(name3);
    }

    /* JADX INFO: renamed from: f */
    public static int m26067f(String str, int i9) {
        if (i9 >= 0 && i9 <= 65535) {
            return i9;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" ");
        stringBuffer.append(i9);
        stringBuffer.append(" must be an unsigned 16 ");
        stringBuffer.append("bit value");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: g */
    public static long m26068g(String str, long j9) {
        if (j9 >= 0 && j9 <= 4294967295L) {
            return j9;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\"");
        stringBuffer.append(str);
        stringBuffer.append("\" ");
        stringBuffer.append(j9);
        stringBuffer.append(" must be an unsigned 32 ");
        stringBuffer.append("bit value");
        throw new IllegalArgumentException(stringBuffer.toString());
    }

    /* JADX INFO: renamed from: j */
    public static Record m26069j(DNSInput dNSInput, int i9, boolean z9) throws WireParseException {
        Name3 name3 = new Name3(dNSInput);
        int iM26031h = dNSInput.m26031h();
        int iM26031h2 = dNSInput.m26031h();
        if (i9 == 0) {
            return m26071t(name3, iM26031h, iM26031h2);
        }
        long jM26032i = dNSInput.m26032i();
        int iM26031h3 = dNSInput.m26031h();
        return (iM26031h3 == 0 && z9 && (i9 == 1 || i9 == 2)) ? m26072u(name3, iM26031h, iM26031h2, jM26032i) : m26073v(name3, iM26031h, iM26031h2, jM26032i, iM26031h3, dNSInput);
    }

    /* JADX INFO: renamed from: m */
    public static final Record m26070m(Name3 name3, int i9, int i10, long j9, boolean z9) {
        Record emptyRecord;
        if (z9) {
            Record recordM25899b = Type2.m25899b(i9);
            emptyRecord = recordM25899b != null ? recordM25899b.mo25798p() : new UNKRecord();
        } else {
            emptyRecord = new EmptyRecord();
        }
        emptyRecord.f21684e = name3;
        emptyRecord.f21685i = i9;
        emptyRecord.f21686j = i10;
        emptyRecord.f21687k = j9;
        return emptyRecord;
    }

    /* JADX INFO: renamed from: t */
    public static Record m26071t(Name3 name3, int i9, int i10) {
        return m26072u(name3, i9, i10, 0L);
    }

    /* JADX INFO: renamed from: u */
    public static Record m26072u(Name3 name3, int i9, int i10, long j9) {
        if (!name3.m25972q()) {
            throw new RelativeNameException(name3);
        }
        Type2.m25898a(i9);
        DClass.m26020a(i10);
        TTL.m25879a(j9);
        return m26070m(name3, i9, i10, j9, false);
    }

    /* JADX INFO: renamed from: v */
    public static Record m26073v(Name3 name3, int i9, int i10, long j9, int i11, DNSInput dNSInput) throws WireParseException {
        Record recordM26070m = m26070m(name3, i9, i10, j9, dNSInput != null);
        if (dNSInput != null) {
            if (dNSInput.m26034k() < i11) {
                throw new WireParseException("truncated record");
            }
            dNSInput.m26040q(i11);
            recordM26070m.mo25799y(dNSInput);
            if (dNSInput.m26034k() > 0) {
                throw new WireParseException("invalid record length");
            }
            dNSInput.m26024a();
        }
        return recordM26070m;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9);

    /* JADX INFO: renamed from: B */
    public boolean m26074B(Record record) {
        return m26083q() == record.m26083q() && this.f21686j == record.f21686j && this.f21684e.equals(record.f21684e);
    }

    /* JADX INFO: renamed from: C */
    public void m26075C(long j9) {
        this.f21687k = j9;
    }

    /* JADX INFO: renamed from: D */
    public void m26076D(DNSOutput dNSOutput, int i9, Compression2 compression2) {
        this.f21684e.m25980z(dNSOutput, compression2);
        dNSOutput.m26058i(this.f21685i);
        dNSOutput.m26058i(this.f21686j);
        if (i9 == 0) {
            return;
        }
        dNSOutput.m26060k(this.f21687k);
        int iM26051b = dNSOutput.m26051b();
        dNSOutput.m26058i(0);
        mo25792A(dNSOutput, compression2, false);
        dNSOutput.m26059j((dNSOutput.m26051b() - iM26051b) - 2, iM26051b);
    }

    /* JADX INFO: renamed from: E */
    public byte[] m26077E(int i9) {
        DNSOutput dNSOutput = new DNSOutput();
        m26076D(dNSOutput, i9, null);
        return dNSOutput.m26054e();
    }

    /* JADX INFO: renamed from: F */
    public final void m26078F(DNSOutput dNSOutput, boolean z9) {
        this.f21684e.m25963B(dNSOutput);
        dNSOutput.m26058i(this.f21685i);
        dNSOutput.m26058i(this.f21686j);
        if (z9) {
            dNSOutput.m26060k(0L);
        } else {
            dNSOutput.m26060k(this.f21687k);
        }
        int iM26051b = dNSOutput.m26051b();
        dNSOutput.m26058i(0);
        mo25792A(dNSOutput, null, true);
        dNSOutput.m26059j((dNSOutput.m26051b() - iM26051b) - 2, iM26051b);
    }

    /* JADX INFO: renamed from: G */
    public final byte[] m26079G(boolean z9) {
        DNSOutput dNSOutput = new DNSOutput();
        m26078F(dNSOutput, z9);
        return dNSOutput.m26054e();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        Record record = (Record) obj;
        if (this == record) {
            return 0;
        }
        int iCompareTo = this.f21684e.compareTo(record.f21684e);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i9 = this.f21686j - record.f21686j;
        if (i9 != 0) {
            return i9;
        }
        int i10 = this.f21685i - record.f21685i;
        if (i10 != 0) {
            return i10;
        }
        byte[] bArrM26087x = m26087x();
        byte[] bArrM26087x2 = record.m26087x();
        for (int i11 = 0; i11 < bArrM26087x.length && i11 < bArrM26087x2.length; i11++) {
            int i12 = (bArrM26087x[i11] & 255) - (bArrM26087x2[i11] & 255);
            if (i12 != 0) {
                return i12;
            }
        }
        return bArrM26087x.length - bArrM26087x2.length;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof Record)) {
            Record record = (Record) obj;
            if (this.f21685i == record.f21685i && this.f21686j == record.f21686j && this.f21684e.equals(record.f21684e)) {
                return Arrays.equals(m26087x(), record.m26087x());
            }
        }
        return false;
    }

    public int hashCode() {
        int i9 = 0;
        for (byte b9 : m26079G(true)) {
            i9 += (i9 << 3) + (b9 & 255);
        }
        return i9;
    }

    /* JADX INFO: renamed from: i */
    public Record m26080i() {
        try {
            return (Record) clone();
        } catch (CloneNotSupportedException unused) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: k */
    public Name3 mo25826k() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public int m26081l() {
        return this.f21686j;
    }

    /* JADX INFO: renamed from: o */
    public Name3 m26082o() {
        return this.f21684e;
    }

    /* JADX INFO: renamed from: p */
    public abstract Record mo25798p();

    /* JADX INFO: renamed from: q */
    public int m26083q() {
        int i9 = this.f21685i;
        return i9 == 46 ? ((RRSIGRecord) this).m25806I() : i9;
    }

    /* JADX INFO: renamed from: r */
    public long m26084r() {
        return this.f21687k;
    }

    /* JADX INFO: renamed from: s */
    public int m26085s() {
        return this.f21685i;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21684e);
        if (stringBuffer.length() < 8) {
            stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        }
        if (stringBuffer.length() < 16) {
            stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        }
        stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        if (Options2.m26016a("BINDTTL")) {
            stringBuffer.append(TTL.m25880b(this.f21687k));
        } else {
            stringBuffer.append(this.f21687k);
        }
        stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        if (this.f21686j != 1 || !Options2.m26016a("noPrintIN")) {
            stringBuffer.append(DClass.m26021b(this.f21686j));
            stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
        }
        stringBuffer.append(Type2.m25901d(this.f21685i));
        String strMo25800z = mo25800z();
        if (!strMo25800z.equals("")) {
            stringBuffer.append(SyslogAppender.DEFAULT_STACKTRACE_PATTERN);
            stringBuffer.append(strMo25800z);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: w */
    public String m26086w() {
        return mo25800z();
    }

    /* JADX INFO: renamed from: x */
    public byte[] m26087x() {
        DNSOutput dNSOutput = new DNSOutput();
        mo25792A(dNSOutput, null, true);
        return dNSOutput.m26054e();
    }

    /* JADX INFO: renamed from: y */
    public abstract void mo25799y(DNSInput dNSInput);

    /* JADX INFO: renamed from: z */
    public abstract String mo25800z();

    public Record(Name3 name3, int i9, int i10, long j9) {
        if (!name3.m25972q()) {
            throw new RelativeNameException(name3);
        }
        Type2.m25898a(i9);
        DClass.m26020a(i10);
        TTL.m25879a(j9);
        this.f21684e = name3;
        this.f21685i = i9;
        this.f21686j = i10;
        this.f21687k = j9;
    }
}
