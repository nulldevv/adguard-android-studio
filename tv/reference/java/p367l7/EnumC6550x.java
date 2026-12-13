package p367l7;

import p437s7.Internal3;

/* JADX INFO: renamed from: l7.x */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6550x implements Internal3.a {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);

    private static Internal3.b<EnumC6550x> internalValueMap = new Internal3.b<EnumC6550x>() { // from class: l7.x.a
        @Override // p437s7.Internal3.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC6550x mo20166a(int i9) {
            return EnumC6550x.valueOf(i9);
        }
    };
    private final int value;

    EnumC6550x(int i9, int i10) {
        this.value = i10;
    }

    @Override // p437s7.Internal3.a
    public final int getNumber() {
        return this.value;
    }

    public static EnumC6550x valueOf(int i9) {
        if (i9 == 0) {
            return INTERNAL;
        }
        if (i9 == 1) {
            return PRIVATE;
        }
        if (i9 == 2) {
            return PROTECTED;
        }
        if (i9 == 3) {
            return PUBLIC;
        }
        if (i9 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i9 != 5) {
            return null;
        }
        return LOCAL;
    }
}
