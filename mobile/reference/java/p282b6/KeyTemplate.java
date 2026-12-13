package p282b6;

import com.google.crypto.tink.shaded.protobuf.ByteString3;
import p432o6.KeyTemplate2;
import p432o6.OutputPrefixType;

/* JADX INFO: renamed from: b6.l, reason: use source file name */
/* JADX INFO: compiled from: KeyTemplate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KeyTemplate {

    /* JADX INFO: renamed from: a */
    public final KeyTemplate2 f14275a;

    /* JADX INFO: renamed from: b6.l$a */
    /* JADX INFO: compiled from: KeyTemplate.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f14276a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f14277b;

        static {
            int[] iArr = new int[b.values().length];
            f14277b = iArr;
            try {
                iArr[b.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14277b[b.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14277b[b.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14277b[b.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[OutputPrefixType.values().length];
            f14276a = iArr2;
            try {
                iArr2[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14276a[OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14276a[OutputPrefixType.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14276a[OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: b6.l$b */
    /* JADX INFO: compiled from: KeyTemplate.java */
    public enum b {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    public KeyTemplate(KeyTemplate2 keyTemplate2) {
        this.f14275a = keyTemplate2;
    }

    /* JADX INFO: renamed from: a */
    public static KeyTemplate m15589a(String str, byte[] bArr, b bVar) {
        return new KeyTemplate(KeyTemplate2.m36375d0().m36384z(str).m36382A(ByteString3.m25298e(bArr)).m36383y(m15590c(bVar)).build());
    }

    /* JADX INFO: renamed from: c */
    public static OutputPrefixType m15590c(b bVar) {
        int i10 = a.f14277b[bVar.ordinal()];
        if (i10 == 1) {
            return OutputPrefixType.TINK;
        }
        if (i10 == 2) {
            return OutputPrefixType.LEGACY;
        }
        if (i10 == 3) {
            return OutputPrefixType.RAW;
        }
        if (i10 == 4) {
            return OutputPrefixType.CRUNCHY;
        }
        throw new IllegalArgumentException("Unknown output prefix type");
    }

    /* JADX INFO: renamed from: b */
    public KeyTemplate2 m15591b() {
        return this.f14275a;
    }
}
