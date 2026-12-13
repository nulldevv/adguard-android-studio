package p412m8;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Collections;
import p009A8.KotlinType2;
import p009A8.KotlinTypeFactory;
import p009A8.TypeAttributes2;
import p009A8.TypeProjectionImpl;
import p009A8.Variance;
import p068G7.StandardNames;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.DescriptorVisibilities;
import p098J7.DescriptorVisibility2;
import p098J7.FunctionDescriptor;
import p098J7.Modality;
import p098J7.ModuleDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p098J7.SourceElement;
import p108K7.Annotations3;
import p128M7.ClassConstructorDescriptorImpl;
import p128M7.PropertyDescriptorImpl;
import p128M7.PropertyGetterDescriptorImpl;
import p128M7.PropertySetterDescriptorImpl;
import p128M7.ReceiverParameterDescriptorImpl;
import p128M7.SimpleFunctionDescriptorImpl;
import p128M7.ValueParameterDescriptorImpl;
import p368i8.Name2;
import p368i8.NameUtils;
import p456q8.DescriptorUtils2;
import p500u8.ContextClassReceiver;
import p500u8.ContextReceiver;
import p500u8.ExtensionReceiver;

/* JADX INFO: renamed from: m8.e, reason: use source file name */
/* JADX INFO: compiled from: DescriptorFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class DescriptorFactory {

    /* JADX INFO: renamed from: m8.e$a */
    /* JADX INFO: compiled from: DescriptorFactory.java */
    public static class a extends ClassConstructorDescriptorImpl {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ClassDescriptor classDescriptor, SourceElement sourceElement, boolean z9) {
            super(classDescriptor, null, Annotations3.f6132a.m7218b(), true, CallableMemberDescriptor.a.DECLARATION, sourceElement);
            if (classDescriptor == null) {
                m35165G(0);
            }
            if (sourceElement == null) {
                m35165G(1);
            }
            m8028n1(Collections.emptyList(), DescriptorUtils.m35189k(classDescriptor, z9));
        }

        /* JADX INFO: renamed from: G */
        private static /* synthetic */ void m35165G(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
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
    public static /* synthetic */ void m35148a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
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
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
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
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static ReceiverParameterDescriptor m35149b(CallableDescriptor callableDescriptor, KotlinType2 kotlinType2, Name2 name2, Annotations3 annotations3, int i10) {
        if (callableDescriptor == null) {
            m35148a(32);
        }
        if (annotations3 == null) {
            m35148a(33);
        }
        if (kotlinType2 == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(callableDescriptor, new ContextReceiver(callableDescriptor, kotlinType2, name2, null), annotations3, NameUtils.m29904a(i10));
    }

    /* JADX INFO: renamed from: c */
    public static ReceiverParameterDescriptor m35150c(ClassDescriptor classDescriptor, KotlinType2 kotlinType2, Name2 name2, Annotations3 annotations3, int i10) {
        if (classDescriptor == null) {
            m35148a(34);
        }
        if (annotations3 == null) {
            m35148a(35);
        }
        if (kotlinType2 == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(classDescriptor, new ContextClassReceiver(classDescriptor, kotlinType2, name2, null), annotations3, NameUtils.m29904a(i10));
    }

    /* JADX INFO: renamed from: d */
    public static PropertyGetterDescriptorImpl m35151d(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3) {
        if (propertyDescriptor2 == null) {
            m35148a(13);
        }
        if (annotations3 == null) {
            m35148a(14);
        }
        return m35157j(propertyDescriptor2, annotations3, true, false, false);
    }

    /* JADX INFO: renamed from: e */
    public static PropertySetterDescriptorImpl m35152e(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Annotations3 annotations4) {
        if (propertyDescriptor2 == null) {
            m35148a(0);
        }
        if (annotations3 == null) {
            m35148a(1);
        }
        if (annotations4 == null) {
            m35148a(2);
        }
        return m35161n(propertyDescriptor2, annotations3, annotations4, true, false, false, propertyDescriptor2.getSource());
    }

    /* JADX INFO: renamed from: f */
    public static PropertyDescriptor2 m35153f(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m35148a(26);
        }
        ModuleDescriptor moduleDescriptorM35185g = DescriptorUtils.m35185g(classDescriptor);
        ClassDescriptor classDescriptorMo35132a = StdlibClassFinder3.m35277a(moduleDescriptorM35185g).mo35132a(moduleDescriptorM35185g);
        if (classDescriptorMo35132a == null) {
            return null;
        }
        Annotations3.a aVar = Annotations3.f6132a;
        Annotations3 annotations3M7218b = aVar.m7218b();
        Modality modality = Modality.FINAL;
        DescriptorVisibility2 descriptorVisibility2 = DescriptorVisibilities.f5889e;
        Name2 name2 = StandardNames.f2732e;
        CallableMemberDescriptor.a aVar2 = CallableMemberDescriptor.a.SYNTHESIZED;
        PropertyDescriptorImpl propertyDescriptorImplM7906L0 = PropertyDescriptorImpl.m7906L0(classDescriptor, annotations3M7218b, modality, descriptorVisibility2, false, name2, aVar2, classDescriptor.getSource(), false, false, false, false, false, false);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = new PropertyGetterDescriptorImpl(propertyDescriptorImplM7906L0, aVar.m7218b(), modality, descriptorVisibility2, false, false, false, aVar2, null, classDescriptor.getSource());
        propertyDescriptorImplM7906L0.m7916R0(propertyGetterDescriptorImpl, null);
        propertyDescriptorImplM7906L0.m7922Y0(KotlinTypeFactory.m302h(TypeAttributes2.f335i.m411i(), classDescriptorMo35132a.mo4437h(), Collections.singletonList(new TypeProjectionImpl(classDescriptor.mo6912r())), false), Collections.emptyList(), null, null, Collections.emptyList());
        propertyGetterDescriptorImpl.m7949N0(propertyDescriptorImplM7906L0.getReturnType());
        return propertyDescriptorImplM7906L0;
    }

    /* JADX INFO: renamed from: g */
    public static SimpleFunctionDescriptor m35154g(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m35148a(24);
        }
        Annotations3.a aVar = Annotations3.f6132a;
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM7956i1 = SimpleFunctionDescriptorImpl.m7956i1(classDescriptor, aVar.m7218b(), StandardNames.f2733f, CallableMemberDescriptor.a.SYNTHESIZED, classDescriptor.getSource());
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM7959k1 = simpleFunctionDescriptorImplM7956i1.mo7957O0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(new ValueParameterDescriptorImpl(simpleFunctionDescriptorImplM7956i1, null, 0, aVar.m7218b(), Name2.m29897j("value"), DescriptorUtils2.m37637j(classDescriptor).m3978W(), false, false, false, null, classDescriptor.getSource())), classDescriptor.mo6912r(), Modality.FINAL, DescriptorVisibilities.f5889e);
        if (simpleFunctionDescriptorImplM7959k1 == null) {
            m35148a(25);
        }
        return simpleFunctionDescriptorImplM7959k1;
    }

    /* JADX INFO: renamed from: h */
    public static SimpleFunctionDescriptor m35155h(ClassDescriptor classDescriptor) {
        if (classDescriptor == null) {
            m35148a(22);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplM7959k1 = SimpleFunctionDescriptorImpl.m7956i1(classDescriptor, Annotations3.f6132a.m7218b(), StandardNames.f2731d, CallableMemberDescriptor.a.SYNTHESIZED, classDescriptor.getSource()).mo7957O0(null, null, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), DescriptorUtils2.m37637j(classDescriptor).m3988l(Variance.INVARIANT, classDescriptor.mo6912r()), Modality.FINAL, DescriptorVisibilities.f5889e);
        if (simpleFunctionDescriptorImplM7959k1 == null) {
            m35148a(23);
        }
        return simpleFunctionDescriptorImplM7959k1;
    }

    /* JADX INFO: renamed from: i */
    public static ReceiverParameterDescriptor m35156i(CallableDescriptor callableDescriptor, KotlinType2 kotlinType2, Annotations3 annotations3) {
        if (callableDescriptor == null) {
            m35148a(30);
        }
        if (annotations3 == null) {
            m35148a(31);
        }
        if (kotlinType2 == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(callableDescriptor, new ExtensionReceiver(callableDescriptor, kotlinType2, null), annotations3);
    }

    /* JADX INFO: renamed from: j */
    public static PropertyGetterDescriptorImpl m35157j(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, boolean z9, boolean z10, boolean z11) {
        if (propertyDescriptor2 == null) {
            m35148a(15);
        }
        if (annotations3 == null) {
            m35148a(16);
        }
        return m35158k(propertyDescriptor2, annotations3, z9, z10, z11, propertyDescriptor2.getSource());
    }

    /* JADX INFO: renamed from: k */
    public static PropertyGetterDescriptorImpl m35158k(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, boolean z9, boolean z10, boolean z11, SourceElement sourceElement) {
        if (propertyDescriptor2 == null) {
            m35148a(17);
        }
        if (annotations3 == null) {
            m35148a(18);
        }
        if (sourceElement == null) {
            m35148a(19);
        }
        return new PropertyGetterDescriptorImpl(propertyDescriptor2, annotations3, propertyDescriptor2.mo1448k(), propertyDescriptor2.getVisibility(), z9, z10, z11, CallableMemberDescriptor.a.DECLARATION, null, sourceElement);
    }

    /* JADX INFO: renamed from: l */
    public static ClassConstructorDescriptorImpl m35159l(ClassDescriptor classDescriptor, SourceElement sourceElement) {
        if (classDescriptor == null) {
            m35148a(20);
        }
        if (sourceElement == null) {
            m35148a(21);
        }
        return new a(classDescriptor, sourceElement, false);
    }

    /* JADX INFO: renamed from: m */
    public static PropertySetterDescriptorImpl m35160m(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Annotations3 annotations4, boolean z9, boolean z10, boolean z11, DescriptorVisibility2 descriptorVisibility2, SourceElement sourceElement) {
        if (propertyDescriptor2 == null) {
            m35148a(7);
        }
        if (annotations3 == null) {
            m35148a(8);
        }
        if (annotations4 == null) {
            m35148a(9);
        }
        if (descriptorVisibility2 == null) {
            m35148a(10);
        }
        if (sourceElement == null) {
            m35148a(11);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(propertyDescriptor2, annotations3, propertyDescriptor2.mo1448k(), descriptorVisibility2, z9, z10, z11, CallableMemberDescriptor.a.DECLARATION, null, sourceElement);
        propertySetterDescriptorImpl.m7953O0(PropertySetterDescriptorImpl.m7951M0(propertySetterDescriptorImpl, propertyDescriptor2.getType(), annotations4));
        return propertySetterDescriptorImpl;
    }

    /* JADX INFO: renamed from: n */
    public static PropertySetterDescriptorImpl m35161n(PropertyDescriptor2 propertyDescriptor2, Annotations3 annotations3, Annotations3 annotations4, boolean z9, boolean z10, boolean z11, SourceElement sourceElement) {
        if (propertyDescriptor2 == null) {
            m35148a(3);
        }
        if (annotations3 == null) {
            m35148a(4);
        }
        if (annotations4 == null) {
            m35148a(5);
        }
        if (sourceElement == null) {
            m35148a(6);
        }
        return m35160m(propertyDescriptor2, annotations3, annotations4, z9, z10, z11, propertyDescriptor2.getVisibility(), sourceElement);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m35162o(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m35148a(29);
        }
        return functionDescriptor.mo1446j() == CallableMemberDescriptor.a.SYNTHESIZED && DescriptorUtils.m35166A(functionDescriptor.mo1427b());
    }

    /* JADX INFO: renamed from: p */
    public static boolean m35163p(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m35148a(28);
        }
        return functionDescriptor.getName().equals(StandardNames.f2733f) && m35162o(functionDescriptor);
    }

    /* JADX INFO: renamed from: q */
    public static boolean m35164q(FunctionDescriptor functionDescriptor) {
        if (functionDescriptor == null) {
            m35148a(27);
        }
        return functionDescriptor.getName().equals(StandardNames.f2731d) && m35162o(functionDescriptor);
    }
}
