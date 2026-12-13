package p026C7;

import p080I7.KotlinType2;

/* JADX INFO: renamed from: C7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractReceiverValue.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractReceiverValue implements ReceiverValue {

    /* JADX INFO: renamed from: a */
    public final KotlinType2 f516a;

    /* JADX INFO: renamed from: b */
    public final ReceiverValue f517b;

    public AbstractReceiverValue(KotlinType2 kotlinType2, ReceiverValue receiverValue) {
        if (kotlinType2 == null) {
            m672c(0);
        }
        this.f516a = kotlinType2;
        this.f517b = receiverValue == null ? this : receiverValue;
    }

    /* JADX INFO: renamed from: c */
    private static /* synthetic */ void m672c(int i9) {
        String str = (i9 == 1 || i9 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 1 || i9 == 2) ? 2 : 3];
        if (i9 == 1 || i9 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i9 == 1) {
            objArr[1] = "getType";
        } else if (i9 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i9 != 1 && i9 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i9 != 1 && i9 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p026C7.ReceiverValue
    public KotlinType2 getType() {
        KotlinType2 kotlinType2 = this.f516a;
        if (kotlinType2 == null) {
            m672c(1);
        }
        return kotlinType2;
    }
}
