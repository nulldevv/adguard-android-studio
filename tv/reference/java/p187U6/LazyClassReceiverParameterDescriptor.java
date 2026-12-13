package p187U6;

import p026C7.ImplicitClassReceiver;
import p026C7.ReceiverValue;
import p160R6.ClassDescriptor;
import p160R6.DeclarationDescriptor;
import p169S6.Annotations3;

/* JADX INFO: renamed from: U6.q, reason: use source file name */
/* JADX INFO: compiled from: LazyClassReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyClassReceiverParameterDescriptor extends AbstractReceiverParameterDescriptor {

    /* JADX INFO: renamed from: j */
    public final ClassDescriptor f5816j;

    /* JADX INFO: renamed from: k */
    public final ImplicitClassReceiver f5817k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyClassReceiverParameterDescriptor(ClassDescriptor classDescriptor) {
        super(Annotations3.f5341b.m6144b());
        if (classDescriptor == null) {
            m6803E(0);
        }
        this.f5816j = classDescriptor;
        this.f5817k = new ImplicitClassReceiver(classDescriptor, null);
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6803E(int i9) {
        String str = (i9 == 1 || i9 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 1 || i9 == 2) ? 2 : 3];
        if (i9 == 1 || i9 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i9 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i9 == 1) {
            objArr[1] = "getValue";
        } else if (i9 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i9 != 1 && i9 != 2) {
            if (i9 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i9 != 1 && i9 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        ClassDescriptor classDescriptor = this.f5816j;
        if (classDescriptor == null) {
            m6803E(2);
        }
        return classDescriptor;
    }

    @Override // p160R6.ReceiverParameterDescriptor
    public ReceiverValue getValue() {
        ImplicitClassReceiver implicitClassReceiver = this.f5817k;
        if (implicitClassReceiver == null) {
            m6803E(1);
        }
        return implicitClassReceiver;
    }

    @Override // p187U6.DeclarationDescriptorImpl
    public String toString() {
        return "class " + this.f5816j.getName() + "::this";
    }
}
