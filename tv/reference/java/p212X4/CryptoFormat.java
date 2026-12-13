package p212X4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p355k5.Keyset;
import p355k5.OutputPrefixType;

/* JADX INFO: renamed from: X4.d, reason: use source file name */
/* JADX INFO: compiled from: CryptoFormat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CryptoFormat {

    /* JADX INFO: renamed from: a */
    public static final byte[] f6290a = new byte[0];

    /* JADX INFO: renamed from: X4.d$a */
    /* JADX INFO: compiled from: CryptoFormat.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6291a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f6291a = iArr;
            try {
                iArr[OutputPrefixType.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6291a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6291a[OutputPrefixType.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6291a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m7555a(Keyset.c cVar) throws GeneralSecurityException {
        int i9 = a.f6291a[cVar.m19379c0().ordinal()];
        if (i9 == 1 || i9 == 2) {
            return ByteBuffer.allocate(5).put((byte) 0).putInt(cVar.m19378b0()).array();
        }
        if (i9 == 3) {
            return ByteBuffer.allocate(5).put((byte) 1).putInt(cVar.m19378b0()).array();
        }
        if (i9 == 4) {
            return f6290a;
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }
}
