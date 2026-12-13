package p367l7;

import p437s7.Internal3;

/* JADX INFO: renamed from: l7.k */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6537k implements Internal3.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);

    private static Internal3.b<EnumC6537k> internalValueMap = new Internal3.b<EnumC6537k>() { // from class: l7.k.a
        @Override // p437s7.Internal3.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC6537k mo20166a(int i9) {
            return EnumC6537k.valueOf(i9);
        }
    };
    private final int value;

    EnumC6537k(int i9, int i10) {
        this.value = i10;
    }

    @Override // p437s7.Internal3.a
    public final int getNumber() {
        return this.value;
    }

    public static EnumC6537k valueOf(int i9) {
        if (i9 == 0) {
            return FINAL;
        }
        if (i9 == 1) {
            return OPEN;
        }
        if (i9 == 2) {
            return ABSTRACT;
        }
        if (i9 != 3) {
            return null;
        }
        return SEALED;
    }
}
