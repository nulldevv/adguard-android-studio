package p208U7;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p009A8.KotlinType2;
import p068G7.KotlinBuiltIns;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ConstUtil;
import p098J7.DeclarationDescriptor;
import p098J7.DescriptorVisibility2;
import p098J7.Modality;
import p098J7.PropertyDescriptor2;
import p098J7.PropertySetterDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.PropertyDescriptorImpl;
import p128M7.PropertyGetterDescriptorImpl;
import p128M7.PropertySetterDescriptorImpl;
import p269a8.typeEnhancement5;
import p323e7.Tuples;
import p334f7.Collections4;
import p368i8.Name2;
import p412m8.DescriptorFactory;
import p434o8.AbstractC9874g;
import p488t7.InterfaceC10177a;
import p553z8.storage6;

/* JADX INFO: renamed from: U7.f, reason: use source file name */
/* JADX INFO: compiled from: JavaPropertyDescriptor.java */
/* JADX INFO: loaded from: classes3.dex */
public class JavaPropertyDescriptor extends PropertyDescriptorImpl implements JavaCallableMemberDescriptor {

    /* JADX INFO: renamed from: J */
    public final boolean f10477J;

    /* JADX INFO: renamed from: K */
    public final Tuples<CallableDescriptor.a<?>, ?> f10478K;

    /* JADX INFO: renamed from: L */
    public KotlinType2 f10479L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaPropertyDescriptor(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, Name2 name2, SourceElement sourceElement, PropertyDescriptor2 propertyDescriptor2, CallableMemberDescriptor.a aVar, boolean z10, Tuples<CallableDescriptor.a<?>, ?> tuples) {
        super(declarationDescriptor, propertyDescriptor2, annotations3, modality, descriptorVisibility2, z9, name2, aVar, sourceElement, false, false, false, false, false, false);
        if (declarationDescriptor == null) {
            m11881G(0);
        }
        if (annotations3 == null) {
            m11881G(1);
        }
        if (modality == null) {
            m11881G(2);
        }
        if (descriptorVisibility2 == null) {
            m11881G(3);
        }
        if (name2 == null) {
            m11881G(4);
        }
        if (sourceElement == null) {
            m11881G(5);
        }
        if (aVar == null) {
            m11881G(6);
        }
        this.f10479L = null;
        this.f10477J = z10;
        this.f10478K = tuples;
    }

    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m11881G(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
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
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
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
        if (i10 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: c1 */
    public static JavaPropertyDescriptor m11882c1(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, Name2 name2, SourceElement sourceElement, boolean z10) {
        if (declarationDescriptor == null) {
            m11881G(7);
        }
        if (annotations3 == null) {
            m11881G(8);
        }
        if (modality == null) {
            m11881G(9);
        }
        if (descriptorVisibility2 == null) {
            m11881G(10);
        }
        if (name2 == null) {
            m11881G(11);
        }
        if (sourceElement == null) {
            m11881G(12);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, annotations3, modality, descriptorVisibility2, z9, name2, sourceElement, null, CallableMemberDescriptor.a.DECLARATION, z10, null);
    }

    @Override // p128M7.VariableDescriptorImpl, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: E */
    public boolean mo1435E() {
        return false;
    }

    @Override // p208U7.JavaCallableMemberDescriptor
    /* JADX INFO: renamed from: F */
    public JavaCallableMemberDescriptor mo11870F(KotlinType2 kotlinType2, List<KotlinType2> list, KotlinType2 kotlinType3, Tuples<CallableDescriptor.a<?>, ?> tuples) {
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        if (list == null) {
            m11881G(19);
        }
        if (kotlinType3 == null) {
            m11881G(20);
        }
        PropertyDescriptor2 propertyDescriptor2Mo1426a = mo1426a() == this ? null : mo1426a();
        JavaPropertyDescriptor javaPropertyDescriptor = new JavaPropertyDescriptor(mo1427b(), getAnnotations(), mo1448k(), getVisibility(), mo1440c0(), getName(), getSource(), propertyDescriptor2Mo1426a, mo1446j(), this.f10477J, tuples);
        PropertyGetterDescriptorImpl getter = getGetter();
        if (getter != null) {
            propertyGetterDescriptorImpl = propertyGetterDescriptorImpl;
            PropertyGetterDescriptorImpl propertyGetterDescriptorImpl2 = new PropertyGetterDescriptorImpl(javaPropertyDescriptor, getter.getAnnotations(), getter.mo1448k(), getter.getVisibility(), getter.mo6896R(), getter.isExternal(), getter.isInline(), mo1446j(), propertyDescriptor2Mo1426a == null ? null : propertyDescriptor2Mo1426a.getGetter(), getter.getSource());
            propertyGetterDescriptorImpl.m7902K0(getter.mo6993Y());
            propertyGetterDescriptorImpl.m7949N0(kotlinType3);
        } else {
            propertyGetterDescriptorImpl = null;
        }
        PropertySetterDescriptor setter = getSetter();
        if (setter != null) {
            PropertySetterDescriptorImpl propertySetterDescriptorImpl2 = new PropertySetterDescriptorImpl(javaPropertyDescriptor, setter.getAnnotations(), setter.mo1448k(), setter.getVisibility(), setter.mo6896R(), setter.isExternal(), setter.isInline(), mo1446j(), propertyDescriptor2Mo1426a == null ? null : propertyDescriptor2Mo1426a.getSetter(), setter.getSource());
            propertySetterDescriptorImpl2.m7902K0(propertySetterDescriptorImpl2.mo6993Y());
            propertySetterDescriptorImpl2.m7953O0(setter.mo1444i().get(0));
            propertySetterDescriptorImpl = propertySetterDescriptorImpl2;
        } else {
            propertySetterDescriptorImpl = null;
        }
        javaPropertyDescriptor.m7917S0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, mo1445i0(), mo1443f0());
        javaPropertyDescriptor.m7921X0(m7918T0());
        InterfaceC10177a<storage6<AbstractC9874g<?>>> interfaceC10177a = this.f6895o;
        if (interfaceC10177a != null) {
            javaPropertyDescriptor.m7995H0(this.f6894n, interfaceC10177a);
        }
        javaPropertyDescriptor.mo1400r0(mo1441e());
        javaPropertyDescriptor.m7922Y0(kotlinType3, getTypeParameters(), mo1439Z(), kotlinType2 == null ? null : DescriptorFactory.m35156i(this, kotlinType2, Annotations3.f6132a.m7218b()), Collections4.m28624m());
        return javaPropertyDescriptor;
    }

    @Override // p128M7.PropertyDescriptorImpl
    /* JADX INFO: renamed from: M0 */
    public PropertyDescriptorImpl mo7912M0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, PropertyDescriptor2 propertyDescriptor2, CallableMemberDescriptor.a aVar, Name2 name2, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m11881G(13);
        }
        if (modality == null) {
            m11881G(14);
        }
        if (descriptorVisibility2 == null) {
            m11881G(15);
        }
        if (aVar == null) {
            m11881G(16);
        }
        if (name2 == null) {
            m11881G(17);
        }
        if (sourceElement == null) {
            m11881G(18);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, getAnnotations(), modality, descriptorVisibility2, mo1440c0(), name2, sourceElement, propertyDescriptor2, aVar, this.f10477J, this.f10478K);
    }

    @Override // p128M7.PropertyDescriptorImpl
    /* JADX INFO: renamed from: W0 */
    public void mo7920W0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m11881G(22);
        }
        this.f10479L = kotlinType2;
    }

    @Override // p128M7.PropertyDescriptorImpl, p098J7.VariableDescriptor
    public boolean isConst() {
        KotlinType2 type = getType();
        return this.f10477J && ConstUtil.m6930a(type) && (!typeEnhancement5.m14543i(type) || KotlinBuiltIns.m3954v0(type));
    }

    @Override // p128M7.PropertyDescriptorImpl, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: v */
    public <V> V mo1402v(CallableDescriptor.a<V> aVar) {
        Tuples<CallableDescriptor.a<?>, ?> tuples = this.f10478K;
        if (tuples == null || !tuples.m27666c().equals(aVar)) {
            return null;
        }
        return (V) this.f10478K.m27667d();
    }
}
