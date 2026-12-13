package p266c7;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.storage6;
import p080I7.KotlinType2;
import p133O6.KotlinBuiltIns;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ConstUtil;
import p160R6.DeclarationDescriptor;
import p160R6.DescriptorVisibility2;
import p160R6.Modality;
import p160R6.PropertyDescriptor2;
import p160R6.PropertySetterDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.PropertyDescriptorImpl;
import p187U6.PropertyGetterDescriptorImpl;
import p187U6.PropertySetterDescriptorImpl;
import p337i7.typeEnhancement5;
import p376m6.Tuples;
import p386n6.Collections5;
import p417q7.Name2;
import p457u7.DescriptorFactory;
import p477w7.AbstractC7384g;

/* JADX INFO: renamed from: c7.f, reason: use source file name */
/* JADX INFO: compiled from: JavaPropertyDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class JavaPropertyDescriptor extends PropertyDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: J */
    public final boolean f8554J;

    /* JADX INFO: renamed from: K */
    public final Tuples<CallableDescriptor.a<?>, ?> f8555K;

    /* JADX INFO: renamed from: L */
    public KotlinType2 f8556L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaPropertyDescriptor(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, Name2 name2, SourceElement sourceElement, PropertyDescriptor2 propertyDescriptor2, CallableMemberDescriptor.a aVar, boolean z10, Tuples<CallableDescriptor.a<?>, ?> tuples) {
        super(declarationDescriptor, propertyDescriptor2, annotations3, modality, descriptorVisibility2, z9, name2, aVar, sourceElement, false, false, false, false, false, false);
        if (declarationDescriptor == null) {
            m10303E(0);
        }
        if (annotations3 == null) {
            m10303E(1);
        }
        if (modality == null) {
            m10303E(2);
        }
        if (descriptorVisibility2 == null) {
            m10303E(3);
        }
        if (name2 == null) {
            m10303E(4);
        }
        if (sourceElement == null) {
            m10303E(5);
        }
        if (aVar == null) {
            m10303E(6);
        }
        this.f8556L = null;
        this.f8554J = z10;
        this.f8555K = tuples;
    }

    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m10303E(int i9) {
        String str = i9 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i9 != 21 ? 3 : 2];
        switch (i9) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i9 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i9) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: c1 */
    public static JavaPropertyDescriptor m10304c1(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, Name2 name2, SourceElement sourceElement, boolean z10) {
        if (declarationDescriptor == null) {
            m10303E(7);
        }
        if (annotations3 == null) {
            m10303E(8);
        }
        if (modality == null) {
            m10303E(9);
        }
        if (descriptorVisibility2 == null) {
            m10303E(10);
        }
        if (name2 == null) {
            m10303E(11);
        }
        if (sourceElement == null) {
            m10303E(12);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, annotations3, modality, descriptorVisibility2, z9, name2, sourceElement, null, CallableMemberDescriptor.a.DECLARATION, z10, null);
    }

    @Override // p187U6.VariableDescriptorImpl, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: C */
    public boolean mo3430C() {
        return false;
    }

    @Override // p266c7.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: H */
    public JavaCallableMemberDescriptor mo10292H(KotlinType2 kotlinType2, List<KotlinType2> list, KotlinType2 kotlinType3, Tuples<CallableDescriptor.a<?>, ?> tuples) {
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        if (list == null) {
            m10303E(19);
        }
        if (kotlinType3 == null) {
            m10303E(20);
        }
        PropertyDescriptor2 propertyDescriptor2Mo3423a = mo3423a() == this ? null : mo3423a();
        JavaPropertyDescriptor javaPropertyDescriptor = new JavaPropertyDescriptor(mo1806b(), getAnnotations(), mo1813k(), getVisibility(), mo3435f0(), getName(), getSource(), propertyDescriptor2Mo3423a, mo3439j(), this.f8554J, tuples);
        PropertyGetterDescriptorImpl getter = getGetter();
        if (getter != null) {
            propertyGetterDescriptorImpl = propertyGetterDescriptorImpl;
            PropertyGetterDescriptorImpl propertyGetterDescriptorImpl2 = new PropertyGetterDescriptorImpl(javaPropertyDescriptor, getter.getAnnotations(), getter.mo1813k(), getter.getVisibility(), getter.mo5780S(), getter.isExternal(), getter.isInline(), mo3439j(), propertyDescriptor2Mo3423a == null ? null : propertyDescriptor2Mo3423a.getGetter(), getter.getSource());
            propertyGetterDescriptorImpl.m6600K0(getter.mo5873a0());
            propertyGetterDescriptorImpl.m6647N0(kotlinType3);
        } else {
            propertyGetterDescriptorImpl = null;
        }
        PropertySetterDescriptor setter = getSetter();
        if (setter != null) {
            PropertySetterDescriptorImpl propertySetterDescriptorImpl2 = new PropertySetterDescriptorImpl(javaPropertyDescriptor, setter.getAnnotations(), setter.mo1813k(), setter.getVisibility(), setter.mo5780S(), setter.isExternal(), setter.isInline(), mo3439j(), propertyDescriptor2Mo3423a == null ? null : propertyDescriptor2Mo3423a.getSetter(), setter.getSource());
            propertySetterDescriptorImpl2.m6600K0(propertySetterDescriptorImpl2.mo5873a0());
            propertySetterDescriptorImpl2.m6651O0(setter.mo3437i().get(0));
            propertySetterDescriptorImpl = propertySetterDescriptorImpl2;
        } else {
            propertySetterDescriptorImpl = null;
        }
        javaPropertyDescriptor.m6615S0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, mo3440l0(), mo3438i0());
        javaPropertyDescriptor.m6619X0(m6616T0());
        InterfaceC0107a<storage6<AbstractC7384g<?>>> interfaceC0107a = this.f5698o;
        if (interfaceC0107a != null) {
            javaPropertyDescriptor.m6691H0(this.f5697n, interfaceC0107a);
        }
        javaPropertyDescriptor.mo3398v0(mo3434e());
        javaPropertyDescriptor.m6620Y0(kotlinType3, getTypeParameters(), mo3433b0(), kotlinType2 == null ? null : DescriptorFactory.m25283i(this, kotlinType2, Annotations3.f5341b.m6144b()), Collections5.m22325m());
        return javaPropertyDescriptor;
    }

    @Override // p187U6.PropertyDescriptorImpl
    /* JADX INFO: renamed from: M0 */
    public PropertyDescriptorImpl mo1922M0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, PropertyDescriptor2 propertyDescriptor2, CallableMemberDescriptor.a aVar, Name2 name2, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m10303E(13);
        }
        if (modality == null) {
            m10303E(14);
        }
        if (descriptorVisibility2 == null) {
            m10303E(15);
        }
        if (aVar == null) {
            m10303E(16);
        }
        if (name2 == null) {
            m10303E(17);
        }
        if (sourceElement == null) {
            m10303E(18);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, getAnnotations(), modality, descriptorVisibility2, mo3435f0(), name2, sourceElement, propertyDescriptor2, aVar, this.f8554J, this.f8555K);
    }

    @Override // p187U6.PropertyDescriptorImpl, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: W */
    public <V> V mo3394W(CallableDescriptor.a<V> aVar) {
        Tuples<CallableDescriptor.a<?>, ?> tuples = this.f8555K;
        if (tuples == null || !tuples.m21610c().equals(aVar)) {
            return null;
        }
        return (V) this.f8555K.m21611d();
    }

    @Override // p187U6.PropertyDescriptorImpl
    /* JADX INFO: renamed from: W0 */
    public void mo6618W0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m10303E(22);
        }
        this.f8556L = kotlinType2;
    }

    @Override // p187U6.PropertyDescriptorImpl, p160R6.VariableDescriptor
    public boolean isConst() {
        KotlinType2 type = getType();
        return this.f8554J && ConstUtil.m5809a(type) && (!typeEnhancement5.m15778i(type) || KotlinBuiltIns.m4895v0(type));
    }
}
