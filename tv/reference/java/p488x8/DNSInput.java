package p488x8;

/* JADX INFO: renamed from: x8.s, reason: use source file name */
/* JADX INFO: compiled from: DNSInput.java */
/* JADX INFO: loaded from: classes3.dex */
public class DNSInput {

    /* JADX INFO: renamed from: a */
    public byte[] f21666a;

    /* JADX INFO: renamed from: c */
    public int f21668c;

    /* JADX INFO: renamed from: b */
    public int f21667b = 0;

    /* JADX INFO: renamed from: d */
    public int f21669d = -1;

    /* JADX INFO: renamed from: e */
    public int f21670e = -1;

    public DNSInput(byte[] bArr) {
        this.f21666a = bArr;
        this.f21668c = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public void m26024a() {
        this.f21668c = this.f21666a.length;
    }

    /* JADX INFO: renamed from: b */
    public int m26025b() {
        return this.f21667b;
    }

    /* JADX INFO: renamed from: c */
    public void m26026c(int i9) {
        byte[] bArr = this.f21666a;
        if (i9 >= bArr.length) {
            throw new IllegalArgumentException("cannot jump past end of input");
        }
        this.f21667b = i9;
        this.f21668c = bArr.length;
    }

    /* JADX INFO: renamed from: d */
    public void m26027d(byte[] bArr, int i9, int i10) throws WireParseException {
        m26035l(i10);
        System.arraycopy(this.f21666a, this.f21667b, bArr, i9, i10);
        this.f21667b += i10;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m26028e() {
        int iM26034k = m26034k();
        byte[] bArr = new byte[iM26034k];
        System.arraycopy(this.f21666a, this.f21667b, bArr, 0, iM26034k);
        this.f21667b += iM26034k;
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m26029f(int i9) throws WireParseException {
        m26035l(i9);
        byte[] bArr = new byte[i9];
        System.arraycopy(this.f21666a, this.f21667b, bArr, 0, i9);
        this.f21667b += i9;
        return bArr;
    }

    /* JADX INFO: renamed from: g */
    public byte[] m26030g() throws WireParseException {
        m26035l(1);
        byte[] bArr = this.f21666a;
        int i9 = this.f21667b;
        this.f21667b = i9 + 1;
        return m26029f(bArr[i9] & 255);
    }

    /* JADX INFO: renamed from: h */
    public int m26031h() throws WireParseException {
        m26035l(2);
        byte[] bArr = this.f21666a;
        int i9 = this.f21667b;
        int i10 = bArr[i9] & 255;
        this.f21667b = i9 + 2;
        return (i10 << 8) + (bArr[i9 + 1] & 255);
    }

    /* JADX INFO: renamed from: i */
    public long m26032i() throws WireParseException {
        m26035l(4);
        byte[] bArr = this.f21666a;
        int i9 = this.f21667b;
        int i10 = bArr[i9] & 255;
        int i11 = bArr[i9 + 1] & 255;
        int i12 = bArr[i9 + 2] & 255;
        this.f21667b = i9 + 4;
        return (((long) i10) << 24) + ((long) (i11 << 16)) + ((long) (i12 << 8)) + ((long) (bArr[i9 + 3] & 255));
    }

    /* JADX INFO: renamed from: j */
    public int m26033j() throws WireParseException {
        m26035l(1);
        byte[] bArr = this.f21666a;
        int i9 = this.f21667b;
        this.f21667b = i9 + 1;
        return bArr[i9] & 255;
    }

    /* JADX INFO: renamed from: k */
    public int m26034k() {
        return this.f21668c - this.f21667b;
    }

    /* JADX INFO: renamed from: l */
    public final void m26035l(int i9) throws WireParseException {
        if (i9 > m26034k()) {
            throw new WireParseException("end of input");
        }
    }

    /* JADX INFO: renamed from: m */
    public void m26036m() {
        int i9 = this.f21669d;
        if (i9 < 0) {
            throw new IllegalStateException("no previous state");
        }
        this.f21667b = i9;
        this.f21668c = this.f21670e;
        this.f21669d = -1;
        this.f21670e = -1;
    }

    /* JADX INFO: renamed from: n */
    public void m26037n(int i9) {
        if (i9 > this.f21666a.length) {
            throw new IllegalArgumentException("cannot set active region past end of input");
        }
        this.f21668c = i9;
    }

    /* JADX INFO: renamed from: o */
    public void m26038o() {
        this.f21669d = this.f21667b;
        this.f21670e = this.f21668c;
    }

    /* JADX INFO: renamed from: p */
    public int m26039p() {
        return this.f21668c;
    }

    /* JADX INFO: renamed from: q */
    public void m26040q(int i9) {
        int length = this.f21666a.length;
        int i10 = this.f21667b;
        if (i9 > length - i10) {
            throw new IllegalArgumentException("cannot set active region past end of input");
        }
        this.f21668c = i10 + i9;
    }
}
