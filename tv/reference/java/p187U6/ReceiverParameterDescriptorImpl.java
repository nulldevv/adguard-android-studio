package p187U6;

import ch.qos.logback.core.joran.action.Action;
import p026C7.ReceiverValue;
import p160R6.DeclarationDescriptor;
import p169S6.Annotations3;
import p417q7.Name2;
import p417q7.SpecialNames;

/* JADX INFO: renamed from: U6.F, reason: use source file name */
/* JADX INFO: compiled from: ReceiverParameterDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class ReceiverParameterDescriptorImpl extends AbstractReceiverParameterDescriptor {

    /* JADX INFO: renamed from: j */
    public final DeclarationDescriptor f5671j;

    /* JADX INFO: renamed from: k */
    public ReceiverValue f5672k;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReceiverParameterDescriptorImpl(DeclarationDescriptor declarationDescriptor, ReceiverValue receiverValue, Annotations3 annotations3) {
        this(declarationDescriptor, receiverValue, annotations3, SpecialNames.f19919h);
        if (declarationDescriptor == null) {
            m6652E(0);
        }
        if (receiverValue == null) {
            m6652E(1);
        }
        if (annotations3 == null) {
            m6652E(2);
        }
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6652E(int i9) {
        String str = (i9 == 7 || i9 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 7 || i9 == 8) ? 2 : 3];
        switch (i9) {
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
        if (i9 == 7) {
            objArr[1] = "getValue";
        } else if (i9 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i9) {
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
        if (i9 != 7 && i9 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        DeclarationDescriptor declarationDescriptor = this.f5671j;
        if (declarationDescriptor == null) {
            m6652E(8);
        }
        return declarationDescriptor;
    }

    @Override // p160R6.ReceiverParameterDescriptor
    public ReceiverValue getValue() {
        ReceiverValue receiverValue = this.f5672k;
        if (receiverValue == null) {
            m6652E(7);
        }
        return receiverValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReceiverParameterDescriptorImpl(DeclarationDescriptor declarationDescriptor, ReceiverValue receiverValue, Annotations3 annotations3, Name2 name2) {
        super(annotations3, name2);
        if (declarationDescriptor == null) {
            m6652E(3);
        }
        if (receiverValue == null) {
            m6652E(4);
        }
        if (annotations3 == null) {
            m6652E(5);
        }
        if (name2 == null) {
            m6652E(6);
        }
        this.f5671j = declarationDescriptor;
        this.f5672k = receiverValue;
    }
}
