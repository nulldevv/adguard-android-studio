package p501u9;

/* JADX INFO: renamed from: u9.H, reason: use source file name */
/* JADX INFO: compiled from: InvalidDClassException.java */
/* JADX INFO: loaded from: classes3.dex */
public class InvalidDClassException extends IllegalArgumentException {
    public InvalidDClassException(int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid DNS class: ");
        stringBuffer.append(i10);
        super(stringBuffer.toString());
    }
}
