package p488x8;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: x8.X, reason: use source file name */
/* JADX INFO: compiled from: Message.java */
/* JADX INFO: loaded from: classes3.dex */
public class Message4 implements Cloneable {

    /* JADX INFO: renamed from: n */
    public static Record[] f21529n = new Record[0];

    /* JADX INFO: renamed from: o */
    public static RRset[] f21530o = new RRset[0];

    /* JADX INFO: renamed from: e */
    public Header f21531e;

    /* JADX INFO: renamed from: i */
    public List[] f21532i;

    /* JADX INFO: renamed from: j */
    public int f21533j;

    /* JADX INFO: renamed from: k */
    public int f21534k;

    /* JADX INFO: renamed from: l */
    public int f21535l;

    /* JADX INFO: renamed from: m */
    public int f21536m;

    public Message4(Header header) {
        this.f21532i = new List[4];
        this.f21531e = header;
    }

    /* JADX INFO: renamed from: k */
    public static Message4 m25881k(Record record) {
        Message4 message4 = new Message4();
        message4.f21531e.m25821n(0);
        message4.f21531e.m25819l(7);
        message4.m25883a(record, 0);
        return message4;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m25882m(Record record, Record record2) {
        return record.m26083q() == record2.m26083q() && record.m26081l() == record2.m26081l() && record.m26082o().equals(record2.m26082o());
    }

    /* JADX INFO: renamed from: a */
    public void m25883a(Record record, int i9) {
        List[] listArr = this.f21532i;
        if (listArr[i9] == null) {
            listArr[i9] = new LinkedList();
        }
        this.f21531e.m25816h(i9);
        this.f21532i[i9].add(record);
    }

    /* JADX INFO: renamed from: b */
    public Header m25884b() {
        return this.f21531e;
    }

    /* JADX INFO: renamed from: c */
    public OPTRecord m25885c() {
        for (Record record : m25888f(3)) {
            if (record instanceof OPTRecord) {
                return (OPTRecord) record;
            }
        }
        return null;
    }

    public Object clone() {
        Message4 message4 = new Message4();
        int i9 = 0;
        while (true) {
            List[] listArr = this.f21532i;
            if (i9 >= listArr.length) {
                message4.f21531e = (Header) this.f21531e.clone();
                message4.f21533j = this.f21533j;
                return message4;
            }
            if (listArr[i9] != null) {
                message4.f21532i[i9] = new LinkedList(this.f21532i[i9]);
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: d */
    public Record m25886d() {
        List list = this.f21532i[0];
        if (list == null || list.size() == 0) {
            return null;
        }
        return (Record) list.get(0);
    }

    /* JADX INFO: renamed from: e */
    public int m25887e() {
        int iM25815g = this.f21531e.m25815g();
        OPTRecord oPTRecordM25885c = m25885c();
        return oPTRecordM25885c != null ? iM25815g + (oPTRecordM25885c.m26009I() << 4) : iM25815g;
    }

    /* JADX INFO: renamed from: f */
    public Record[] m25888f(int i9) {
        List list = this.f21532i[i9];
        return list == null ? f21529n : (Record[]) list.toArray(new Record[list.size()]);
    }

    /* JADX INFO: renamed from: g */
    public RRset[] m25889g(int i9) {
        if (this.f21532i[i9] == null) {
            return f21530o;
        }
        LinkedList linkedList = new LinkedList();
        Record[] recordArrM25888f = m25888f(i9);
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < recordArrM25888f.length; i10++) {
            Name3 name3M26082o = recordArrM25888f[i10].m26082o();
            if (!hashSet.contains(name3M26082o)) {
                linkedList.add(new RRset(recordArrM25888f[i10]));
                hashSet.add(name3M26082o);
                break;
                break;
            }
            int size = linkedList.size() - 1;
            while (true) {
                if (size < 0) {
                    linkedList.add(new RRset(recordArrM25888f[i10]));
                    hashSet.add(name3M26082o);
                    break;
                }
                RRset rRset = (RRset) linkedList.get(size);
                if (rRset.getType() == recordArrM25888f[i10].m26083q() && rRset.m26043e() == recordArrM25888f[i10].m26081l() && rRset.m26044f().equals(name3M26082o)) {
                    rRset.m26041c(recordArrM25888f[i10]);
                    break;
                }
                size--;
            }
        }
        return (RRset[]) linkedList.toArray(new RRset[linkedList.size()]);
    }

    /* JADX INFO: renamed from: h */
    public TSIGRecord m25890h() {
        int iM25810b = this.f21531e.m25810b(3);
        if (iM25810b == 0) {
            return null;
        }
        Record record = (Record) this.f21532i[3].get(iM25810b - 1);
        if (record.f21685i != 250) {
            return null;
        }
        return (TSIGRecord) record;
    }

    /* JADX INFO: renamed from: i */
    public boolean m25891i() {
        int i9 = this.f21535l;
        return i9 == 3 || i9 == 1 || i9 == 4;
    }

    /* JADX INFO: renamed from: j */
    public boolean m25892j() {
        return this.f21535l == 1;
    }

    /* JADX INFO: renamed from: l */
    public int m25893l() {
        return this.f21533j;
    }

    /* JADX INFO: renamed from: n */
    public String m25894n(int i9) {
        if (i9 > 3) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Record record : m25888f(i9)) {
            if (i9 == 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(";;\t");
                stringBuffer2.append(record.f21684e);
                stringBuffer.append(stringBuffer2.toString());
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(", type = ");
                stringBuffer3.append(Type2.m25901d(record.f21685i));
                stringBuffer.append(stringBuffer3.toString());
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(", class = ");
                stringBuffer4.append(DClass.m26021b(record.f21686j));
                stringBuffer.append(stringBuffer4.toString());
            } else {
                stringBuffer.append(record);
            }
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: o */
    public final int m25895o(DNSOutput dNSOutput, int i9, Compression2 compression2, int i10) {
        int size = this.f21532i[i9].size();
        int iM26051b = dNSOutput.m26051b();
        int i11 = 0;
        Record record = null;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Record record2 = (Record) this.f21532i[i9].get(i13);
            if (i9 == 3 && (record2 instanceof OPTRecord)) {
                i12++;
            } else {
                if (record != null && !m25882m(record2, record)) {
                    iM26051b = dNSOutput.m26051b();
                    i11 = i13;
                }
                record2.m26076D(dNSOutput, i9, compression2);
                if (dNSOutput.m26051b() > i10) {
                    dNSOutput.m26052c(iM26051b);
                    return (size - i11) + i12;
                }
                record = record2;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m25896p(DNSOutput dNSOutput, int i9) {
        byte[] bArrM26077E;
        if (i9 < 12) {
            return false;
        }
        OPTRecord oPTRecordM25885c = m25885c();
        if (oPTRecordM25885c != null) {
            bArrM26077E = oPTRecordM25885c.m26077E(3);
            i9 -= bArrM26077E.length;
        } else {
            bArrM26077E = null;
        }
        int iM26051b = dNSOutput.m26051b();
        this.f21531e.m25823p(dNSOutput);
        Compression2 compression2 = new Compression2();
        int iM25812d = this.f21531e.m25812d();
        int iM25810b = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            if (this.f21532i[i10] != null) {
                int iM25895o = m25895o(dNSOutput, i10, compression2, i9);
                if (iM25895o != 0 && i10 != 3) {
                    iM25812d = Header.m25808k(iM25812d, 6, true);
                    int i11 = iM26051b + 4;
                    dNSOutput.m26059j(this.f21531e.m25810b(i10) - iM25895o, (i10 * 2) + i11);
                    for (int i12 = i10 + 1; i12 < 3; i12++) {
                        dNSOutput.m26059j(0, (i12 * 2) + i11);
                    }
                    break;
                }
                if (i10 == 3) {
                    iM25810b = this.f21531e.m25810b(i10) - iM25895o;
                }
            }
        }
        if (bArrM26077E != null) {
            dNSOutput.m26055f(bArrM26077E);
            iM25810b++;
        }
        if (iM25812d != this.f21531e.m25812d()) {
            dNSOutput.m26059j(iM25812d, iM26051b + 2);
        }
        if (iM25810b != this.f21531e.m25810b(3)) {
            dNSOutput.m26059j(iM25810b, iM26051b + 10);
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public byte[] m25897q(int i9) {
        DNSOutput dNSOutput = new DNSOutput();
        m25896p(dNSOutput, i9);
        this.f21533j = dNSOutput.m26051b();
        return dNSOutput.m26054e();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (m25885c() != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(this.f21531e.m25822o(m25887e()));
            stringBuffer2.append("\n");
            stringBuffer.append(stringBuffer2.toString());
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(this.f21531e);
            stringBuffer3.append("\n");
            stringBuffer.append(stringBuffer3.toString());
        }
        if (m25891i()) {
            stringBuffer.append(";; TSIG ");
            if (m25892j()) {
                stringBuffer.append("ok");
            } else {
                stringBuffer.append("invalid");
            }
            stringBuffer.append('\n');
        }
        for (int i9 = 0; i9 < 4; i9++) {
            if (this.f21531e.m25814f() != 5) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(";; ");
                stringBuffer4.append(Section.m25827a(i9));
                stringBuffer4.append(":\n");
                stringBuffer.append(stringBuffer4.toString());
            } else {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(";; ");
                stringBuffer5.append(Section.m25829c(i9));
                stringBuffer5.append(":\n");
                stringBuffer.append(stringBuffer5.toString());
            }
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(m25894n(i9));
            stringBuffer6.append("\n");
            stringBuffer.append(stringBuffer6.toString());
        }
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append(";; Message size: ");
        stringBuffer7.append(m25893l());
        stringBuffer7.append(" bytes");
        stringBuffer.append(stringBuffer7.toString());
        return stringBuffer.toString();
    }

    public Message4(int i9) {
        this(new Header(i9));
    }

    public Message4() {
        this(new Header());
    }

    public Message4(DNSInput dNSInput) throws WireParseException {
        this(new Header(dNSInput));
        boolean z9 = this.f21531e.m25814f() == 5;
        boolean zM25811c = this.f21531e.m25811c(6);
        for (int i9 = 0; i9 < 4; i9++) {
            try {
                int iM25810b = this.f21531e.m25810b(i9);
                if (iM25810b > 0) {
                    this.f21532i[i9] = new ArrayList(iM25810b);
                }
                for (int i10 = 0; i10 < iM25810b; i10++) {
                    int iM26025b = dNSInput.m26025b();
                    Record recordM26069j = Record.m26069j(dNSInput, i9, z9);
                    this.f21532i[i9].add(recordM26069j);
                    if (i9 == 3) {
                        if (recordM26069j.m26085s() == 250) {
                            this.f21534k = iM26025b;
                        }
                        if (recordM26069j.m26085s() == 24 && ((SIGRecord) recordM26069j).m25806I() == 0) {
                            this.f21536m = iM26025b;
                        }
                    }
                }
            } catch (WireParseException e9) {
                if (!zM25811c) {
                    throw e9;
                }
            }
        }
        this.f21533j = dNSInput.m26025b();
    }

    public Message4(byte[] bArr) {
        this(new DNSInput(bArr));
    }
}
