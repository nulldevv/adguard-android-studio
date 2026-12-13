package p500u8;

import p009A8.KotlinType2;

/* JADX INFO: renamed from: u8.j, reason: use source file name */
/* JADX INFO: compiled from: TransientReceiver.java */
/* JADX INFO: loaded from: classes3.dex */
public class TransientReceiver extends AbstractReceiverValue {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransientReceiver(KotlinType2 kotlinType2) {
        this(kotlinType2, null);
        if (kotlinType2 == null) {
            m38476c(0);
        }
    }

    /* JADX INFO: renamed from: c */
    private static /* synthetic */ void m38476c(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 2) {
            objArr[0] = "type";
        } else {
            objArr[0] = "newType";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        if (i10 != 2) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "replaceType";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public String toString() {
        return "{Transient} : " + getType();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransientReceiver(KotlinType2 kotlinType2, ReceiverValue receiverValue) {
        super(kotlinType2, receiverValue);
        if (kotlinType2 == null) {
            m38476c(1);
        }
    }
}
