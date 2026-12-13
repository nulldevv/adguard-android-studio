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
/* JADX INFO: loaded from: classes2.dex */
public final class AssetsModulesLoader extends ModulesLoader {

    /* JADX INFO: renamed from: d */
    public final Context f14686d;

    public AssetsModulesLoader(Context context, ILogger iLogger) {
        super(iLogger);
        this.f14686d = ContextUtils2.m16644a(context);
    }

    @Override // io.sentry.internal.modules.ModulesLoader
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo16791b() {
        TreeMap treeMap = new TreeMap();
        try {
            InputStream inputStreamOpen = this.f14686d.getAssets().open("sentry-external-modules.txt");
            try {
                Map<String, String> mapM17626c = m17626c(inputStreamOpen);
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return mapM17626c;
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
            this.f15504a.mo15857c(SentryLevel.INFO, "%s file was not found.", "sentry-external-modules.txt");
            return treeMap;
        } catch (IOException e9) {
            this.f15504a.mo15856b(SentryLevel.ERROR, "Error extracting modules.", e9);
            return treeMap;
        }
    }
}
