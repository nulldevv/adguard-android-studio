package p390k8;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: renamed from: k8.u, reason: use source file name */
/* JADX INFO: compiled from: RopeByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public class RopeByteString extends ByteString4 {

    /* JADX INFO: renamed from: o */
    public static final int[] f36649o;

    /* JADX INFO: renamed from: i */
    public final int f36650i;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f36651j;

    /* JADX INFO: renamed from: k */
    public final ByteString4 f36652k;

    /* JADX INFO: renamed from: l */
    public final int f36653l;

    /* JADX INFO: renamed from: m */
    public final int f36654m;

    /* JADX INFO: renamed from: n */
    public int f36655n;

    /* JADX INFO: renamed from: k8.u$b */
    /* JADX INFO: compiled from: RopeByteString.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Stack<ByteString4> f36656a;

        public b() {
            this.f36656a = new Stack<>();
        }

        /* JADX INFO: renamed from: b */
        public final ByteString4 m34129b(ByteString4 byteString4, ByteString4 byteString5) {
            m34130c(byteString4);
            m34130c(byteString5);
            ByteString4 byteString4Pop = this.f36656a.pop();
            while (!this.f36656a.isEmpty()) {
                byteString4Pop = new RopeByteString(this.f36656a.pop(), byteString4Pop);
            }
            return byteString4Pop;
        }

        /* JADX INFO: renamed from: c */
        public final void m34130c(ByteString4 byteString4) {
            if (byteString4.mo33886l()) {
                m34132e(byteString4);
                return;
            }
            if (byteString4 instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString4;
                m34130c(ropeByteString.f36651j);
                m34130c(ropeByteString.f36652k);
            } else {
                String strValueOf = String.valueOf(byteString4.getClass());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
                sb.append("Has a new type of ByteString been created? Found ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }

        /* JADX INFO: renamed from: d */
        public final int m34131d(int i10) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.f36649o, i10);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* JADX INFO: renamed from: e */
        public final void m34132e(ByteString4 byteString4) {
            int iM34131d = m34131d(byteString4.size());
            int i10 = RopeByteString.f36649o[iM34131d + 1];
            if (this.f36656a.isEmpty() || this.f36656a.peek().size() >= i10) {
                this.f36656a.push(byteString4);
                return;
            }
            int i11 = RopeByteString.f36649o[iM34131d];
            ByteString4 byteString4Pop = this.f36656a.pop();
            while (true) {
                if (this.f36656a.isEmpty() || this.f36656a.peek().size() >= i11) {
                    break;
                } else {
                    byteString4Pop = new RopeByteString(this.f36656a.pop(), byteString4Pop);
                }
            }
            RopeByteString ropeByteString = new RopeByteString(byteString4Pop, byteString4);
            while (!this.f36656a.isEmpty()) {
                if (this.f36656a.peek().size() >= RopeByteString.f36649o[m34131d(ropeByteString.size()) + 1]) {
                    break;
                } else {
                    ropeByteString = new RopeByteString(this.f36656a.pop(), ropeByteString);
                }
            }
            this.f36656a.push(ropeByteString);
        }
    }

    /* JADX INFO: renamed from: k8.u$c */
    /* JADX INFO: compiled from: RopeByteString.java */
    public static class c implements Iterator<LiteralByteString> {

        /* JADX INFO: renamed from: e */
        public final Stack<RopeByteString> f36657e;

        /* JADX INFO: renamed from: i */
        public LiteralByteString f36658i;

        /* JADX INFO: renamed from: a */
        public final LiteralByteString m34133a(ByteString4 byteString4) {
            while (byteString4 instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString4;
                this.f36657e.push(ropeByteString);
                byteString4 = ropeByteString.f36651j;
            }
            return (LiteralByteString) byteString4;
        }

        /* JADX INFO: renamed from: b */
        public final LiteralByteString m34134b() {
            while (!this.f36657e.isEmpty()) {
                LiteralByteString literalByteStringM34133a = m34133a(this.f36657e.pop().f36652k);
                if (!literalByteStringM34133a.isEmpty()) {
                    return literalByteStringM34133a;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public LiteralByteString next() {
            LiteralByteString literalByteString = this.f36658i;
            if (literalByteString == null) {
                throw new NoSuchElementException();
            }
            this.f36658i = m34134b();
            return literalByteString;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36658i != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public c(ByteString4 byteString4) {
            this.f36657e = new Stack<>();
            this.f36658i = m34133a(byteString4);
        }
    }

    /* JADX INFO: renamed from: k8.u$d */
    /* JADX INFO: compiled from: RopeByteString.java */
    public class d implements ByteString4.a {

        /* JADX INFO: renamed from: e */
        public final c f36659e;

        /* JADX INFO: renamed from: i */
        public ByteString4.a f36660i;

        /* JADX INFO: renamed from: j */
        public int f36661j;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36661j > 0;
        }

        @Override // p390k8.ByteString4.a
        public byte nextByte() {
            if (!this.f36660i.hasNext()) {
                this.f36660i = this.f36659e.next().iterator();
            }
            this.f36661j--;
            return this.f36660i.nextByte();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public d() {
            c cVar = new c(RopeByteString.this);
            this.f36659e = cVar;
            this.f36660i = cVar.next().iterator();
            this.f36661j = RopeByteString.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        int i11 = 1;
        while (i10 > 0) {
            arrayList.add(Integer.valueOf(i10));
            int i12 = i11 + i10;
            i11 = i10;
            i10 = i12;
        }
        arrayList.add(Integer.MAX_VALUE);
        f36649o = new int[arrayList.size()];
        int i13 = 0;
        while (true) {
            int[] iArr = f36649o;
            if (i13 >= iArr.length) {
                return;
            }
            iArr[i13] = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static ByteString4 m34125F(ByteString4 byteString4, ByteString4 byteString5) {
        RopeByteString ropeByteString = byteString4 instanceof RopeByteString ? (RopeByteString) byteString4 : null;
        if (byteString5.size() == 0) {
            return byteString4;
        }
        if (byteString4.size() != 0) {
            int size = byteString4.size() + byteString5.size();
            if (size < 128) {
                return m34126G(byteString4, byteString5);
            }
            if (ropeByteString != null && ropeByteString.f36652k.size() + byteString5.size() < 128) {
                byteString5 = new RopeByteString(ropeByteString.f36651j, m34126G(ropeByteString.f36652k, byteString5));
            } else {
                if (ropeByteString == null || ropeByteString.f36651j.mo33885k() <= ropeByteString.f36652k.mo33885k() || ropeByteString.mo33885k() <= byteString5.mo33885k()) {
                    return size >= f36649o[Math.max(byteString4.mo33885k(), byteString5.mo33885k()) + 1] ? new RopeByteString(byteString4, byteString5) : new b().m34129b(byteString4, byteString5);
                }
                byteString5 = new RopeByteString(ropeByteString.f36651j, new RopeByteString(ropeByteString.f36652k, byteString5));
            }
        }
        return byteString5;
    }

    /* JADX INFO: renamed from: G */
    public static LiteralByteString m34126G(ByteString4 byteString4, ByteString4 byteString5) {
        int size = byteString4.size();
        int size2 = byteString5.size();
        byte[] bArr = new byte[size + size2];
        byteString4.m33884h(bArr, 0, 0, size);
        byteString5.m33884h(bArr, 0, size, size2);
        return new LiteralByteString(bArr);
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: A */
    public void mo33882A(OutputStream outputStream, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.f36653l;
        if (i12 <= i13) {
            this.f36651j.mo33882A(outputStream, i10, i11);
        } else {
            if (i10 >= i13) {
                this.f36652k.mo33882A(outputStream, i10 - i13, i11);
                return;
            }
            int i14 = i13 - i10;
            this.f36651j.mo33882A(outputStream, i10, i14);
            this.f36652k.mo33882A(outputStream, 0, i11 - i14);
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m34127H(ByteString4 byteString4) {
        c cVar = new c(this);
        LiteralByteString next = cVar.next();
        c cVar2 = new c(byteString4);
        LiteralByteString next2 = cVar2.next();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int size = next.size() - i10;
            int size2 = next2.size() - i11;
            int iMin = Math.min(size, size2);
            if (!(i10 == 0 ? next.m34120C(next2, i11, iMin) : next2.m34120C(next, i10, iMin))) {
                return false;
            }
            i12 += iMin;
            int i13 = this.f36650i;
            if (i12 >= i13) {
                if (i12 == i13) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = cVar.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i11 = 0;
            } else {
                i11 += iMin;
            }
        }
    }

    public boolean equals(Object obj) {
        int iMo33891u;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString4)) {
            return false;
        }
        ByteString4 byteString4 = (ByteString4) obj;
        if (this.f36650i != byteString4.size()) {
            return false;
        }
        if (this.f36650i == 0) {
            return true;
        }
        if (this.f36655n == 0 || (iMo33891u = byteString4.mo33891u()) == 0 || this.f36655n == iMo33891u) {
            return m34127H(byteString4);
        }
        return false;
    }

    public int hashCode() {
        int iMo33889s = this.f36655n;
        if (iMo33889s == 0) {
            int i10 = this.f36650i;
            iMo33889s = mo33889s(i10, 0, i10);
            if (iMo33889s == 0) {
                iMo33889s = 1;
            }
            this.f36655n = iMo33889s;
        }
        return iMo33889s;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: j */
    public void mo33873j(byte[] bArr, int i10, int i11, int i12) {
        int i13 = i10 + i12;
        int i14 = this.f36653l;
        if (i13 <= i14) {
            this.f36651j.mo33873j(bArr, i10, i11, i12);
        } else {
            if (i10 >= i14) {
                this.f36652k.mo33873j(bArr, i10 - i14, i11, i12);
                return;
            }
            int i15 = i14 - i10;
            this.f36651j.mo33873j(bArr, i10, i11, i15);
            this.f36652k.mo33873j(bArr, 0, i11 + i15, i12 - i15);
        }
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: k */
    public int mo33885k() {
        return this.f36654m;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: l */
    public boolean mo33886l() {
        return this.f36650i >= f36649o[this.f36654m];
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: m */
    public boolean mo33887m() {
        int iMo33890t = this.f36651j.mo33890t(0, 0, this.f36653l);
        ByteString4 byteString4 = this.f36652k;
        return byteString4.mo33890t(iMo33890t, 0, byteString4.size()) == 0;
    }

    @Override // p390k8.ByteString4, java.lang.Iterable
    /* JADX INFO: renamed from: o */
    public ByteString4.a iterator() {
        return new d();
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: q */
    public CodedInputStream2 mo33888q() {
        return CodedInputStream2.m33904g(new e());
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: s */
    public int mo33889s(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f36653l;
        if (i13 <= i14) {
            return this.f36651j.mo33889s(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f36652k.mo33889s(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f36652k.mo33889s(this.f36651j.mo33889s(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p390k8.ByteString4
    public int size() {
        return this.f36650i;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: t */
    public int mo33890t(int i10, int i11, int i12) {
        int i13 = i11 + i12;
        int i14 = this.f36653l;
        if (i13 <= i14) {
            return this.f36651j.mo33890t(i10, i11, i12);
        }
        if (i11 >= i14) {
            return this.f36652k.mo33890t(i10, i11 - i14, i12);
        }
        int i15 = i14 - i11;
        return this.f36652k.mo33890t(this.f36651j.mo33890t(i10, i11, i15), 0, i12 - i15);
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: u */
    public int mo33891u() {
        return this.f36655n;
    }

    @Override // p390k8.ByteString4
    /* JADX INFO: renamed from: x */
    public String mo33893x(String str) {
        return new String(m33892w(), str);
    }

    public RopeByteString(ByteString4 byteString4, ByteString4 byteString5) {
        this.f36655n = 0;
        this.f36651j = byteString4;
        this.f36652k = byteString5;
        int size = byteString4.size();
        this.f36653l = size;
        this.f36650i = size + byteString5.size();
        this.f36654m = Math.max(byteString4.mo33885k(), byteString5.mo33885k()) + 1;
    }

    /* JADX INFO: renamed from: k8.u$e */
    /* JADX INFO: compiled from: RopeByteString.java */
    public class e extends InputStream {

        /* JADX INFO: renamed from: e */
        public c f36663e;

        /* JADX INFO: renamed from: i */
        public LiteralByteString f36664i;

        /* JADX INFO: renamed from: j */
        public int f36665j;

        /* JADX INFO: renamed from: k */
        public int f36666k;

        /* JADX INFO: renamed from: l */
        public int f36667l;

        /* JADX INFO: renamed from: m */
        public int f36668m;

        public e() {
            m34138i();
        }

        @Override // java.io.InputStream
        public int available() {
            return RopeByteString.this.size() - (this.f36667l + this.f36666k);
        }

        /* JADX INFO: renamed from: f */
        public final void m34137f() {
            if (this.f36664i != null) {
                int i10 = this.f36666k;
                int i11 = this.f36665j;
                if (i10 == i11) {
                    this.f36667l += i11;
                    this.f36666k = 0;
                    if (!this.f36663e.hasNext()) {
                        this.f36664i = null;
                        this.f36665j = 0;
                    } else {
                        LiteralByteString next = this.f36663e.next();
                        this.f36664i = next;
                        this.f36665j = next.size();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m34138i() {
            c cVar = new c(RopeByteString.this);
            this.f36663e = cVar;
            LiteralByteString next = cVar.next();
            this.f36664i = next;
            this.f36665j = next.size();
            this.f36666k = 0;
            this.f36667l = 0;
        }

        @Override // java.io.InputStream
        public void mark(int i10) {
            this.f36668m = this.f36667l + this.f36666k;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        /* JADX INFO: renamed from: n */
        public final int m34139n(byte[] bArr, int i10, int i11) {
            int i12 = i11;
            while (i12 > 0) {
                m34137f();
                if (this.f36664i == null) {
                    if (i12 != i11) {
                        break;
                    }
                    return -1;
                }
                int iMin = Math.min(this.f36665j - this.f36666k, i12);
                if (bArr != null) {
                    this.f36664i.m33884h(bArr, this.f36666k, i10, iMin);
                    i10 += iMin;
                }
                this.f36666k += iMin;
                i12 -= iMin;
            }
            return i11 - i12;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
                throw new IndexOutOfBoundsException();
            }
            return m34139n(bArr, i10, i11);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m34138i();
            m34139n(null, 0, this.f36668m);
        }

        @Override // java.io.InputStream
        public long skip(long j10) {
            if (j10 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j10 > 2147483647L) {
                j10 = 2147483647L;
            }
            return m34139n(null, 0, (int) j10);
        }

        @Override // java.io.InputStream
        public int read() {
            m34137f();
            LiteralByteString literalByteString = this.f36664i;
            if (literalByteString == null) {
                return -1;
            }
            int i10 = this.f36666k;
            this.f36666k = i10 + 1;
            return literalByteString.mo33871B(i10) & 255;
        }
    }
}
