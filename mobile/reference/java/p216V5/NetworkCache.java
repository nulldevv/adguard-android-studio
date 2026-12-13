package p216V5;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import io.sentry.instrumentation.file.SentryFileInputStream;
import io.sentry.instrumentation.file.SentryFileOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p246Y5.Logger3;

/* JADX INFO: renamed from: V5.g, reason: use source file name */
/* JADX INFO: compiled from: NetworkCache.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NetworkCache {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LottieNetworkCacheProvider f11242a;

    public NetworkCache(@NonNull LottieNetworkCacheProvider lottieNetworkCacheProvider) {
        this.f11242a = lottieNetworkCacheProvider;
    }

    /* JADX INFO: renamed from: b */
    public static String m12692b(String str, FileExtension fileExtension, boolean z9) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z9 ? fileExtension.tempExtension() : fileExtension.extension);
        return sb.toString();
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public Pair<FileExtension, InputStream> m12693a(String str) {
        try {
            File fileM12694c = m12694c(str);
            if (fileM12694c == null) {
                return null;
            }
            FileInputStream fileInputStreamM31775a = SentryFileInputStream.b.m31775a(new FileInputStream(fileM12694c), fileM12694c);
            FileExtension fileExtension = fileM12694c.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : FileExtension.JSON;
            Logger3.m13822a("Cache hit for " + str + " at " + fileM12694c.getAbsolutePath());
            return new Pair<>(fileExtension, fileInputStreamM31775a);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final File m12694c(String str) {
        File file = new File(m12695d(), m12692b(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m12695d(), m12692b(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final File m12695d() {
        File fileMo12691b = this.f11242a.mo12691b();
        if (fileMo12691b.isFile()) {
            fileMo12691b.delete();
        }
        if (!fileMo12691b.exists()) {
            fileMo12691b.mkdirs();
        }
        return fileMo12691b;
    }

    /* JADX INFO: renamed from: e */
    public void m12696e(String str, FileExtension fileExtension) {
        File file = new File(m12695d(), m12692b(str, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        Logger3.m13822a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        Logger3.m13824c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* JADX INFO: renamed from: f */
    public File m12697f(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(m12695d(), m12692b(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStreamM31789a = SentryFileOutputStream.b.m31789a(new FileOutputStream(file), file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        fileOutputStreamM31789a.flush();
                        fileOutputStreamM31789a.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStreamM31789a.write(bArr, 0, i10);
                }
            } catch (Throwable th) {
                fileOutputStreamM31789a.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }
}
