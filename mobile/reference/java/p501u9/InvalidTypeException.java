package p501u9;

/* JADX INFO: renamed from: u9.J, reason: use source file name */
/* JADX INFO: compiled from: InvalidTypeException.java */
/* JADX INFO: loaded from: classes3.dex */
public class InvalidTypeException extends IllegalArgumentException {
    public InvalidTypeException(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid DNS type: ");
        stringBuffer.append(i10);
        super(stringBuffer.toString());
    }
}
