package p501u9;

/* JADX INFO: renamed from: u9.s, reason: use source file name */
/* JADX INFO: compiled from: DNSInput.java */
/* JADX INFO: loaded from: classes3.dex */
public class DNSInput {

    /* JADX INFO: renamed from: a */
    public byte[] f40574a;

    /* JADX INFO: renamed from: c */
    public int f40576c;

    /* JADX INFO: renamed from: b */
    public int f40575b = 0;

    /* JADX INFO: renamed from: d */
    public int f40577d = -1;

    /* JADX INFO: renamed from: e */
    public int f40578e = -1;

    public DNSInput(byte[] bArr) {
        this.f40574a = bArr;
        this.f40576c = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public void m38712a() {
        this.f40576c = this.f40574a.length;
    }

    /* JADX INFO: renamed from: b */
    public int m38713b() {
        return this.f40575b;
    }

    /* JADX INFO: renamed from: c */
    public void m38714c(int i10) {
        byte[] bArr = this.f40574a;
        if (i10 >= bArr.length) {
            throw new IllegalArgumentException("cannot jump past end of input");
        }
        this.f40575b = i10;
        this.f40576c = bArr.length;
    }

    /* JADX INFO: renamed from: d */
    public void m38715d(byte[] bArr, int i10, int i11) throws WireParseException {
        m38723l(i11);
        System.arraycopy(this.f40574a, this.f40575b, bArr, i10, i11);
        this.f40575b += i11;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m38716e() {
        int iM38722k = m38722k();
        byte[] bArr = new byte[iM38722k];
        System.arraycopy(this.f40574a, this.f40575b, bArr, 0, iM38722k);
        this.f40575b += iM38722k;
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m38717f(int i10) throws WireParseException {
        m38723l(i10);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f40574a, this.f40575b, bArr, 0, i10);
        this.f40575b += i10;
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public byte[] m38718g() throws WireParseException {
        m38723l(1);
        byte[] bArr = this.f40574a;
        int i10 = this.f40575b;
        this.f40575b = i10 + 1;
        return m38717f(bArr[i10] & 255);
    }

    /* JADX INFO: renamed from: h */
    public int m38719h() throws WireParseException {
        m38723l(2);
        byte[] bArr = this.f40574a;
        int i10 = this.f40575b;
        int i11 = bArr[i10] & 255;
        this.f40575b = i10 + 2;
        return (i11 << 8) + (bArr[i10 + 1] & 255);
    }

    /* JADX INFO: renamed from: i */
    public long m38720i() throws WireParseException {
        m38723l(4);
        byte[] bArr = this.f40574a;
        int i10 = this.f40575b;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        this.f40575b = i10 + 4;
        return (((long) i11) << 24) + ((long) (i12 << 16)) + ((long) (i13 << 8)) + ((long) (bArr[i10 + 3] & 255));
    }

    /* JADX INFO: renamed from: j */
    public int m38721j() throws WireParseException {
        m38723l(1);
        byte[] bArr = this.f40574a;
        int i10 = this.f40575b;
        this.f40575b = i10 + 1;
        return bArr[i10] & 255;
    }

    /* JADX INFO: renamed from: k */
    public int m38722k() {
        return this.f40576c - this.f40575b;
    }

    /* JADX INFO: renamed from: l */
    public final void m38723l(int i10) throws WireParseException {
        if (i10 > m38722k()) {
            throw new WireParseException("end of input");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m38724m() {
        int i10 = this.f40577d;
        if (i10 < 0) {
            throw new IllegalStateException("no previous state");
        }
        this.f40575b = i10;
        this.f40576c = this.f40578e;
        this.f40577d = -1;
        this.f40578e = -1;
    }

    /* JADX INFO: renamed from: n */
    public void m38725n(int i10) {
        if (i10 > this.f40574a.length) {
            throw new IllegalArgumentException("cannot set active region past end of input");
        }
        this.f40576c = i10;
    }

    /* JADX INFO: renamed from: o */
    public void m38726o() {
        this.f40577d = this.f40575b;
        this.f40578e = this.f40576c;
    }

    /* JADX INFO: renamed from: p */
    public int m38727p() {
        return this.f40576c;
    }

    /* JADX INFO: renamed from: q */
    public void m38728q(int i10) {
        int length = this.f40574a.length;
        int i11 = this.f40575b;
        if (i10 > length - i11) {
            throw new IllegalArgumentException("cannot set active region past end of input");
        }
        this.f40576c = i11 + i10;
    }
}
