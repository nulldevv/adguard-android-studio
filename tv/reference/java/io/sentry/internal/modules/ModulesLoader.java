package io.sentry.internal.modules;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.internal.modules.d, reason: use source file name */
/* JADX INFO: compiled from: ModulesLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ModulesLoader implements IModulesLoader {

    /* JADX INFO: renamed from: c */
    public static final Charset f15503c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final ILogger f15504a;

    /* JADX INFO: renamed from: b */
    public Map<String, String> f15505b = null;

    public ModulesLoader(ILogger iLogger) {
        this.f15504a = iLogger;
    }

    @Override // io.sentry.internal.modules.IModulesLoader
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo17620a() {
        Map<String, String> map = this.f15505b;
        if (map != null) {
            return map;
        }
        Map<String, String> mapMo16791b = mo16791b();
        this.f15505b = mapMo16791b;
        return mapMo16791b;
    }

    /* JADX INFO: renamed from: b */
    public abstract Map<String, String> mo16791b();

    /* JADX INFO: renamed from: c */
    public Map<String, String> m17626c(InputStream inputStream) {
        TreeMap treeMap = new TreeMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, f15503c));
            try {
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    int iLastIndexOf = line.lastIndexOf(58);
                    treeMap.put(line.substring(0, iLastIndexOf), line.substring(iLastIndexOf + 1));
                }
                this.f15504a.mo15857c(SentryLevel.DEBUG, "Extracted %d modules from resources.", Integer.valueOf(treeMap.size()));
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e9) {
            this.f15504a.mo15856b(SentryLevel.ERROR, "Error extracting modules.", e9);
        } catch (RuntimeException e10) {
            this.f15504a.mo15855a(SentryLevel.ERROR, e10, "%s file is malformed.", "sentry-external-modules.txt");
        }
        return treeMap;
    }
}
