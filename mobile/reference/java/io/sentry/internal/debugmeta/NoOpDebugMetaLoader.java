package io.sentry.internal.debugmeta;

import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.internal.debugmeta.b, reason: use source file name */
/* JADX INFO: compiled from: NoOpDebugMetaLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpDebugMetaLoader implements IDebugMetaLoader {

    /* JADX INFO: renamed from: a */
    public static final NoOpDebugMetaLoader f35341a = new NoOpDebugMetaLoader();

    /* JADX INFO: renamed from: b */
    public static NoOpDebugMetaLoader m31793b() {
        return f35341a;
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    /* JADX INFO: renamed from: a */
    public List<Properties> mo30929a() {
        return null;
    }
}
