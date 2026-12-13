package io.sentry.internal.debugmeta;

import java.util.List;
import java.util.Properties;

/* JADX INFO: renamed from: io.sentry.internal.debugmeta.b, reason: use source file name */
/* JADX INFO: compiled from: NoOpDebugMetaLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpDebugMetaLoader implements IDebugMetaLoader {

    /* JADX INFO: renamed from: a */
    public static final NoOpDebugMetaLoader f15489a = new NoOpDebugMetaLoader();

    /* JADX INFO: renamed from: b */
    public static NoOpDebugMetaLoader m17613b() {
        return f15489a;
    }

    @Override // io.sentry.internal.debugmeta.IDebugMetaLoader
    /* JADX INFO: renamed from: a */
    public List<Properties> mo16749a() {
        return null;
    }
}
