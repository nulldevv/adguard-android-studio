package p390k8;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: k8.d, reason: use source file name */
/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ByteString4 implements Iterable<Byte> {

    /* JADX INFO: renamed from: e */
    public static final ByteString4 f36577e = new LiteralByteString(new byte[0]);

    /* JADX INFO: renamed from: k8.d$a */
    /* JADX INFO: compiled from: ByteString.java */
    public interface a extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: renamed from: a */
    public static ByteString4 m33876a(Iterator<ByteString4> it, int i10) {
        if (i10 == 1) {
            return it.next();
        }
        int i11 = i10 >>> 1;
        return m33876a(it, i11).m33883b(m33876a(it, i10 - i11));
    }

    /* JADX INFO: renamed from: c */
    public static ByteString4 m33877c(Iterable<ByteString4> iterable) {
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
        return arrayList.isEmpty() ? f36577e : m33876a(arrayList.iterator(), arrayList.size());
    }

    /* JADX INFO: renamed from: d */
    public static ByteString4 m33878d(byte[] bArr) {
        return m33879e(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: e */
    public static ByteString4 m33879e(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new LiteralByteString(bArr2);
    }

    /* JADX INFO: renamed from: g */
    public static ByteString4 m33880g(String str) {
        try {
            return new LiteralByteString(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    /* JADX INFO: renamed from: r */
    public static b m33881r() {
        return new b(128);
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo33882A(OutputStream outputStream, int i10, int i11);

    /* JADX INFO: renamed from: b */
    public ByteString4 m33883b(ByteString4 byteString4) {
        int size = size();
        int size2 = byteString4.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return RopeByteString.m34125F(this, byteString4);
        }
        StringBuilder sb = new StringBuilder(53);
        sb.append("ByteString would be too long: ");
        sb.append(size);
        sb.append("+");
        sb.append(size2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: h */
    public void m33884h(byte[] bArr, int i10, int i11, int i12) {
        if (i10 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i10);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Target offset < 0: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i12 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            StringBuilder sb4 = new StringBuilder(34);
            sb4.append("Source end offset < 0: ");
            sb4.append(i13);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i14 = i11 + i12;
        if (i14 <= bArr.length) {
            if (i12 > 0) {
                mo33873j(bArr, i10, i11, i12);
            }
        } else {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Target end offset < 0: ");
            sb5.append(i14);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo33873j(byte[] bArr, int i10, int i11, int i12);

    /* JADX INFO: renamed from: k */
    public abstract int mo33885k();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo33886l();

    /* JADX INFO: renamed from: m */
    public abstract boolean mo33887m();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: o */
    public abstract a iterator();

    /* JADX INFO: renamed from: q */
    public abstract CodedInputStream2 mo33888q();

    /* JADX INFO: renamed from: s */
    public abstract int mo33889s(int i10, int i11, int i12);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public abstract int mo33890t(int i10, int i11, int i12);

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* JADX INFO: renamed from: u */
    public abstract int mo33891u();

    /* JADX INFO: renamed from: w */
    public byte[] m33892w() {
        int size = size();
        if (size == 0) {
            return Internal3.f36632a;
        }
        byte[] bArr = new byte[size];
        mo33873j(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: x */
    public abstract String mo33893x(String str);

    /* JADX INFO: renamed from: y */
    public String m33894y() {
        try {
            return mo33893x("UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m33895z(OutputStream outputStream, int i10, int i11) {
        if (i10 < 0) {
            StringBuilder sb = new StringBuilder(30);
            sb.append("Source offset < 0: ");
            sb.append(i10);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(23);
            sb2.append("Length < 0: ");
            sb2.append(i11);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int i12 = i10 + i11;
        if (i12 <= size()) {
            if (i11 > 0) {
                mo33882A(outputStream, i10, i11);
            }
        } else {
            StringBuilder sb3 = new StringBuilder(39);
            sb3.append("Source end offset exceeded: ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
    }

    /* JADX INFO: renamed from: k8.d$b */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: m */
        public static final byte[] f36578m = new byte[0];

        /* JADX INFO: renamed from: e */
        public final int f36579e;

        /* JADX INFO: renamed from: i */
        public final ArrayList<ByteString4> f36580i;

        /* JADX INFO: renamed from: j */
        public int f36581j;

        /* JADX INFO: renamed from: k */
        public byte[] f36582k;

        /* JADX INFO: renamed from: l */
        public int f36583l;

        public b(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f36579e = i10;
            this.f36580i = new ArrayList<>();
            this.f36582k = new byte[i10];
        }

        /* JADX INFO: renamed from: f */
        public final byte[] m33896f(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            return bArr2;
        }

        /* JADX INFO: renamed from: i */
        public final void m33897i(int i10) {
            this.f36580i.add(new LiteralByteString(this.f36582k));
            int length = this.f36581j + this.f36582k.length;
            this.f36581j = length;
            this.f36582k = new byte[Math.max(this.f36579e, Math.max(i10, length >>> 1))];
            this.f36583l = 0;
        }

        /* JADX INFO: renamed from: n */
        public final void m33898n() {
            int i10 = this.f36583l;
            byte[] bArr = this.f36582k;
            if (i10 >= bArr.length) {
                this.f36580i.add(new LiteralByteString(this.f36582k));
                this.f36582k = f36578m;
            } else if (i10 > 0) {
                this.f36580i.add(new LiteralByteString(m33896f(bArr, i10)));
            }
            this.f36581j += this.f36583l;
            this.f36583l = 0;
        }

        /* JADX INFO: renamed from: p */
        public synchronized int m33899p() {
            return this.f36581j + this.f36583l;
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(m33899p()));
        }

        /* JADX INFO: renamed from: v */
        public synchronized ByteString4 m33900v() {
            m33898n();
            return ByteString4.m33877c(this.f36580i);
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i10) {
            try {
                if (this.f36583l == this.f36582k.length) {
                    m33897i(1);
                }
                byte[] bArr = this.f36582k;
                int i11 = this.f36583l;
                this.f36583l = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f36582k;
                int length = bArr2.length;
                int i12 = this.f36583l;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f36583l += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    m33897i(i13);
                    System.arraycopy(bArr, i10 + length2, this.f36582k, 0, i13);
                    this.f36583l = i13;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
