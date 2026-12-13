package p501u9;

/* JADX INFO: renamed from: u9.u, reason: use source file name */
/* JADX INFO: compiled from: DNSOutput.java */
/* JADX INFO: loaded from: classes3.dex */
public class DNSOutput {

    /* JADX INFO: renamed from: a */
    public byte[] f40582a;

    /* JADX INFO: renamed from: b */
    public int f40583b;

    /* JADX INFO: renamed from: c */
    public int f40584c;

    public DNSOutput(int i10) {
        this.f40582a = new byte[i10];
        this.f40583b = 0;
        this.f40584c = -1;
    }

    /* JADX INFO: renamed from: a */
    public final void m38738a(long j10, int i10) {
        long j11 = 1 << i10;
        if (j10 < 0 || j10 > j11) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(j10);
            stringBuffer.append(" out of range for ");
            stringBuffer.append(i10);
            stringBuffer.append(" bit value");
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public int m38739b() {
        return this.f40583b;
    }

    /* JADX INFO: renamed from: c */
    public void m38740c(int i10) {
        if (i10 > this.f40583b) {
            throw new IllegalArgumentException("cannot jump past end of data");
        }
        this.f40583b = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m38741d(int i10) {
        byte[] bArr = this.f40582a;
        int length = bArr.length;
        int i11 = this.f40583b;
        if (length - i11 >= i10) {
            return;
        }
        int length2 = bArr.length * 2;
        if (length2 < i11 + i10) {
            length2 = i11 + i10;
        }
        byte[] bArr2 = new byte[length2];
        System.arraycopy(bArr, 0, bArr2, 0, i11);
        this.f40582a = bArr2;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m38742e() {
        int i10 = this.f40583b;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f40582a, 0, bArr, 0, i10);
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    public void m38743f(byte[] bArr) {
        m38744g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public void m38744g(byte[] bArr, int i10, int i11) {
        m38741d(i11);
        System.arraycopy(bArr, i10, this.f40582a, this.f40583b, i11);
        this.f40583b += i11;
    }

    /* JADX INFO: renamed from: h */
    public void m38745h(byte[] bArr) {
        if (bArr.length > 255) {
            throw new IllegalArgumentException("Invalid counted string");
        }
        m38741d(bArr.length + 1);
        byte[] bArr2 = this.f40582a;
        int i10 = this.f40583b;
        this.f40583b = i10 + 1;
        bArr2[i10] = (byte) (255 & bArr.length);
        m38744g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: i */
    public void m38746i(int i10) {
        m38738a(i10, 16);
        m38741d(2);
        byte[] bArr = this.f40582a;
        int i11 = this.f40583b;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        this.f40583b = i11 + 2;
        bArr[i11 + 1] = (byte) (i10 & 255);
    }

    /* JADX INFO: renamed from: j */
    public void m38747j(int i10, int i11) {
        m38738a(i10, 16);
        if (i11 > this.f40583b - 2) {
            throw new IllegalArgumentException("cannot write past end of data");
        }
        byte[] bArr = this.f40582a;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i11 + 1] = (byte) (i10 & 255);
    }

    /* JADX INFO: renamed from: k */
    public void m38748k(long j10) {
        m38738a(j10, 32);
        m38741d(4);
        byte[] bArr = this.f40582a;
        int i10 = this.f40583b;
        bArr[i10] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 8) & 255);
        this.f40583b = i10 + 4;
        bArr[i10 + 3] = (byte) (j10 & 255);
    }

    /* JADX INFO: renamed from: l */
    public void m38749l(int i10) {
        m38738a(i10, 8);
        m38741d(1);
        byte[] bArr = this.f40582a;
        int i11 = this.f40583b;
        this.f40583b = i11 + 1;
        bArr[i11] = (byte) (i10 & 255);
    }

    public DNSOutput() {
        this(32);
    }
}
