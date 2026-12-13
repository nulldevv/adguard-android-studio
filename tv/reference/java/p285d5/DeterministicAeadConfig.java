package p285d5;

import java.security.GeneralSecurityException;
import p254b5.TinkFips;
import p355k5.RegistryConfig;

/* JADX INFO: renamed from: d5.b, reason: use source file name */
/* JADX INFO: compiled from: DeterministicAeadConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DeterministicAeadConfig {

    /* JADX INFO: renamed from: a */
    public static final String f12127a = new AesSivKeyManager().mo8116d();

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final RegistryConfig f12128b = RegistryConfig.m19448W();

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final RegistryConfig f12129c = RegistryConfig.m19448W();

    static {
        try {
            m14360a();
        } catch (GeneralSecurityException e9) {
            throw new ExceptionInInitializerError(e9);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m14360a() {
        DeterministicAeadWrapper.m14362e();
        if (TinkFips.m10025a()) {
            return;
        }
        AesSivKeyManager.m14352m(true);
    }
}
