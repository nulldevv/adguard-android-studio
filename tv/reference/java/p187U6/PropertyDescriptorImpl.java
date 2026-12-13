package p187U6;

import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p026C7.ContextReceiver;
import p026C7.ExtensionReceiver;
import p026C7.ImplicitReceiver;
import p071H7.storage6;
import p080I7.DescriptorSubstitutor;
import p080I7.KotlinType2;
import p080I7.TypeSubstitution3;
import p080I7.TypeSubstitutor;
import p080I7.Variance;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.DeclarationDescriptorVisitor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FieldDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.PropertyAccessorDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.PropertyGetterDescriptor;
import p160R6.PropertySetterDescriptor;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SourceElement;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p170S7.SmartSet;
import p417q7.Name2;
import p477w7.AbstractC7384g;
import p497y7.DescriptorUtils2;

/* JADX INFO: renamed from: U6.C, reason: use source file name */
/* JADX INFO: compiled from: PropertyDescriptorImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor2 {

    /* JADX INFO: renamed from: A */
    public List<ReceiverParameterDescriptor> f5634A;

    /* JADX INFO: renamed from: B */
    public ReceiverParameterDescriptor f5635B;

    /* JADX INFO: renamed from: C */
    public ReceiverParameterDescriptor f5636C;

    /* JADX INFO: renamed from: D */
    public List<TypeParameterDescriptor> f5637D;

    /* JADX INFO: renamed from: E */
    public PropertyGetterDescriptorImpl f5638E;

    /* JADX INFO: renamed from: F */
    public PropertySetterDescriptor f5639F;

    /* JADX INFO: renamed from: G */
    public boolean f5640G;

    /* JADX INFO: renamed from: H */
    public FieldDescriptor f5641H;

    /* JADX INFO: renamed from: I */
    public FieldDescriptor f5642I;

    /* JADX INFO: renamed from: p */
    public final Modality f5643p;

    /* JADX INFO: renamed from: q */
    public DescriptorVisibility2 f5644q;

    /* JADX INFO: renamed from: r */
    public Collection<? extends PropertyDescriptor2> f5645r;

    /* JADX INFO: renamed from: s */
    public final PropertyDescriptor2 f5646s;

    /* JADX INFO: renamed from: t */
    public final CallableMemberDescriptor.a f5647t;

    /* JADX INFO: renamed from: u */
    public final boolean f5648u;

    /* JADX INFO: renamed from: v */
    public final boolean f5649v;

    /* JADX INFO: renamed from: w */
    public final boolean f5650w;

    /* JADX INFO: renamed from: x */
    public final boolean f5651x;

    /* JADX INFO: renamed from: y */
    public final boolean f5652y;

    /* JADX INFO: renamed from: z */
    public final boolean f5653z;

    /* JADX INFO: renamed from: U6.C$a */
    /* JADX INFO: compiled from: PropertyDescriptorImpl.java */
    public class a {

        /* JADX INFO: renamed from: a */
        public DeclarationDescriptor f5654a;

        /* JADX INFO: renamed from: b */
        public Modality f5655b;

        /* JADX INFO: renamed from: c */
        public DescriptorVisibility2 f5656c;

        /* JADX INFO: renamed from: f */
        public CallableMemberDescriptor.a f5659f;

        /* JADX INFO: renamed from: i */
        public ReceiverParameterDescriptor f5662i;

        /* JADX INFO: renamed from: k */
        public Name2 f5664k;

        /* JADX INFO: renamed from: l */
        public KotlinType2 f5665l;

        /* JADX INFO: renamed from: d */
        public PropertyDescriptor2 f5657d = null;

        /* JADX INFO: renamed from: e */
        public boolean f5658e = false;

        /* JADX INFO: renamed from: g */
        public TypeSubstitution3 f5660g = TypeSubstitution3.f2326b;

        /* JADX INFO: renamed from: h */
        public boolean f5661h = true;

        /* JADX INFO: renamed from: j */
        public List<TypeParameterDescriptor> f5663j = null;

        public a() {
            this.f5654a = PropertyDescriptorImpl.this.mo1806b();
            this.f5655b = PropertyDescriptorImpl.this.mo1813k();
            this.f5656c = PropertyDescriptorImpl.this.getVisibility();
            this.f5659f = PropertyDescriptorImpl.this.mo3439j();
            this.f5662i = PropertyDescriptorImpl.this.f5635B;
            this.f5664k = PropertyDescriptorImpl.this.getName();
            this.f5665l = PropertyDescriptorImpl.this.getType();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m6622a(int i9) {
            String str = (i9 == 1 || i9 == 2 || i9 == 3 || i9 == 5 || i9 == 7 || i9 == 9 || i9 == 11 || i9 == 19 || i9 == 13 || i9 == 14 || i9 == 16 || i9 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i9 == 1 || i9 == 2 || i9 == 3 || i9 == 5 || i9 == 7 || i9 == 9 || i9 == 11 || i9 == 19 || i9 == 13 || i9 == 14 || i9 == 16 || i9 == 17) ? 2 : 3];
            switch (i9) {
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
            if (i9 == 1) {
                objArr[1] = "setOwner";
            } else if (i9 == 2) {
                objArr[1] = "setOriginal";
            } else if (i9 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i9 == 5) {
                objArr[1] = "setReturnType";
            } else if (i9 == 7) {
                objArr[1] = "setModality";
            } else if (i9 == 9) {
                objArr[1] = "setVisibility";
            } else if (i9 == 11) {
                objArr[1] = "setKind";
            } else if (i9 == 19) {
                objArr[1] = "setName";
            } else if (i9 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i9 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i9 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i9 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i9) {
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
            if (i9 != 1 && i9 != 2 && i9 != 3 && i9 != 5 && i9 != 7 && i9 != 9 && i9 != 11 && i9 != 19 && i9 != 13 && i9 != 14 && i9 != 16 && i9 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: n */
        public PropertyDescriptor2 m6635n() {
            return PropertyDescriptorImpl.this.m6611N0(this);
        }

        /* JADX INFO: renamed from: o */
        public PropertyGetterDescriptor m6636o() {
            PropertyDescriptor2 propertyDescriptor2 = this.f5657d;
            if (propertyDescriptor2 == null) {
                return null;
            }
            return propertyDescriptor2.getGetter();
        }

        /* JADX INFO: renamed from: p */
        public PropertySetterDescriptor m6637p() {
            PropertyDescriptor2 propertyDescriptor2 = this.f5657d;
            if (propertyDescriptor2 == null) {
                return null;
            }
            return propertyDescriptor2.getSetter();
        }

        /* JADX INFO: renamed from: q */
        public a m6638q(boolean z9) {
            this.f5661h = z9;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public a m6639r(CallableMemberDescriptor.a aVar) {
            if (aVar == null) {
                m6622a(10);
            }
            this.f5659f = aVar;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public a m6640s(Modality modality) {
            if (modality == null) {
                m6622a(6);
            }
            this.f5655b = modality;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m6641t(CallableMemberDescriptor callableMemberDescriptor) {
            this.f5657d = (PropertyDescriptor2) callableMemberDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public a m6642u(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m6622a(0);
            }
            this.f5654a = declarationDescriptor;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public a m6643v(TypeSubstitution3 typeSubstitution3) {
            if (typeSubstitution3 == null) {
                m6622a(15);
            }
            this.f5660g = typeSubstitution3;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m6644w(DescriptorVisibility2 descriptorVisibility2) {
            if (descriptorVisibility2 == null) {
                m6622a(8);
            }
            this.f5656c = descriptorVisibility2;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyDescriptorImpl(DeclarationDescriptor declarationDescriptor, PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        super(declarationDescriptor, annotations3, name2, null, z9, sourceElement);
        if (declarationDescriptor == null) {
            m6603E(0);
        }
        if (annotations3 == null) {
            m6603E(1);
        }
        if (modality == null) {
            m6603E(2);
        }
        if (descriptorVisibility2 == null) {
            m6603E(3);
        }
        if (name2 == null) {
            m6603E(4);
        }
        if (aVar == null) {
            m6603E(5);
        }
        if (sourceElement == null) {
            m6603E(6);
        }
        this.f5645r = null;
        this.f5634A = Collections.emptyList();
        this.f5643p = modality;
        this.f5644q = descriptorVisibility2;
        this.f5646s = propertyDescriptor2 == null ? this : propertyDescriptor2;
        this.f5647t = aVar;
        this.f5648u = z10;
        this.f5649v = z11;
        this.f5650w = z12;
        this.f5651x = z13;
        this.f5652y = z14;
        this.f5653z = z15;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    /* JADX INFO: renamed from: E */
    private static /* synthetic */ void m6603E(int i9) {
        String str;
        int i10;
        if (i9 != 28 && i9 != 38 && i9 != 39 && i9 != 41 && i9 != 42) {
            switch (i9) {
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
        if (i9 != 28 && i9 != 38 && i9 != 39 && i9 != 41 && i9 != 42) {
            switch (i9) {
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    i10 = 2;
                    break;
                default:
                    i10 = 3;
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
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
        if (i9 == 28) {
            objArr[1] = "getSourceToUseForCopy";
        } else if (i9 == 38) {
            objArr[1] = "getOriginal";
        } else if (i9 == 39) {
            objArr[1] = "getKind";
        } else if (i9 == 41) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i9 != 42) {
            switch (i9) {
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
        switch (i9) {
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
        if (i9 != 28 && i9 != 38 && i9 != 39 && i9 != 41 && i9 != 42) {
            switch (i9) {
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
    public static PropertyDescriptorImpl m6605L0(DeclarationDescriptor declarationDescriptor, Annotations3 annotations3, Modality modality, DescriptorVisibility2 descriptorVisibility2, boolean z9, Name2 name2, CallableMemberDescriptor.a aVar, SourceElement sourceElement, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        if (declarationDescriptor == null) {
            m6603E(7);
        }
        if (annotations3 == null) {
            m6603E(8);
        }
        if (modality == null) {
            m6603E(9);
        }
        if (descriptorVisibility2 == null) {
            m6603E(10);
        }
        if (name2 == null) {
            m6603E(11);
        }
        if (aVar == null) {
            m6603E(12);
        }
        if (sourceElement == null) {
            m6603E(13);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, null, annotations3, modality, descriptorVisibility2, z9, name2, aVar, sourceElement, z10, z11, z12, z13, z14, z15);
    }

    /* JADX INFO: renamed from: Q0 */
    public static FunctionDescriptor m6606Q0(TypeSubstitutor typeSubstitutor, PropertyAccessorDescriptor propertyAccessorDescriptor) {
        if (typeSubstitutor == null) {
            m6603E(30);
        }
        if (propertyAccessorDescriptor == null) {
            m6603E(31);
        }
        if (propertyAccessorDescriptor.mo5873a0() != null) {
            return propertyAccessorDescriptor.mo5873a0().mo1933c(typeSubstitutor);
        }
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public static DescriptorVisibility2 m6607V0(DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar) {
        return (aVar == CallableMemberDescriptor.a.FAKE_OVERRIDE && DescriptorVisibilities.m5848g(descriptorVisibility2.mo5837f())) ? DescriptorVisibilities.f5129h : descriptorVisibility2;
    }

    /* JADX INFO: renamed from: a1 */
    public static ReceiverParameterDescriptor m6608a1(TypeSubstitutor typeSubstitutor, PropertyDescriptor2 propertyDescriptor2, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType2 kotlinType2M2776p = typeSubstitutor.m2776p(receiverParameterDescriptor.getType(), Variance.IN_VARIANCE);
        if (kotlinType2M2776p == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor2, new ContextReceiver(propertyDescriptor2, kotlinType2M2776p, ((ImplicitReceiver) receiverParameterDescriptor.getValue()).mo673a(), receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    /* JADX INFO: renamed from: b1 */
    public static ReceiverParameterDescriptor m6609b1(TypeSubstitutor typeSubstitutor, PropertyDescriptor2 propertyDescriptor2, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType2 kotlinType2M2776p = typeSubstitutor.m2776p(receiverParameterDescriptor.getType(), Variance.IN_VARIANCE);
        if (kotlinType2M2776p == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor2, new ExtensionReceiver(propertyDescriptor2, kotlinType2M2776p, receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: C0 */
    public boolean mo1786C0() {
        return this.f5651x;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: I */
    public boolean mo1790I() {
        return this.f5650w;
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor2 mo3397t0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, CallableMemberDescriptor.a aVar, boolean z9) {
        PropertyDescriptor2 propertyDescriptor2M6635n = m6617U0().m6642u(declarationDescriptor).m6641t(null).m6640s(modality).m6644w(descriptorVisibility2).m6639r(aVar).m6638q(z9).m6635n();
        if (propertyDescriptor2M6635n == null) {
            m6603E(42);
        }
        return propertyDescriptor2M6635n;
    }

    @Override // p160R6.VariableDescriptorWithAccessors
    /* JADX INFO: renamed from: L */
    public boolean mo3431L() {
        return this.f5653z;
    }

    /* JADX INFO: renamed from: M0 */
    public PropertyDescriptorImpl mo1922M0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility2 descriptorVisibility2, PropertyDescriptor2 propertyDescriptor2, CallableMemberDescriptor.a aVar, Name2 name2, SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m6603E(32);
        }
        if (modality == null) {
            m6603E(33);
        }
        if (descriptorVisibility2 == null) {
            m6603E(34);
        }
        if (aVar == null) {
            m6603E(35);
        }
        if (name2 == null) {
            m6603E(36);
        }
        if (sourceElement == null) {
            m6603E(37);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, propertyDescriptor2, getAnnotations(), modality, descriptorVisibility2, mo3435f0(), name2, aVar, sourceElement, mo3442o0(), isConst(), mo1790I(), mo1786C0(), isExternal(), mo3431L());
    }

    @Override // p160R6.DeclarationDescriptor
    /* JADX INFO: renamed from: N */
    public <R, D> R mo3422N(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d9) {
        return declarationDescriptorVisitor.mo3796f(this, d9);
    }

    /* JADX INFO: renamed from: N0 */
    public PropertyDescriptor2 m6611N0(a aVar) {
        ReceiverParameterDescriptor receiverParameterDescriptor;
        InterfaceC0107a<storage6<AbstractC7384g<?>>> interfaceC0107a;
        if (aVar == null) {
            m6603E(29);
        }
        PropertyDescriptorImpl propertyDescriptorImplMo1922M0 = mo1922M0(aVar.f5654a, aVar.f5655b, aVar.f5656c, aVar.f5657d, aVar.f5659f, aVar.f5664k, m6613P0(aVar.f5658e, aVar.f5657d));
        List<TypeParameterDescriptor> typeParameters = aVar.f5663j == null ? getTypeParameters() : aVar.f5663j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM2794b = DescriptorSubstitutor.m2794b(typeParameters, aVar.f5660g, propertyDescriptorImplMo1922M0, arrayList);
        KotlinType2 kotlinType2 = aVar.f5665l;
        KotlinType2 kotlinType2M2776p = typeSubstitutorM2794b.m2776p(kotlinType2, Variance.OUT_VARIANCE);
        if (kotlinType2M2776p == null) {
            return null;
        }
        KotlinType2 kotlinType2M2776p2 = typeSubstitutorM2794b.m2776p(kotlinType2, Variance.IN_VARIANCE);
        if (kotlinType2M2776p2 != null) {
            propertyDescriptorImplMo1922M0.mo6618W0(kotlinType2M2776p2);
        }
        ReceiverParameterDescriptor receiverParameterDescriptor2 = aVar.f5662i;
        if (receiverParameterDescriptor2 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo1933c = receiverParameterDescriptor2.mo1933c(typeSubstitutorM2794b);
            if (receiverParameterDescriptorMo1933c == null) {
                return null;
            }
            receiverParameterDescriptor = receiverParameterDescriptorMo1933c;
        } else {
            receiverParameterDescriptor = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = this.f5636C;
        ReceiverParameterDescriptor receiverParameterDescriptorM6609b1 = receiverParameterDescriptor3 != null ? m6609b1(typeSubstitutorM2794b, propertyDescriptorImplMo1922M0, receiverParameterDescriptor3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator<ReceiverParameterDescriptor> it = this.f5634A.iterator();
        while (it.hasNext()) {
            ReceiverParameterDescriptor receiverParameterDescriptorM6608a1 = m6608a1(typeSubstitutorM2794b, propertyDescriptorImplMo1922M0, it.next());
            if (receiverParameterDescriptorM6608a1 != null) {
                arrayList2.add(receiverParameterDescriptorM6608a1);
            }
        }
        propertyDescriptorImplMo1922M0.m6620Y0(kotlinType2M2776p, arrayList, receiverParameterDescriptor, receiverParameterDescriptorM6609b1, arrayList2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.f5638E == null ? null : new PropertyGetterDescriptorImpl(propertyDescriptorImplMo1922M0, this.f5638E.getAnnotations(), aVar.f5655b, m6607V0(this.f5638E.getVisibility(), aVar.f5659f), this.f5638E.mo5780S(), this.f5638E.isExternal(), this.f5638E.isInline(), aVar.f5659f, aVar.m6636o(), SourceElement.f5097a);
        if (propertyGetterDescriptorImpl != null) {
            KotlinType2 returnType = this.f5638E.getReturnType();
            propertyGetterDescriptorImpl.m6600K0(m6606Q0(typeSubstitutorM2794b, this.f5638E));
            propertyGetterDescriptorImpl.m6647N0(returnType != null ? typeSubstitutorM2794b.m2776p(returnType, Variance.OUT_VARIANCE) : null);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = this.f5639F == null ? null : new PropertySetterDescriptorImpl(propertyDescriptorImplMo1922M0, this.f5639F.getAnnotations(), aVar.f5655b, m6607V0(this.f5639F.getVisibility(), aVar.f5659f), this.f5639F.mo5780S(), this.f5639F.isExternal(), this.f5639F.isInline(), aVar.f5659f, aVar.m6637p(), SourceElement.f5097a);
        if (propertySetterDescriptorImpl != null) {
            List<ValueParameterDescriptor> listM6752M0 = FunctionDescriptorImpl.m6752M0(propertySetterDescriptorImpl, this.f5639F.mo3437i(), typeSubstitutorM2794b, false, false, null);
            if (listM6752M0 == null) {
                propertyDescriptorImplMo1922M0.m6619X0(true);
                listM6752M0 = Collections.singletonList(PropertySetterDescriptorImpl.m6649M0(propertySetterDescriptorImpl, DescriptorUtils2.m26262j(aVar.f5654a).m4907H(), this.f5639F.mo3437i().get(0).getAnnotations()));
            }
            if (listM6752M0.size() != 1) {
                throw new IllegalStateException();
            }
            propertySetterDescriptorImpl.m6600K0(m6606Q0(typeSubstitutorM2794b, this.f5639F));
            propertySetterDescriptorImpl.m6651O0(listM6752M0.get(0));
        }
        FieldDescriptor fieldDescriptor = this.f5641H;
        FieldDescriptorImpl fieldDescriptorImpl = fieldDescriptor == null ? null : new FieldDescriptorImpl(fieldDescriptor.getAnnotations(), propertyDescriptorImplMo1922M0);
        FieldDescriptor fieldDescriptor2 = this.f5642I;
        propertyDescriptorImplMo1922M0.m6615S0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, fieldDescriptorImpl, fieldDescriptor2 != null ? new FieldDescriptorImpl(fieldDescriptor2.getAnnotations(), propertyDescriptorImplMo1922M0) : null);
        if (aVar.f5661h) {
            SmartSet smartSetM6187a = SmartSet.m6187a();
            Iterator<? extends PropertyDescriptor2> it2 = mo3434e().iterator();
            while (it2.hasNext()) {
                smartSetM6187a.add(it2.next().mo1933c(typeSubstitutorM2794b));
            }
            propertyDescriptorImplMo1922M0.mo3398v0(smartSetM6187a);
        }
        if (isConst() && (interfaceC0107a = this.f5698o) != null) {
            propertyDescriptorImplMo1922M0.m6691H0(this.f5697n, interfaceC0107a);
        }
        return propertyDescriptorImplMo1922M0;
    }

    @Override // p160R6.PropertyDescriptor2
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public PropertyGetterDescriptorImpl getGetter() {
        return this.f5638E;
    }

    /* JADX INFO: renamed from: P0 */
    public final SourceElement m6613P0(boolean z9, PropertyDescriptor2 propertyDescriptor2) {
        SourceElement source;
        if (z9) {
            if (propertyDescriptor2 == null) {
                propertyDescriptor2 = mo3423a();
            }
            source = propertyDescriptor2.getSource();
        } else {
            source = SourceElement.f5097a;
        }
        if (source == null) {
            m6603E(28);
        }
        return source;
    }

    /* JADX INFO: renamed from: R0 */
    public void m6614R0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor) {
        m6615S0(propertyGetterDescriptorImpl, propertySetterDescriptor, null, null);
    }

    /* JADX INFO: renamed from: S0 */
    public void m6615S0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor, FieldDescriptor fieldDescriptor, FieldDescriptor fieldDescriptor2) {
        this.f5638E = propertyGetterDescriptorImpl;
        this.f5639F = propertySetterDescriptor;
        this.f5641H = fieldDescriptor;
        this.f5642I = fieldDescriptor2;
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m6616T0() {
        return this.f5640G;
    }

    /* JADX INFO: renamed from: U0 */
    public a m6617U0() {
        return new a();
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: W */
    public <V> V mo3394W(CallableDescriptor.a<V> aVar) {
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public void mo6618W0(KotlinType2 kotlinType2) {
        if (kotlinType2 == null) {
            m6603E(14);
        }
    }

    /* JADX INFO: renamed from: X0 */
    public void m6619X0(boolean z9) {
        this.f5640G = z9;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m6620Y0(KotlinType2 kotlinType2, List<? extends TypeParameterDescriptor> list, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<ReceiverParameterDescriptor> list2) {
        if (kotlinType2 == null) {
            m6603E(17);
        }
        if (list == null) {
            m6603E(18);
        }
        if (list2 == null) {
            m6603E(19);
        }
        m6689G0(kotlinType2);
        this.f5637D = new ArrayList(list);
        this.f5636C = receiverParameterDescriptor2;
        this.f5635B = receiverParameterDescriptor;
        this.f5634A = list2;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m6621Z0(DescriptorVisibility2 descriptorVisibility2) {
        if (descriptorVisibility2 == null) {
            m6603E(20);
        }
        this.f5644q = descriptorVisibility2;
    }

    @Override // p187U6.VariableDescriptorImpl, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: b0 */
    public ReceiverParameterDescriptor mo3433b0() {
        return this.f5635B;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: e */
    public Collection<? extends PropertyDescriptor2> mo3434e() {
        Collection<? extends PropertyDescriptor2> collectionEmptyList = this.f5645r;
        if (collectionEmptyList == null) {
            collectionEmptyList = Collections.emptyList();
        }
        if (collectionEmptyList == null) {
            m6603E(41);
        }
        return collectionEmptyList;
    }

    @Override // p187U6.VariableDescriptorImpl, p160R6.CallableDescriptor
    public KotlinType2 getReturnType() {
        KotlinType2 type = getType();
        if (type == null) {
            m6603E(23);
        }
        return type;
    }

    @Override // p160R6.PropertyDescriptor2
    public PropertySetterDescriptor getSetter() {
        return this.f5639F;
    }

    @Override // p187U6.VariableDescriptorImpl, p160R6.CallableDescriptor
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> list = this.f5637D;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // p160R6.DeclarationDescriptorWithVisibility, p160R6.MemberDescriptor
    public DescriptorVisibility2 getVisibility() {
        DescriptorVisibility2 descriptorVisibility2 = this.f5644q;
        if (descriptorVisibility2 == null) {
            m6603E(25);
        }
        return descriptorVisibility2;
    }

    @Override // p187U6.VariableDescriptorImpl, p160R6.CallableDescriptor
    /* JADX INFO: renamed from: h0 */
    public ReceiverParameterDescriptor mo3436h0() {
        return this.f5636C;
    }

    @Override // p160R6.PropertyDescriptor2
    /* JADX INFO: renamed from: i0 */
    public FieldDescriptor mo3438i0() {
        return this.f5642I;
    }

    @Override // p160R6.VariableDescriptor
    public boolean isConst() {
        return this.f5649v;
    }

    public boolean isExternal() {
        return this.f5652y;
    }

    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: j */
    public CallableMemberDescriptor.a mo3439j() {
        CallableMemberDescriptor.a aVar = this.f5647t;
        if (aVar == null) {
            m6603E(39);
        }
        return aVar;
    }

    @Override // p160R6.MemberDescriptor
    /* JADX INFO: renamed from: k */
    public Modality mo1813k() {
        Modality modality = this.f5643p;
        if (modality == null) {
            m6603E(24);
        }
        return modality;
    }

    @Override // p160R6.PropertyDescriptor2
    /* JADX INFO: renamed from: l0 */
    public FieldDescriptor mo3440l0() {
        return this.f5641H;
    }

    @Override // p160R6.CallableDescriptor
    /* JADX INFO: renamed from: m0 */
    public List<ReceiverParameterDescriptor> mo3441m0() {
        List<ReceiverParameterDescriptor> list = this.f5634A;
        if (list == null) {
            m6603E(22);
        }
        return list;
    }

    @Override // p160R6.VariableDescriptor
    /* JADX INFO: renamed from: o0 */
    public boolean mo3442o0() {
        return this.f5648u;
    }

    @Override // p160R6.PropertyDescriptor2
    /* JADX INFO: renamed from: u */
    public List<PropertyAccessorDescriptor> mo3443u() {
        ArrayList arrayList = new ArrayList(2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.f5638E;
        if (propertyGetterDescriptorImpl != null) {
            arrayList.add(propertyGetterDescriptorImpl);
        }
        PropertySetterDescriptor propertySetterDescriptor = this.f5639F;
        if (propertySetterDescriptor != null) {
            arrayList.add(propertySetterDescriptor);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p160R6.CallableMemberDescriptor
    /* JADX INFO: renamed from: v0 */
    public void mo3398v0(Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            m6603E(40);
        }
        this.f5645r = collection;
    }

    @Override // p160R6.Substitutable
    /* JADX INFO: renamed from: c */
    public PropertyDescriptor2 mo1933c(TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m6603E(27);
        }
        return typeSubstitutor.m2773k() ? this : m6617U0().m6643v(typeSubstitutor.m2772j()).m6641t(mo3423a()).m6635n();
    }

    @Override // p187U6.DeclarationDescriptorNonRootImpl
    /* JADX INFO: renamed from: a */
    public PropertyDescriptor2 mo3423a() {
        PropertyDescriptor2 propertyDescriptor2 = this.f5646s;
        PropertyDescriptor2 propertyDescriptor2Mo3423a = propertyDescriptor2 == this ? this : propertyDescriptor2.mo3423a();
        if (propertyDescriptor2Mo3423a == null) {
            m6603E(38);
        }
        return propertyDescriptor2Mo3423a;
    }
}
