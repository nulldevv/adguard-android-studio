package io.sentry.cache;

import io.sentry.JsonDeserializer2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: io.sentry.cache.d, reason: use source file name */
/* JADX INFO: compiled from: CacheUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CacheUtils {

    /* JADX INFO: renamed from: a */
    public static final Charset f15334a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static void m17390a(SentryOptions sentryOptions, String str, String str2) {
        File fileM17391b = m17391b(sentryOptions, str);
        if (fileM17391b == null) {
            sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "Cache dir is not set, cannot delete from scope cache", new Object[0]);
            return;
        }
        File file = new File(fileM17391b, str2);
        if (file.exists()) {
            sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Deleting %s from scope cache", str2);
            if (file.delete()) {
                return;
            }
            sentryOptions.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: b */
    public static File m17391b(SentryOptions sentryOptions, String str) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null) {
            return null;
        }
        File file = new File(cacheDirPath, str);
        file.mkdirs();
        return file;
    }

    /* JADX INFO: renamed from: c */
    public static <T, R> T m17392c(SentryOptions sentryOptions, String str, String str2, Class<T> cls, JsonDeserializer2<R> jsonDeserializer2) {
        File fileM17391b = m17391b(sentryOptions, str);
        if (fileM17391b == null) {
            sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "Cache dir is not set, cannot read from scope cache", new Object[0]);
            return null;
        }
        File file = new File(fileM17391b, str2);
        if (file.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f15334a));
                try {
                    if (jsonDeserializer2 == null) {
                        T t9 = (T) sentryOptions.getSerializer().mo16001c(bufferedReader, cls);
                        bufferedReader.close();
                        return t9;
                    }
                    T t10 = (T) sentryOptions.getSerializer().mo16003e(bufferedReader, cls, jsonDeserializer2);
                    bufferedReader.close();
                    return t10;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                sentryOptions.getLogger().mo15855a(SentryLevel.ERROR, th3, "Error reading entity from scope cache: %s", str2);
            }
        } else {
            sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "No entry stored for %s", str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static <T> void m17393d(SentryOptions sentryOptions, T t9, String str, String str2) {
        File fileM17391b = m17391b(sentryOptions, str);
        if (fileM17391b == null) {
            sentryOptions.getLogger().mo15857c(SentryLevel.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return;
        }
        File file = new File(fileM17391b, str2);
        if (file.exists()) {
            sentryOptions.getLogger().mo15857c(SentryLevel.DEBUG, "Overwriting %s in scope cache", str2);
            if (!file.delete()) {
                sentryOptions.getLogger().mo15857c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f15334a));
                try {
                    sentryOptions.getSerializer().mo15999a(t9, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            sentryOptions.getLogger().mo15855a(SentryLevel.ERROR, th5, "Error persisting entity: %s", str2);
        }
    }
}
