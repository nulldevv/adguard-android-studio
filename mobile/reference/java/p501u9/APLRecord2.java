package p501u9;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p523w9.base16;

/* JADX INFO: renamed from: u9.e, reason: use source file name */
/* JADX INFO: compiled from: APLRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class APLRecord2 extends Record {

    /* JADX INFO: renamed from: m */
    public List f40487m;

    /* JADX INFO: renamed from: u9.e$a */
    /* JADX INFO: compiled from: APLRecord.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final int f40488a;

        /* JADX INFO: renamed from: b */
        public final boolean f40489b;

        /* JADX INFO: renamed from: c */
        public final int f40490c;

        /* JADX INFO: renamed from: d */
        public final Object f40491d;

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f40488a == aVar.f40488a && this.f40489b == aVar.f40489b && this.f40490c == aVar.f40490c && this.f40491d.equals(aVar.f40491d);
        }

        public int hashCode() {
            return this.f40491d.hashCode() + this.f40490c + (this.f40489b ? 1 : 0);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            if (this.f40489b) {
                stringBuffer.append("!");
            }
            stringBuffer.append(this.f40488a);
            stringBuffer.append(":");
            int i10 = this.f40488a;
            if (i10 == 1 || i10 == 2) {
                stringBuffer.append(((InetAddress) this.f40491d).getHostAddress());
            } else {
                stringBuffer.append(base16.m39718a((byte[]) this.f40491d));
            }
            stringBuffer.append("/");
            stringBuffer.append(this.f40490c);
            return stringBuffer.toString();
        }

        public a(int i10, boolean z9, Object obj, int i11) {
            this.f40488a = i10;
            this.f40489b = z9;
            this.f40491d = obj;
            this.f40490c = i11;
            if (!APLRecord2.m38618L(i10, i11)) {
                throw new IllegalArgumentException("invalid prefix length");
            }
        }

        public a(boolean z9, InetAddress inetAddress, int i10) {
            this(Address.m38623b(inetAddress), z9, inetAddress, i10);
        }
    }

    /* JADX INFO: renamed from: J */
    public static int m38616J(byte[] bArr) {
        for (int length = bArr.length - 1; length >= 0; length--) {
            if (bArr[length] != 0) {
                return length + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: K */
    public static byte[] m38617K(byte[] bArr, int i10) throws WireParseException {
        if (bArr.length > i10) {
            throw new WireParseException("invalid address length");
        }
        if (bArr.length == i10) {
            return bArr;
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m38618L(int i10, int i11) {
        if (i11 < 0 || i11 >= 256) {
            return false;
        }
        return (i10 != 1 || i11 <= 32) && (i10 != 2 || i11 <= 128);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        byte[] address;
        int iM38616J;
        for (a aVar : this.f40487m) {
            int i10 = aVar.f40488a;
            if (i10 == 1 || i10 == 2) {
                address = ((InetAddress) aVar.f40491d).getAddress();
                iM38616J = m38616J(address);
            } else {
                address = (byte[]) aVar.f40491d;
                iM38616J = address.length;
            }
            int i11 = aVar.f40489b ? iM38616J | 128 : iM38616J;
            dNSOutput.m38746i(aVar.f40488a);
            dNSOutput.m38749l(aVar.f40490c);
            dNSOutput.m38749l(i11);
            dNSOutput.m38744g(address, 0, iM38616J);
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new APLRecord2();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40487m = new ArrayList(1);
        while (dNSInput.m38722k() != 0) {
            int iM38719h = dNSInput.m38719h();
            int iM38721j = dNSInput.m38721j();
            int iM38721j2 = dNSInput.m38721j();
            boolean z9 = (iM38721j2 & 128) != 0;
            byte[] bArrM38717f = dNSInput.m38717f(iM38721j2 & (-129));
            if (!m38618L(iM38719h, iM38721j)) {
                throw new WireParseException("invalid prefix length");
            }
            this.f40487m.add((iM38719h == 1 || iM38719h == 2) ? new a(z9, InetAddress.getByAddress(m38617K(bArrM38717f, Address.m38622a(iM38719h))), iM38721j) : new a(iM38719h, z9, bArrM38717f, iM38721j));
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f40487m.iterator();
        while (it.hasNext()) {
            stringBuffer.append((a) it.next());
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }
}
