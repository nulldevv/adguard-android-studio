package io.sentry.config;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.config.e, reason: use source file name */
/* JADX INFO: compiled from: FilesystemPropertiesLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class FilesystemPropertiesLoader {

    /* JADX INFO: renamed from: a */
    public final String f15374a;

    /* JADX INFO: renamed from: b */
    public final ILogger f15375b;

    public FilesystemPropertiesLoader(String str, ILogger iLogger) {
        this.f15374a = str;
        this.f15375b = iLogger;
    }

    /* JADX INFO: renamed from: a */
    public Properties m17463a() {
        try {
            File file = new File(this.f15374a);
            if (!file.isFile() || !file.canRead()) {
                return null;
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                bufferedInputStream.close();
                return properties;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e9) {
            this.f15375b.mo15855a(SentryLevel.ERROR, e9, "Failed to load Sentry configuration from file: %s", this.f15374a);
            return null;
        }
    }
}
