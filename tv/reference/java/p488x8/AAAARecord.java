package p488x8;

import ch.qos.logback.core.CoreConstants;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: x8.b, reason: use source file name */
/* JADX INFO: compiled from: AAAARecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class AAAARecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f21560m;

    @Override // p488x8.Record
    /* JADX INFO: renamed from: A */
    public void mo25792A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m26055f(this.f21560m);
    }

    /* JADX INFO: renamed from: I */
    public InetAddress m25918I() {
        try {
            Name3 name3 = this.f21684e;
            return name3 == null ? InetAddress.getByAddress(this.f21560m) : InetAddress.getByAddress(name3.toString(), this.f21560m);
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: p */
    public Record mo25798p() {
        return new AAAARecord();
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: y */
    public void mo25799y(DNSInput dNSInput) {
        this.f21560m = dNSInput.m26029f(16);
    }

    @Override // p488x8.Record
    /* JADX INFO: renamed from: z */
    public String mo25800z() {
        try {
            InetAddress byAddress = InetAddress.getByAddress(null, this.f21560m);
            if (byAddress.getAddress().length != 4) {
                return byAddress.getHostAddress();
            }
            StringBuffer stringBuffer = new StringBuffer("0:0:0:0:0:ffff:");
            byte[] bArr = this.f21560m;
            int i9 = ((bArr[12] & 255) << 8) + (bArr[13] & 255);
            int i10 = ((bArr[14] & 255) << 8) + (bArr[15] & 255);
            stringBuffer.append(Integer.toHexString(i9));
            stringBuffer.append(CoreConstants.COLON_CHAR);
            stringBuffer.append(Integer.toHexString(i10));
            return stringBuffer.toString();
        } catch (UnknownHostException unused) {
            return null;
        }
    }
}
