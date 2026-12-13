package p428r8;

import p448t8.BasicMarkerFactory;
import p448t8.Util5;
import p458u8.C7310c;

/* JADX INFO: renamed from: r8.g, reason: use source file name */
/* JADX INFO: compiled from: MarkerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class MarkerFactory {

    /* JADX INFO: renamed from: a */
    public static IMarkerFactory f20133a;

    static {
        try {
            f20133a = m23815a();
        } catch (Exception e9) {
            Util5.m25087d("Unexpected failure while binding MarkerFactory", e9);
        } catch (NoClassDefFoundError unused) {
            f20133a = new BasicMarkerFactory();
        }
    }

    /* JADX INFO: renamed from: a */
    public static IMarkerFactory m23815a() {
        try {
            return C7310c.m25412b().m25413a();
        } catch (NoSuchMethodError unused) {
            return C7310c.f21056b.m25413a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static Marker2 m23816b(String str) {
        return f20133a.mo23789a(str);
    }
}
