package p488x8;

/* JADX INFO: renamed from: x8.u, reason: use source file name */
/* JADX INFO: compiled from: DNSOutput.java */
/* JADX INFO: loaded from: classes3.dex */
public class DNSOutput {

    /* JADX INFO: renamed from: a */
    public byte[] f21674a;

    /* JADX INFO: renamed from: b */
    public int f21675b;

    /* JADX INFO: renamed from: c */
    public int f21676c;

    public DNSOutput(int i9) {
        this.f21674a = new byte[i9];
        this.f21675b = 0;
        this.f21676c = -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m26050a(long j9, int i9) {
        long j10 = 1 << i9;
        if (j9 < 0 || j9 > j10) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(j9);
            stringBuffer.append(" out of range for ");
            stringBuffer.append(i9);
            stringBuffer.append(" bit value");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public int m26051b() {
        return this.f21675b;
    }

    /* JADX INFO: renamed from: c */
    public void m26052c(int i9) {
        if (i9 > this.f21675b) {
            throw new IllegalArgumentException("cannot jump past end of data");
        }
        this.f21675b = i9;
    }

    /* JADX INFO: renamed from: d */
    public final void m26053d(int i9) {
        byte[] bArr = this.f21674a;
        int length = bArr.length;
        int i10 = this.f21675b;
        if (length - i10 >= i9) {
            return;
        }
        int length2 = bArr.length * 2;
        if (length2 < i10 + i9) {
            length2 = i10 + i9;
        }
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        this.f21674a = bArr2;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m26054e() {
        int i9 = this.f21675b;
        byte[] bArr = new byte[i9];
        System.arraycopy(this.f21674a, 0, bArr, 0, i9);
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public void m26055f(byte[] bArr) {
        m26056g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public void m26056g(byte[] bArr, int i9, int i10) {
        m26053d(i10);
        System.arraycopy(bArr, i9, this.f21674a, this.f21675b, i10);
        this.f21675b += i10;
    }

    /* JADX INFO: renamed from: h */
    public void m26057h(byte[] bArr) {
        if (bArr.length > 255) {
            throw new IllegalArgumentException("Invalid counted string");
        }
        m26053d(bArr.length + 1);
        byte[] bArr2 = this.f21674a;
        int i9 = this.f21675b;
        this.f21675b = i9 + 1;
        bArr2[i9] = (byte) (255 & bArr.length);
        m26056g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: i */
    public void m26058i(int i9) {
        m26050a(i9, 16);
        m26053d(2);
        byte[] bArr = this.f21674a;
        int i10 = this.f21675b;
        bArr[i10] = (byte) ((i9 >>> 8) & 255);
        this.f21675b = i10 + 2;
        bArr[i10 + 1] = (byte) (i9 & 255);
    }

    /* JADX INFO: renamed from: j */
    public void m26059j(int i9, int i10) {
        m26050a(i9, 16);
        if (i10 > this.f21675b - 2) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        byte[] bArr = this.f21674a;
        bArr[i10] = (byte) ((i9 >>> 8) & 255);
        bArr[i10 + 1] = (byte) (i9 & 255);
    }

    /* JADX INFO: renamed from: k */
    public void m26060k(long j9) {
        m26050a(j9, 32);
        m26053d(4);
        byte[] bArr = this.f21674a;
        int i9 = this.f21675b;
        bArr[i9] = (byte) ((j9 >>> 24) & 255);
        bArr[i9 + 1] = (byte) ((j9 >>> 16) & 255);
        bArr[i9 + 2] = (byte) ((j9 >>> 8) & 255);
        this.f21675b = i9 + 4;
        bArr[i9 + 3] = (byte) (j9 & 255);
    }

    /* JADX INFO: renamed from: l */
    public void m26061l(int i9) {
        m26050a(i9, 8);
        m26053d(1);
        byte[] bArr = this.f21674a;
        int i10 = this.f21675b;
        this.f21675b = i10 + 1;
        bArr[i10] = (byte) (i9 & 255);
    }

    public DNSOutput() {
        this(32);
    }
}
