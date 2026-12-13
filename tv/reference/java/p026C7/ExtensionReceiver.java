package p026C7;

import p080I7.KotlinType2;
import p160R6.CallableDescriptor;

/* JADX INFO: renamed from: C7.d, reason: use source file name */
/* JADX INFO: compiled from: ExtensionReceiver.java */
/* JADX INFO: loaded from: classes3.dex */
public class ExtensionReceiver extends AbstractReceiverValue implements ReceiverValue {

    /* JADX INFO: renamed from: c */
    public final CallableDescriptor f522c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionReceiver(CallableDescriptor callableDescriptor, KotlinType2 kotlinType2, ReceiverValue receiverValue) {
        super(kotlinType2, receiverValue);
        if (callableDescriptor == null) {
            m675c(0);
        }
        if (kotlinType2 == null) {
            m675c(1);
        }
        this.f522c = callableDescriptor;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m675c(int i9) {
        String str = i9 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i9 != 2 ? 3 : 2];
        if (i9 == 1) {
            objArr[0] = "receiverType";
        } else if (i9 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else if (i9 != 3) {
            objArr[0] = "callableDescriptor";
        } else {
            objArr[0] = "newType";
        }
        if (i9 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/scopes/receivers/ExtensionReceiver";
        } else {
            objArr[1] = "getDeclarationDescriptor";
        }
        if (i9 != 2) {
            if (i9 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "replaceType";
            }
        }
        String str2 = String.format(str, objArr);
        if (i9 == 2) {
            throw new IllegalStateException(str2);
        }
    }

    public String toString() {
        return getType() + ": Ext {" + this.f522c + "}";
    }
}
