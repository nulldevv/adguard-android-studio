package p501u9;

/* JADX INFO: renamed from: u9.I, reason: use source file name */
/* JADX INFO: compiled from: InvalidTTLException.java */
/* JADX INFO: loaded from: classes3.dex */
public class InvalidTTLException extends IllegalArgumentException {
    public InvalidTTLException(long j10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid DNS TTL: ");
        stringBuffer.append(j10);
        super(stringBuffer.toString());
    }
}
