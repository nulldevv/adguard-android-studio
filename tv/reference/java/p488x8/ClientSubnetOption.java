package p488x8;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: x8.l, reason: use source file name */
/* JADX INFO: compiled from: ClientSubnetOption.java */
/* JADX INFO: loaded from: classes3.dex */
public class ClientSubnetOption extends EDNSOption {

    /* JADX INFO: renamed from: b */
    public int f21643b;

    /* JADX INFO: renamed from: c */
    public int f21644c;

    /* JADX INFO: renamed from: d */
    public int f21645d;

    /* JADX INFO: renamed from: e */
    public InetAddress f21646e;

    public ClientSubnetOption() {
        super(8);
    }

    @Override // p488x8.EDNSOption
    /* JADX INFO: renamed from: c */
    public void mo25803c(DNSInput dNSInput) throws WireParseException {
        int iM26031h = dNSInput.m26031h();
        this.f21643b = iM26031h;
        if (iM26031h != 1 && iM26031h != 2) {
            throw new WireParseException("unknown address family");
        }
        int iM26033j = dNSInput.m26033j();
        this.f21644c = iM26033j;
        if (iM26033j > Address.m25934a(this.f21643b) * 8) {
            throw new WireParseException("invalid source netmask");
        }
        int iM26033j2 = dNSInput.m26033j();
        this.f21645d = iM26033j2;
        if (iM26033j2 > Address.m25934a(this.f21643b) * 8) {
            throw new WireParseException("invalid scope netmask");
        }
        byte[] bArrM26028e = dNSInput.m26028e();
        if (bArrM26028e.length != (this.f21644c + 7) / 8) {
            throw new WireParseException("invalid address");
        }
        byte[] bArr = new byte[Address.m25934a(this.f21643b)];
        System.arraycopy(bArrM26028e, 0, bArr, 0, bArrM26028e.length);
        try {
            InetAddress byAddress = InetAddress.getByAddress(bArr);
            this.f21646e = byAddress;
            if (!Address.m25937d(byAddress, this.f21644c).equals(this.f21646e)) {
                throw new WireParseException("invalid padding");
            }
        } catch (UnknownHostException e9) {
            throw new WireParseException("invalid address", e9);
        }
    }

    @Override // p488x8.EDNSOption
    /* JADX INFO: renamed from: d */
    public String mo25804d() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f21646e.getHostAddress());
        stringBuffer.append("/");
        stringBuffer.append(this.f21644c);
        stringBuffer.append(", scope netmask ");
        stringBuffer.append(this.f21645d);
        return stringBuffer.toString();
    }

    @Override // p488x8.EDNSOption
    /* JADX INFO: renamed from: e */
    public void mo25805e(DNSOutput dNSOutput) {
        dNSOutput.m26058i(this.f21643b);
        dNSOutput.m26061l(this.f21644c);
        dNSOutput.m26061l(this.f21645d);
        dNSOutput.m26056g(this.f21646e.getAddress(), 0, (this.f21644c + 7) / 8);
    }
}
