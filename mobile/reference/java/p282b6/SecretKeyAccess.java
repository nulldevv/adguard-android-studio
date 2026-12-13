package p282b6;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: b6.y, reason: use source file name */
/* JADX INFO: compiled from: SecretKeyAccess.java */
/* JADX INFO: loaded from: classes3.dex */
public final class SecretKeyAccess {

    /* JADX INFO: renamed from: a */
    public static final SecretKeyAccess f14313a = new SecretKeyAccess();

    /* JADX INFO: renamed from: a */
    public static SecretKeyAccess m15672a() {
        return f14313a;
    }

    /* JADX INFO: renamed from: b */
    public static SecretKeyAccess m15673b(@Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (secretKeyAccess != null) {
            return secretKeyAccess;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
