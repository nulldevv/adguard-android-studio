package p355k5;

import com.google.crypto.tink.shaded.protobuf.Internal2;

/* JADX INFO: renamed from: k5.F, reason: use source file name */
/* JADX INFO: compiled from: KeyStatusType.java */
/* JADX INFO: loaded from: classes2.dex */
public enum KeyStatusType implements Internal2.c {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);

    public static final int DESTROYED_VALUE = 3;
    public static final int DISABLED_VALUE = 2;
    public static final int ENABLED_VALUE = 1;
    public static final int UNKNOWN_STATUS_VALUE = 0;
    private static final Internal2.d<KeyStatusType> internalValueMap = new Internal2.d<KeyStatusType>() { // from class: k5.F.a
        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public KeyStatusType mo12985a(int i9) {
            return KeyStatusType.forNumber(i9);
        }
    };
    private final int value;

    /* JADX INFO: renamed from: k5.F$b */
    /* JADX INFO: compiled from: KeyStatusType.java */
    public static final class b implements Internal2.e {

        /* JADX INFO: renamed from: a */
        public static final Internal2.e f16664a = new b();

        @Override // com.google.crypto.tink.shaded.protobuf.Internal2.e
        /* JADX INFO: renamed from: a */
        public boolean mo12986a(int i9) {
            return KeyStatusType.forNumber(i9) != null;
        }
    }

    KeyStatusType(int i9) {
        this.value = i9;
    }

    public static KeyStatusType forNumber(int i9) {
        if (i9 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i9 == 1) {
            return ENABLED;
        }
        if (i9 == 2) {
            return DISABLED;
        }
        if (i9 != 3) {
            return null;
        }
        return DESTROYED;
    }

    public static Internal2.d<KeyStatusType> internalGetValueMap() {
        return internalValueMap;
    }

    public static Internal2.e internalGetVerifier() {
        return b.f16664a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static KeyStatusType valueOf(int i9) {
        return forNumber(i9);
    }
}
