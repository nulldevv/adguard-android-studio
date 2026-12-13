package p212X4;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: X4.s, reason: use source file name */
/* JADX INFO: compiled from: KmsClients.java */
/* JADX INFO: loaded from: classes2.dex */
public final class KmsClients {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArrayList<KmsClient> f6314a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a */
    public static KmsClient m7619a(String str) throws GeneralSecurityException {
        for (KmsClient kmsClient : f6314a) {
            if (kmsClient.mo7617a(str)) {
                return kmsClient;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: " + str);
    }
}
