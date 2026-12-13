package p313d8;

import p390k8.Internal3;

/* JADX INFO: renamed from: d8.x */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7980x implements Internal3.a {
    INTERNAL(0, 0),
    PRIVATE(1, 1),
    PROTECTED(2, 2),
    PUBLIC(3, 3),
    PRIVATE_TO_THIS(4, 4),
    LOCAL(5, 5);

    private static Internal3.b<EnumC7980x> internalValueMap = new Internal3.b<EnumC7980x>() { // from class: d8.x.a
        @Override // p390k8.Internal3.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC7980x mo26553a(int i10) {
            return EnumC7980x.valueOf(i10);
        }
    };
    private final int value;

    EnumC7980x(int i10, int i11) {
        this.value = i11;
    }

    @Override // p390k8.Internal3.a
    public final int getNumber() {
        return this.value;
    }

    public static EnumC7980x valueOf(int i10) {
        if (i10 == 0) {
            return INTERNAL;
        }
        if (i10 == 1) {
            return PRIVATE;
        }
        if (i10 == 2) {
            return PROTECTED;
        }
        if (i10 == 3) {
            return PUBLIC;
        }
        if (i10 == 4) {
            return PRIVATE_TO_THIS;
        }
        if (i10 != 5) {
            return null;
        }
        return LOCAL;
    }
}
