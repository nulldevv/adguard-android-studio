package p488x8;

/* JADX INFO: renamed from: x8.J, reason: use source file name */
/* JADX INFO: compiled from: InvalidTypeException.java */
/* JADX INFO: loaded from: classes3.dex */
public class InvalidTypeException extends IllegalArgumentException {
    public InvalidTypeException(int i9) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid DNS type: ");
        stringBuffer.append(i9);
        super(stringBuffer.toString());
    }
}
