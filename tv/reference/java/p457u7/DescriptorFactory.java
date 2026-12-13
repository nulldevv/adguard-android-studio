package p457u7;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Collections;
import p026C7.ContextClassReceiver;
import p026C7.ContextReceiver;
import p026C7.ExtensionReceiver;
import p080I7.KotlinType2;
import p080I7.KotlinTypeFactory;
import p080I7.TypeAttributes2;
import p080I7.TypeProjectionImpl;
import p080I7.Variance;
import p133O6.StandardNames;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.DescriptorVisibilities;
import p160R6.DescriptorVisibility2;
import p160R6.FunctionDescriptor;
import p160R6.Modality;
import p160R6.ModuleDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p160R6.SourceElement;
import p169S6.Annotations3;
import p187U6.ClassConstructorDescriptorImpl;
import p187U6.PropertyDescriptorImpl;
import p187U6.PropertyGetterDescriptorImpl;
import p187U6.PropertySetterDescriptorImpl;
import p187U6.ReceiverParameterDescriptorImpl;
import p187U6.SimpleFunctionDescriptorImpl;
import p187U6.ValueParameterDescriptorImpl;
import p417q7.Name2;
import p417q7.NameUtils;
import p497y7.DescriptorUtils2;

/* JADX INFO: renamed from: u7.e, reason: use source file name */
/* JADX INFO: compiled from: DescriptorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class DescriptorFactory {

    /* JADX INFO: renamed from: u7.e$a */
    /* JADX INFO: compiled from: DescriptorFactory.java */
    public static class a extends ClassConstructorDescriptorImpl {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ClassDescriptor classDescriptor, SourceElement sourceElement, boolean z9) {
            super(classDescriptor, null, Annotations3.f5341b.m6144b(), true, CallableMemberDescriptor.a.DECLARATION, sourceElement);
            if (classDescriptor == null) {
                m25292E(0);
            }
            if (sourceElement == null) {
                m25292E(1);
            }
            m6722n1(Collections.emptyList(), DescriptorUtils.m25316k(classDescriptor, z9));
        }

        /* JADX INFO: renamed from: E */
        private static /* synthetic */ void m25292E(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m25275a(int i9) {
        String str = (i9 == 12 || i9 == 23 || i9 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 12 || i9 == 23 || i9 == 25) ? 2 : 3];
        switch (i9) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case 9:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case 11:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case 10:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[0] = "descriptor";
                break;
            case 30:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i9 == 12) {
            objArr[1] = "createSetter";
        } else if (i9 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i9 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i9) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 12 && i9 != 23 && i9 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static ReceiverParameterDescriptor m25276b(CallableDescriptor callableDescriptor, KotlinType2 kotlinType2, Name2 name2, Annotations3 annotations3, int i9) {
        if (callableDescriptor == null) {
            m25275a(32);
        }
        if (annotations3 == null) {
            m25275a(33);
        }
        if (kotlinType2 == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(callableDescriptor, new ContextReceiver(callableDescriptor, kotlinType2, name2, null), annotations3, NameUtils.m23601a(i9));
    }

    /* JADX INFO: renamed from: c */
    public static ReceiverParameterDescriptor m25277c(ClassDescriptor classDescriptor, KotlinType2 kotlinType2, Name2 name2, Annotations3 annotations3, int i9) {
        if (classDescriptor == null) {
            m25275a(34);
        }
        if (annotations3 == null) {
            m25275a(35);
        }
        if (kotlinType2 == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(classDescriptor, new ContextClassReceiver(classDescriptor, kotlinType2, name2, null), annotations3, NameUtils.m23601a(i9));
    }

    /* JADX INFO: renamed from: d */
    public static PropertyGetterDescriptorImpl m25278d(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3) {
        if (propertyDescriptor2 == null) {
            m25275a(13);
        }
        if (annotations3 == null) {
            m25275a(14);
        }
        return m25284j(propertyDescriptor2, annotations3, true, false, false);
    }

    /* JADX INFO: renamed from: e */
    public static PropertySetterDescriptorImpl m25279e(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Annotations3 annotations4) {
        if (propertyDescriptor2 == null) {
            m25275a(0);
        }
        if (annotations3 == null) {
            m25275a(1);
        }
        if (annotations4 == null) {
            m25275a(2);
        }
        return m25288n(propertyDescriptor2, annotations3, annotations4, true, false, false, propertyDescriptor2.getSource());
    }

    /* JADX INFO: renamed from: f */
    public static PropertyDescriptor2 m25280f(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m25275a(26);
        }
        ModuleDescriptor moduleDescriptorM25312g = DescriptorUtils.m25312g(classDescriptor);
        ClassDescriptor classDescriptorMo25259a = StdlibClassFinder3.m25404a(moduleDescriptorM25312g).mo25259a(moduleDescriptorM25312g);
        if (classDescriptorMo25259a == null) {
            return null;
        }
        Annotations3.a aVar = Annotations3.f5341b;
        Annotations3 annotations3M6144b = aVar.m6144b();
        Modality modality = Modality.FINAL;
        DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5126e;
        Name2 name2 = StandardNames.f4066e;
        CallableMemberDescriptor.a aVar2 = CallableMemberDescriptor.a.SYNTHESIZED;
        PropertyDescriptorImpl propertyDescriptorImplM6605L0 = PropertyDescriptorImpl.m6605L0(classDescriptor, annotations3M6144b, modality, descriptorVisibility2, false, name2, aVar2, classDescriptor.getSource(), false, false, false, false, false, false);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = new PropertyGetterDescriptorImpl(propertyDescriptorImplM6605L0, aVar.m6144b(), modality, descriptorVisibility2, false, false, false, aVar2, null, classDescriptor.getSource());
        propertyDescriptorImplM6605L0.m6614R0(propertyGetterDescriptorImpl, null);
        propertyDescriptorImplM6605L0.m6620Y0(KotlinTypeFactory.m2532h(TypeAttributes2.f2252i.m2640i(), classDescriptorMo25259a.mo1811h(), Collections.singletonList(new TypeProjectionImpl(classDescriptor.mo1936r())), false), Collections.emptyList(), null, null, Collections.emptyList());
        propertyGetterDescriptorImpl.m6647N0(propertyDescriptorImplM6605L0.getReturnType());
        return propertyDescriptorImplM6605L0;
    }

    /* JADX INFO: renamed from: g */
    public static SimpleFunctionDescriptor m25281g(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m25275a(24);
        }
        Annotations3.a aVar = Annotations3.f5341b;
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM6654i1 = SimpleFunctionDescriptorImpl.m6654i1(classDescriptor, aVar.m6144b(), StandardNames.f4067f, CallableMemberDescriptor.a.SYNTHESIZED, classDescriptor.getSource());
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM6657k1 = simpleFunctionDescriptorImplM6654i1.mo6655O0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new ValueParameterDescriptorImpl(simpleFunctionDescriptorImplM6654i1, null, 0, aVar.m6144b(), Name2.m23594j("value"), DescriptorUtils2.m26262j(classDescriptor).m4919W(), false, false, false, null, classDescriptor.getSource())), classDescriptor.mo1936r(), Modality.FINAL, DescriptorVisibilities.f5126e);
        if (simpleFunctionDescriptorImplM6657k1 == null) {
            m25275a(25);
        }
        return simpleFunctionDescriptorImplM6657k1;
    }

    /* JADX INFO: renamed from: h */
    public static SimpleFunctionDescriptor m25282h(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m25275a(22);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM6657k1 = SimpleFunctionDescriptorImpl.m6654i1(classDescriptor, Annotations3.f5341b.m6144b(), StandardNames.f4065d, CallableMemberDescriptor.a.SYNTHESIZED, classDescriptor.getSource()).mo6655O0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), DescriptorUtils2.m26262j(classDescriptor).m4929l(Variance.INVARIANT, classDescriptor.mo1936r()), Modality.FINAL, DescriptorVisibilities.f5126e);
        if (simpleFunctionDescriptorImplM6657k1 == null) {
            m25275a(23);
        }
        return simpleFunctionDescriptorImplM6657k1;
    }

    /* JADX INFO: renamed from: i */
    public static ReceiverParameterDescriptor m25283i(CallableDescriptor callableDescriptor, KotlinType2 kotlinType2, Annotations3 annotations3) {
        if (callableDescriptor == null) {
            m25275a(30);
        }
        if (annotations3 == null) {
            m25275a(31);
        }
        if (kotlinType2 == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(callableDescriptor, new ExtensionReceiver(callableDescriptor, kotlinType2, null), annotations3);
    }

    /* JADX INFO: renamed from: j */
    public static PropertyGetterDescriptorImpl m25284j(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, boolean z9, boolean z10, boolean z11) {
        if (propertyDescriptor2 == null) {
            m25275a(15);
        }
        if (annotations3 == null) {
            m25275a(16);
        }
        return m25285k(propertyDescriptor2, annotations3, z9, z10, z11, propertyDescriptor2.getSource());
    }

    /* JADX INFO: renamed from: k */
    public static PropertyGetterDescriptorImpl m25285k(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, boolean z9, boolean z10, boolean z11, SourceElement sourceElement) {
        if (propertyDescriptor2 == null) {
            m25275a(17);
        }
        if (annotations3 == null) {
            m25275a(18);
        }
        if (sourceElement == null) {
            m25275a(19);
        }
        return new PropertyGetterDescriptorImpl(propertyDescriptor2, annotations3, propertyDescriptor2.mo1813k(), propertyDescriptor2.getVisibility(), z9, z10, z11, CallableMemberDescriptor.a.DECLARATION, null, sourceElement);
    }

    /* JADX INFO: renamed from: l */
    public static ClassConstructorDescriptorImpl m25286l(ClassDescriptor classDescriptor, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m25275a(20);
        }
        if (sourceElement == null) {
            m25275a(21);
        }
        return new a(classDescriptor, sourceElement, false);
    }

    /* JADX INFO: renamed from: m */
    public static PropertySetterDescriptorImpl m25287m(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Annotations3 annotations4, boolean z9, boolean z10, boolean z11, DescriptorVisibility2 descriptorVisibility2, SourceElement sourceElement) {
        if (propertyDescriptor2 == null) {
            m25275a(7);
        }
        if (annotations3 == null) {
            m25275a(8);
        }
        if (annotations4 == null) {
            m25275a(9);
        }
        if (descriptorVisibility2 == null) {
            m25275a(10);
        }
        if (sourceElement == null) {
            m25275a(11);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(propertyDescriptor2, annotations3, propertyDescriptor2.mo1813k(), descriptorVisibility2, z9, z10, z11, CallableMemberDescriptor.a.DECLARATION, null, sourceElement);
        propertySetterDescriptorImpl.m6651O0(PropertySetterDescriptorImpl.m6649M0(propertySetterDescriptorImpl, propertyDescriptor2.getType(), annotations4));
        return propertySetterDescriptorImpl;
    }

    /* JADX INFO: renamed from: n */
    public static PropertySetterDescriptorImpl m25288n(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Annotations3 annotations4, boolean z9, boolean z10, boolean z11, SourceElement sourceElement) {
        if (propertyDescriptor2 == null) {
            m25275a(3);
        }
        if (annotations3 == null) {
            m25275a(4);
        }
        if (annotations4 == null) {
            m25275a(5);
        }
        if (sourceElement == null) {
            m25275a(6);
        }
        return m25287m(propertyDescriptor2, annotations3, annotations4, z9, z10, z11, propertyDescriptor2.getVisibility(), sourceElement);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m25289o(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m25275a(29);
        }
        return functionDescriptor.mo3439j() == CallableMemberDescriptor.a.SYNTHESIZED && DescriptorUtils.m25293A(functionDescriptor.mo1806b());
    }

    /* JADX INFO: renamed from: p */
    public static boolean m25290p(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m25275a(28);
        }
        return functionDescriptor.getName().equals(StandardNames.f4067f) && m25289o(functionDescriptor);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m25291q(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m25275a(27);
        }
        return functionDescriptor.getName().equals(StandardNames.f4065d) && m25289o(functionDescriptor);
    }
}
