package p006A5;

import p505z5.ErrorCorrectionLevel;
import p505z5.Mode2;
import p505z5.Version3;

/* JADX INFO: renamed from: A5.g, reason: use source file name */
/* JADX INFO: compiled from: QRCode.java */
/* JADX INFO: loaded from: classes2.dex */
public final class QRCode {

    /* JADX INFO: renamed from: a */
    public Mode2 f132a;

    /* JADX INFO: renamed from: b */
    public ErrorCorrectionLevel f133b;

    /* JADX INFO: renamed from: c */
    public Version3 f134c;

    /* JADX INFO: renamed from: d */
    public int f135d = -1;

    /* JADX INFO: renamed from: e */
    public ByteMatrix f136e;

    /* JADX INFO: renamed from: b */
    public static boolean m211b(int i9) {
        return i9 >= 0 && i9 < 8;
    }

    /* JADX INFO: renamed from: a */
    public ByteMatrix m212a() {
        return this.f136e;
    }

    /* JADX INFO: renamed from: c */
    public void m213c(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f133b = errorCorrectionLevel;
    }

    /* JADX INFO: renamed from: d */
    public void m214d(int i9) {
        this.f135d = i9;
    }

    /* JADX INFO: renamed from: e */
    public void m215e(ByteMatrix byteMatrix) {
        this.f136e = byteMatrix;
    }

    /* JADX INFO: renamed from: f */
    public void m216f(Mode2 mode2) {
        this.f132a = mode2;
    }

    /* JADX INFO: renamed from: g */
    public void m217g(Version3 version3) {
        this.f134c = version3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f132a);
        sb.append("\n ecLevel: ");
        sb.append(this.f133b);
        sb.append("\n version: ");
        sb.append(this.f134c);
        sb.append("\n maskPattern: ");
        sb.append(this.f135d);
        if (this.f136e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f136e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}
