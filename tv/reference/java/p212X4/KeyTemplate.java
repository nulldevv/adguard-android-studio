package p212X4;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import p355k5.KeyTemplate2;
import p355k5.OutputPrefixType;

/* JADX INFO: renamed from: X4.l, reason: use source file name */
/* JADX INFO: compiled from: KeyTemplate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyTemplate {

    /* JADX INFO: renamed from: a */
    public final KeyTemplate2 f6302a;

    /* JADX INFO: renamed from: X4.l$a */
    /* JADX INFO: compiled from: KeyTemplate.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6303a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f6304b;

        static {
            int[] iArr = new int[b.values().length];
            f6304b = iArr;
            try {
                iArr[b.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6304b[b.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6304b[b.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6304b[b.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[OutputPrefixType.values().length];
            f6303a = iArr2;
            try {
                iArr2[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6303a[OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6303a[OutputPrefixType.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6303a[OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: X4.l$b */
    /* JADX INFO: compiled from: KeyTemplate.java */
    public enum b {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    public KeyTemplate(KeyTemplate2 keyTemplate2) {
        this.f6302a = keyTemplate2;
    }

    /* JADX INFO: renamed from: a */
    public static KeyTemplate m7581a(String str, byte[] bArr, b bVar) {
        return new KeyTemplate(KeyTemplate2.m19341d0().m19350z(str).m19348A(ByteString.m13319e(bArr)).m19349y(m7582c(bVar)).build());
    }

    /* JADX INFO: renamed from: c */
    public static OutputPrefixType m7582c(b bVar) {
        int i9 = a.f6304b[bVar.ordinal()];
        if (i9 == 1) {
            return OutputPrefixType.TINK;
        }
        if (i9 == 2) {
            return OutputPrefixType.LEGACY;
        }
        if (i9 == 3) {
            return OutputPrefixType.RAW;
        }
        if (i9 == 4) {
            return OutputPrefixType.CRUNCHY;
        }
        throw new IllegalArgumentException("Unknown output prefix type");
    }

    /* JADX INFO: renamed from: b */
    public KeyTemplate2 m7583b() {
        return this.f6302a;
    }
}
