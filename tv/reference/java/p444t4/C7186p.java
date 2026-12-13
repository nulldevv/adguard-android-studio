package p444t4;

import java.io.InputStream;
import p003A2.InputStreamExtensions;
import p197V7.Charsets;
import p496y6.Closeable;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.p */
/* JADX INFO: compiled from: PlatformSpecificAssetsProvider.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lt4/p;", "", "<init>", "()V", "", "filePath", "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)[B", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class C7186p {
    /* JADX INFO: renamed from: a */
    public final String m24731a(String filePath) {
        String strM95a;
        Intrinsics.m19859f(filePath, "filePath");
        String str = "/assets" + filePath;
        Logger2 logger2M24739b = Resources.f20792a.m24739b();
        try {
            InputStream resourceAsStream = Resources.class.getResourceAsStream(str);
            if (resourceAsStream != null) {
                Intrinsics.m19856c(resourceAsStream);
                try {
                    strM95a = InputStreamExtensions.m95a(resourceAsStream, Charsets.UTF_8);
                    Closeable.m26207a(resourceAsStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Closeable.m26207a(resourceAsStream, th);
                        throw th2;
                    }
                }
            } else {
                strM95a = null;
            }
        } catch (Throwable th3) {
            logger2M24739b.error("The error occurred while getting the APK resource as a string by the '" + str + "' path", th3);
        }
        if (strM95a != null) {
            return strM95a;
        }
        AssetsProvider.f20767a.m24703c().warn("The asset file '" + filePath + "' hasn't been found, can't read it, returning null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m24732b(String filePath) {
        Intrinsics.m19859f(filePath, "filePath");
        byte[] bArrM24738a = Resources.f20792a.m24738a(filePath);
        if (bArrM24738a != null) {
            return bArrM24738a;
        }
        AssetsProvider.f20767a.m24703c().warn("The asset file '" + filePath + "' hasn't been found, can't read it, returning null");
        return null;
    }
}
