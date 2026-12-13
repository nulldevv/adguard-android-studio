package p488x8;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p508z8.base16;

/* JADX INFO: renamed from: x8.e, reason: use source file name */
/* JADX INFO: compiled from: APLRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class APLRecord2 extends Record {

    /* JADX INFO: renamed from: m */
    public List f21579m;

    /* JADX INFO: renamed from: x8.e$a */
    /* JADX INFO: compiled from: APLRecord.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f21580a;

        /* JADX INFO: renamed from: b */
        public final boolean f21581b;

        /* JADX INFO: renamed from: c */
        public final int f21582c;

        /* JADX INFO: renamed from: d */
        public final Object f21583d;

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f21580a == aVar.f21580a && this.f21581b == aVar.f21581b && this.f21582c == aVar.f21582c && this.f21583d.equals(aVar.f21583d);
        }

        public int hashCode() {
            return this.f21583d.hashCode() + this.f21582c + (this.f21581b ? 1 : 0);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            if (this.f21581b) {
                stringBuffer.append("!");
            }
            stringBuffer.append(this.f21580a);
            stringBuffer.append(":");
            int i9 = this.f21580a;
            if (i9 == 1 || i9 == 2) {
                stringBuffer.append(((InetAddress) this.f21583d).getHostAddress());
            } else {
                stringBuffer.append(base16.m26408a((byte[]) this.f21583d));
            }
            stringBuffer.append("/");
            stringBuffer.append(this.f21582c);
            return stringBuffer.toString();
        }

        public a(int i9, boolean z9, Object obj, int i10) {
            this.f21580a = i9;
            this.f21581b = z9;
            this.f21583d = obj;
            this.f21582c = i10;
            if (!APLRecord2.m25930L(i9, i10)) {
                throw new IllegalArgumentException("invalid prefix length");
            }
        }

        public a(boolean z9, InetAddress inetAddress, int i9) {
            this(Address.m25935b(inetAddress), z9, inetAddress, i9);
        }
    }

    /* JADX INFO: renamed from: J */
    public static int m25928J(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (bArr[length] != 0) {
                return length + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: K */
    public static byte[] m25929K(byte[] bArr, int i9) throws WireParseException {
        if (bArr.length > i9) {
            throw new WireParseException("invalid address length");
        }
        if (bArr.length == i9) {
            return bArr;
        }
        byte[] bArr2 = new byte[i9];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m25930L(int i9, int i10) {
        if (i10 < 0 || i10 >= 256) {
            return false;
        }
        return (i9 != 1 || i10 <= 32) && (i9 != 2 || i10 <= 128);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        byte[] address;
        int iM25928J;
        for (a aVar : this.f21579m) {
            int i9 = aVar.f21580a;
            if (i9 == 1 || i9 == 2) {
                address = ((InetAddress) aVar.f21583d).getAddress();
                iM25928J = m25928J(address);
            } else {
                address = (byte[]) aVar.f21583d;
                iM25928J = address.length;
            }
            int i10 = aVar.f21581b ? iM25928J | 128 : iM25928J;
            dNSOutput.m26058i(aVar.f21580a);
            dNSOutput.m26061l(aVar.f21582c);
            dNSOutput.m26061l(i10);
            dNSOutput.m26056g(address, 0, iM25928J);
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new APLRecord2();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21579m = new ArrayList(1);
        while (dNSInput.m26034k() != 0) {
            int iM26031h = dNSInput.m26031h();
            int iM26033j = dNSInput.m26033j();
            int iM26033j2 = dNSInput.m26033j();
            boolean z9 = (iM26033j2 & 128) != 0;
            byte[] bArrM26029f = dNSInput.m26029f(iM26033j2 & (-129));
            if (!m25930L(iM26031h, iM26033j)) {
                throw new WireParseException("invalid prefix length");
            }
            this.f21579m.add((iM26031h == 1 || iM26031h == 2) ? new a(z9, InetAddress.getByAddress(m25929K(bArrM26029f, Address.m25934a(iM26031h))), iM26033j) : new a(iM26031h, z9, bArrM26029f, iM26033j));
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f21579m.iterator();
        while (it.hasNext()) {
            stringBuffer.append((a) it.next());
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }
}
