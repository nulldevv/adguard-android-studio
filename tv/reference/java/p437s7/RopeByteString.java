package p437s7;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

/* JADX INFO: renamed from: s7.u, reason: use source file name */
/* JADX INFO: compiled from: RopeByteString.java */
/* JADX INFO: loaded from: classes3.dex */
public class RopeByteString extends ByteString4 {

    /* JADX INFO: renamed from: o */
    public static final int[] f20328o;

    /* JADX INFO: renamed from: i */
    public final int f20329i;

    /* JADX INFO: renamed from: j */
    public final ByteString4 f20330j;

    /* JADX INFO: renamed from: k */
    public final ByteString4 f20331k;

    /* JADX INFO: renamed from: l */
    public final int f20332l;

    /* JADX INFO: renamed from: m */
    public final int f20333m;

    /* JADX INFO: renamed from: n */
    public int f20334n;

    /* JADX INFO: renamed from: s7.u$b */
    /* JADX INFO: compiled from: RopeByteString.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final Stack<ByteString4> f20335a;

        public b() {
            this.f20335a = new Stack<>();
        }

        /* JADX INFO: renamed from: b */
        public final ByteString4 m24189b(ByteString4 byteString4, ByteString4 byteString5) {
            m24190c(byteString4);
            m24190c(byteString5);
            ByteString4 byteString4Pop = this.f20335a.pop();
            while (!this.f20335a.isEmpty()) {
                byteString4Pop = new RopeByteString(this.f20335a.pop(), byteString4Pop);
            }
            return byteString4Pop;
        }

        /* JADX INFO: renamed from: c */
        public final void m24190c(ByteString4 byteString4) {
            if (byteString4.mo23946l()) {
                m24192e(byteString4);
                return;
            }
            if (byteString4 instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString4;
                m24190c(ropeByteString.f20330j);
                m24190c(ropeByteString.f20331k);
            } else {
                String strValueOf = String.valueOf(byteString4.getClass());
                StringBuilder sb = new StringBuilder(strValueOf.length() + 49);
                sb.append("Has a new type of ByteString been created? Found ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }

        /* JADX INFO: renamed from: d */
        public final int m24191d(int i9) {
            int iBinarySearch = Arrays.binarySearch(RopeByteString.f20328o, i9);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        /* JADX INFO: renamed from: e */
        public final void m24192e(ByteString4 byteString4) {
            int iM24191d = m24191d(byteString4.size());
            int i9 = RopeByteString.f20328o[iM24191d + 1];
            if (this.f20335a.isEmpty() || this.f20335a.peek().size() >= i9) {
                this.f20335a.push(byteString4);
                return;
            }
            int i10 = RopeByteString.f20328o[iM24191d];
            ByteString4 byteString4Pop = this.f20335a.pop();
            while (true) {
                if (this.f20335a.isEmpty() || this.f20335a.peek().size() >= i10) {
                    break;
                } else {
                    byteString4Pop = new RopeByteString(this.f20335a.pop(), byteString4Pop);
                }
            }
            RopeByteString ropeByteString = new RopeByteString(byteString4Pop, byteString4);
            while (!this.f20335a.isEmpty()) {
                if (this.f20335a.peek().size() >= RopeByteString.f20328o[m24191d(ropeByteString.size()) + 1]) {
                    break;
                } else {
                    ropeByteString = new RopeByteString(this.f20335a.pop(), ropeByteString);
                }
            }
            this.f20335a.push(ropeByteString);
        }
    }

    /* JADX INFO: renamed from: s7.u$c */
    /* JADX INFO: compiled from: RopeByteString.java */
    public static class c implements Iterator<LiteralByteString> {

        /* JADX INFO: renamed from: e */
        public final Stack<RopeByteString> f20336e;

        /* JADX INFO: renamed from: i */
        public LiteralByteString f20337i;

        /* JADX INFO: renamed from: a */
        public final LiteralByteString m24193a(ByteString4 byteString4) {
            while (byteString4 instanceof RopeByteString) {
                RopeByteString ropeByteString = (RopeByteString) byteString4;
                this.f20336e.push(ropeByteString);
                byteString4 = ropeByteString.f20330j;
            }
            return (LiteralByteString) byteString4;
        }

        /* JADX INFO: renamed from: b */
        public final LiteralByteString m24194b() {
            while (!this.f20336e.isEmpty()) {
                LiteralByteString literalByteStringM24193a = m24193a(this.f20336e.pop().f20331k);
                if (!literalByteStringM24193a.isEmpty()) {
                    return literalByteStringM24193a;
                }
            }
            return null;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public LiteralByteString next() {
            LiteralByteString literalByteString = this.f20337i;
            if (literalByteString == null) {
                throw new NoSuchElementException();
            }
            this.f20337i = m24194b();
            return literalByteString;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20337i != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public c(ByteString4 byteString4) {
            this.f20336e = new Stack<>();
            this.f20337i = m24193a(byteString4);
        }
    }

    /* JADX INFO: renamed from: s7.u$d */
    /* JADX INFO: compiled from: RopeByteString.java */
    public class d implements ByteString4.a {

        /* JADX INFO: renamed from: e */
        public final c f20338e;

        /* JADX INFO: renamed from: i */
        public ByteString4.a f20339i;

        /* JADX INFO: renamed from: j */
        public int f20340j;

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20340j > 0;
        }

        @Override // p437s7.ByteString4.a
        public byte nextByte() {
            if (!this.f20339i.hasNext()) {
                this.f20339i = this.f20338e.next().iterator();
            }
            this.f20340j--;
            return this.f20339i.nextByte();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        public d() {
            c cVar = new c(RopeByteString.this);
            this.f20338e = cVar;
            this.f20339i = cVar.next().iterator();
            this.f20340j = RopeByteString.this.size();
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        int i9 = 1;
        int i10 = 1;
        while (i9 > 0) {
            arrayList.add(Integer.valueOf(i9));
            int i11 = i10 + i9;
            i10 = i9;
            i9 = i11;
        }
        arrayList.add(Integer.MAX_VALUE);
        f20328o = new int[arrayList.size()];
        int i12 = 0;
        while (true) {
            int[] iArr = f20328o;
            if (i12 >= iArr.length) {
                return;
            }
            iArr[i12] = ((Integer) arrayList.get(i12)).intValue();
            i12++;
        }
    }

    /* JADX INFO: renamed from: F */
    public static ByteString4 m24185F(ByteString4 byteString4, ByteString4 byteString5) {
        RopeByteString ropeByteString = byteString4 instanceof RopeByteString ? (RopeByteString) byteString4 : null;
        if (byteString5.size() == 0) {
            return byteString4;
        }
        if (byteString4.size() != 0) {
            int size = byteString4.size() + byteString5.size();
            if (size < 128) {
                return m24186G(byteString4, byteString5);
            }
            if (ropeByteString != null && ropeByteString.f20331k.size() + byteString5.size() < 128) {
                byteString5 = new RopeByteString(ropeByteString.f20330j, m24186G(ropeByteString.f20331k, byteString5));
            } else {
                if (ropeByteString == null || ropeByteString.f20330j.mo23945k() <= ropeByteString.f20331k.mo23945k() || ropeByteString.mo23945k() <= byteString5.mo23945k()) {
                    return size >= f20328o[Math.max(byteString4.mo23945k(), byteString5.mo23945k()) + 1] ? new RopeByteString(byteString4, byteString5) : new b().m24189b(byteString4, byteString5);
                }
                byteString5 = new RopeByteString(ropeByteString.f20330j, new RopeByteString(ropeByteString.f20331k, byteString5));
            }
        }
        return byteString5;
    }

    /* JADX INFO: renamed from: G */
    public static LiteralByteString m24186G(ByteString4 byteString4, ByteString4 byteString5) {
        int size = byteString4.size();
        int size2 = byteString5.size();
        byte[] bArr = new byte[size + size2];
        byteString4.m23944h(bArr, 0, 0, size);
        byteString5.m23944h(bArr, 0, size, size2);
        return new LiteralByteString(bArr);
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: A */
    public void mo23942A(OutputStream outputStream, int i9, int i10) {
        int i11 = i9 + i10;
        int i12 = this.f20332l;
        if (i11 <= i12) {
            this.f20330j.mo23942A(outputStream, i9, i10);
        } else {
            if (i9 >= i12) {
                this.f20331k.mo23942A(outputStream, i9 - i12, i10);
                return;
            }
            int i13 = i12 - i9;
            this.f20330j.mo23942A(outputStream, i9, i13);
            this.f20331k.mo23942A(outputStream, 0, i10 - i13);
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m24187H(ByteString4 byteString4) {
        c cVar = new c(this);
        LiteralByteString next = cVar.next();
        c cVar2 = new c(byteString4);
        LiteralByteString next2 = cVar2.next();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int size = next.size() - i9;
            int size2 = next2.size() - i10;
            int iMin = Math.min(size, size2);
            if (!(i9 == 0 ? next.m24180D(next2, i10, iMin) : next2.m24180D(next, i9, iMin))) {
                return false;
            }
            i11 += iMin;
            int i12 = this.f20329i;
            if (i11 >= i12) {
                if (i11 == i12) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = cVar.next();
                i9 = 0;
            } else {
                i9 += iMin;
            }
            if (iMin == size2) {
                next2 = cVar2.next();
                i10 = 0;
            } else {
                i10 += iMin;
            }
        }
    }

    public boolean equals(Object obj) {
        int iMo23951v;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ByteString4)) {
            return false;
        }
        ByteString4 byteString4 = (ByteString4) obj;
        if (this.f20329i != byteString4.size()) {
            return false;
        }
        if (this.f20329i == 0) {
            return true;
        }
        if (this.f20334n == 0 || (iMo23951v = byteString4.mo23951v()) == 0 || this.f20334n == iMo23951v) {
            return m24187H(byteString4);
        }
        return false;
    }

    public int hashCode() {
        int iMo23949s = this.f20334n;
        if (iMo23949s == 0) {
            int i9 = this.f20329i;
            iMo23949s = mo23949s(i9, 0, i9);
            if (iMo23949s == 0) {
                iMo23949s = 1;
            }
            this.f20334n = iMo23949s;
        }
        return iMo23949s;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: j */
    public void mo23933j(byte[] bArr, int i9, int i10, int i11) {
        int i12 = i9 + i11;
        int i13 = this.f20332l;
        if (i12 <= i13) {
            this.f20330j.mo23933j(bArr, i9, i10, i11);
        } else {
            if (i9 >= i13) {
                this.f20331k.mo23933j(bArr, i9 - i13, i10, i11);
                return;
            }
            int i14 = i13 - i9;
            this.f20330j.mo23933j(bArr, i9, i10, i14);
            this.f20331k.mo23933j(bArr, 0, i10 + i14, i11 - i14);
        }
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: k */
    public int mo23945k() {
        return this.f20333m;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: l */
    public boolean mo23946l() {
        return this.f20329i >= f20328o[this.f20333m];
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: n */
    public boolean mo23947n() {
        int iMo23950t = this.f20330j.mo23950t(0, 0, this.f20332l);
        ByteString4 byteString4 = this.f20331k;
        return byteString4.mo23950t(iMo23950t, 0, byteString4.size()) == 0;
    }

    @Override // p437s7.ByteString4, java.lang.Iterable
    /* JADX INFO: renamed from: p */
    public ByteString4.a iterator() {
        return new d();
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: q */
    public CodedInputStream2 mo23948q() {
        return CodedInputStream2.m23964g(new e());
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: s */
    public int mo23949s(int i9, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.f20332l;
        if (i12 <= i13) {
            return this.f20330j.mo23949s(i9, i10, i11);
        }
        if (i10 >= i13) {
            return this.f20331k.mo23949s(i9, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return this.f20331k.mo23949s(this.f20330j.mo23949s(i9, i10, i14), 0, i11 - i14);
    }

    @Override // p437s7.ByteString4
    public int size() {
        return this.f20329i;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: t */
    public int mo23950t(int i9, int i10, int i11) {
        int i12 = i10 + i11;
        int i13 = this.f20332l;
        if (i12 <= i13) {
            return this.f20330j.mo23950t(i9, i10, i11);
        }
        if (i10 >= i13) {
            return this.f20331k.mo23950t(i9, i10 - i13, i11);
        }
        int i14 = i13 - i10;
        return this.f20331k.mo23950t(this.f20330j.mo23950t(i9, i10, i14), 0, i11 - i14);
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: v */
    public int mo23951v() {
        return this.f20334n;
    }

    @Override // p437s7.ByteString4
    /* JADX INFO: renamed from: x */
    public String mo23953x(String str) {
        return new String(m23952w(), str);
    }

    public RopeByteString(ByteString4 byteString4, ByteString4 byteString5) {
        this.f20334n = 0;
        this.f20330j = byteString4;
        this.f20331k = byteString5;
        int size = byteString4.size();
        this.f20332l = size;
        this.f20329i = size + byteString5.size();
        this.f20333m = Math.max(byteString4.mo23945k(), byteString5.mo23945k()) + 1;
    }

    /* JADX INFO: renamed from: s7.u$e */
    /* JADX INFO: compiled from: RopeByteString.java */
    public class e extends InputStream {

        /* JADX INFO: renamed from: e */
        public c f20342e;

        /* JADX INFO: renamed from: i */
        public LiteralByteString f20343i;

        /* JADX INFO: renamed from: j */
        public int f20344j;

        /* JADX INFO: renamed from: k */
        public int f20345k;

        /* JADX INFO: renamed from: l */
        public int f20346l;

        /* JADX INFO: renamed from: m */
        public int f20347m;

        public e() {
            m24198i();
        }

        @Override // java.io.InputStream
        public int available() {
            return RopeByteString.this.size() - (this.f20346l + this.f20345k);
        }

        /* JADX INFO: renamed from: f */
        public final void m24197f() {
            if (this.f20343i != null) {
                int i9 = this.f20345k;
                int i10 = this.f20344j;
                if (i9 == i10) {
                    this.f20346l += i10;
                    this.f20345k = 0;
                    if (!this.f20342e.hasNext()) {
                        this.f20343i = null;
                        this.f20344j = 0;
                    } else {
                        LiteralByteString next = this.f20342e.next();
                        this.f20343i = next;
                        this.f20344j = next.size();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m24198i() {
            c cVar = new c(RopeByteString.this);
            this.f20342e = cVar;
            LiteralByteString next = cVar.next();
            this.f20343i = next;
            this.f20344j = next.size();
            this.f20345k = 0;
            this.f20346l = 0;
        }

        /* JADX INFO: renamed from: m */
        public final int m24199m(byte[] bArr, int i9, int i10) {
            int i11 = i10;
            while (i11 > 0) {
                m24197f();
                if (this.f20343i == null) {
                    if (i11 != i10) {
                        break;
                    }
                    return -1;
                }
                int iMin = Math.min(this.f20344j - this.f20345k, i11);
                if (bArr != null) {
                    this.f20343i.m23944h(bArr, this.f20345k, i9, iMin);
                    i9 += iMin;
                }
                this.f20345k += iMin;
                i11 -= iMin;
            }
            return i10 - i11;
        }

        @Override // java.io.InputStream
        public void mark(int i9) {
            this.f20347m = this.f20346l + this.f20345k;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i9, int i10) {
            bArr.getClass();
            if (i9 < 0 || i10 < 0 || i10 > bArr.length - i9) {
                throw new IndexOutOfBoundsException();
            }
            return m24199m(bArr, i9, i10);
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            m24198i();
            m24199m(null, 0, this.f20347m);
        }

        @Override // java.io.InputStream
        public long skip(long j9) {
            if (j9 < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (j9 > 2147483647L) {
                j9 = 2147483647L;
            }
            return m24199m(null, 0, (int) j9);
        }

        @Override // java.io.InputStream
        public int read() {
            m24197f();
            LiteralByteString literalByteString = this.f20343i;
            if (literalByteString == null) {
                return -1;
            }
            int i9 = this.f20345k;
            this.f20345k = i9 + 1;
            return literalByteString.mo23931C(i9) & 255;
        }
    }
}
