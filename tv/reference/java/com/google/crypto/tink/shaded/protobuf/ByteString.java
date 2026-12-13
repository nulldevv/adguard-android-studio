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
/* JADX INFO: loaded from: classes2.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: i */
    public static final ByteString f11815i = new j(Internal2.f11737d);

    /* JADX INFO: renamed from: j */
    public static final f f11816j;

    /* JADX INFO: renamed from: k */
    public static final Comparator<ByteString> f11817k;

    /* JADX INFO: renamed from: e */
    public int f11818e = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$a */
    /* JADX INFO: compiled from: ByteString.java */
    public class a extends c {

        /* JADX INFO: renamed from: e */
        public int f11819e = 0;

        /* JADX INFO: renamed from: i */
        public final int f11820i;

        public a() {
            this.f11820i = ByteString.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11819e < this.f11820i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.g
        public byte nextByte() {
            int i9 = this.f11819e;
            if (i9 >= this.f11820i) {
                throw new NoSuchElementException();
            }
            this.f11819e = i9 + 1;
            return ByteString.this.mo13329k(i9);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$b */
    /* JADX INFO: compiled from: ByteString.java */
    public class b implements Comparator<ByteString> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ByteString byteString, ByteString byteString2) {
            g it = byteString.iterator();
            g it2 = byteString2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(ByteString.m13323x(it.nextByte())).compareTo(Integer.valueOf(ByteString.m13323x(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(byteString.size()).compareTo(Integer.valueOf(byteString2.size()));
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

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.f
        /* JADX INFO: renamed from: a */
        public byte[] mo13341a(byte[] bArr, int i9, int i10) {
            return Arrays.copyOfRange(bArr, i9, i10 + i9);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$e */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class e extends j {

        /* JADX INFO: renamed from: m */
        public final int f11822m;

        /* JADX INFO: renamed from: n */
        public final int f11823n;

        public e(byte[] bArr, int i9, int i10) {
            super(bArr);
            ByteString.m13318d(i9, i9 + i10, bArr.length);
            this.f11822m = i9;
            this.f11823n = i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.j
        /* JADX INFO: renamed from: H */
        public int mo13342H() {
            return this.f11822m;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.j, com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: b */
        public byte mo13327b(int i9) {
            ByteString.m13317c(i9, size());
            return this.f11826l[this.f11822m + i9];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.j, com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: j */
        public void mo13328j(byte[] bArr, int i9, int i10, int i11) {
            System.arraycopy(this.f11826l, mo13342H() + i9, bArr, i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.j, com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: k */
        public byte mo13329k(int i9) {
            return this.f11826l[this.f11822m + i9];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.j, com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.f11823n;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$f */
    /* JADX INFO: compiled from: ByteString.java */
    public interface f {
        /* JADX INFO: renamed from: a */
        byte[] mo13341a(byte[] bArr, int i9, int i10);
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
        public final CodedOutputStream f11824a;

        /* JADX INFO: renamed from: b */
        public final byte[] f11825b;

        public /* synthetic */ h(int i9, a aVar) {
            this(i9);
        }

        /* JADX INFO: renamed from: a */
        public ByteString m13343a() {
            this.f11824a.m13549c();
            return new j(this.f11825b);
        }

        /* JADX INFO: renamed from: b */
        public CodedOutputStream m13344b() {
            return this.f11824a;
        }

        public h(int i9) {
            byte[] bArr = new byte[i9];
            this.f11825b = bArr;
            this.f11824a = CodedOutputStream.m13506c0(bArr);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$i */
    /* JADX INFO: compiled from: ByteString.java */
    public static abstract class i extends ByteString {
        @Override // com.google.crypto.tink.shaded.protobuf.ByteString, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$j */
    /* JADX INFO: compiled from: ByteString.java */
    public static class j extends i {

        /* JADX INFO: renamed from: l */
        public final byte[] f11826l;

        public j(byte[] bArr) {
            bArr.getClass();
            this.f11826l = bArr;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: F */
        public final void mo13326F(ByteOutput byteOutput) {
            byteOutput.mo13272a(this.f11826l, mo13342H(), size());
        }

        /* JADX INFO: renamed from: G */
        public final boolean m13345G(ByteString byteString, int i9, int i10) {
            if (i10 > byteString.size()) {
                throw new IllegalArgumentException("Length too large: " + i10 + size());
            }
            int i11 = i9 + i10;
            if (i11 > byteString.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i9 + ", " + i10 + ", " + byteString.size());
            }
            if (!(byteString instanceof j)) {
                return byteString.mo13335v(i9, i11).equals(mo13335v(0, i10));
            }
            j jVar = (j) byteString;
            byte[] bArr = this.f11826l;
            byte[] bArr2 = jVar.f11826l;
            int iMo13342H = mo13342H() + i10;
            int iMo13342H2 = mo13342H();
            int iMo13342H3 = jVar.mo13342H() + i9;
            while (iMo13342H2 < iMo13342H) {
                if (bArr[iMo13342H2] != bArr2[iMo13342H3]) {
                    return false;
                }
                iMo13342H2++;
                iMo13342H3++;
            }
            return true;
        }

        /* JADX INFO: renamed from: H */
        public int mo13342H() {
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: b */
        public byte mo13327b(int i9) {
            return this.f11826l[i9];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof j)) {
                return obj.equals(this);
            }
            j jVar = (j) obj;
            int iM13334t = m13334t();
            int iM13334t2 = jVar.m13334t();
            if (iM13334t == 0 || iM13334t2 == 0 || iM13334t == iM13334t2) {
                return m13345G(jVar, 0, size());
            }
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: j */
        public void mo13328j(byte[] bArr, int i9, int i10, int i11) {
            System.arraycopy(this.f11826l, i9, bArr, i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: k */
        public byte mo13329k(int i9) {
            return this.f11826l[i9];
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: l */
        public final boolean mo13330l() {
            int iMo13342H = mo13342H();
            return Utf82.m13827n(this.f11826l, iMo13342H, size() + iMo13342H);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: r */
        public final CodedInputStream mo13332r() {
            return CodedInputStream.m13352j(this.f11826l, mo13342H(), size(), true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: s */
        public final int mo13333s(int i9, int i10, int i11) {
            return Internal2.m12983i(i9, this.f11826l, mo13342H() + i10, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        public int size() {
            return this.f11826l.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: v */
        public final ByteString mo13335v(int i9, int i10) {
            int iM13318d = ByteString.m13318d(i9, i10, size());
            return iM13318d == 0 ? ByteString.f11815i : new e(this.f11826l, mo13342H() + i9, iM13318d);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString
        /* JADX INFO: renamed from: z */
        public final String mo13338z(Charset charset) {
            return new String(this.f11826l, mo13342H(), size(), charset);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.h$k */
    /* JADX INFO: compiled from: ByteString.java */
    public static final class k implements f {
        public k() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ByteString.f
        /* JADX INFO: renamed from: a */
        public byte[] mo13341a(byte[] bArr, int i9, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, i9, bArr2, 0, i10);
            return bArr2;
        }

        public /* synthetic */ k(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f11816j = Android.m13206c() ? new k(aVar) : new d(aVar);
        f11817k = new b();
    }

    /* JADX INFO: renamed from: D */
    public static ByteString m13314D(byte[] bArr) {
        return new j(bArr);
    }

    /* JADX INFO: renamed from: E */
    public static ByteString m13315E(byte[] bArr, int i9, int i10) {
        return new e(bArr, i9, i10);
    }

    /* JADX INFO: renamed from: c */
    public static void m13317c(int i9, int i10) {
        if (((i10 - (i9 + 1)) | i9) < 0) {
            if (i9 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i9);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i9 + ", " + i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m13318d(int i9, int i10, int i11) {
        int i12 = i10 - i9;
        if ((i9 | i10 | i12 | (i11 - i10)) >= 0) {
            return i12;
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i9 + " < 0");
        }
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i9 + ", " + i10);
        }
        throw new IndexOutOfBoundsException("End index: " + i10 + " >= " + i11);
    }

    /* JADX INFO: renamed from: e */
    public static ByteString m13319e(byte[] bArr) {
        return m13320g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public static ByteString m13320g(byte[] bArr, int i9, int i10) {
        m13318d(i9, i9 + i10, bArr.length);
        return new j(f11816j.mo13341a(bArr, i9, i10));
    }

    /* JADX INFO: renamed from: h */
    public static ByteString m13321h(String str) {
        return new j(str.getBytes(Internal2.f11735b));
    }

    /* JADX INFO: renamed from: q */
    public static h m13322q(int i9) {
        return new h(i9, null);
    }

    /* JADX INFO: renamed from: x */
    public static int m13323x(byte b9) {
        return b9 & 255;
    }

    /* JADX INFO: renamed from: A */
    public final String m13324A() {
        return m13337y(Internal2.f11735b);
    }

    /* JADX INFO: renamed from: C */
    public final String m13325C() {
        if (size() <= 50) {
            return TextFormatEscaper.m13664a(this);
        }
        return TextFormatEscaper.m13664a(mo13335v(0, 47)) + "...";
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo13326F(ByteOutput byteOutput);

    /* JADX INFO: renamed from: b */
    public abstract byte mo13327b(int i9);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo13333s = this.f11818e;
        if (iMo13333s == 0) {
            int size = size();
            iMo13333s = mo13333s(size, 0, size);
            if (iMo13333s == 0) {
                iMo13333s = 1;
            }
            this.f11818e = iMo13333s;
        }
        return iMo13333s;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo13328j(byte[] bArr, int i9, int i10, int i11);

    /* JADX INFO: renamed from: k */
    public abstract byte mo13329k(int i9);

    /* JADX INFO: renamed from: l */
    public abstract boolean mo13330l();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public g iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: r */
    public abstract CodedInputStream mo13332r();

    /* JADX INFO: renamed from: s */
    public abstract int mo13333s(int i9, int i10, int i11);

    public abstract int size();

    /* JADX INFO: renamed from: t */
    public final int m13334t() {
        return this.f11818e;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m13325C());
    }

    /* JADX INFO: renamed from: v */
    public abstract ByteString mo13335v(int i9, int i10);

    /* JADX INFO: renamed from: w */
    public final byte[] m13336w() {
        int size = size();
        if (size == 0) {
            return Internal2.f11737d;
        }
        byte[] bArr = new byte[size];
        mo13328j(bArr, 0, 0, size);
        return bArr;
    }

    /* JADX INFO: renamed from: y */
    public final String m13337y(Charset charset) {
        return size() == 0 ? "" : mo13338z(charset);
    }

    /* JADX INFO: renamed from: z */
    public abstract String mo13338z(Charset charset);
}
