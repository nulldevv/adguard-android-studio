package io.sentry.android.core.internal.modules;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.ContextUtils2;
import io.sentry.internal.modules.ModulesLoader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: io.sentry.android.core.internal.modules.a, reason: use source file name */
/* JADX INFO: compiled from: AssetsModulesLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AssetsModulesLoader extends ModulesLoader {

    /* JADX INFO: renamed from: d */
    public final Context f34538d;

    public AssetsModulesLoader(Context context, ILogger iLogger) {
        super(iLogger);
        this.f34538d = ContextUtils2.m30824a(context);
    }

    @Override // io.sentry.internal.modules.ModulesLoader
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo30971b() {
        TreeMap treeMap = new TreeMap();
        try {
            InputStream inputStreamOpen = this.f34538d.getAssets().open("sentry-external-modules.txt");
            try {
                Map<String, String> mapM31806c = m31806c(inputStreamOpen);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return mapM31806c;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            this.f35356a.mo30037c(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
            return treeMap;
        } catch (IOException e10) {
            this.f35356a.mo30036b(SentryLevel.ERROR, "Error extracting modules.", e10);
            return treeMap;
        }
    }
}
