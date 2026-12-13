package p337i7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.KotlinType5;
import p080I7.RawType;
import p080I7.TypeUtils;
import p125N7.TypeUtils2;
import p151Q6.JavaToKotlinClassMap;
import p160R6.CallableDescriptor;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p160R6.ClassifierDescriptor;
import p160R6.DeclarationDescriptor;
import p160R6.FunctionDescriptor;
import p160R6.PropertyDescriptor2;
import p160R6.ReceiverParameterDescriptor;
import p160R6.TypeParameterDescriptor;
import p160R6.ValueParameterDescriptor;
import p160R6.descriptorUtil;
import p169S6.Annotations2;
import p169S6.Annotations3;
import p187U6.PropertyGetterDescriptorImpl;
import p242a7.AnnotationQualifierApplicabilityType;
import p242a7.utils5;
import p242a7.utils6;
import p266c7.JavaCallableMemberDescriptor;
import p266c7.JavaMethodDescriptor;
import p266c7.JavaPropertyDescriptor;
import p287d7.context3;
import p287d7.context6;
import p297e7.JavaDescriptorUtil;
import p297e7.LazyJavaAnnotationDescriptor;
import p297e7.LazyJavaClassDescriptor;
import p327h7.InterfaceC5524a;
import p347j7.SignatureBuildingComponents;
import p347j7.methodSignatureBuildingUtils;
import p347j7.methodSignatureMapping4;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p417q7.Name2;
import p487x7.DescriptorBasedDeprecationInfo2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: i7.l, reason: use source file name */
/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class signatureEnhancement {

    /* JADX INFO: renamed from: a */
    public final typeEnhancement3 f14007a;

    /* JADX INFO: renamed from: i7.l$a */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class a extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f14008e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 kotlinType5) {
            ClassifierDescriptor classifierDescriptorMo1839w = kotlinType5.mo2485J0().mo1839w();
            if (classifierDescriptorMo1839w == null) {
                return Boolean.FALSE;
            }
            Name2 name = classifierDescriptorMo1839w.getName();
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f4881a;
            return Boolean.valueOf(Intrinsics.m19854a(name, javaToKotlinClassMap.m5535h().m23567g()) && Intrinsics.m19854a(DescriptorUtils2.m26260h(classifierDescriptorMo1839w), javaToKotlinClassMap.m5535h()));
        }
    }

    /* JADX INFO: renamed from: i7.l$b */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class b extends Lambda implements Function1<CallableMemberDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final b f14009e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0 = it.mo3436h0();
            Intrinsics.m19856c(receiverParameterDescriptorMo3436h0);
            KotlinType2 type = receiverParameterDescriptorMo3436h0.getType();
            Intrinsics.m19858e(type, "getType(...)");
            return type;
        }
    }

    /* JADX INFO: renamed from: i7.l$c */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class c extends Lambda implements Function1<CallableMemberDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final c f14010e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            KotlinType2 returnType = it.getReturnType();
            Intrinsics.m19856c(returnType);
            return returnType;
        }
    }

    /* JADX INFO: renamed from: i7.l$d */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class d extends Lambda implements Function1<CallableMemberDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ValueParameterDescriptor f14011e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ValueParameterDescriptor valueParameterDescriptor) {
            super(1);
            this.f14011e = valueParameterDescriptor;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(CallableMemberDescriptor it) {
            Intrinsics.m19859f(it, "it");
            KotlinType2 type = it.mo3437i().get(this.f14011e.mo5814f()).getType();
            Intrinsics.m19858e(type, "getType(...)");
            return type;
        }
    }

    /* JADX INFO: renamed from: i7.l$e */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class e extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final e f14012e = new e();

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(it instanceof RawType);
        }
    }

    public signatureEnhancement(typeEnhancement3 typeEnhancement) {
        Intrinsics.m19859f(typeEnhancement, "typeEnhancement");
        this.f14007a = typeEnhancement;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ KotlinType2 m15740d(signatureEnhancement signatureenhancement, CallableMemberDescriptor callableMemberDescriptor, Annotations2 annotations2, boolean z9, context6 context6Var, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z10, Function1 function1, int i9, Object obj) {
        return signatureenhancement.m15743b(callableMemberDescriptor, annotations2, z9, context6Var, annotationQualifierApplicabilityType, predefinedenhancementinfo4, (i9 & 32) != 0 ? false : z10, function1);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ KotlinType2 m15741e(signatureEnhancement signatureenhancement, signatureEnhancement2 signatureenhancement2, KotlinType2 kotlinType2, List list, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z9, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            predefinedenhancementinfo4 = null;
        }
        predefinedEnhancementInfo4 predefinedenhancementinfo5 = predefinedenhancementinfo4;
        if ((i9 & 8) != 0) {
            z9 = false;
        }
        return signatureenhancement.m15744c(signatureenhancement2, kotlinType2, list, predefinedenhancementinfo5, z9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m15742a(KotlinType2 kotlinType2) {
        return TypeUtils.m2798c(kotlinType2, a.f14008e);
    }

    /* JADX INFO: renamed from: b */
    public final KotlinType2 m15743b(CallableMemberDescriptor callableMemberDescriptor, Annotations2 annotations2, boolean z9, context6 context6Var, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z10, Function1<? super CallableMemberDescriptor, ? extends KotlinType2> function1) {
        signatureEnhancement2 signatureenhancement2 = new signatureEnhancement2(annotations2, z9, context6Var, annotationQualifierApplicabilityType, false, 16, null);
        KotlinType2 kotlinType2Invoke = function1.invoke(callableMemberDescriptor);
        Collection<? extends CallableMemberDescriptor> collectionMo3434e = callableMemberDescriptor.mo3434e();
        Intrinsics.m19858e(collectionMo3434e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(collectionMo3434e, 10));
        for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo3434e) {
            Intrinsics.m19856c(callableMemberDescriptor2);
            arrayList.add(function1.invoke(callableMemberDescriptor2));
        }
        return m15744c(signatureenhancement2, kotlinType2Invoke, arrayList, predefinedenhancementinfo4, z10);
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType2 m15744c(signatureEnhancement2 signatureenhancement2, KotlinType2 kotlinType2, List<? extends KotlinType2> list, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z9) {
        return this.f14007a.m15684a(kotlinType2, signatureenhancement2.m15650b(kotlinType2, list, predefinedenhancementinfo4, z9), signatureenhancement2.mo15669u());
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0202 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX INFO: renamed from: f */
    public final <D extends CallableMemberDescriptor> D m15745f(D d9, context6 context6Var) {
        D d10;
        KotlinType2 type;
        predefinedEnhancementInfo2 predefinedenhancementinfo2;
        Tuples<CallableDescriptor.a<?>, ?> tuplesM21624a;
        ReceiverParameterDescriptor receiverParameterDescriptorMo3436h0;
        KotlinType2 type2;
        List<predefinedEnhancementInfo4> listM15738a;
        JavaPropertyDescriptor javaPropertyDescriptor;
        PropertyGetterDescriptorImpl getter;
        if (!(d9 instanceof JavaCallableMemberDescriptor)) {
            return d9;
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptor = (JavaCallableMemberDescriptor) d9;
        if (javaCallableMemberDescriptor.mo3439j() == CallableMemberDescriptor.a.FAKE_OVERRIDE && javaCallableMemberDescriptor.mo3423a().mo3434e().size() == 1) {
            return d9;
        }
        context6 context6VarM14372h = context3.m14372h(context6Var, m15750k(d9, context6Var));
        if (!(d9 instanceof JavaPropertyDescriptor) || (getter = (javaPropertyDescriptor = (JavaPropertyDescriptor) d9).getGetter()) == null || getter.mo5780S()) {
            d10 = d9;
        } else {
            PropertyGetterDescriptorImpl getter2 = javaPropertyDescriptor.getGetter();
            Intrinsics.m19856c(getter2);
            d10 = getter2;
        }
        predefinedEnhancementInfo4 predefinedenhancementinfo4 = null;
        if (javaCallableMemberDescriptor.mo3436h0() != null) {
            FunctionDescriptor functionDescriptor = d10 instanceof FunctionDescriptor ? (FunctionDescriptor) d10 : null;
            type = m15749j(d9, functionDescriptor != null ? (ValueParameterDescriptor) functionDescriptor.mo3394W(JavaMethodDescriptor.f8550N) : null, context6VarM14372h, null, false, b.f14009e);
        } else {
            type = null;
        }
        JavaMethodDescriptor javaMethodDescriptor = d9 instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) d9 : null;
        int i9 = 0;
        if (javaMethodDescriptor != null) {
            SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f16287a;
            DeclarationDescriptor declarationDescriptorMo1806b = javaMethodDescriptor.mo1806b();
            Intrinsics.m19857d(declarationDescriptorMo1806b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            String strM19024a = methodSignatureBuildingUtils.m19024a(signatureBuildingComponents, (ClassDescriptor) declarationDescriptorMo1806b, methodSignatureMapping4.m19027c(javaMethodDescriptor, false, false, 3, null));
            if (strM19024a != null) {
                predefinedenhancementinfo2 = predefinedEnhancementInfo.m15709d().get(strM19024a);
            } else {
                predefinedenhancementinfo2 = null;
            }
        } else {
            predefinedenhancementinfo2 = null;
        }
        if (predefinedenhancementinfo2 != null) {
            predefinedenhancementinfo2.m15738a().size();
            javaCallableMemberDescriptor.mo3437i().size();
        }
        boolean z9 = (utils5.m8783c(context6Var.m14412a().m14384i()) || context6VarM14372h.m14412a().m14392q().mo14401b()) && utils5.m8782b(d9);
        List<ValueParameterDescriptor> listMo3437i = d10.mo3437i();
        String str = "getValueParameters(...)";
        Intrinsics.m19858e(listMo3437i, "getValueParameters(...)");
        char c9 = '\n';
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo3437i, 10));
        for (ValueParameterDescriptor valueParameterDescriptor : listMo3437i) {
            predefinedEnhancementInfo4 predefinedenhancementinfo5 = (predefinedenhancementinfo2 == null || (listM15738a = predefinedenhancementinfo2.m15738a()) == null) ? predefinedenhancementinfo4 : (predefinedEnhancementInfo4) _Collections.m21926p0(listM15738a, valueParameterDescriptor.mo5814f());
            ArrayList arrayList2 = arrayList;
            arrayList2.add(m15749j(d9, valueParameterDescriptor, context6VarM14372h, predefinedenhancementinfo5, z9, new d(valueParameterDescriptor)));
            arrayList = arrayList2;
            i9 = i9;
            str = str;
            c9 = '\n';
            predefinedenhancementinfo4 = null;
        }
        ArrayList arrayList3 = arrayList;
        String str2 = str;
        int i10 = i9;
        PropertyDescriptor2 propertyDescriptor2 = d9 instanceof PropertyDescriptor2 ? (PropertyDescriptor2) d9 : null;
        KotlinType2 kotlinType2M15740d = m15740d(this, d9, d10, true, context6VarM14372h, (propertyDescriptor2 == null || !JavaDescriptorUtil.m14546a(propertyDescriptor2)) ? AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE : AnnotationQualifierApplicabilityType.FIELD, predefinedenhancementinfo2 != null ? predefinedenhancementinfo2.m15739b() : null, false, c.f14010e, 32, null);
        KotlinType2 returnType = javaCallableMemberDescriptor.getReturnType();
        Intrinsics.m19856c(returnType);
        if (m15742a(returnType) || !((receiverParameterDescriptorMo3436h0 = javaCallableMemberDescriptor.mo3436h0()) == null || (type2 = receiverParameterDescriptorMo3436h0.getType()) == null || !m15742a(type2))) {
            tuplesM21624a = Tuples3.m21624a(DescriptorBasedDeprecationInfo2.m25788a(), new utils6(d9));
        } else {
            List<ValueParameterDescriptor> listMo3437i2 = javaCallableMemberDescriptor.mo3437i();
            Intrinsics.m19858e(listMo3437i2, str2);
            if (!(listMo3437i2 instanceof Collection) || !listMo3437i2.isEmpty()) {
                Iterator<T> it = listMo3437i2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        KotlinType2 type3 = ((ValueParameterDescriptor) it.next()).getType();
                        Intrinsics.m19858e(type3, "getType(...)");
                        if (m15742a(type3)) {
                            tuplesM21624a = Tuples3.m21624a(DescriptorBasedDeprecationInfo2.m25788a(), new utils6(d9));
                        }
                    }
                }
            }
            tuplesM21624a = null;
        }
        if (type == null && kotlinType2M15740d == null) {
            if (!arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                do {
                    if (!it2.hasNext()) {
                        if (tuplesM21624a != null) {
                            break;
                        }
                        return d9;
                    }
                } while (((KotlinType2) it2.next()) == null);
            } else if (tuplesM21624a != null) {
                return d9;
            }
        }
        if (type == null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo3436h1 = javaCallableMemberDescriptor.mo3436h0();
            type = receiverParameterDescriptorMo3436h1 != null ? receiverParameterDescriptorMo3436h1.getType() : null;
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m22336x(arrayList3, 10));
        int i11 = i10;
        for (Object obj : arrayList3) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                Collections5.m22335w();
            }
            KotlinType2 type4 = (KotlinType2) obj;
            if (type4 == null) {
                type4 = javaCallableMemberDescriptor.mo3437i().get(i11).getType();
                Intrinsics.m19858e(type4, "getType(...)");
            }
            arrayList4.add(type4);
            i11 = i12;
        }
        if (kotlinType2M15740d == null) {
            kotlinType2M15740d = javaCallableMemberDescriptor.getReturnType();
            Intrinsics.m19856c(kotlinType2M15740d);
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptorMo10292H = javaCallableMemberDescriptor.mo10292H(type, arrayList4, kotlinType2M15740d, tuplesM21624a);
        Intrinsics.m19857d(javaCallableMemberDescriptorMo10292H, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
        return javaCallableMemberDescriptorMo10292H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final <D extends CallableMemberDescriptor> Collection<D> m15746g(context6 c9, Collection<? extends D> platformSignatures) {
        Intrinsics.m19859f(c9, "c");
        Intrinsics.m19859f(platformSignatures, "platformSignatures");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(platformSignatures, 10));
        Iterator<T> it = platformSignatures.iterator();
        while (it.hasNext()) {
            arrayList.add(m15745f((CallableMemberDescriptor) it.next(), c9));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final KotlinType2 m15747h(KotlinType2 type, context6 context) {
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(context, "context");
        KotlinType2 kotlinType2M15741e = m15741e(this, new signatureEnhancement2(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, Collections5.m22325m(), null, false, 12, null);
        return kotlinType2M15741e == null ? type : kotlinType2M15741e;
    }

    /* JADX INFO: renamed from: i */
    public final List<KotlinType2> m15748i(TypeParameterDescriptor typeParameter, List<? extends KotlinType2> bounds, context6 context) {
        Intrinsics.m19859f(typeParameter, "typeParameter");
        Intrinsics.m19859f(bounds, "bounds");
        Intrinsics.m19859f(context, "context");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(bounds, 10));
        for (KotlinType2 kotlinType2 : bounds) {
            if (!TypeUtils2.m4666b(kotlinType2, e.f14012e)) {
                KotlinType2 kotlinType2M15741e = m15741e(this, new signatureEnhancement2(typeParameter, false, context, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null), kotlinType2, Collections5.m22325m(), null, false, 12, null);
                if (kotlinType2M15741e != null) {
                    kotlinType2 = kotlinType2M15741e;
                }
            }
            arrayList.add(kotlinType2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final KotlinType2 m15749j(CallableMemberDescriptor callableMemberDescriptor, ValueParameterDescriptor valueParameterDescriptor, context6 context6Var, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z9, Function1<? super CallableMemberDescriptor, ? extends KotlinType2> function1) {
        context6 context6VarM14372h;
        return m15743b(callableMemberDescriptor, valueParameterDescriptor, false, (valueParameterDescriptor == null || (context6VarM14372h = context3.m14372h(context6Var, valueParameterDescriptor.getAnnotations())) == null) ? context6Var : context6VarM14372h, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, predefinedenhancementinfo4, z9, function1);
    }

    /* JADX INFO: renamed from: k */
    public final <D extends CallableMemberDescriptor> Annotations3 m15750k(D d9, context6 context6Var) {
        ClassifierDescriptor classifierDescriptorM5838a = descriptorUtil.m5838a(d9);
        if (classifierDescriptorM5838a == null) {
            return d9.getAnnotations();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptor = classifierDescriptorM5838a instanceof LazyJavaClassDescriptor ? (LazyJavaClassDescriptor) classifierDescriptorM5838a : null;
        List<InterfaceC5524a> listM14574N0 = lazyJavaClassDescriptor != null ? lazyJavaClassDescriptor.m14574N0() : null;
        if (listM14574N0 == null || listM14574N0.isEmpty()) {
            return d9.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM14574N0, 10));
        Iterator<T> it = listM14574N0.iterator();
        while (it.hasNext()) {
            arrayList.add(new LazyJavaAnnotationDescriptor(context6Var, (InterfaceC5524a) it.next(), true));
        }
        return Annotations3.f5341b.m6143a(_Collections.m21880F0(d9.getAnnotations(), arrayList));
    }
}
