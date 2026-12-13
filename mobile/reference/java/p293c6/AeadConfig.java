package p293c6;

import java.security.GeneralSecurityException;
import p333f6.TinkFips;
import p388k6.MacConfig;
import p432o6.RegistryConfig;

/* JADX INFO: renamed from: c6.a, reason: use source file name */
/* JADX INFO: compiled from: AeadConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AeadConfig {

    /* JADX INFO: renamed from: a */
    public static final String f14796a = new AesCtrHmacAeadKeyManager().mo16212d();

    /* JADX INFO: renamed from: b */
    public static final String f14797b = new AesGcmKeyManager().mo16212d();

    /* JADX INFO: renamed from: c */
    public static final String f14798c = new AesGcmSivKeyManager().mo16212d();

    /* JADX INFO: renamed from: d */
    public static final String f14799d = new AesEaxKeyManager().mo16212d();

    /* JADX INFO: renamed from: e */
    public static final String f14800e = new KmsAeadKeyManager().mo16212d();

    /* JADX INFO: renamed from: f */
    public static final String f14801f = new KmsEnvelopeAeadKeyManager().mo16212d();

    /* JADX INFO: renamed from: g */
    public static final String f14802g = new ChaCha20Poly1305KeyManager().mo16212d();

    /* JADX INFO: renamed from: h */
    public static final String f14803h = new XChaCha20Poly1305KeyManager().mo16212d();

    /* JADX INFO: renamed from: i */
    @Deprecated
    public static final RegistryConfig f14804i;

    /* JADX INFO: renamed from: j */
    @Deprecated
    public static final RegistryConfig f14805j;

    /* JADX INFO: renamed from: k */
    @Deprecated
    public static final RegistryConfig f14806k;

    static {
        RegistryConfig registryConfigM36482W = RegistryConfig.m36482W();
        f14804i = registryConfigM36482W;
        f14805j = registryConfigM36482W;
        f14806k = registryConfigM36482W;
        try {
            m16255a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m16255a() {
        m16256b();
    }

    /* JADX INFO: renamed from: b */
    public static void m16256b() {
        AeadWrapper.m16258e();
        MacConfig.m33843b();
        AesCtrHmacAeadKeyManager.m16263p(true);
        AesGcmKeyManager.m16321o(true);
        if (TinkFips.m28166a()) {
            return;
        }
        AesEaxKeyManager.m16289o(true);
        AesGcmSivKeyManager.m16354p(true);
        ChaCha20Poly1305KeyManager.m16376m(true);
        KmsAeadKeyManager.m16211m(true);
        KmsEnvelopeAeadKeyManager.m16229m(true);
        XChaCha20Poly1305KeyManager.m16239m(true);
    }
}
