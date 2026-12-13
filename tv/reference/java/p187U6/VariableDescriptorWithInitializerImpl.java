package p187U6;

import ch.qos.logback.core.joran.action.Action;
import p016B6.InterfaceC0107a;
import p071H7.storage6;
import p080I7.KotlinType2;
import p160R6.DeclarationDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p417q7.Name2;
import p477w7.AbstractC7384g;

/* JADX INFO: renamed from: U6.N, reason: use source file name */
/* JADX INFO: compiled from: VariableDescriptorWithInitializerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VariableDescriptorWithInitializerImpl extends VariableDescriptorImpl {

    /* JADX INFO: renamed from: m */
    public final boolean f5696m;

    /* JADX INFO: renamed from: n */
    public storage6<AbstractC7384g<?>> f5697n;

    /* JADX INFO: renamed from: o */
    public InterfaceC0107a<storage6<AbstractC7384g<?>>> f5698o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariableDescriptorWithInitializerImpl(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, KotlinType2 kotlinType2, boolean z9, SourceElement sourceElement) {
        super(declarationDescriptor, annotations3, name2, kotlinType2, sourceElement);
        if (declarationDescriptor == null) {
            m6690E(0);
        }
        if (annotations3 == null) {
            m6690E(1);
        }
        if (name2 == null) {
            m6690E(2);
        }
        if (sourceElement == null) {
            m6690E(3);
        }
        this.f5696m = z9;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6690E(int i9) {
        Object[] objArr = new Object[3];
        if (i9 == 1) {
            objArr[0] = "annotations";
        } else if (i9 == 2) {
            objArr[0] = Action.NAME_ATTRIBUTE;
        } else if (i9 == 3) {
            objArr[0] = "source";
        } else if (i9 == 4 || i9 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i9 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i9 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: H0 */
    public void m6691H0(storage6<AbstractC7384g<?>> storage6Var, InterfaceC0107a<storage6<AbstractC7384g<?>>> interfaceC0107a) {
        if (interfaceC0107a == null) {
            m6690E(5);
        }
        this.f5698o = interfaceC0107a;
        if (storage6Var == null) {
            storage6Var = interfaceC0107a.invoke();
        }
        this.f5697n = storage6Var;
    }

    /* JADX INFO: renamed from: I0 */
    public void m6692I0(InterfaceC0107a<storage6<AbstractC7384g<?>>> interfaceC0107a) {
        if (interfaceC0107a == null) {
            m6690E(4);
        }
        m6691H0(null, interfaceC0107a);
    }

    @Override // p160R6.VariableDescriptor
    /* JADX INFO: renamed from: U */
    public AbstractC7384g<?> mo3432U() {
        storage6<AbstractC7384g<?>> storage6Var = this.f5697n;
        if (storage6Var != null) {
            return storage6Var.invoke();
        }
        return null;
    }

    @Override // p160R6.VariableDescriptor
    /* JADX INFO: renamed from: f0 */
    public boolean mo3435f0() {
        return this.f5696m;
    }
}
