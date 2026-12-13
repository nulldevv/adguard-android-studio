package p391k9;

import java.util.Locale;

/* JADX INFO: renamed from: k9.b, reason: use source file name */
/* JADX INFO: compiled from: Normalizer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Normalizer {
    /* JADX INFO: renamed from: a */
    public static String m34188a(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    /* JADX INFO: renamed from: b */
    public static String m34189b(String str) {
        return m34188a(str).trim();
    }

    /* JADX INFO: renamed from: c */
    public static String m34190c(String str, boolean z9) {
        return z9 ? m34188a(str) : m34189b(str);
    }
}
