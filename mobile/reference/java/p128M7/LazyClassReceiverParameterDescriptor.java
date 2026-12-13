package p128M7;

import p098J7.ClassDescriptor;
import p098J7.DeclarationDescriptor;
import p108K7.Annotations3;
import p500u8.ImplicitClassReceiver;
import p500u8.ReceiverValue;

/* JADX INFO: renamed from: M7.q, reason: use source file name */
/* JADX INFO: compiled from: LazyClassReceiverParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyClassReceiverParameterDescriptor extends AbstractReceiverParameterDescriptor {

    /* JADX INFO: renamed from: j */
    public final ClassDescriptor f7013j;

    /* JADX INFO: renamed from: k */
    public final ImplicitClassReceiver f7014k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyClassReceiverParameterDescriptor(ClassDescriptor classDescriptor) {
        super(Annotations3.f6132a.m7218b());
        if (classDescriptor == null) {
            m8111G(0);
        }
        this.f7013j = classDescriptor;
        this.f7014k = new ImplicitClassReceiver(classDescriptor, null);
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m8111G(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        ClassDescriptor classDescriptor = this.f7013j;
        if (classDescriptor == null) {
            m8111G(2);
        }
        return classDescriptor;
    }

    @Override // p098J7.ReceiverParameterDescriptor
    public ReceiverValue getValue() {
        ImplicitClassReceiver implicitClassReceiver = this.f7014k;
        if (implicitClassReceiver == null) {
            m8111G(1);
        }
        return implicitClassReceiver;
    }

    @Override // p128M7.DeclarationDescriptorImpl
    public String toString() {
        return "class " + this.f7013j.getName() + "::this";
    }
}
