package p367l7;

import p437s7.Internal3;

/* JADX INFO: renamed from: l7.j */
/* JADX INFO: compiled from: ProtoBuf.java */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC6536j implements Internal3.a {
    DECLARATION(0, 0),
    FAKE_OVERRIDE(1, 1),
    DELEGATION(2, 2),
    SYNTHESIZED(3, 3);

    private static Internal3.b<EnumC6536j> internalValueMap = new Internal3.b<EnumC6536j>() { // from class: l7.j.a
        @Override // p437s7.Internal3.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC6536j mo20166a(int i9) {
            return EnumC6536j.valueOf(i9);
        }
    };
    private final int value;

    EnumC6536j(int i9, int i10) {
        this.value = i10;
    }

    @Override // p437s7.Internal3.a
    public final int getNumber() {
        return this.value;
    }

    public static EnumC6536j valueOf(int i9) {
        if (i9 == 0) {
            return DECLARATION;
        }
        if (i9 == 1) {
            return FAKE_OVERRIDE;
        }
        if (i9 == 2) {
            return DELEGATION;
        }
        if (i9 != 3) {
            return null;
        }
        return SYNTHESIZED;
    }
}
