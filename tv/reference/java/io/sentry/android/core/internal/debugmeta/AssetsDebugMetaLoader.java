package io.sentry.android.core.internal.debugmeta;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.android.core.ContextUtils2;
import io.sentry.internal.debugmeta.IDebugMetaLoader;
import io.sentry.util.DebugMetaPropertiesApplier;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.android.core.internal.debugmeta.a, reason: use source file name */
/* JADX INFO: compiled from: AssetsDebugMetaLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AssetsDebugMetaLoader implements IDebugMetaLoader {

    /* JADX INFO: renamed from: a */
    public final Context f14656a;

    /* JADX INFO: renamed from: b */
    public final ILogger f14657b;

    public AssetsDebugMetaLoader(Context context, ILogger iLogger) {
        this.f14656a = ContextUtils2.m16644a(context);
        this.f14657b = iLogger;
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    /* JADX INFO: renamed from: a */
    public List<Properties> mo16749a() {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f14656a.getAssets().open(DebugMetaPropertiesApplier.f16010a));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                List<Properties> listSingletonList = Collections.singletonList(properties);
                bufferedInputStream.close();
                return listSingletonList;
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e9) {
            this.f14657b.mo15855a(SentryLevel.INFO, e9, "%s file was not found.", DebugMetaPropertiesApplier.f16010a);
            return null;
        } catch (IOException e10) {
            this.f14657b.mo15856b(SentryLevel.ERROR, "Error getting Proguard UUIDs.", e10);
            return null;
        } catch (RuntimeException e11) {
            this.f14657b.mo15855a(SentryLevel.ERROR, e11, "%s file is malformed.", DebugMetaPropertiesApplier.f16010a);
            return null;
        }
    }
}
