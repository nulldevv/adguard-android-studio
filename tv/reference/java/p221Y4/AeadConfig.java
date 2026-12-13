package p221Y4;

import java.security.GeneralSecurityException;
import p254b5.TinkFips;
import p315g5.MacConfig;
import p355k5.RegistryConfig;

/* JADX INFO: renamed from: Y4.a, reason: use source file name */
/* JADX INFO: compiled from: AeadConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AeadConfig {

    /* JADX INFO: renamed from: a */
    public static final String f6556a = new AesCtrHmacAeadKeyManager().mo8116d();

    /* JADX INFO: renamed from: b */
    public static final String f6557b = new AesGcmKeyManager().mo8116d();

    /* JADX INFO: renamed from: c */
    public static final String f6558c = new AesGcmSivKeyManager().mo8116d();

    /* JADX INFO: renamed from: d */
    public static final String f6559d = new AesEaxKeyManager().mo8116d();

    /* JADX INFO: renamed from: e */
    public static final String f6560e = new KmsAeadKeyManager().mo8116d();

    /* JADX INFO: renamed from: f */
    public static final String f6561f = new KmsEnvelopeAeadKeyManager().mo8116d();

    /* JADX INFO: renamed from: g */
    public static final String f6562g = new ChaCha20Poly1305KeyManager().mo8116d();

    /* JADX INFO: renamed from: h */
    public static final String f6563h = new XChaCha20Poly1305KeyManager().mo8116d();

    /* JADX INFO: renamed from: i */
    @Deprecated
    public static final RegistryConfig f6564i;

    /* JADX INFO: renamed from: j */
    @Deprecated
    public static final RegistryConfig f6565j;

    /* JADX INFO: renamed from: k */
    @Deprecated
    public static final RegistryConfig f6566k;

    static {
        RegistryConfig registryConfigM19448W = RegistryConfig.m19448W();
        f6564i = registryConfigM19448W;
        f6565j = registryConfigM19448W;
        f6566k = registryConfigM19448W;
        try {
            m8159a();
        } catch (GeneralSecurityException e9) {
            throw new ExceptionInInitializerError(e9);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m8159a() {
        m8160b();
    }

    /* JADX INFO: renamed from: b */
    public static void m8160b() {
        AeadWrapper.m8162e();
        MacConfig.m15177b();
        AesCtrHmacAeadKeyManager.m8167p(true);
        AesGcmKeyManager.m8225o(true);
        if (TinkFips.m10025a()) {
            return;
        }
        AesEaxKeyManager.m8193o(true);
        AesGcmSivKeyManager.m8258p(true);
        ChaCha20Poly1305KeyManager.m8280m(true);
        KmsAeadKeyManager.m8115m(true);
        KmsEnvelopeAeadKeyManager.m8133m(true);
        XChaCha20Poly1305KeyManager.m8143m(true);
    }
}
