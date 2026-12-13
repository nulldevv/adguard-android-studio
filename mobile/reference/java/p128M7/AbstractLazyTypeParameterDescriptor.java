package p128M7;

import ch.qos.logback.core.joran.action.Action;
import p009A8.Variance;
import p098J7.DeclarationDescriptor;
import p098J7.SourceElement;
import p098J7.SupertypeLoopChecker;
import p108K7.Annotations3;
import p368i8.Name2;
import p553z8.StorageManager;

/* JADX INFO: renamed from: M7.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractLazyTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractLazyTypeParameterDescriptor extends AbstractTypeParameterDescriptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractLazyTypeParameterDescriptor(StorageManager storageManager, DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, Variance variance, boolean z9, int i10, SourceElement sourceElement, SupertypeLoopChecker supertypeLoopChecker) {
        super(storageManager, declarationDescriptor, annotations3, name2, variance, z9, i10, sourceElement, supertypeLoopChecker);
        if (storageManager == null) {
            m8002G(0);
        }
        if (declarationDescriptor == null) {
            m8002G(1);
        }
        if (annotations3 == null) {
            m8002G(2);
        }
        if (name2 == null) {
            m8002G(3);
        }
        if (variance == null) {
            m8002G(4);
        }
        if (sourceElement == null) {
            m8002G(5);
        }
        if (supertypeLoopChecker == null) {
            m8002G(6);
        }
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ void m8002G(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // p128M7.DeclarationDescriptorImpl
    public String toString() {
        String str = "";
        String str2 = mo6907D() ? "reified " : "";
        if (mo6911n() != Variance.INVARIANT) {
            str = mo6911n() + " ";
        }
        return String.format("%s%s%s", str2, str, getName());
    }
}
