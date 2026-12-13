package p187U6;

import ch.qos.logback.core.joran.action.Action;
import p071H7.StorageManager;
import p080I7.Variance;
import p160R6.DeclarationDescriptor;
import p160R6.SourceElement;
import p160R6.SupertypeLoopChecker;
import p169S6.Annotations3;
import p417q7.Name2;

/* JADX INFO: renamed from: U6.b, reason: use source file name */
/* JADX INFO: compiled from: AbstractLazyTypeParameterDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractLazyTypeParameterDescriptor extends AbstractTypeParameterDescriptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractLazyTypeParameterDescriptor(StorageManager storageManager, DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, Variance variance, boolean z9, int i9, SourceElement sourceElement, SupertypeLoopChecker supertypeLoopChecker) {
        super(storageManager, declarationDescriptor, annotations3, name2, variance, z9, i9, sourceElement, supertypeLoopChecker);
        if (storageManager == null) {
            m6698E(0);
        }
        if (declarationDescriptor == null) {
            m6698E(1);
        }
        if (annotations3 == null) {
            m6698E(2);
        }
        if (name2 == null) {
            m6698E(3);
        }
        if (variance == null) {
            m6698E(4);
        }
        if (sourceElement == null) {
            m6698E(5);
        }
        if (supertypeLoopChecker == null) {
            m6698E(6);
        }
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ void m6698E(int i9) {
        Object[] objArr = new Object[3];
        switch (i9) {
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

    @Override // p187U6.DeclarationDescriptorImpl
    public String toString() {
        String str = "";
        String str2 = mo5791B() ? "reified " : "";
        if (mo5795m() != Variance.INVARIANT) {
            str = mo5795m() + " ";
        }
        return String.format("%s%s%s", str2, str, getName());
    }
}
