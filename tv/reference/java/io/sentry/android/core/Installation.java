package io.sentry.android.core;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: renamed from: io.sentry.android.core.f0, reason: use source file name */
/* JADX INFO: compiled from: Installation.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Installation {

    /* JADX INFO: renamed from: a */
    public static String f14641a;

    /* JADX INFO: renamed from: b */
    public static final Charset f14642b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static synchronized String m16721a(Context context) {
        try {
            if (f14641a == null) {
                File file = new File(context.getFilesDir(), "INSTALLATION");
                try {
                    if (!file.exists()) {
                        String strM16723c = m16723c(file);
                        f14641a = strM16723c;
                        return strM16723c;
                    }
                    f14641a = m16722b(file);
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            return f14641a;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m16722b(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            String str = new String(bArr, f14642b);
            randomAccessFile.close();
            return str;
        } catch (Throwable th) {
            try {
                randomAccessFile.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m16723c(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            String string = UUID.randomUUID().toString();
            fileOutputStream.write(string.getBytes(f14642b));
            fileOutputStream.flush();
            fileOutputStream.close();
            return string;
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
