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
/* JADX INFO: loaded from: classes3.dex */
public abstract class ModulesLoader implements IModulesLoader {

    /* JADX INFO: renamed from: c */
    public static final Charset f35355c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final ILogger f35356a;

    /* JADX INFO: renamed from: b */
    public Map<String, String> f35357b = null;

    public ModulesLoader(ILogger iLogger) {
        this.f35356a = iLogger;
    }

    @Override // io.sentry.internal.modules.IModulesLoader
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo31800a() {
        Map<String, String> map = this.f35357b;
        if (map != null) {
            return map;
        }
        Map<String, String> mapMo30971b = mo30971b();
        this.f35357b = mapMo30971b;
        return mapMo30971b;
    }

    /* JADX INFO: renamed from: b */
    public abstract Map<String, String> mo30971b();

    /* JADX INFO: renamed from: c */
    public Map<String, String> m31806c(InputStream inputStream) {
        TreeMap treeMap = new TreeMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, f35355c));
            try {
                for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                    int iLastIndexOf = line.lastIndexOf(58);
                    treeMap.put(line.substring(0, iLastIndexOf), line.substring(iLastIndexOf + 1));
                }
                this.f35356a.mo30037c(SentryLevel.DEBUG, "Extracted %d modules from resources.", Integer.valueOf(treeMap.size()));
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e10) {
            this.f35356a.mo30036b(SentryLevel.ERROR, "Error extracting modules.", e10);
        } catch (RuntimeException e11) {
            this.f35356a.mo30035a(SentryLevel.ERROR, e11, "%s file is malformed.", "sentry-external-modules.txt");
        }
        return treeMap;
    }
}
