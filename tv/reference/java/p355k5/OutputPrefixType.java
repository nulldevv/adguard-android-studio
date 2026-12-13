package p355k5;

import com.google.crypto.tink.shaded.protobuf.Internal2;

/* JADX INFO: renamed from: k5.O, reason: use source file name */
/* JADX INFO: compiled from: OutputPrefixType.java */
/* JADX INFO: loaded from: classes2.dex */
public enum OutputPrefixType implements Internal2.c {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);

    public static final int CRUNCHY_VALUE = 4;
    public static final int LEGACY_VALUE = 2;
    public static final int RAW_VALUE = 3;
    public static final int TINK_VALUE = 1;
    public static final int UNKNOWN_PREFIX_VALUE = 0;
    private static final Internal2.d<OutputPrefixType> internalValueMap = new Internal2.d<OutputPrefixType>() { // from class: k5.O.a
        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OutputPrefixType mo12985a(int i9) {
            return OutputPrefixType.forNumber(i9);
        }
    };
    private final int value;

    /* JADX INFO: renamed from: k5.O$b */
    /* JADX INFO: compiled from: OutputPrefixType.java */
    public static final class b implements Internal2.e {

        /* JADX INFO: renamed from: a */
        public static final Internal2.e f16673a = new b();

        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.e
        /* JADX INFO: renamed from: a */
        public boolean mo12986a(int i9) {
            return OutputPrefixType.forNumber(i9) != null;
        }
    }

    OutputPrefixType(int i9) {
        this.value = i9;
    }

    public static OutputPrefixType forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i9 == 1) {
            return TINK;
        }
        if (i9 == 2) {
            return LEGACY;
        }
        if (i9 == 3) {
            return RAW;
        }
        if (i9 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    public static Internal2.d<OutputPrefixType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal2.e internalGetVerifier() {
        return b.f16673a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static OutputPrefixType valueOf(int i9) {
        return forNumber(i9);
    }
}
