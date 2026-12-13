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
/* JADX INFO: loaded from: classes3.dex */
public final class Installation {

    /* JADX INFO: renamed from: a */
    public static String f34493a;

    /* JADX INFO: renamed from: b */
    public static final Charset f34494b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static synchronized String m30901a(Context context) {
        try {
            if (f34493a == null) {
                File file = new File(context.getFilesDir(), "INSTALLATION");
                try {
                    if (!file.exists()) {
                        String strM30903c = m30903c(file);
                        f34493a = strM30903c;
                        return strM30903c;
                    }
                    f34493a = m30902b(file);
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            return f34493a;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m30902b(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            String str = new String(bArr, f34494b);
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
    public static String m30903c(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            String string = UUID.randomUUID().toString();
            fileOutputStream.write(string.getBytes(f34494b));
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
