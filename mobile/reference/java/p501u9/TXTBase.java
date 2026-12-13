package p501u9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: u9.U0, reason: use source file name */
/* JADX INFO: compiled from: TXTBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TXTBase extends Record {

    /* JADX INFO: renamed from: m */
    public List f40436m;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        Iterator it = this.f40436m.iterator();
        while (it.hasNext()) {
            dNSOutput.m38745h((byte[]) it.next());
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) throws WireParseException {
        this.f40436m = new ArrayList(2);
        while (dNSInput.m38722k() > 0) {
            this.f40436m.add(dNSInput.m38718g());
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f40436m.iterator();
        while (it.hasNext()) {
            stringBuffer.append(Record.m38753c((byte[]) it.next(), true));
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }
}
