package p313d8;

import p390k8.Internal3;

/* JADX INFO: renamed from: d8.k */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7967k implements Internal3.a {
    FINAL(0, 0),
    OPEN(1, 1),
    ABSTRACT(2, 2),
    SEALED(3, 3);

    private static Internal3.b<EnumC7967k> internalValueMap = new Internal3.b<EnumC7967k>() { // from class: d8.k.a
        @Override // p390k8.Internal3.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC7967k mo26553a(int i10) {
            return EnumC7967k.valueOf(i10);
        }
    };
    private final int value;

    EnumC7967k(int i10, int i11) {
        this.value = i11;
    }

    @Override // p390k8.Internal3.a
    public final int getNumber() {
        return this.value;
    }

    public static EnumC7967k valueOf(int i10) {
        if (i10 == 0) {
            return FINAL;
        }
        if (i10 == 1) {
            return OPEN;
        }
        if (i10 == 2) {
            return ABSTRACT;
        }
        if (i10 != 3) {
            return null;
        }
        return SEALED;
    }
}
