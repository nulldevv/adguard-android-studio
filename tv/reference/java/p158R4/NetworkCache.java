package p158R4;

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
import p185U4.Logger3;

/* JADX INFO: renamed from: R4.g, reason: use source file name */
/* JADX INFO: compiled from: NetworkCache.java */
/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class NetworkCache {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final LottieNetworkCacheProvider f5061a;

    public NetworkCache(@NonNull LottieNetworkCacheProvider lottieNetworkCacheProvider) {
        this.f5061a = lottieNetworkCacheProvider;
    }

    /* JADX INFO: renamed from: b */
    public static String m5735b(String str, FileExtension fileExtension, boolean z9) {
        StringBuilder sb = new StringBuilder();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        sb.append(z9 ? fileExtension.tempExtension() : fileExtension.extension);
        return sb.toString();
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public Pair<FileExtension, InputStream> m5736a(String str) {
        try {
            File fileM5737c = m5737c(str);
            if (fileM5737c == null) {
                return null;
            }
            FileInputStream fileInputStreamM17595a = SentryFileInputStream.b.m17595a(new FileInputStream(fileM5737c), fileM5737c);
            FileExtension fileExtension = fileM5737c.getAbsolutePath().endsWith(".zip") ? FileExtension.ZIP : FileExtension.JSON;
            Logger3.m6531a("Cache hit for " + str + " at " + fileM5737c.getAbsolutePath());
            return new Pair<>(fileExtension, fileInputStreamM17595a);
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final File m5737c(String str) {
        File file = new File(m5738d(), m5735b(str, FileExtension.JSON, false));
        if (file.exists()) {
            return file;
        }
        File file2 = new File(m5738d(), m5735b(str, FileExtension.ZIP, false));
        if (file2.exists()) {
            return file2;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final File m5738d() {
        File fileMo5734b = this.f5061a.mo5734b();
        if (fileMo5734b.isFile()) {
            fileMo5734b.delete();
        }
        if (!fileMo5734b.exists()) {
            fileMo5734b.mkdirs();
        }
        return fileMo5734b;
    }

    /* JADX INFO: renamed from: e */
    public void m5739e(String str, FileExtension fileExtension) {
        File file = new File(m5738d(), m5735b(str, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        Logger3.m6531a("Copying temp file to real file (" + file2 + ")");
        if (zRenameTo) {
            return;
        }
        Logger3.m6533c("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
    }

    /* JADX INFO: renamed from: f */
    public File m5740f(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(m5738d(), m5735b(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStreamM17609a = SentryFileOutputStream.b.m17609a(new FileOutputStream(file), file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i9 = inputStream.read(bArr);
                    if (i9 == -1) {
                        fileOutputStreamM17609a.flush();
                        fileOutputStreamM17609a.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStreamM17609a.write(bArr, 0, i9);
                }
            } catch (Throwable th) {
                fileOutputStreamM17609a.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }
}
