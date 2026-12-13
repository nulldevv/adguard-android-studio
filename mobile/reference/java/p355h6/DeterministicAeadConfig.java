package p355h6;

import java.security.GeneralSecurityException;
import p333f6.TinkFips;
import p432o6.RegistryConfig;

/* JADX INFO: renamed from: h6.b, reason: use source file name */
/* JADX INFO: compiled from: DeterministicAeadConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DeterministicAeadConfig {

    /* JADX INFO: renamed from: a */
    public static final String f32821a = new AesSivKeyManager().mo16212d();

    /* JADX INFO: renamed from: b */
    @Deprecated
    public static final RegistryConfig f32822b = RegistryConfig.m36482W();

    /* JADX INFO: renamed from: c */
    @Deprecated
    public static final RegistryConfig f32823c = RegistryConfig.m36482W();

    static {
        try {
            m29586a();
        } catch (GeneralSecurityException e10) {
            throw new ExceptionInInitializerError(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m29586a() {
        DeterministicAeadWrapper.m29588e();
        if (TinkFips.m28166a()) {
            return;
        }
        AesSivKeyManager.m29578m(true);
    }
}
