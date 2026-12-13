package p530x5;

import java.io.InputStream;
import kotlin.Logger2;
import p139N8.Charsets;
import p455q7.Closeable;
import p528x3.InputStreamExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.p */
/* JADX INFO: compiled from: PlatformSpecificAssetsProvider.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lx5/p;", "", "<init>", "()V", "", "filePath", "a", "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)[B", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class C10615p {
    /* JADX INFO: renamed from: a */
    public final String m39922a(String filePath) {
        String strM39825a;
        Intrinsics3.m34267g(filePath, "filePath");
        String str = "/assets" + filePath;
        Logger2 logger2M39930b = Resources.f41797a.m39930b();
        try {
            InputStream resourceAsStream = Resources.class.getResourceAsStream(str);
            if (resourceAsStream != null) {
                Intrinsics3.m34264d(resourceAsStream);
                try {
                    strM39825a = InputStreamExtensions.m39825a(resourceAsStream, Charsets.UTF_8);
                    Closeable.m37581a(resourceAsStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Closeable.m37581a(resourceAsStream, th);
                        throw th2;
                    }
                }
            } else {
                strM39825a = null;
            }
        } catch (Throwable th3) {
            logger2M39930b.error("The error occurred while getting the APK resource as a string by the '" + str + "' path", th3);
        }
        if (strM39825a != null) {
            return strM39825a;
        }
        AssetsProvider.f41761a.m39879c().warn("The asset file '" + filePath + "' hasn't been found, can't read it, returning null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m39923b(String filePath) {
        Intrinsics3.m34267g(filePath, "filePath");
        byte[] bArrM39929a = Resources.f41797a.m39929a(filePath);
        if (bArrM39929a != null) {
            return bArrM39929a;
        }
        AssetsProvider.f41761a.m39879c().warn("The asset file '" + filePath + "' hasn't been found, can't read it, returning null");
        return null;
    }
}
