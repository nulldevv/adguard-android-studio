package p128M7;

import ch.qos.logback.core.joran.action.Action;
import p009A8.KotlinType2;
import p098J7.DeclarationDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p488t7.InterfaceC10177a;
import p553z8.storage6;

/* JADX INFO: renamed from: M7.N, reason: use source file name */
/* JADX INFO: compiled from: VariableDescriptorWithInitializerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VariableDescriptorWithInitializerImpl extends VariableDescriptorImpl {

    /* JADX INFO: renamed from: m */
    public final boolean f6893m;

    /* JADX INFO: renamed from: n */
    public storage6<AbstractC9874g<?>> f6894n;

    /* JADX INFO: renamed from: o */
    public InterfaceC10177a<storage6<AbstractC9874g<?>>> f6895o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VariableDescriptorWithInitializerImpl(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Name2 name2, KotlinType2 kotlinType2, boolean z9, SourceElement sourceElement) {
        super(declarationDescriptor, annotations3, name2, kotlinType2, sourceElement);
        if (declarationDescriptor == null) {
            m7994G(0);
        }
        if (annotations3 == null) {
            m7994G(1);
        }
        if (name2 == null) {
            m7994G(2);
        }
        if (sourceElement == null) {
            m7994G(3);
        }
        this.f6893m = z9;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7994G(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "annotations";
        } else if (i10 == 2) {
            objArr[0] = Action.NAME_ATTRIBUTE;
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "compileTimeInitializerFactory";
        } else {
            objArr[0] = "containingDeclaration";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        if (i10 == 4) {
            objArr[2] = "setCompileTimeInitializerFactory";
        } else if (i10 != 5) {
            objArr[2] = "<init>";
        } else {
            objArr[2] = "setCompileTimeInitializer";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: H0 */
    public void m7995H0(storage6<AbstractC9874g<?>> storage6Var, InterfaceC10177a<storage6<AbstractC9874g<?>>> interfaceC10177a) {
        if (interfaceC10177a == null) {
            m7994G(5);
        }
        this.f6895o = interfaceC10177a;
        if (storage6Var == null) {
            storage6Var = interfaceC10177a.invoke();
        }
        this.f6894n = storage6Var;
    }

    /* JADX INFO: renamed from: I0 */
    public void m7996I0(InterfaceC10177a<storage6<AbstractC9874g<?>>> interfaceC10177a) {
        if (interfaceC10177a == null) {
            m7994G(4);
        }
        m7995H0(null, interfaceC10177a);
    }

    @Override // p098J7.VariableDescriptor
    /* JADX INFO: renamed from: T */
    public AbstractC9874g<?> mo1438T() {
        storage6<AbstractC9874g<?>> storage6Var = this.f6894n;
        if (storage6Var != null) {
            return storage6Var.invoke();
        }
        return null;
    }

    @Override // p098J7.VariableDescriptor
    /* JADX INFO: renamed from: c0 */
    public boolean mo1440c0() {
        return this.f6893m;
    }
}
