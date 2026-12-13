package p500u8;

import p009A8.KotlinType2;

/* JADX INFO: renamed from: u8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractReceiverValue.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractReceiverValue implements ReceiverValue {

    /* JADX INFO: renamed from: a */
    public final KotlinType2 f40301a;

    /* JADX INFO: renamed from: b */
    public final ReceiverValue f40302b;

    public AbstractReceiverValue(KotlinType2 kotlinType2, ReceiverValue receiverValue) {
        if (kotlinType2 == null) {
            m38469c(0);
        }
        this.f40301a = kotlinType2;
        this.f40302b = receiverValue == null ? this : receiverValue;
    }

    /* JADX INFO: renamed from: c */
    private static /* synthetic */ void m38469c(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[0] = "receiverType";
        }
        if (i10 == 1) {
            objArr[1] = "getType";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/AbstractReceiverValue";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 1 && i10 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p500u8.ReceiverValue
    public KotlinType2 getType() {
        KotlinType2 kotlinType2 = this.f40301a;
        if (kotlinType2 == null) {
            m38469c(1);
        }
        return kotlinType2;
    }
}
