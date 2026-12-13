package p501u9;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: u9.X, reason: use source file name */
/* JADX INFO: compiled from: Message.java */
/* JADX INFO: loaded from: classes3.dex */
public class Message4 implements Cloneable {

    /* JADX INFO: renamed from: n */
    public static Record[] f40437n = new Record[0];

    /* JADX INFO: renamed from: o */
    public static RRset[] f40438o = new RRset[0];

    /* JADX INFO: renamed from: e */
    public Header f40439e;

    /* JADX INFO: renamed from: i */
    public List[] f40440i;

    /* JADX INFO: renamed from: j */
    public int f40441j;

    /* JADX INFO: renamed from: k */
    public int f40442k;

    /* JADX INFO: renamed from: l */
    public int f40443l;

    /* JADX INFO: renamed from: m */
    public int f40444m;

    public Message4(Header header) {
        this.f40440i = new List[4];
        this.f40439e = header;
    }

    /* JADX INFO: renamed from: k */
    public static Message4 m38569k(Record record) {
        Message4 message4 = new Message4();
        message4.f40439e.m38509n(0);
        message4.f40439e.m38507l(7);
        message4.m38571a(record, 0);
        return message4;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m38570m(Record record, Record record2) {
        return record.m38771p() == record2.m38771p() && record.m38769l() == record2.m38769l() && record.m38770n().equals(record2.m38770n());
    }

    /* JADX INFO: renamed from: a */
    public void m38571a(Record record, int i10) {
        List[] listArr = this.f40440i;
        if (listArr[i10] == null) {
            listArr[i10] = new LinkedList();
        }
        this.f40439e.m38504h(i10);
        this.f40440i[i10].add(record);
    }

    /* JADX INFO: renamed from: b */
    public Header m38572b() {
        return this.f40439e;
    }

    /* JADX INFO: renamed from: c */
    public OPTRecord m38573c() {
        for (Record record : m38576f(3)) {
            if (record instanceof OPTRecord) {
                return (OPTRecord) record;
            }
        }
        return null;
    }

    public Object clone() {
        Message4 message4 = new Message4();
        int i10 = 0;
        while (true) {
            List[] listArr = this.f40440i;
            if (i10 >= listArr.length) {
                message4.f40439e = (Header) this.f40439e.clone();
                message4.f40441j = this.f40441j;
                return message4;
            }
            if (listArr[i10] != null) {
                message4.f40440i[i10] = new LinkedList(this.f40440i[i10]);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public Record m38574d() {
        List list = this.f40440i[0];
        if (list == null || list.size() == 0) {
            return null;
        }
        return (Record) list.get(0);
    }

    /* JADX INFO: renamed from: e */
    public int m38575e() {
        int iM38503g = this.f40439e.m38503g();
        OPTRecord oPTRecordM38573c = m38573c();
        return oPTRecordM38573c != null ? iM38503g + (oPTRecordM38573c.m38697I() << 4) : iM38503g;
    }

    /* JADX INFO: renamed from: f */
    public Record[] m38576f(int i10) {
        List list = this.f40440i[i10];
        return list == null ? f40437n : (Record[]) list.toArray(new Record[list.size()]);
    }

    /* JADX INFO: renamed from: g */
    public RRset[] m38577g(int i10) {
        if (this.f40440i[i10] == null) {
            return f40438o;
        }
        LinkedList linkedList = new LinkedList();
        Record[] recordArrM38576f = m38576f(i10);
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < recordArrM38576f.length; i11++) {
            Name3 name3M38770n = recordArrM38576f[i11].m38770n();
            if (!hashSet.contains(name3M38770n)) {
                linkedList.add(new RRset(recordArrM38576f[i11]));
                hashSet.add(name3M38770n);
                break;
                break;
            }
            int size = linkedList.size() - 1;
            while (true) {
                if (size < 0) {
                    linkedList.add(new RRset(recordArrM38576f[i11]));
                    hashSet.add(name3M38770n);
                    break;
                }
                RRset rRset = (RRset) linkedList.get(size);
                if (rRset.getType() == recordArrM38576f[i11].m38771p() && rRset.m38731e() == recordArrM38576f[i11].m38769l() && rRset.m38732f().equals(name3M38770n)) {
                    rRset.m38729c(recordArrM38576f[i11]);
                    break;
                }
                size--;
            }
        }
        return (RRset[]) linkedList.toArray(new RRset[linkedList.size()]);
    }

    /* JADX INFO: renamed from: h */
    public TSIGRecord m38578h() {
        int iM38498b = this.f40439e.m38498b(3);
        if (iM38498b == 0) {
            return null;
        }
        Record record = (Record) this.f40440i[3].get(iM38498b - 1);
        if (record.f40593i != 250) {
            return null;
        }
        return (TSIGRecord) record;
    }

    /* JADX INFO: renamed from: i */
    public boolean m38579i() {
        int i10 = this.f40443l;
        return i10 == 3 || i10 == 1 || i10 == 4;
    }

    /* JADX INFO: renamed from: j */
    public boolean m38580j() {
        return this.f40443l == 1;
    }

    /* JADX INFO: renamed from: l */
    public int m38581l() {
        return this.f40441j;
    }

    /* JADX INFO: renamed from: n */
    public String m38582n(int i10) {
        if (i10 > 3) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (Record record : m38576f(i10)) {
            if (i10 == 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(";;\t");
                stringBuffer2.append(record.f40592e);
                stringBuffer.append(stringBuffer2.toString());
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(", type = ");
                stringBuffer3.append(Type2.m38589d(record.f40593i));
                stringBuffer.append(stringBuffer3.toString());
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(", class = ");
                stringBuffer4.append(DClass.m38709b(record.f40594j));
                stringBuffer.append(stringBuffer4.toString());
            } else {
                stringBuffer.append(record);
            }
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: o */
    public final int m38583o(DNSOutput dNSOutput, int i10, Compression2 compression2, int i11) {
        int size = this.f40440i[i10].size();
        int iM38739b = dNSOutput.m38739b();
        int i12 = 0;
        Record record = null;
        int i13 = 0;
        for (int i14 = 0; i14 < size; i14++) {
            Record record2 = (Record) this.f40440i[i10].get(i14);
            if (i10 == 3 && (record2 instanceof OPTRecord)) {
                i13++;
            } else {
                if (record != null && !m38570m(record2, record)) {
                    iM38739b = dNSOutput.m38739b();
                    i12 = i14;
                }
                record2.m38764D(dNSOutput, i10, compression2);
                if (dNSOutput.m38739b() > i11) {
                    dNSOutput.m38740c(iM38739b);
                    return (size - i12) + i13;
                }
                record = record2;
            }
        }
        return i13;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m38584p(DNSOutput dNSOutput, int i10) {
        byte[] bArrM38765E;
        if (i10 < 12) {
            return false;
        }
        OPTRecord oPTRecordM38573c = m38573c();
        if (oPTRecordM38573c != null) {
            bArrM38765E = oPTRecordM38573c.m38765E(3);
            i10 -= bArrM38765E.length;
        } else {
            bArrM38765E = null;
        }
        int iM38739b = dNSOutput.m38739b();
        this.f40439e.m38511p(dNSOutput);
        Compression2 compression2 = new Compression2();
        int iM38500d = this.f40439e.m38500d();
        int iM38498b = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            if (this.f40440i[i11] != null) {
                int iM38583o = m38583o(dNSOutput, i11, compression2, i10);
                if (iM38583o != 0 && i11 != 3) {
                    iM38500d = Header.m38496k(iM38500d, 6, true);
                    int i12 = iM38739b + 4;
                    dNSOutput.m38747j(this.f40439e.m38498b(i11) - iM38583o, (i11 * 2) + i12);
                    for (int i13 = i11 + 1; i13 < 3; i13++) {
                        dNSOutput.m38747j(0, (i13 * 2) + i12);
                    }
                    break;
                }
                if (i11 == 3) {
                    iM38498b = this.f40439e.m38498b(i11) - iM38583o;
                }
            }
        }
        if (bArrM38765E != null) {
            dNSOutput.m38743f(bArrM38765E);
            iM38498b++;
        }
        if (iM38500d != this.f40439e.m38500d()) {
            dNSOutput.m38747j(iM38500d, iM38739b + 2);
        }
        if (iM38498b != this.f40439e.m38498b(3)) {
            dNSOutput.m38747j(iM38498b, iM38739b + 10);
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public byte[] m38585q(int i10) {
        DNSOutput dNSOutput = new DNSOutput();
        m38584p(dNSOutput, i10);
        this.f40441j = dNSOutput.m38739b();
        return dNSOutput.m38742e();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        if (m38573c() != null) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(this.f40439e.m38510o(m38575e()));
            stringBuffer2.append("\n");
            stringBuffer.append(stringBuffer2.toString());
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(this.f40439e);
            stringBuffer3.append("\n");
            stringBuffer.append(stringBuffer3.toString());
        }
        if (m38579i()) {
            stringBuffer.append(";; TSIG ");
            if (m38580j()) {
                stringBuffer.append("ok");
            } else {
                stringBuffer.append("invalid");
            }
            stringBuffer.append('\n');
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if (this.f40439e.m38502f() != 5) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(";; ");
                stringBuffer4.append(Section.m38515a(i10));
                stringBuffer4.append(":\n");
                stringBuffer.append(stringBuffer4.toString());
            } else {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(";; ");
                stringBuffer5.append(Section.m38517c(i10));
                stringBuffer5.append(":\n");
                stringBuffer.append(stringBuffer5.toString());
            }
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(m38582n(i10));
            stringBuffer6.append("\n");
            stringBuffer.append(stringBuffer6.toString());
        }
        StringBuffer stringBuffer7 = new StringBuffer();
        stringBuffer7.append(";; Message size: ");
        stringBuffer7.append(m38581l());
        stringBuffer7.append(" bytes");
        stringBuffer.append(stringBuffer7.toString());
        return stringBuffer.toString();
    }

    public Message4(int i10) {
        this(new Header(i10));
    }

    public Message4() {
        this(new Header());
    }

    public Message4(DNSInput dNSInput) throws WireParseException {
        this(new Header(dNSInput));
        boolean z9 = this.f40439e.m38502f() == 5;
        boolean zM38499c = this.f40439e.m38499c(6);
        for (int i10 = 0; i10 < 4; i10++) {
            try {
                int iM38498b = this.f40439e.m38498b(i10);
                if (iM38498b > 0) {
                    this.f40440i[i10] = new ArrayList(iM38498b);
                }
                for (int i11 = 0; i11 < iM38498b; i11++) {
                    int iM38713b = dNSInput.m38713b();
                    Record recordM38757j = Record.m38757j(dNSInput, i10, z9);
                    this.f40440i[i10].add(recordM38757j);
                    if (i10 == 3) {
                        if (recordM38757j.m38773r() == 250) {
                            this.f40442k = iM38713b;
                        }
                        if (recordM38757j.m38773r() == 24 && ((SIGRecord) recordM38757j).m38494I() == 0) {
                            this.f40444m = iM38713b;
                        }
                    }
                }
            } catch (WireParseException e10) {
                if (!zM38499c) {
                    throw e10;
                }
            }
        }
        this.f40441j = dNSInput.m38713b();
    }

    public Message4(byte[] bArr) {
        this(new DNSInput(bArr));
    }
}
