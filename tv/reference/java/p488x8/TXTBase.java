package p488x8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: x8.U0, reason: use source file name */
/* JADX INFO: compiled from: TXTBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class TXTBase extends Record {

    /* JADX INFO: renamed from: m */
    public List f21528m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        Iterator it = this.f21528m.iterator();
        while (it.hasNext()) {
            dNSOutput.m26057h((byte[]) it.next());
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) throws WireParseException {
        this.f21528m = new ArrayList(2);
        while (dNSInput.m26034k() > 0) {
            this.f21528m.add(dNSInput.m26030g());
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f21528m.iterator();
        while (it.hasNext()) {
            stringBuffer.append(Record.m26065d((byte[]) it.next(), true));
            if (it.hasNext()) {
                stringBuffer.append(" ");
            }
        }
        return stringBuffer.toString();
    }
}
