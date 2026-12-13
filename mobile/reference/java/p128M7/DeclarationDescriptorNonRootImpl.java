package p128M7;

import ch.qos.logback.core.joran.action.Action;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorNonRoot;
import p098J7.DeclarationDescriptorWithSource;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p368i8.Name2;

/* JADX INFO: renamed from: M7.k, reason: use source file name */
/* JADX INFO: compiled from: DeclarationDescriptorNonRootImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeclarationDescriptorNonRootImpl extends DeclarationDescriptorImpl implements DeclarationDescriptorNonRoot {

    /* JADX INFO: renamed from: j */
    public final DeclarationDescriptor f6941j;

    /* JADX INFO: renamed from: k */
    public final SourceElement f6942k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeclarationDescriptorNonRootImpl(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, SourceElement sourceElement) {
        super(annotations3, name2);
        if (declarationDescriptor == null) {
            m8035G(0);
        }
        if (annotations3 == null) {
            m8035G(1);
        }
        if (name2 == null) {
            m8035G(2);
        }
        if (sourceElement == null) {
            m8035G(3);
        }
        this.f6941j = declarationDescriptor;
        this.f6942k = sourceElement;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m8035G(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public DeclarationDescriptorWithSource mo1426a() {
        DeclarationDescriptorWithSource declarationDescriptorWithSource = (DeclarationDescriptorWithSource) super.mo1426a();
        if (declarationDescriptorWithSource == null) {
            m8035G(4);
        }
        return declarationDescriptorWithSource;
    }

    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        DeclarationDescriptor declarationDescriptor = this.f6941j;
        if (declarationDescriptor == null) {
            m8035G(5);
        }
        return declarationDescriptor;
    }

    @Override // p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = this.f6942k;
        if (sourceElement == null) {
            m8035G(6);
        }
        return sourceElement;
    }
}
