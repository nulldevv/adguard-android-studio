package p282b6;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: b6.s, reason: use source file name */
/* JADX INFO: compiled from: KmsClients.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KmsClients {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArrayList<KmsClient> f14287a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a */
    public static KmsClient m15627a(String str) throws GeneralSecurityException {
        for (KmsClient kmsClient : f14287a) {
            if (kmsClient.mo15625a(str)) {
                return kmsClient;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
