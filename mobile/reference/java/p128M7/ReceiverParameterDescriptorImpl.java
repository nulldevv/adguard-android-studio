package p128M7;

import ch.qos.logback.core.joran.action.Action;
import p098J7.DeclarationDescriptor;
import p108K7.Annotations3;
import p368i8.Name2;
import p368i8.SpecialNames;
import p500u8.ReceiverValue;

/* JADX INFO: renamed from: M7.F, reason: use source file name */
/* JADX INFO: compiled from: ReceiverParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReceiverParameterDescriptorImpl extends AbstractReceiverParameterDescriptor {

    /* JADX INFO: renamed from: j */
    public final DeclarationDescriptor f6868j;

    /* JADX INFO: renamed from: k */
    public ReceiverValue f6869k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReceiverParameterDescriptorImpl(DeclarationDescriptor declarationDescriptor, ReceiverValue receiverValue, Annotations3 annotations3) {
        this(declarationDescriptor, receiverValue, annotations3, SpecialNames.f33781h);
        if (declarationDescriptor == null) {
            m7954G(0);
        }
        if (receiverValue == null) {
            m7954G(1);
        }
        if (annotations3 == null) {
            m7954G(2);
        }
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7954G(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case 9:
                objArr[0] = "newOwner";
                break;
            case 10:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case 9:
                objArr[2] = "copy";
                break;
            case 10:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        DeclarationDescriptor declarationDescriptor = this.f6868j;
        if (declarationDescriptor == null) {
            m7954G(8);
        }
        return declarationDescriptor;
    }

    @Override // p098J7.ReceiverParameterDescriptor
    public ReceiverValue getValue() {
        ReceiverValue receiverValue = this.f6869k;
        if (receiverValue == null) {
            m7954G(7);
        }
        return receiverValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReceiverParameterDescriptorImpl(DeclarationDescriptor declarationDescriptor, ReceiverValue receiverValue, Annotations3 annotations3, Name2 name2) {
        super(annotations3, name2);
        if (declarationDescriptor == null) {
            m7954G(3);
        }
        if (receiverValue == null) {
            m7954G(4);
        }
        if (annotations3 == null) {
            m7954G(5);
        }
        if (name2 == null) {
            m7954G(6);
        }
        this.f6868j = declarationDescriptor;
        this.f6869k = receiverValue;
    }
}
