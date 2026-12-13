package p355k5;

import com.google.crypto.tink.shaded.protobuf.Internal2;

/* JADX INFO: renamed from: k5.A, reason: use source file name */
/* JADX INFO: compiled from: HashType.java */
/* JADX INFO: loaded from: classes2.dex */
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
    private static final Internal2.d<HashType> internalValueMap = new Internal2.d<HashType>() { // from class: k5.A.a
        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public HashType mo12985a(int i9) {
            return HashType.forNumber(i9);
        }
    };
    private final int value;

    /* JADX INFO: renamed from: k5.A$b */
    /* JADX INFO: compiled from: HashType.java */
    public static final class b implements Internal2.e {

        /* JADX INFO: renamed from: a */
        public static final Internal2.e f16658a = new b();

        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.e
        /* JADX INFO: renamed from: a */
        public boolean mo12986a(int i9) {
            return HashType.forNumber(i9) != null;
        }
    }

    HashType(int i9) {
        this.value = i9;
    }

    public static HashType forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_HASH;
        }
        if (i9 == 1) {
            return SHA1;
        }
        if (i9 == 2) {
            return SHA384;
        }
        if (i9 == 3) {
            return SHA256;
        }
        if (i9 == 4) {
            return SHA512;
        }
        if (i9 != 5) {
            return null;
        }
        return SHA224;
    }

    public static Internal2.d<HashType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal2.e internalGetVerifier() {
        return b.f16658a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static HashType valueOf(int i9) {
        return forNumber(i9);
    }
}
