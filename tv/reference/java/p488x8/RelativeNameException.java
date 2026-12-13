package p488x8;

/* JADX INFO: renamed from: x8.w0, reason: use source file name */
/* JADX INFO: compiled from: RelativeNameException.java */
/* JADX INFO: loaded from: classes3.dex */
public class RelativeNameException extends IllegalArgumentException {
    public RelativeNameException(Name3 name3) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("'");
        stringBuffer.append(name3);
        stringBuffer.append("' is not an absolute name");
        super(stringBuffer.toString());
    }
}
