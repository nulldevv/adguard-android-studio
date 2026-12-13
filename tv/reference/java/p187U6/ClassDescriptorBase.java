package p187U6;

import ch.qos.logback.core.joran.action.Action;
import p071H7.StorageManager;
import p160R6.DeclarationDescriptor;
import p160R6.SourceElement;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.g, reason: use source file name */
/* JADX INFO: compiled from: ClassDescriptorBase.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ClassDescriptorBase extends AbstractClassDescriptor {

    /* JADX INFO: renamed from: m */
    public final DeclarationDescriptor f5732m;

    /* JADX INFO: renamed from: n */
    public final SourceElement f5733n;

    /* JADX INFO: renamed from: o */
    public final boolean f5734o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClassDescriptorBase(StorageManager storageManager, DeclarationDescriptor declarationDescriptor, Name2 name2, SourceElement sourceElement, boolean z9) {
        super(storageManager, name2);
        if (storageManager == null) {
            m6724y0(0);
        }
        if (declarationDescriptor == null) {
            m6724y0(1);
        }
        if (name2 == null) {
            m6724y0(2);
        }
        if (sourceElement == null) {
            m6724y0(3);
        }
        this.f5732m = declarationDescriptor;
        this.f5733n = sourceElement;
        this.f5734o = z9;
    }

    /* JADX INFO: renamed from: y0 */
    private static /* synthetic */ void m6724y0(int i9) {
        String str = (i9 == 4 || i9 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 4 || i9 == 5) ? 2 : 3];
        if (i9 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i9 == 2) {
            objArr[0] = Action.NAME_ATTRIBUTE;
        } else if (i9 == 3) {
            objArr[0] = "source";
        } else if (i9 == 4 || i9 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i9 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i9 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i9 != 4 && i9 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i9 != 4 && i9 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p160R6.ClassDescriptor, p160R6.DeclarationDescriptorNonRoot, p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: b */
    public DeclarationDescriptor mo1806b() {
        DeclarationDescriptor declarationDescriptor = this.f5732m;
        if (declarationDescriptor == null) {
            m6724y0(4);
        }
        return declarationDescriptor;
    }

    @Override // p160R6.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement sourceElement = this.f5733n;
        if (sourceElement == null) {
            m6724y0(5);
        }
        return sourceElement;
    }

    public boolean isExternal() {
        return this.f5734o;
    }
}
