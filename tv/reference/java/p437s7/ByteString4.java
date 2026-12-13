package p437s7;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: s7.d, reason: use source file name */
/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ByteString4 implements Iterable<Byte> {

    /* JADX INFO: renamed from: e */
    public static final ByteString4 f20256e = new LiteralByteString(new byte[0]);

    /* JADX INFO: renamed from: s7.d$a */
    /* JADX INFO: compiled from: ByteString.java */
    public interface a extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: renamed from: a */
    public static ByteString4 m23936a(Iterator<ByteString4> it, int i9) {
        if (i9 == 1) {
            return it.next();
        }
        int i10 = i9 >>> 1;
        return m23936a(it, i10).m23943b(m23936a(it, i9 - i10));
    }

    /* JADX INFO: renamed from: c */
    public static ByteString4 m23937c(Iterable<ByteString4> iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator<ByteString4> it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return arrayList.isEmpty() ? f20256e : m23936a(arrayList.iterator(), arrayList.size());
    }

    /* JADX INFO: renamed from: d */
    public static ByteString4 m23938d(byte[] bArr) {
        return m23939e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    public static ByteString4 m23939e(byte[] bArr, int i9, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i9, bArr2, 0, i10);
        return new LiteralByteString(bArr2);
    }

    /* JADX INFO: renamed from: g */
    public static ByteString4 m23940g(String str) {
        try {
            return new LiteralByteString(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e9) {
            throw new RuntimeException("UTF-8 not supported?", e9);
        }
    }

    /* JADX INFO: renamed from: r */
    public static b m23941r() {
        return new b(128);
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo23942A(OutputStream outputStream, int i9, int i10);

    /* JADX INFO: renamed from: b */
    public ByteString4 m23943b(ByteString4 byteString4) {
        int size = size();
        int size2 = byteString4.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return RopeByteString.m24185F(this, byteString4);
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("ByteString would be too long: ");
        sb.append(size);
        sb.append("+");
        sb.append(size2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: h */
    public void m23944h(byte[] bArr, int i9, int i10, int i11) {
        if (i9 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i9);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Target offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i12 = i9 + i11;
        if (i12 > size()) {
            StringBuilder sb4 = new StringBuilder(34);
            sb4.append("Source end offset < 0: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i13 = i10 + i11;
        if (i13 <= bArr.length) {
            if (i11 > 0) {
                mo23933j(bArr, i9, i10, i11);
            }
        } else {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Target end offset < 0: ");
            sb5.append(i13);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo23933j(byte[] bArr, int i9, int i10, int i11);

    /* JADX INFO: renamed from: k */
    public abstract int mo23945k();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo23946l();

    /* JADX INFO: renamed from: n */
    public abstract boolean mo23947n();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: p */
    public abstract a iterator();

    /* JADX INFO: renamed from: q */
    public abstract CodedInputStream2 mo23948q();

    /* JADX INFO: renamed from: s */
    public abstract int mo23949s(int i9, int i10, int i11);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract int mo23950t(int i9, int i10, int i11);

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* JADX INFO: renamed from: v */
    public abstract int mo23951v();

    /* JADX INFO: renamed from: w */
    public byte[] m23952w() {
        int size = size();
        if (size == 0) {
            return Internal3.f20311a;
        }
        byte[] bArr = new byte[size];
        mo23933j(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    public abstract String mo23953x(String str);

    /* JADX INFO: renamed from: y */
    public String m23954y() {
        try {
            return mo23953x("UTF-8");
        } catch (UnsupportedEncodingException e9) {
            throw new RuntimeException("UTF-8 not supported?", e9);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m23955z(OutputStream outputStream, int i9, int i10) {
        if (i9 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i9);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(23);
            sb2.append("Length < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i11 = i9 + i10;
        if (i11 <= size()) {
            if (i10 > 0) {
                mo23942A(outputStream, i9, i10);
            }
        } else {
            StringBuilder sb3 = new StringBuilder(39);
            sb3.append("Source end offset exceeded: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    /* JADX INFO: renamed from: s7.d$b */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: m */
        public static final byte[] f20257m = new byte[0];

        /* JADX INFO: renamed from: e */
        public final int f20258e;

        /* JADX INFO: renamed from: i */
        public final ArrayList<ByteString4> f20259i;

        /* JADX INFO: renamed from: j */
        public int f20260j;

        /* JADX INFO: renamed from: k */
        public byte[] f20261k;

        /* JADX INFO: renamed from: l */
        public int f20262l;

        public b(int i9) {
            if (i9 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f20258e = i9;
            this.f20259i = new ArrayList<>();
            this.f20261k = new byte[i9];
        }

        /* JADX INFO: renamed from: f */
        public final byte[] m23956f(byte[] bArr, int i9) {
            byte[] bArr2 = new byte[i9];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i9));
            return bArr2;
        }

        /* JADX INFO: renamed from: i */
        public final void m23957i(int i9) {
            this.f20259i.add(new LiteralByteString(this.f20261k));
            int length = this.f20260j + this.f20261k.length;
            this.f20260j = length;
            this.f20261k = new byte[Math.max(this.f20258e, Math.max(i9, length >>> 1))];
            this.f20262l = 0;
        }

        /* JADX INFO: renamed from: m */
        public final void m23958m() {
            int i9 = this.f20262l;
            byte[] bArr = this.f20261k;
            if (i9 >= bArr.length) {
                this.f20259i.add(new LiteralByteString(this.f20261k));
                this.f20261k = f20257m;
            } else if (i9 > 0) {
                this.f20259i.add(new LiteralByteString(m23956f(bArr, i9)));
            }
            this.f20260j += this.f20262l;
            this.f20262l = 0;
        }

        /* JADX INFO: renamed from: o */
        public synchronized int m23959o() {
            return this.f20260j + this.f20262l;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(m23959o()));
        }

        /* JADX INFO: renamed from: u */
        public synchronized ByteString4 m23960u() {
            m23958m();
            return ByteString4.m23937c(this.f20259i);
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i9) {
            try {
                if (this.f20262l == this.f20261k.length) {
                    m23957i(1);
                }
                byte[] bArr = this.f20261k;
                int i10 = this.f20262l;
                this.f20262l = i10 + 1;
                bArr[i10] = (byte) i9;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i9, int i10) {
            try {
                byte[] bArr2 = this.f20261k;
                int length = bArr2.length;
                int i11 = this.f20262l;
                if (i10 <= length - i11) {
                    System.arraycopy(bArr, i9, bArr2, i11, i10);
                    this.f20262l += i10;
                } else {
                    int length2 = bArr2.length - i11;
                    System.arraycopy(bArr, i9, bArr2, i11, length2);
                    int i12 = i10 - length2;
                    m23957i(i12);
                    System.arraycopy(bArr, i9 + length2, this.f20261k, 0, i12);
                    this.f20262l = i12;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
