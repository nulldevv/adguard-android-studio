package p313d8;

import p390k8.Internal3;

/* JADX INFO: renamed from: d8.j */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7966j implements Internal3.a {
    DECLARATION(0, 0),
    FAKE_OVERRIDE(1, 1),
    DELEGATION(2, 2),
    SYNTHESIZED(3, 3);

    private static Internal3.b<EnumC7966j> internalValueMap = new Internal3.b<EnumC7966j>() { // from class: d8.j.a
        @Override // p390k8.Internal3.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC7966j mo26553a(int i10) {
            return EnumC7966j.valueOf(i10);
        }
    };
    private final int value;

    EnumC7966j(int i10, int i11) {
        this.value = i11;
    }

    @Override // p390k8.Internal3.a
    public final int getNumber() {
        return this.value;
    }

    public static EnumC7966j valueOf(int i10) {
        if (i10 == 0) {
            return DECLARATION;
        }
        if (i10 == 1) {
            return FAKE_OVERRIDE;
        }
        if (i10 == 2) {
            return DELEGATION;
        }
        if (i10 != 3) {
            return null;
        }
        return SYNTHESIZED;
    }
}
