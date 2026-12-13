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
/* JADX INFO: loaded from: classes3.dex */
public final class AssetsDebugMetaLoader implements IDebugMetaLoader {

    /* JADX INFO: renamed from: a */
    public final Context f34508a;

    /* JADX INFO: renamed from: b */
    public final ILogger f34509b;

    public AssetsDebugMetaLoader(Context context, ILogger iLogger) {
        this.f34508a = ContextUtils2.m30824a(context);
        this.f34509b = iLogger;
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    /* JADX INFO: renamed from: a */
    public List<Properties> mo30929a() {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.f34508a.getAssets().open(DebugMetaPropertiesApplier.f35862a));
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
        } catch (FileNotFoundException e10) {
            this.f34509b.mo30035a(SentryLevel.INFO, e10, "%s file was not found.", DebugMetaPropertiesApplier.f35862a);
            return null;
        } catch (IOException e11) {
            this.f34509b.mo30036b(SentryLevel.ERROR, "Error getting Proguard UUIDs.", e11);
            return null;
        } catch (RuntimeException e12) {
            this.f34509b.mo30035a(SentryLevel.ERROR, e12, "%s file is malformed.", DebugMetaPropertiesApplier.f35862a);
            return null;
        }
    }
}
