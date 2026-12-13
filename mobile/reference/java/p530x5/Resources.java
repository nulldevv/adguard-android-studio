package p530x5;

import java.io.InputStream;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p455q7.Closeable;
import p455q7.IOStreams;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x5.r, reason: use source file name */
/* JADX INFO: compiled from: Resources.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lx5/r;", "", "<init>", "()V", "", "path", "", "a", "(Ljava/lang/String;)[B", "LC3/n;", "b", "LC3/n;", "()LC3/n;", "_LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Resources {

    /* JADX INFO: renamed from: a */
    public static final Resources f41797a = new Resources();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 _LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(Resources.class));

    /* JADX INFO: renamed from: a */
    public final byte[] m39929a(String path) {
        Intrinsics3.m34267g(path, "path");
        Logger2 logger2 = _LOG;
        try {
            InputStream resourceAsStream = Resources.class.getResourceAsStream("/assets" + path);
            if (resourceAsStream == null) {
                return null;
            }
            Intrinsics3.m34264d(resourceAsStream);
            try {
                byte[] bArrM37580c = IOStreams.m37580c(resourceAsStream);
                Closeable.m37581a(resourceAsStream, null);
                return bArrM37580c;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(resourceAsStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            logger2.error("The error occurred while getting the APK resource as a byte array by the '" + path + "' path", th3);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Logger2 m39930b() {
        return _LOG;
    }
}
