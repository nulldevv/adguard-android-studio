package p176R5;

/* JADX INFO: renamed from: R5.h, reason: use source file name */
/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: classes2.dex */
public class Marker {

    /* JADX INFO: renamed from: a */
    public final String f8882a;

    /* JADX INFO: renamed from: b */
    public final float f8883b;

    /* JADX INFO: renamed from: c */
    public final float f8884c;

    public Marker(String str, float f10, float f11) {
        this.f8882a = str;
        this.f8884c = f11;
        this.f8883b = f10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m10362a(String str) {
        if (this.f8882a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f8882a.endsWith("\r")) {
            String str2 = this.f8882a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
