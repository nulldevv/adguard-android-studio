package p443p6;

import java.security.GeneralSecurityException;
import p333f6.TinkFips;
import p432o6.RegistryConfig;

/* JADX INFO: renamed from: p6.d, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class StreamingAeadConfig {

    /* JADX INFO: renamed from: a */
    public static final String f39141a = new AesCtrHmacStreamingKeyManager().mo16212d();

    /* JADX INFO: renamed from: b */
    public static final String f39142b = new AesGcmHkdfStreamingKeyManager().mo16212d();

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final RegistryConfig f39143c = RegistryConfig.m36482W();

    /* JADX INFO: renamed from: d */
    public static final RegistryConfig f39144d = RegistryConfig.m36482W();

    static {
        try {
            m37290a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m37290a() {
        m37291b();
    }

    /* JADX INFO: renamed from: b */
    public static void m37291b() {
        StreamingAeadWrapper.m37293d();
        if (TinkFips.m28166a()) {
            return;
        }
        AesCtrHmacStreamingKeyManager.m37266p(true);
        AesGcmHkdfStreamingKeyManager.m37279p(true);
    }
}
