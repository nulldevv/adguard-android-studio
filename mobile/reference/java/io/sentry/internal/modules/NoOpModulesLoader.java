package io.sentry.internal.modules;

import java.util.Map;

/* JADX INFO: renamed from: io.sentry.internal.modules.e, reason: use source file name */
/* JADX INFO: compiled from: NoOpModulesLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class NoOpModulesLoader implements IModulesLoader {

    /* JADX INFO: renamed from: a */
    public static final NoOpModulesLoader f35358a = new NoOpModulesLoader();

    /* JADX INFO: renamed from: b */
    public static NoOpModulesLoader m31807b() {
        return f35358a;
    }

    @Override // io.sentry.internal.modules.IModulesLoader
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo31800a() {
        return null;
    }
}
