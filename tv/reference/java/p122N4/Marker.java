package p122N4;

/* JADX INFO: renamed from: N4.h, reason: use source file name */
/* JADX INFO: compiled from: Marker.java */
/* JADX INFO: loaded from: classes2.dex */
public class Marker {

    /* JADX INFO: renamed from: a */
    public final String f3831a;

    /* JADX INFO: renamed from: b */
    public final float f3832b;

    /* JADX INFO: renamed from: c */
    public final float f3833c;

    public Marker(String str, float f9, float f10) {
        this.f3831a = str;
        this.f3833c = f10;
        this.f3832b = f9;
    }

    /* JADX INFO: renamed from: a */
    public boolean m4566a(String str) {
        if (this.f3831a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f3831a.endsWith("\r")) {
            String str2 = this.f3831a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
