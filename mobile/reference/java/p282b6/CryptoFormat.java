package p282b6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p432o6.Keyset;
import p432o6.OutputPrefixType;

/* JADX INFO: renamed from: b6.d, reason: use source file name */
/* JADX INFO: compiled from: CryptoFormat.java */
/* JADX INFO: loaded from: classes3.dex */
public final class CryptoFormat {

    /* JADX INFO: renamed from: a */
    public static final byte[] f14263a = new byte[0];

    /* JADX INFO: renamed from: b6.d$a */
    /* JADX INFO: compiled from: CryptoFormat.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14264a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f14264a = iArr;
            try {
                iArr[OutputPrefixType.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14264a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14264a[OutputPrefixType.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14264a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m15563a(Keyset.c cVar) throws GeneralSecurityException {
        int i10 = a.f14264a[cVar.m36413c0().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return ByteBuffer.allocate(5).put((byte) 0).putInt(cVar.m36412b0()).array();
        }
        if (i10 == 3) {
            return ByteBuffer.allocate(5).put((byte) 1).putInt(cVar.m36412b0()).array();
        }
        if (i10 == 4) {
            return f14263a;
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }
}
