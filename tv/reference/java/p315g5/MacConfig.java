package p315g5;

import java.security.GeneralSecurityException;
import p254b5.TinkFips;
import p355k5.RegistryConfig;

/* JADX INFO: renamed from: g5.o, reason: use source file name */
/* JADX INFO: compiled from: MacConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class MacConfig {

    /* JADX INFO: renamed from: a */
    public static final String f13488a = new HmacKeyManager().mo8116d();

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final RegistryConfig f13489b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final RegistryConfig f13490c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public static final RegistryConfig f13491d;

    static {
        RegistryConfig registryConfigM19448W = RegistryConfig.m19448W();
        f13489b = registryConfigM19448W;
        f13490c = registryConfigM19448W;
        f13491d = registryConfigM19448W;
        try {
            m15176a();
        } catch (GeneralSecurityException e9) {
            throw new ExceptionInInitializerError(e9);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m15176a() {
        m15177b();
    }

    /* JADX INFO: renamed from: b */
    public static void m15177b() {
        MacWrapper.m15180f();
        ChunkedMacWrapper.m15136d();
        HmacKeyManager.m15148p(true);
        if (TinkFips.m10025a()) {
            return;
        }
        AesCmacKeyManager.m15111o(true);
    }
}
