package p259Z8;

import java.io.InputStream;
import java.io.OutputStream;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Z8.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"Z8/h", "Z8/i"}, m34209d2 = {}, m34210k = 4, m34211mv = {1, 9, 0})
public final class C2707g {
    /* JADX INFO: renamed from: a */
    public static final BufferedSink m14184a(Sink sink) {
        return Okio.m14192a(sink);
    }

    /* JADX INFO: renamed from: b */
    public static final BufferedSource m14185b(Source2 source2) {
        return Okio.m14193b(source2);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m14186c(AssertionError assertionError) {
        return JvmOkio2.m14189a(assertionError);
    }

    /* JADX INFO: renamed from: d */
    public static final Sink m14187d(OutputStream outputStream) {
        return JvmOkio2.m14190b(outputStream);
    }

    /* JADX INFO: renamed from: e */
    public static final Source2 m14188e(InputStream inputStream) {
        return JvmOkio2.m14191c(inputStream);
    }
}
