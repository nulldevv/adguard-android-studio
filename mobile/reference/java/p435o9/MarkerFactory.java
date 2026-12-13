package p435o9;

import p457q9.BasicMarkerFactory;
import p457q9.Util5;
import p468r9.C10088c;

/* JADX INFO: renamed from: o9.g, reason: use source file name */
/* JADX INFO: compiled from: MarkerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class MarkerFactory {

    /* JADX INFO: renamed from: a */
    public static IMarkerFactory f38876a;

    static {
        try {
            f38876a = m36866a();
        } catch (Exception e10) {
            Util5.m37691d("Unexpected failure while binding MarkerFactory", e10);
        } catch (NoClassDefFoundError unused) {
            f38876a = new BasicMarkerFactory();
        }
    }

    /* JADX INFO: renamed from: a */
    public static IMarkerFactory m36866a() {
        try {
            return C10088c.m37809b().m37810a();
        } catch (NoSuchMethodError unused) {
            return C10088c.f39598b.m37810a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Marker2 m36867b(String str) {
        return f38876a.mo36840a(str);
    }
}
