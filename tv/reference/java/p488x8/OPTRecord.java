package p488x8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: x8.l0, reason: use source file name */
/* JADX INFO: compiled from: OPTRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class OPTRecord extends Record {

    /* JADX INFO: renamed from: m */
    public List f21647m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        List list = this.f21647m;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((EDNSOption) it.next()).m26090f(dNSOutput);
        }
    }

    /* JADX INFO: renamed from: I */
    public int m26009I() {
        return (int) (this.f21687k >>> 24);
    }

    /* JADX INFO: renamed from: J */
    public int m26010J() {
        return (int) (this.f21687k & 65535);
    }

    /* JADX INFO: renamed from: K */
    public int m26011K() {
        return this.f21686j;
    }

    /* JADX INFO: renamed from: L */
    public int m26012L() {
        return (int) ((this.f21687k >>> 16) & 255);
    }

    @Override // p488x8.Record
    public boolean equals(Object obj) {
        return super.equals(obj) && this.f21687k == ((OPTRecord) obj).f21687k;
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new OPTRecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        if (dNSInput.m26034k() > 0) {
            this.f21647m = new ArrayList();
        }
        while (dNSInput.m26034k() > 0) {
            this.f21647m.add(EDNSOption.m26088a(dNSInput));
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        List list = this.f21647m;
        if (list != null) {
            stringBuffer.append(list);
            stringBuffer.append(" ");
        }
        stringBuffer.append(" ; payload ");
        stringBuffer.append(m26011K());
        stringBuffer.append(", xrcode ");
        stringBuffer.append(m26009I());
        stringBuffer.append(", version ");
        stringBuffer.append(m26012L());
        stringBuffer.append(", flags ");
        stringBuffer.append(m26010J());
        return stringBuffer.toString();
    }
}
