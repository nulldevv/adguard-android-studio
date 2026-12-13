package p488x8;

/* JADX INFO: renamed from: x8.H, reason: use source file name */
/* JADX INFO: compiled from: InvalidDClassException.java */
/* JADX INFO: loaded from: classes3.dex */
public class InvalidDClassException extends IllegalArgumentException {
    public InvalidDClassException(int i9) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Invalid DNS class: ");
        stringBuffer.append(i9);
        super(stringBuffer.toString());
    }
}
