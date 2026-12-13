package p432o6;

import com.google.crypto.tink.shaded.protobuf.Internal2;

/* JADX INFO: renamed from: o6.A, reason: use source file name */
/* JADX INFO: compiled from: HashType.java */
/* JADX INFO: loaded from: classes3.dex */
public enum HashType implements Internal2.c {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);

    public static final int SHA1_VALUE = 1;
    public static final int SHA224_VALUE = 5;
    public static final int SHA256_VALUE = 3;
    public static final int SHA384_VALUE = 2;
    public static final int SHA512_VALUE = 4;
    public static final int UNKNOWN_HASH_VALUE = 0;
    private static final Internal2.d<HashType> internalValueMap = new Internal2.d<HashType>() { // from class: o6.A.a
        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HashType mo24964a(int i10) {
            return HashType.forNumber(i10);
        }
    };
    private final int value;

    /* JADX INFO: renamed from: o6.A$b */
    /* JADX INFO: compiled from: HashType.java */
    public static final class b implements Internal2.e {

        /* JADX INFO: renamed from: a */
        public static final Internal2.e f38795a = new b();

        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.e
        /* JADX INFO: renamed from: a */
        public boolean mo24965a(int i10) {
            return HashType.forNumber(i10) != null;
        }
    }

    HashType(int i10) {
        this.value = i10;
    }

    public static HashType forNumber(int i10) {
        if (i10 == 0) {
            return UNKNOWN_HASH;
        }
        if (i10 == 1) {
            return SHA1;
        }
        if (i10 == 2) {
            return SHA384;
        }
        if (i10 == 3) {
            return SHA256;
        }
        if (i10 == 4) {
            return SHA512;
        }
        if (i10 != 5) {
            return null;
        }
        return SHA224;
    }

    public static Internal2.d<HashType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal2.e internalGetVerifier() {
        return b.f38795a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static HashType valueOf(int i10) {
        return forNumber(i10);
    }
}
