package p432o6;

import com.google.crypto.tink.shaded.protobuf.Internal2;

/* JADX INFO: renamed from: o6.O, reason: use source file name */
/* JADX INFO: compiled from: OutputPrefixType.java */
/* JADX INFO: loaded from: classes3.dex */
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
    private static final Internal2.d<OutputPrefixType> internalValueMap = new Internal2.d<OutputPrefixType>() { // from class: o6.O.a
        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public OutputPrefixType mo24964a(int i10) {
            return OutputPrefixType.forNumber(i10);
        }
    };
    private final int value;

    /* JADX INFO: renamed from: o6.O$b */
    /* JADX INFO: compiled from: OutputPrefixType.java */
    public static final class b implements Internal2.e {

        /* JADX INFO: renamed from: a */
        public static final Internal2.e f38810a = new b();

        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.e
        /* JADX INFO: renamed from: a */
        public boolean mo24965a(int i10) {
            return OutputPrefixType.forNumber(i10) != null;
        }
    }

    OutputPrefixType(int i10) {
        this.value = i10;
    }

    public static OutputPrefixType forNumber(int i10) {
        if (i10 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i10 == 1) {
            return TINK;
        }
        if (i10 == 2) {
            return LEGACY;
        }
        if (i10 == 3) {
            return RAW;
        }
        if (i10 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    public static Internal2.d<OutputPrefixType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal2.e internalGetVerifier() {
        return b.f38810a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static OutputPrefixType valueOf(int i10) {
        return forNumber(i10);
    }
}
