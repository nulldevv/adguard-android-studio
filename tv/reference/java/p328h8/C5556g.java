package p328h8;

import java.io.InputStream;
import java.io.OutputStream;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: h8.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"h8/h", "h8/i"}, m19802d2 = {}, m19803k = 4, m19804mv = {1, 9, 0})
public final class C5556g {
    /* JADX INFO: renamed from: a */
    public static final BufferedSink m15464a(Sink sink) {
        return Okio.m15472a(sink);
    }

    /* JADX INFO: renamed from: b */
    public static final BufferedSource m15465b(Source2 source2) {
        return Okio.m15473b(source2);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m15466c(AssertionError assertionError) {
        return JvmOkio2.m15469a(assertionError);
    }

    /* JADX INFO: renamed from: d */
    public static final Sink m15467d(OutputStream outputStream) {
        return JvmOkio2.m15470b(outputStream);
    }

    /* JADX INFO: renamed from: e */
    public static final Source2 m15468e(InputStream inputStream) {
        return JvmOkio2.m15471c(inputStream);
    }
}
