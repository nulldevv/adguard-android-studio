package p501u9;

import ch.qos.logback.core.CoreConstants;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: u9.b, reason: use source file name */
/* JADX INFO: compiled from: AAAARecord.java */
/* JADX INFO: loaded from: classes3.dex */
public class AAAARecord extends Record {

    /* JADX INFO: renamed from: m */
    public byte[] f40468m;

    @Override // p501u9.Record
    /* JADX INFO: renamed from: A */
    public void mo38480A(DNSOutput dNSOutput, Compression2 compression2, boolean z9) {
        dNSOutput.m38743f(this.f40468m);
    }

    /* JADX INFO: renamed from: I */
    public InetAddress m38606I() {
        try {
            Name3 name3 = this.f40592e;
            return name3 == null ? InetAddress.getByAddress(this.f40468m) : InetAddress.getByAddress(name3.toString(), this.f40468m);
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: o */
    public Record mo38486o() {
        return new AAAARecord();
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: y */
    public void mo38487y(DNSInput dNSInput) {
        this.f40468m = dNSInput.m38717f(16);
    }

    @Override // p501u9.Record
    /* JADX INFO: renamed from: z */
    public String mo38488z() {
        try {
            InetAddress byAddress = InetAddress.getByAddress(null, this.f40468m);
            if (byAddress.getAddress().length != 4) {
                return byAddress.getHostAddress();
            }
            StringBuffer stringBuffer = new StringBuffer("0:0:0:0:0:ffff:");
            byte[] bArr = this.f40468m;
            int i10 = ((bArr[12] & 255) << 8) + (bArr[13] & 255);
            int i11 = ((bArr[14] & 255) << 8) + (bArr[15] & 255);
            stringBuffer.append(Integer.toHexString(i10));
            stringBuffer.append(CoreConstants.COLON_CHAR);
            stringBuffer.append(Integer.toHexString(i11));
            return stringBuffer.toString();
        } catch (UnknownHostException unused) {
            return null;
        }
    }
}
