package p501u9;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: u9.l, reason: use source file name */
/* JADX INFO: compiled from: ClientSubnetOption.java */
/* JADX INFO: loaded from: classes3.dex */
public class ClientSubnetOption extends EDNSOption {

    /* JADX INFO: renamed from: b */
    public int f40551b;

    /* JADX INFO: renamed from: c */
    public int f40552c;

    /* JADX INFO: renamed from: d */
    public int f40553d;

    /* JADX INFO: renamed from: e */
    public InetAddress f40554e;

    public ClientSubnetOption() {
        super(8);
    }

    @Override // p501u9.EDNSOption
    /* JADX INFO: renamed from: c */
    public void mo38491c(DNSInput dNSInput) throws WireParseException {
        int iM38719h = dNSInput.m38719h();
        this.f40551b = iM38719h;
        if (iM38719h != 1 && iM38719h != 2) {
            throw new WireParseException("unknown address family");
        }
        int iM38721j = dNSInput.m38721j();
        this.f40552c = iM38721j;
        if (iM38721j > Address.m38622a(this.f40551b) * 8) {
            throw new WireParseException("invalid source netmask");
        }
        int iM38721j2 = dNSInput.m38721j();
        this.f40553d = iM38721j2;
        if (iM38721j2 > Address.m38622a(this.f40551b) * 8) {
            throw new WireParseException("invalid scope netmask");
        }
        byte[] bArrM38716e = dNSInput.m38716e();
        if (bArrM38716e.length != (this.f40552c + 7) / 8) {
            throw new WireParseException("invalid address");
        }
        byte[] bArr = new byte[Address.m38622a(this.f40551b)];
        System.arraycopy(bArrM38716e, 0, bArr, 0, bArrM38716e.length);
        try {
            InetAddress byAddress = InetAddress.getByAddress(bArr);
            this.f40554e = byAddress;
            if (!Address.m38625d(byAddress, this.f40552c).equals(this.f40554e)) {
                throw new WireParseException("invalid padding");
            }
        } catch (UnknownHostException e10) {
            throw new WireParseException("invalid address", e10);
        }
    }

    @Override // p501u9.EDNSOption
    /* JADX INFO: renamed from: d */
    public String mo38492d() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f40554e.getHostAddress());
        stringBuffer.append("/");
        stringBuffer.append(this.f40552c);
        stringBuffer.append(", scope netmask ");
        stringBuffer.append(this.f40553d);
        return stringBuffer.toString();
    }

    @Override // p501u9.EDNSOption
    /* JADX INFO: renamed from: e */
    public void mo38493e(DNSOutput dNSOutput) {
        dNSOutput.m38746i(this.f40551b);
        dNSOutput.m38749l(this.f40552c);
        dNSOutput.m38749l(this.f40553d);
        dNSOutput.m38744g(this.f40554e.getAddress(), 0, (this.f40552c + 7) / 8);
    }
}
