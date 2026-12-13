package p388k6;

import java.security.GeneralSecurityException;
import p333f6.TinkFips;
import p432o6.RegistryConfig;

/* JADX INFO: renamed from: k6.o, reason: use source file name */
/* JADX INFO: compiled from: MacConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class MacConfig {

    /* JADX INFO: renamed from: a */
    public static final String f36549a = new HmacKeyManager().mo16212d();

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final RegistryConfig f36550b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final RegistryConfig f36551c;

    /* JADX INFO: renamed from: d */
    @Deprecated
    public static final RegistryConfig f36552d;

    static {
        RegistryConfig registryConfigM36482W = RegistryConfig.m36482W();
        f36550b = registryConfigM36482W;
        f36551c = registryConfigM36482W;
        f36552d = registryConfigM36482W;
        try {
            m33842a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m33842a() {
        m33843b();
    }

    /* JADX INFO: renamed from: b */
    public static void m33843b() {
        MacWrapper.m33846f();
        ChunkedMacWrapper.m33802d();
        HmacKeyManager.m33814p(true);
        if (TinkFips.m28166a()) {
            return;
        }
        AesCmacKeyManager.m33777o(true);
    }
}
