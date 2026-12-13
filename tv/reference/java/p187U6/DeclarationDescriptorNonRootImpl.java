package p187U6;

import ch.qos.logback.core.joran.action.Action;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorNonRoot;
import p160R6.DeclarationDescriptorWithSource;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.k, reason: use source file name */
/* JADX INFO: compiled from: DeclarationDescriptorNonRootImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeclarationDescriptorNonRootImpl extends DeclarationDescriptorImpl implements DeclarationDescriptorNonRoot {

    /* JADX INFO: renamed from: j */
    public final DeclarationDescriptor f5744j;

    /* JADX INFO: renamed from: k */
    public final SourceElement f5745k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeclarationDescriptorNonRootImpl(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, SourceElement sourceElement) {
        super(annotations3, name2);
        if (declarationDescriptor == null) {
            m6729E(0);
        }
        if (annotations3 == null) {
            m6729E(1);
        }
        if (name2 == null) {
            m6729E(2);
        }
        if (sourceElement == null) {
            m6729E(3);
        }
        this.f5744j = declarationDescriptor;
        this.f5745k = sourceElement;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6729E(int i9) {
        String str = (i9 == 4 || i9 == 5 || i9 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 4 || i9 == 5 || i9 == 6) ? 2 : 3];
        switch (i9) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i9 == 4) {
            objArr[1] = "getOriginal";
        } else if (i9 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i9 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i9 != 4 && i9 != 5 && i9 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i9 != 4 && i9 != 5 && i9 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        DeclarationDescriptor declarationDescriptor = this.f5744j;
        if (declarationDescriptor == null) {
            m6729E(5);
        }
        return declarationDescriptor;
    }

    @Override // p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = this.f5745k;
        if (sourceElement == null) {
            m6729E(6);
        }
        return sourceElement;
    }

    @Override // p187U6.DeclarationDescriptorImpl, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public DeclarationDescriptorWithSource mo3423a() {
        DeclarationDescriptorWithSource declarationDescriptorWithSource = (DeclarationDescriptorWithSource) super.mo3423a();
        if (declarationDescriptorWithSource == null) {
            m6729E(4);
        }
        return declarationDescriptorWithSource;
    }
}
