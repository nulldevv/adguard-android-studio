package p377j6;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p282b6.Key2;
import p282b6.SecretKeyAccess;
import p432o6.KeyData;
import p432o6.OutputPrefixType;

/* JADX INFO: renamed from: j6.e, reason: use source file name */
/* JADX INFO: compiled from: LegacyProtoKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LegacyProtoKey extends Key2 {

    /* JADX INFO: renamed from: a */
    public final ProtoKeySerialization f36051a;

    /* JADX INFO: renamed from: j6.e$a */
    /* JADX INFO: compiled from: LegacyProtoKey.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36052a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f36053b;

        static {
            int[] iArr = new int[KeyData.c.values().length];
            f36053b = iArr;
            try {
                iArr[KeyData.c.SYMMETRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36053b[KeyData.c.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[OutputPrefixType.values().length];
            f36052a = iArr2;
            try {
                iArr2[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36052a[OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36052a[OutputPrefixType.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36052a[OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public LegacyProtoKey(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        m33082a(protoKeySerialization, secretKeyAccess);
        this.f36051a = protoKeySerialization;
    }

    /* JADX INFO: renamed from: a */
    public static void m33082a(ProtoKeySerialization protoKeySerialization, @Nullable SecretKeyAccess secretKeyAccess) throws GeneralSecurityException {
        int i10 = a.f36053b[protoKeySerialization.m33130d().ordinal()];
        if (i10 == 1 || i10 == 2) {
            SecretKeyAccess.m15673b(secretKeyAccess);
        }
    }
}
