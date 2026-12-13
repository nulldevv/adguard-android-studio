package p212X4;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: X4.y, reason: use source file name */
/* JADX INFO: compiled from: SecretKeyAccess.java */
/* JADX INFO: loaded from: classes2.dex */
public final class SecretKeyAccess {

    /* JADX INFO: renamed from: a */
    public static final SecretKeyAccess f6340a = new SecretKeyAccess();

    /* JADX INFO: renamed from: a */
    public static SecretKeyAccess m7664a() {
        return f6340a;
    }

    /* JADX INFO: renamed from: b */
    public static SecretKeyAccess m7665b(@Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        if (secretKeyAccess != null) {
            return secretKeyAccess;
        }
        throw new GeneralSecurityException("SecretKeyAccess is required");
    }
}
