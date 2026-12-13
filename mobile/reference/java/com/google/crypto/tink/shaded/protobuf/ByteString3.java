package com.google.crypto.tink.shaded.protobuf;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h, reason: use source file name */
/* JADX INFO: compiled from: ByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ByteString3 implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: i */
    public static final ByteString3 f26202i = new j(Internal2.f26124d);

    /* JADX INFO: renamed from: j */
    public static final f f26203j;

    /* JADX INFO: renamed from: k */
    public static final Comparator<ByteString3> f26204k;

    /* JADX INFO: renamed from: e */
    public int f26205e = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$a */
    /* JADX INFO: compiled from: ByteString.java */
    public class a extends c {

        /* JADX INFO: renamed from: e */
        public int f26206e = 0;

        /* JADX INFO: renamed from: i */
        public final int f26207i;

        public a() {
            this.f26207i = ByteString3.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f26206e < this.f26207i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3.g
        public byte nextByte() {
            int i10 = this.f26206e;
            if (i10 >= this.f26207i) {
                throw new NoSuchElementException();
            }
            this.f26206e = i10 + 1;
            return ByteString3.this.mo25308k(i10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$b */
    /* JADX INFO: compiled from: ByteString.java */
    public class b implements Comparator<ByteString3> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ByteString3 byteString3, ByteString3 byteString4) {
            g it = byteString3.iterator();
            g it2 = byteString4.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(ByteString3.m25302x(it.nextByte())).compareTo(Integer.valueOf(ByteString3.m25302x(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(byteString3.size()).compareTo(Integer.valueOf(byteString4.size()));
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$c */
    /* JADX INFO: compiled from: ByteString.java */
    public static abstract class c implements g {
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$d */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class d implements f {
        public d() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3.f
        /* JADX INFO: renamed from: a */
        public byte[] mo25320a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$e */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class e extends j {

        /* JADX INFO: renamed from: m */
        public final int f26209m;

        /* JADX INFO: renamed from: n */
        public final int f26210n;

        public e(byte[] bArr, int i10, int i11) {
            super(bArr);
            ByteString3.m25297d(i10, i10 + i11, bArr.length);
            this.f26209m = i10;
            this.f26210n = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3.j
        /* JADX INFO: renamed from: H */
        public int mo25321H() {
            return this.f26209m;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3.j, com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: b */
        public byte mo25306b(int i10) {
            ByteString3.m25296c(i10, size());
            return this.f26213l[this.f26209m + i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3.j, com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: j */
        public void mo25307j(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f26213l, mo25321H() + i10, bArr, i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3.j, com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: k */
        public byte mo25308k(int i10) {
            return this.f26213l[this.f26209m + i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3.j, com.google.crypto.tink.shaded.protobuf.ByteString3
        public int size() {
            return this.f26210n;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$f */
    /* JADX INFO: compiled from: ByteString.java */
    public interface f {
        /* JADX INFO: renamed from: a */
        byte[] mo25320a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$g */
    /* JADX INFO: compiled from: ByteString.java */
    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$h */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final CodedOutputStream f26211a;

        /* JADX INFO: renamed from: b */
        public final byte[] f26212b;

        public /* synthetic */ h(int i10, a aVar) {
            this(i10);
        }

        /* JADX INFO: renamed from: a */
        public ByteString3 m25322a() {
            this.f26211a.m25528c();
            return new j(this.f26212b);
        }

        /* JADX INFO: renamed from: b */
        public CodedOutputStream m25323b() {
            return this.f26211a;
        }

        public h(int i10) {
            byte[] bArr = new byte[i10];
            this.f26212b = bArr;
            this.f26211a = CodedOutputStream.m25485c0(bArr);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$i */
    /* JADX INFO: compiled from: ByteString.java */
    public static abstract class i extends ByteString3 {
        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$j */
    /* JADX INFO: compiled from: ByteString.java */
    public static class j extends i {

        /* JADX INFO: renamed from: l */
        public final byte[] f26213l;

        public j(byte[] bArr) {
            bArr.getClass();
            this.f26213l = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: F */
        public final void mo25305F(ByteOutput byteOutput) {
            byteOutput.mo25251a(this.f26213l, mo25321H(), size());
        }

        /* JADX INFO: renamed from: G */
        public final boolean m25324G(ByteString3 byteString3, int i10, int i11) {
            if (i11 > byteString3.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > byteString3.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + byteString3.size());
            }
            if (!(byteString3 instanceof j)) {
                return byteString3.mo25314u(i10, i12).equals(mo25314u(0, i11));
            }
            j jVar = (j) byteString3;
            byte[] bArr = this.f26213l;
            byte[] bArr2 = jVar.f26213l;
            int iMo25321H = mo25321H() + i11;
            int iMo25321H2 = mo25321H();
            int iMo25321H3 = jVar.mo25321H() + i10;
            while (iMo25321H2 < iMo25321H) {
                if (bArr[iMo25321H2] != bArr2[iMo25321H3]) {
                    return false;
                }
                iMo25321H2++;
                iMo25321H3++;
            }
            return true;
        }

        /* JADX INFO: renamed from: H */
        public int mo25321H() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: b */
        public byte mo25306b(int i10) {
            return this.f26213l[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString3) || size() != ((ByteString3) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iM25313t = m25313t();
            int iM25313t2 = jVar.m25313t();
            if (iM25313t == 0 || iM25313t2 == 0 || iM25313t == iM25313t2) {
                return m25324G(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: j */
        public void mo25307j(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f26213l, i10, bArr, i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: k */
        public byte mo25308k(int i10) {
            return this.f26213l[i10];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: l */
        public final boolean mo25309l() {
            int iMo25321H = mo25321H();
            return Utf83.m25806n(this.f26213l, iMo25321H, size() + iMo25321H);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: q */
        public final CodedInputStream mo25311q() {
            return CodedInputStream.m25331j(this.f26213l, mo25321H(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: r */
        public final int mo25312r(int i10, int i11, int i12) {
            return Internal2.m24962i(i10, this.f26213l, mo25321H() + i11, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        public int size() {
            return this.f26213l.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: u */
        public final ByteString3 mo25314u(int i10, int i11) {
            int iM25297d = ByteString3.m25297d(i10, i11, size());
            return iM25297d == 0 ? ByteString3.f26202i : new e(this.f26213l, mo25321H() + i10, iM25297d);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3
        /* JADX INFO: renamed from: z */
        public final String mo25317z(Charset charset) {
            return new String(this.f26213l, mo25321H(), size(), charset);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$k */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class k implements f {
        public k() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString3.f
        /* JADX INFO: renamed from: a */
        public byte[] mo25320a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        public /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f26203j = Android.m25185c() ? new k(aVar) : new d(aVar);
        f26204k = new b();
    }

    /* JADX INFO: renamed from: C */
    public static ByteString3 m25293C(byte[] bArr) {
        return new j(bArr);
    }

    /* JADX INFO: renamed from: E */
    public static ByteString3 m25294E(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: c */
    public static void m25296c(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m25297d(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    /* JADX INFO: renamed from: e */
    public static ByteString3 m25298e(byte[] bArr) {
        return m25299g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static ByteString3 m25299g(byte[] bArr, int i10, int i11) {
        m25297d(i10, i10 + i11, bArr.length);
        return new j(f26203j.mo25320a(bArr, i10, i11));
    }

    /* JADX INFO: renamed from: h */
    public static ByteString3 m25300h(String str) {
        return new j(str.getBytes(Internal2.f26122b));
    }

    /* JADX INFO: renamed from: o */
    public static h m25301o(int i10) {
        return new h(i10, null);
    }

    /* JADX INFO: renamed from: x */
    public static int m25302x(byte b10) {
        return b10 & 255;
    }

    /* JADX INFO: renamed from: A */
    public final String m25303A() {
        return m25316y(Internal2.f26122b);
    }

    /* JADX INFO: renamed from: B */
    public final String m25304B() {
        if (size() <= 50) {
            return TextFormatEscaper.m25643a(this);
        }
        return TextFormatEscaper.m25643a(mo25314u(0, 47)) + "...";
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo25305F(ByteOutput byteOutput);

    /* JADX INFO: renamed from: b */
    public abstract byte mo25306b(int i10);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo25312r = this.f26205e;
        if (iMo25312r == 0) {
            int size = size();
            iMo25312r = mo25312r(size, 0, size);
            if (iMo25312r == 0) {
                iMo25312r = 1;
            }
            this.f26205e = iMo25312r;
        }
        return iMo25312r;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo25307j(byte[] bArr, int i10, int i11, int i12);

    /* JADX INFO: renamed from: k */
    public abstract byte mo25308k(int i10);

    /* JADX INFO: renamed from: l */
    public abstract boolean mo25309l();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: q */
    public abstract CodedInputStream mo25311q();

    /* JADX INFO: renamed from: r */
    public abstract int mo25312r(int i10, int i11, int i12);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public final int m25313t() {
        return this.f26205e;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m25304B());
    }

    /* JADX INFO: renamed from: u */
    public abstract ByteString3 mo25314u(int i10, int i11);

    /* JADX INFO: renamed from: w */
    public final byte[] m25315w() {
        int size = size();
        if (size == 0) {
            return Internal2.f26124d;
        }
        byte[] bArr = new byte[size];
        mo25307j(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: y */
    public final String m25316y(Charset charset) {
        return size() == 0 ? "" : mo25317z(charset);
    }

    /* JADX INFO: renamed from: z */
    public abstract String mo25317z(Charset charset);
}
