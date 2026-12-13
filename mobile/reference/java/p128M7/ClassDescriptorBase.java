package p128M7;

import ch.qos.logback.core.joran.action.Action;
import p098J7.DeclarationDescriptor;
import p098J7.SourceElement;
import p368i8.Name2;
import p553z8.StorageManager;

/* JADX INFO: renamed from: M7.g, reason: use source file name */
/* JADX INFO: compiled from: ClassDescriptorBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ClassDescriptorBase extends AbstractClassDescriptor {

    /* JADX INFO: renamed from: m */
    public final DeclarationDescriptor f6929m;

    /* JADX INFO: renamed from: n */
    public final SourceElement f6930n;

    /* JADX INFO: renamed from: o */
    public final boolean f6931o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassDescriptorBase(StorageManager storageManager, DeclarationDescriptor declarationDescriptor, Name2 name2, SourceElement sourceElement, boolean z9) {
        super(storageManager, name2);
        if (storageManager == null) {
            m8030A0(0);
        }
        if (declarationDescriptor == null) {
            m8030A0(1);
        }
        if (name2 == null) {
            m8030A0(2);
        }
        if (sourceElement == null) {
            m8030A0(3);
        }
        this.f6929m = declarationDescriptor;
        this.f6930n = sourceElement;
        this.f6931o = z9;
    }

    /* JADX INFO: renamed from: A0 */
    private static /* synthetic */ void m8030A0(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = Action.NAME_ATTRIBUTE;
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p098J7.ClassDescriptor, p098J7.DeclarationDescriptorNonRoot, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1427b() {
        DeclarationDescriptor declarationDescriptor = this.f6929m;
        if (declarationDescriptor == null) {
            m8030A0(4);
        }
        return declarationDescriptor;
    }

    @Override // p098J7.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = this.f6930n;
        if (sourceElement == null) {
            m8030A0(5);
        }
        return sourceElement;
    }

    public boolean isExternal() {
        return this.f6931o;
    }
}
