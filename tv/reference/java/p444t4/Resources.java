package p444t4;

import java.io.InputStream;
import p496y6.Closeable;
import p496y6.IOStreams;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t4.r, reason: use source file name */
/* JADX INFO: compiled from: Resources.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m19802d2 = {"Lt4/r;", "", "<init>", "()V", "", "path", "", "a", "(Ljava/lang/String;)[B", "LF2/n;", "b", "LF2/n;", "()LF2/n;", "_LOG", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Resources {

    /* JADX INFO: renamed from: a */
    public static final Resources f20792a = new Resources();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 _LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Resources.class));

    /* JADX INFO: renamed from: a */
    public final byte[] m24738a(String path) {
        Intrinsics.m19859f(path, "path");
        Logger2 logger2 = _LOG;
        try {
            InputStream resourceAsStream = Resources.class.getResourceAsStream("/assets" + path);
            if (resourceAsStream == null) {
                return null;
            }
            Intrinsics.m19856c(resourceAsStream);
            try {
                byte[] bArrM26206c = IOStreams.m26206c(resourceAsStream);
                Closeable.m26207a(resourceAsStream, null);
                return bArrM26206c;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m26207a(resourceAsStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            logger2.error("The error occurred while getting the APK resource as a byte array by the '" + path + "' path", th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Logger2 m24739b() {
        return _LOG;
    }
}
