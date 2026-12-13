package p026C7;

import p080I7.KotlinType2;

/* JADX INFO: renamed from: C7.j, reason: use source file name */
/* JADX INFO: compiled from: TransientReceiver.java */
/* JADX INFO: loaded from: classes3.dex */
public class TransientReceiver extends AbstractReceiverValue {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransientReceiver(KotlinType2 kotlinType2) {
        this(kotlinType2, null);
        if (kotlinType2 == null) {
            m679c(0);
        }
    }

    /* JADX INFO: renamed from: c */
    private static /* synthetic */ void m679c(int i9) {
        Object[] objArr = new Object[3];
        if (i9 != 2) {
            objArr[0] = "type";
        } else {
            objArr[0] = "newType";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/TransientReceiver";
        if (i9 != 2) {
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
            m679c(1);
        }
    }
}
