package p488x8;

/* JADX INFO: renamed from: x8.I, reason: use source file name */
/* JADX INFO: compiled from: InvalidTTLException.java */
/* JADX INFO: loaded from: classes3.dex */
public class InvalidTTLException extends IllegalArgumentException {
    public InvalidTTLException(long j9) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid DNS TTL: ");
        stringBuffer.append(j9);
        super(stringBuffer.toString());
    }
}
