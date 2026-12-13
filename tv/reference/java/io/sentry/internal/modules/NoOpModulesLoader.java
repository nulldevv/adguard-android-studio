package io.sentry.internal.modules;

import java.util.Map;

/* JADX INFO: renamed from: io.sentry.internal.modules.e, reason: use source file name */
/* JADX INFO: compiled from: NoOpModulesLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class NoOpModulesLoader implements IModulesLoader {

    /* JADX INFO: renamed from: a */
    public static final NoOpModulesLoader f15506a = new NoOpModulesLoader();

    /* JADX INFO: renamed from: b */
    public static NoOpModulesLoader m17627b() {
        return f15506a;
    }

    @Override // io.sentry.internal.modules.IModulesLoader
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo17620a() {
        return null;
    }
}
