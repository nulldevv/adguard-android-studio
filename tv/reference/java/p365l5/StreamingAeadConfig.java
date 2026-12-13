package p365l5;

import java.security.GeneralSecurityException;
import p254b5.TinkFips;
import p355k5.RegistryConfig;

/* JADX INFO: renamed from: l5.d, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class StreamingAeadConfig {

    /* JADX INFO: renamed from: a */
    public static final String f17549a = new AesCtrHmacStreamingKeyManager().mo8116d();

    /* JADX INFO: renamed from: b */
    public static final String f17550b = new AesGcmHkdfStreamingKeyManager().mo8116d();

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final RegistryConfig f17551c = RegistryConfig.m19448W();

    /* JADX INFO: renamed from: d */
    public static final RegistryConfig f17552d = RegistryConfig.m19448W();

    static {
        try {
            m20028a();
        } catch (GeneralSecurityException e9) {
            throw new ExceptionInInitializerError(e9);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m20028a() {
        m20029b();
    }

    /* JADX INFO: renamed from: b */
    public static void m20029b() {
        StreamingAeadWrapper.m20031d();
        if (TinkFips.m10025a()) {
            return;
        }
        AesCtrHmacStreamingKeyManager.m20004p(true);
        AesGcmHkdfStreamingKeyManager.m20017p(true);
    }
}
