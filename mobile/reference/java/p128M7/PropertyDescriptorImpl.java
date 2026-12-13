package p128M7;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p009A8.DescriptorSubstitutor;
import p009A8.KotlinType2;
import p009A8.TypeSubstitution3;
import p009A8.TypeSubstitutor;
import p009A8.Variance;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.DeclarationDescriptorVisitor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FieldDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.PropertyAccessorDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.PropertyGetterDescriptor;
import p098J7.PropertySetterDescriptor;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SourceElement;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p109K8.SmartSet;
import p368i8.Name2;
import p434o8.AbstractC9874g;
import p456q8.DescriptorUtils2;
import p488t7.InterfaceC10177a;
import p500u8.ContextReceiver;
import p500u8.ExtensionReceiver;
import p500u8.ImplicitReceiver;
import p553z8.storage6;

/* JADX INFO: renamed from: M7.C, reason: use source file name */
/* JADX INFO: compiled from: PropertyDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor2 {

    /* JADX INFO: renamed from: A */
    public List<ReceiverParameterDescriptor> f6831A;

    /* JADX INFO: renamed from: B */
    public ReceiverParameterDescriptor f6832B;

    /* JADX INFO: renamed from: C */
    public ReceiverParameterDescriptor f6833C;

    /* JADX INFO: renamed from: D */
    public List<TypeParameterDescriptor> f6834D;

    /* JADX INFO: renamed from: E */
    public PropertyGetterDescriptorImpl f6835E;

    /* JADX INFO: renamed from: F */
    public PropertySetterDescriptor f6836F;

    /* JADX INFO: renamed from: G */
    public boolean f6837G;

    /* JADX INFO: renamed from: H */
    public FieldDescriptor f6838H;

    /* JADX INFO: renamed from: I */
    public FieldDescriptor f6839I;

    /* JADX INFO: renamed from: p */
    public final Modality f6840p;

    /* JADX INFO: renamed from: q */
    public DescriptorVisibility2 f6841q;

    /* JADX INFO: renamed from: r */
    public Collection<? extends PropertyDescriptor2> f6842r;

    /* JADX INFO: renamed from: s */
    public final PropertyDescriptor2 f6843s;

    /* JADX INFO: renamed from: t */
    public final CallableMemberDescriptor.a f6844t;

    /* JADX INFO: renamed from: u */
    public final boolean f6845u;

    /* JADX INFO: renamed from: v */
    public final boolean f6846v;

    /* JADX INFO: renamed from: w */
    public final boolean f6847w;

    /* JADX INFO: renamed from: x */
    public final boolean f6848x;

    /* JADX INFO: renamed from: y */
    public final boolean f6849y;

    /* JADX INFO: renamed from: z */
    public final boolean f6850z;

    /* JADX INFO: renamed from: M7.C$a */
    /* JADX INFO: compiled from: PropertyDescriptorImpl.java */
    public class a {

        /* JADX INFO: renamed from: a */
        public DeclarationDescriptor f6851a;

        /* JADX INFO: renamed from: b */
        public Modality f6852b;

        /* JADX INFO: renamed from: c */
        public DescriptorVisibility2 f6853c;

        /* JADX INFO: renamed from: f */
        public CallableMemberDescriptor.a f6856f;

        /* JADX INFO: renamed from: i */
        public ReceiverParameterDescriptor f6859i;

        /* JADX INFO: renamed from: k */
        public Name2 f6861k;

        /* JADX INFO: renamed from: l */
        public KotlinType2 f6862l;

        /* JADX INFO: renamed from: d */
        public PropertyDescriptor2 f6854d = null;

        /* JADX INFO: renamed from: e */
        public boolean f6855e = false;

        /* JADX INFO: renamed from: g */
        public TypeSubstitution3 f6857g = TypeSubstitution3.f409b;

        /* JADX INFO: renamed from: h */
        public boolean f6858h = true;

        /* JADX INFO: renamed from: j */
        public List<TypeParameterDescriptor> f6860j = null;

        public a() {
            this.f6851a = PropertyDescriptorImpl.this.mo1427b();
            this.f6852b = PropertyDescriptorImpl.this.mo1448k();
            this.f6853c = PropertyDescriptorImpl.this.getVisibility();
            this.f6856f = PropertyDescriptorImpl.this.mo1446j();
            this.f6859i = PropertyDescriptorImpl.this.f6832B;
            this.f6861k = PropertyDescriptorImpl.this.getName();
            this.f6862l = PropertyDescriptorImpl.this.getType();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m7924a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 5 || i10 == 7 || i10 == 9 || i10 == 11 || i10 == 19 || i10 == 13 || i10 == 14 || i10 == 16 || i10 == 17) ? 2 : 3];
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = Action.NAME_ATTRIBUTE;
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i10 == 1) {
                objArr[1] = "setOwner";
            } else if (i10 == 2) {
                objArr[1] = "setOriginal";
            } else if (i10 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i10 == 5) {
                objArr[1] = "setReturnType";
            } else if (i10 == 7) {
                objArr[1] = "setModality";
            } else if (i10 == 9) {
                objArr[1] = "setVisibility";
            } else if (i10 == 11) {
                objArr[1] = "setKind";
            } else if (i10 == 19) {
                objArr[1] = "setName";
            } else if (i10 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i10 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i10 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i10 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 5 && i10 != 7 && i10 != 9 && i10 != 11 && i10 != 19 && i10 != 13 && i10 != 14 && i10 != 16 && i10 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: n */
        public PropertyDescriptor2 m7937n() {
            return PropertyDescriptorImpl.this.m7913N0(this);
        }

        /* JADX INFO: renamed from: o */
        public PropertyGetterDescriptor m7938o() {
            PropertyDescriptor2 propertyDescriptor2 = this.f6854d;
            if (propertyDescriptor2 == null) {
                return null;
            }
            return propertyDescriptor2.getGetter();
        }

        /* JADX INFO: renamed from: p */
        public PropertySetterDescriptor m7939p() {
            PropertyDescriptor2 propertyDescriptor2 = this.f6854d;
            if (propertyDescriptor2 == null) {
                return null;
            }
            return propertyDescriptor2.getSetter();
        }

        /* JADX INFO: renamed from: q */
        public a m7940q(boolean z9) {
            this.f6858h = z9;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public a m7941r(CallableMemberDescriptor.a aVar) {
            if (aVar == null) {
                m7924a(10);
            }
            this.f6856f = aVar;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public a m7942s(Modality modality) {
            if (modality == null) {
                m7924a(6);
            }
            this.f6852b = modality;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m7943t(CallableMemberDescriptor callableMemberDescriptor) {
            this.f6854d = (PropertyDescriptor2) callableMemberDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public a m7944u(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m7924a(0);
            }
            this.f6851a = declarationDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public a m7945v(TypeSubstitution3 typeSubstitution3) {
            if (typeSubstitution3 == null) {
                m7924a(15);
            }
            this.f6857g = typeSubstitution3;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m7946w(DescriptorVisibility2 descriptorVisibility2) {
            if (descriptorVisibility2 == null) {
                m7924a(8);
            }
            this.f6853c = descriptorVisibility2;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyDescriptorImpl(DeclarationDescriptor declarationDescriptor, PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        super(declarationDescriptor, annotations3, name2, null, z9, sourceElement);
        if (declarationDescriptor == null) {
            m7904G(0);
        }
        if (annotations3 == null) {
            m7904G(1);
        }
        if (modality == null) {
            m7904G(2);
        }
        if (descriptorVisibility2 == null) {
            m7904G(3);
        }
        if (name2 == null) {
            m7904G(4);
        }
        if (aVar == null) {
            m7904G(5);
        }
        if (sourceElement == null) {
            m7904G(6);
        }
        this.f6842r = null;
        this.f6831A = Collections.emptyList();
        this.f6840p = modality;
        this.f6841q = descriptorVisibility2;
        this.f6843s = propertyDescriptor2 == null ? this : propertyDescriptor2;
        this.f6844t = aVar;
        this.f6845u = z10;
        this.f6846v = z11;
        this.f6847w = z12;
        this.f6848x = z13;
        this.f6849y = z14;
        this.f6850z = z15;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX INFO: renamed from: G */
    private static /* synthetic */ void m7904G(int i10) {
        String str;
        int i11;
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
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
            case 20:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 5:
            case 12:
            case 35:
                objArr[0] = "kind";
                break;
            case 6:
            case 13:
            case 37:
                objArr[0] = "source";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 14:
                objArr[0] = "inType";
                break;
            case 15:
            case 17:
                objArr[0] = "outType";
                break;
            case 16:
            case 18:
                objArr[0] = "typeParameters";
                break;
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                break;
            case 27:
                objArr[0] = "originalSubstitutor";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[0] = "copyConfiguration";
                break;
            case 30:
                objArr[0] = "substitutor";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[0] = "accessorDescriptor";
                break;
            case 32:
                objArr[0] = "newOwner";
                break;
            case 33:
                objArr[0] = "newModality";
                break;
            case 34:
                objArr[0] = "newVisibility";
                break;
            case 36:
                objArr[0] = "newName";
                break;
            case 40:
                objArr[0] = "overriddenDescriptors";
                break;
        }
        if (i10 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i10 == 38) {
            objArr[1] = "getOriginal";
        } else if (i10 == 39) {
            objArr[1] = "getKind";
        } else if (i10 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 42) {
            switch (i10) {
                case 21:
                    objArr[1] = "getTypeParameters";
                    break;
                case 22:
                    objArr[1] = "getContextReceiverParameters";
                    break;
                case 23:
                    objArr[1] = "getReturnType";
                    break;
                case 24:
                    objArr[1] = "getModality";
                    break;
                case 25:
                    objArr[1] = "getVisibility";
                    break;
                case 26:
                    objArr[1] = "getAccessors";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                objArr[2] = "create";
                break;
            case 14:
                objArr[2] = "setInType";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "setType";
                break;
            case 20:
                objArr[2] = "setVisibility";
                break;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 28:
            case 38:
            case 39:
            case 41:
            case 42:
                break;
            case 27:
                objArr[2] = "substitute";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[2] = "doSubstitute";
                break;
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[2] = "getSubstitutedInitialSignatureDescriptor";
                break;
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 40:
                objArr[2] = "setOverriddenDescriptors";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 28 && i10 != 38 && i10 != 39 && i10 != 41 && i10 != 42) {
            switch (i10) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: L0 */
    public static PropertyDescriptorImpl m7906L0(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        if (declarationDescriptor == null) {
            m7904G(7);
        }
        if (annotations3 == null) {
            m7904G(8);
        }
        if (modality == null) {
            m7904G(9);
        }
        if (descriptorVisibility2 == null) {
            m7904G(10);
        }
        if (name2 == null) {
            m7904G(11);
        }
        if (aVar == null) {
            m7904G(12);
        }
        if (sourceElement == null) {
            m7904G(13);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, null, annotations3, modality, descriptorVisibility2, z9, name2, aVar, sourceElement, z10, z11, z12, z13, z14, z15);
    }

    /* JADX INFO: renamed from: Q0 */
    public static FunctionDescriptor m7907Q0(TypeSubstitutor typeSubstitutor, PropertyAccessorDescriptor propertyAccessorDescriptor) {
        if (typeSubstitutor == null) {
            m7904G(30);
        }
        if (propertyAccessorDescriptor == null) {
            m7904G(31);
        }
        if (propertyAccessorDescriptor.mo6993Y() != null) {
            return propertyAccessorDescriptor.mo6993Y().mo1395c(typeSubstitutor);
        }
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public static DescriptorVisibility2 m7908V0(DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar) {
        return (aVar == CallableMemberDescriptor.a.FAKE_OVERRIDE && DescriptorVisibilities.m6969g(descriptorVisibility2.mo6958f())) ? DescriptorVisibilities.f5892h : descriptorVisibility2;
    }

    /* JADX INFO: renamed from: a1 */
    public static ReceiverParameterDescriptor m7909a1(TypeSubstitutor typeSubstitutor, PropertyDescriptor2 propertyDescriptor2, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType2 kotlinType2M549p = typeSubstitutor.m549p(receiverParameterDescriptor.getType(), Variance.IN_VARIANCE);
        if (kotlinType2M549p == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor2, new ContextReceiver(propertyDescriptor2, kotlinType2M549p, ((ImplicitReceiver) receiverParameterDescriptor.getValue()).mo38470a(), receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    /* JADX INFO: renamed from: b1 */
    public static ReceiverParameterDescriptor m7910b1(TypeSubstitutor typeSubstitutor, PropertyDescriptor2 propertyDescriptor2, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType2 kotlinType2M549p = typeSubstitutor.m549p(receiverParameterDescriptor.getType(), Variance.IN_VARIANCE);
        if (kotlinType2M549p == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor2, new ExtensionReceiver(propertyDescriptor2, kotlinType2M549p, receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: J */
    public boolean mo1436J() {
        return this.f6847w;
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor2 mo1397H0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        PropertyDescriptor2 propertyDescriptor2M7937n = m7919U0().m7944u(declarationDescriptor).m7943t(null).m7942s(modality).m7946w(descriptorVisibility2).m7941r(aVar).m7940q(z9).m7937n();
        if (propertyDescriptor2M7937n == null) {
            m7904G(42);
        }
        return propertyDescriptor2M7937n;
    }

    @Override // p098J7.VariableDescriptorWithAccessors
    /* JADX INFO: renamed from: L */
    public boolean mo1437L() {
        return this.f6850z;
    }

    /* JADX INFO: renamed from: M0 */
    public PropertyDescriptorImpl mo7912M0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, PropertyDescriptor2 propertyDescriptor2, CallableMemberDescriptor.a aVar, Name2 name2, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m7904G(32);
        }
        if (modality == null) {
            m7904G(33);
        }
        if (descriptorVisibility2 == null) {
            m7904G(34);
        }
        if (aVar == null) {
            m7904G(35);
        }
        if (name2 == null) {
            m7904G(36);
        }
        if (sourceElement == null) {
            m7904G(37);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, propertyDescriptor2, getAnnotations(), modality, descriptorVisibility2, mo1440c0(), name2, aVar, sourceElement, mo1449k0(), isConst(), mo1436J(), mo1451y0(), isExternal(), mo1437L());
    }

    /* JADX INFO: renamed from: N0 */
    public PropertyDescriptor2 m7913N0(a aVar) {
        ReceiverParameterDescriptor receiverParameterDescriptor;
        InterfaceC10177a<storage6<AbstractC9874g<?>>> interfaceC10177a;
        if (aVar == null) {
            m7904G(29);
        }
        PropertyDescriptorImpl propertyDescriptorImplMo7912M0 = mo7912M0(aVar.f6851a, aVar.f6852b, aVar.f6853c, aVar.f6854d, aVar.f6856f, aVar.f6861k, m7915P0(aVar.f6855e, aVar.f6854d));
        List<TypeParameterDescriptor> typeParameters = aVar.f6860j == null ? getTypeParameters() : aVar.f6860j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM567b = DescriptorSubstitutor.m567b(typeParameters, aVar.f6857g, propertyDescriptorImplMo7912M0, arrayList);
        KotlinType2 kotlinType2 = aVar.f6862l;
        KotlinType2 kotlinType2M549p = typeSubstitutorM567b.m549p(kotlinType2, Variance.OUT_VARIANCE);
        if (kotlinType2M549p == null) {
            return null;
        }
        KotlinType2 kotlinType2M549p2 = typeSubstitutorM567b.m549p(kotlinType2, Variance.IN_VARIANCE);
        if (kotlinType2M549p2 != null) {
            propertyDescriptorImplMo7912M0.mo7920W0(kotlinType2M549p2);
        }
        ReceiverParameterDescriptor receiverParameterDescriptor2 = aVar.f6859i;
        if (receiverParameterDescriptor2 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo1395c = receiverParameterDescriptor2.mo1395c(typeSubstitutorM567b);
            if (receiverParameterDescriptorMo1395c == null) {
                return null;
            }
            receiverParameterDescriptor = receiverParameterDescriptorMo1395c;
        } else {
            receiverParameterDescriptor = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = this.f6833C;
        ReceiverParameterDescriptor receiverParameterDescriptorM7910b1 = receiverParameterDescriptor3 != null ? m7910b1(typeSubstitutorM567b, propertyDescriptorImplMo7912M0, receiverParameterDescriptor3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator<ReceiverParameterDescriptor> it = this.f6831A.iterator();
        while (it.hasNext()) {
            ReceiverParameterDescriptor receiverParameterDescriptorM7909a1 = m7909a1(typeSubstitutorM567b, propertyDescriptorImplMo7912M0, it.next());
            if (receiverParameterDescriptorM7909a1 != null) {
                arrayList2.add(receiverParameterDescriptorM7909a1);
            }
        }
        propertyDescriptorImplMo7912M0.m7922Y0(kotlinType2M549p, arrayList, receiverParameterDescriptor, receiverParameterDescriptorM7910b1, arrayList2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.f6835E == null ? null : new PropertyGetterDescriptorImpl(propertyDescriptorImplMo7912M0, this.f6835E.getAnnotations(), aVar.f6852b, m7908V0(this.f6835E.getVisibility(), aVar.f6856f), this.f6835E.mo6896R(), this.f6835E.isExternal(), this.f6835E.isInline(), aVar.f6856f, aVar.m7938o(), SourceElement.f5860a);
        if (propertyGetterDescriptorImpl != null) {
            KotlinType2 returnType = this.f6835E.getReturnType();
            propertyGetterDescriptorImpl.m7902K0(m7907Q0(typeSubstitutorM567b, this.f6835E));
            propertyGetterDescriptorImpl.m7949N0(returnType != null ? typeSubstitutorM567b.m549p(returnType, Variance.OUT_VARIANCE) : null);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = this.f6836F == null ? null : new PropertySetterDescriptorImpl(propertyDescriptorImplMo7912M0, this.f6836F.getAnnotations(), aVar.f6852b, m7908V0(this.f6836F.getVisibility(), aVar.f6856f), this.f6836F.mo6896R(), this.f6836F.isExternal(), this.f6836F.isInline(), aVar.f6856f, aVar.m7939p(), SourceElement.f5860a);
        if (propertySetterDescriptorImpl != null) {
            List<ValueParameterDescriptor> listM8060M0 = FunctionDescriptorImpl.m8060M0(propertySetterDescriptorImpl, this.f6836F.mo1444i(), typeSubstitutorM567b, false, false, null);
            if (listM8060M0 == null) {
                propertyDescriptorImplMo7912M0.m7921X0(true);
                listM8060M0 = Collections.singletonList(PropertySetterDescriptorImpl.m7951M0(propertySetterDescriptorImpl, DescriptorUtils2.m37637j(aVar.f6851a).m3966H(), this.f6836F.mo1444i().get(0).getAnnotations()));
            }
            if (listM8060M0.size() != 1) {
                throw new IllegalStateException();
            }
            propertySetterDescriptorImpl.m7902K0(m7907Q0(typeSubstitutorM567b, this.f6836F));
            propertySetterDescriptorImpl.m7953O0(listM8060M0.get(0));
        }
        FieldDescriptor fieldDescriptor = this.f6838H;
        FieldDescriptorImpl fieldDescriptorImpl = fieldDescriptor == null ? null : new FieldDescriptorImpl(fieldDescriptor.getAnnotations(), propertyDescriptorImplMo7912M0);
        FieldDescriptor fieldDescriptor2 = this.f6839I;
        propertyDescriptorImplMo7912M0.m7917S0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, fieldDescriptorImpl, fieldDescriptor2 != null ? new FieldDescriptorImpl(fieldDescriptor2.getAnnotations(), propertyDescriptorImplMo7912M0) : null);
        if (aVar.f6858h) {
            SmartSet smartSetM7261a = SmartSet.m7261a();
            Iterator<? extends PropertyDescriptor2> it2 = mo1441e().iterator();
            while (it2.hasNext()) {
                smartSetM7261a.add(it2.next().mo1395c(typeSubstitutorM567b));
            }
            propertyDescriptorImplMo7912M0.mo1400r0(smartSetM7261a);
        }
        if (isConst() && (interfaceC10177a = this.f6895o) != null) {
            propertyDescriptorImplMo7912M0.m7995H0(this.f6894n, interfaceC10177a);
        }
        return propertyDescriptorImplMo7912M0;
    }

    @Override // p098J7.PropertyDescriptor2
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public PropertyGetterDescriptorImpl getGetter() {
        return this.f6835E;
    }

    /* JADX INFO: renamed from: P0 */
    public final SourceElement m7915P0(boolean z9, PropertyDescriptor2 propertyDescriptor2) {
        SourceElement source;
        if (z9) {
            if (propertyDescriptor2 == null) {
                propertyDescriptor2 = mo1426a();
            }
            source = propertyDescriptor2.getSource();
        } else {
            source = SourceElement.f5860a;
        }
        if (source == null) {
            m7904G(28);
        }
        return source;
    }

    /* JADX INFO: renamed from: R0 */
    public void m7916R0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor) {
        m7917S0(propertyGetterDescriptorImpl, propertySetterDescriptor, null, null);
    }

    /* JADX INFO: renamed from: S0 */
    public void m7917S0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor, FieldDescriptor fieldDescriptor, FieldDescriptor fieldDescriptor2) {
        this.f6835E = propertyGetterDescriptorImpl;
        this.f6836F = propertySetterDescriptor;
        this.f6838H = fieldDescriptor;
        this.f6839I = fieldDescriptor2;
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m7918T0() {
        return this.f6837G;
    }

    /* JADX INFO: renamed from: U0 */
    public a m7919U0() {
        return new a();
    }

    /* JADX INFO: renamed from: W0 */
    public void mo7920W0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m7904G(14);
        }
    }

    /* JADX INFO: renamed from: X0 */
    public void m7921X0(boolean z9) {
        this.f6837G = z9;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m7922Y0(KotlinType2 kotlinType2, List<? extends TypeParameterDescriptor> list, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list2) {
        if (kotlinType2 == null) {
            m7904G(17);
        }
        if (list == null) {
            m7904G(18);
        }
        if (list2 == null) {
            m7904G(19);
        }
        m7993G0(kotlinType2);
        this.f6834D = new ArrayList(list);
        this.f6833C = receiverParameterDescriptor2;
        this.f6832B = receiverParameterDescriptor;
        this.f6831A = list2;
    }

    @Override // p128M7.VariableDescriptorImpl, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: Z */
    public ReceiverParameterDescriptor mo1439Z() {
        return this.f6832B;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m7923Z0(DescriptorVisibility2 descriptorVisibility2) {
        if (descriptorVisibility2 == null) {
            m7904G(20);
        }
        this.f6841q = descriptorVisibility2;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends PropertyDescriptor2> mo1441e() {
        Collection<? extends PropertyDescriptor2> collectionEmptyList = this.f6842r;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            m7904G(41);
        }
        return collectionEmptyList;
    }

    @Override // p128M7.VariableDescriptorImpl, p098J7.CallableDescriptor
    /* JADX INFO: renamed from: e0 */
    public ReceiverParameterDescriptor mo1442e0() {
        return this.f6833C;
    }

    @Override // p098J7.PropertyDescriptor2
    /* JADX INFO: renamed from: f0 */
    public FieldDescriptor mo1443f0() {
        return this.f6839I;
    }

    @Override // p128M7.VariableDescriptorImpl, p098J7.CallableDescriptor
    public KotlinType2 getReturnType() {
        KotlinType2 type = getType();
        if (type == null) {
            m7904G(23);
        }
        return type;
    }

    @Override // p098J7.PropertyDescriptor2
    public PropertySetterDescriptor getSetter() {
        return this.f6836F;
    }

    @Override // p128M7.VariableDescriptorImpl, p098J7.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> list = this.f6834D;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p098J7.DeclarationDescriptorWithVisibility, p098J7.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = this.f6841q;
        if (descriptorVisibility2 == null) {
            m7904G(25);
        }
        return descriptorVisibility2;
    }

    @Override // p098J7.PropertyDescriptor2
    /* JADX INFO: renamed from: i0 */
    public FieldDescriptor mo1445i0() {
        return this.f6838H;
    }

    @Override // p098J7.VariableDescriptor
    public boolean isConst() {
        return this.f6846v;
    }

    @Override // p098J7.MemberDescriptor
    public boolean isExternal() {
        return this.f6849y;
    }

    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: j */
    public CallableMemberDescriptor.a mo1446j() {
        CallableMemberDescriptor.a aVar = this.f6844t;
        if (aVar == null) {
            m7904G(39);
        }
        return aVar;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: j0 */
    public List<ReceiverParameterDescriptor> mo1447j0() {
        List<ReceiverParameterDescriptor> list = this.f6831A;
        if (list == null) {
            m7904G(22);
        }
        return list;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1448k() {
        Modality modality = this.f6840p;
        if (modality == null) {
            m7904G(24);
        }
        return modality;
    }

    @Override // p098J7.VariableDescriptor
    /* JADX INFO: renamed from: k0 */
    public boolean mo1449k0() {
        return this.f6845u;
    }

    @Override // p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: p0 */
    public <R, D> R mo1432p0(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d10) {
        return declarationDescriptorVisitor.mo1951h(this, d10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p098J7.CallableMemberDescriptor
    /* JADX INFO: renamed from: r0 */
    public void mo1400r0(Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            m7904G(40);
        }
        this.f6842r = collection;
    }

    @Override // p098J7.PropertyDescriptor2
    /* JADX INFO: renamed from: u */
    public List<PropertyAccessorDescriptor> mo1450u() {
        ArrayList arrayList = new ArrayList(2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.f6835E;
        if (propertyGetterDescriptorImpl != null) {
            arrayList.add(propertyGetterDescriptorImpl);
        }
        PropertySetterDescriptor propertySetterDescriptor = this.f6836F;
        if (propertySetterDescriptor != null) {
            arrayList.add(propertySetterDescriptor);
        }
        return arrayList;
    }

    @Override // p098J7.CallableDescriptor
    /* JADX INFO: renamed from: v */
    public <V> V mo1402v(CallableDescriptor.a<V> aVar) {
        return null;
    }

    @Override // p098J7.MemberDescriptor
    /* JADX INFO: renamed from: y0 */
    public boolean mo1451y0() {
        return this.f6848x;
    }

    @Override // p098J7.Substitutable
    /* JADX INFO: renamed from: c */
    public PropertyDescriptor2 mo1395c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m7904G(27);
        }
        return typeSubstitutor.m546k() ? this : m7919U0().m7945v(typeSubstitutor.m545j()).m7943t(mo1426a()).m7937n();
    }

    @Override // p128M7.DeclarationDescriptorNonRootImpl, p128M7.DeclarationDescriptorImpl, p098J7.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    public PropertyDescriptor2 mo1426a() {
        PropertyDescriptor2 propertyDescriptor2 = this.f6843s;
        PropertyDescriptor2 propertyDescriptor2Mo1426a = propertyDescriptor2 == this ? this : propertyDescriptor2.mo1426a();
        if (propertyDescriptor2Mo1426a == null) {
            m7904G(38);
        }
        return propertyDescriptor2Mo1426a;
    }
}
