package p305f5;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p212X4.Key2;
import p212X4.SecretKeyAccess;
import p355k5.KeyData;
import p355k5.OutputPrefixType;

/* JADX INFO: renamed from: f5.e, reason: use source file name */
/* JADX INFO: compiled from: LegacyProtoKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyProtoKey extends Key2 {

    /* JADX INFO: renamed from: a */
    public final ProtoKeySerialization f13179a;

    /* JADX INFO: renamed from: f5.e$a */
    /* JADX INFO: compiled from: LegacyProtoKey.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13180a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f13181b;

        static {
            int[] iArr = new int[KeyData.c.values().length];
            f13181b = iArr;
            try {
                iArr[KeyData.c.SYMMETRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13181b[KeyData.c.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[OutputPrefixType.values().length];
            f13180a = iArr2;
            try {
                iArr2[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13180a[OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13180a[OutputPrefixType.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13180a[OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public LegacyProtoKey(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        m14852a(protoKeySerialization, secretKeyAccess);
        this.f13179a = protoKeySerialization;
    }

    /* JADX INFO: renamed from: a */
    public static void m14852a(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        int i9 = a.f13181b[protoKeySerialization.m14900d().ordinal()];
        if (i9 == 1 || i9 == 2) {
            SecretKeyAccess.m7665b(secretKeyAccess);
        }
    }
}
