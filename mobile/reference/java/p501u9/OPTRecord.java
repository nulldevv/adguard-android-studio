package p501u9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: u9.l0, reason: use source file name */
/* JADX INFO: compiled from: OPTRecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class OPTRecord extends Record {

    /* JADX INFO: renamed from: m */
    public List f40555m;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        List list = this.f40555m;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((EDNSOption) it.next()).m38778f(dNSOutput);
        }
    }

    /* JADX INFO: renamed from: I */
    public int m38697I() {
        return (int) (this.f40595k >>> 24);
    }

    /* JADX INFO: renamed from: J */
    public int m38698J() {
        return (int) (this.f40595k & 65535);
    }

    /* JADX INFO: renamed from: K */
    public int m38699K() {
        return this.f40594j;
    }

    /* JADX INFO: renamed from: L */
    public int m38700L() {
        return (int) ((this.f40595k >>> 16) & 255);
    }

    @Override // p501u9.Record
    public boolean equals(Object obj) {
        return super.equals(obj) && this.f40595k == ((OPTRecord) obj).f40595k;
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new OPTRecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        if (dNSInput.m38722k() > 0) {
            this.f40555m = new ArrayList();
        }
        while (dNSInput.m38722k() > 0) {
            this.f40555m.add(EDNSOption.m38776a(dNSInput));
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        List list = this.f40555m;
        if (list != null) {
            stringBuffer.append(list);
            stringBuffer.append(" ");
        }
        stringBuffer.append(" ; payload ");
        stringBuffer.append(m38699K());
        stringBuffer.append(", xrcode ");
        stringBuffer.append(m38697I());
        stringBuffer.append(", version ");
        stringBuffer.append(m38700L());
        stringBuffer.append(", flags ");
        stringBuffer.append(m38698J());
        return stringBuffer.toString();
    }
}
