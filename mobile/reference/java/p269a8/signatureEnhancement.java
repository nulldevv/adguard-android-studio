package p269a8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.KotlinType5;
import p009A8.RawType;
import p009A8.TypeUtils;
import p059F8.TypeUtils2;
import p088I7.JavaToKotlinClassMap;
import p098J7.CallableDescriptor;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p098J7.ClassifierDescriptor;
import p098J7.DeclarationDescriptor;
import p098J7.FunctionDescriptor;
import p098J7.PropertyDescriptor2;
import p098J7.ReceiverParameterDescriptor;
import p098J7.TypeParameterDescriptor;
import p098J7.ValueParameterDescriptor;
import p098J7.descriptorUtil;
import p108K7.Annotations2;
import p108K7.Annotations3;
import p128M7.PropertyGetterDescriptorImpl;
import p188S7.AnnotationQualifierApplicabilityType;
import p188S7.utils5;
import p188S7.utils6;
import p208U7.JavaCallableMemberDescriptor;
import p208U7.JavaMethodDescriptor;
import p208U7.JavaPropertyDescriptor;
import p218V7.context;
import p218V7.context4;
import p228W7.JavaDescriptorUtil;
import p228W7.LazyJavaAnnotationDescriptor;
import p228W7.LazyJavaClassDescriptor;
import p258Z7.InterfaceC2675a;
import p284b8.SignatureBuildingComponents;
import p284b8.methodSignatureBuildingUtils;
import p284b8.methodSignatureMapping4;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p368i8.Name2;
import p445p8.DescriptorBasedDeprecationInfo2;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a8.l, reason: use source file name */
/* JADX INFO: compiled from: signatureEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class signatureEnhancement {

    /* JADX INFO: renamed from: a */
    public final typeEnhancement3 f13000a;

    /* JADX INFO: renamed from: a8.l$a */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class a extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f13001e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 kotlinType5) {
            ClassifierDescriptor classifierDescriptorMo290r = kotlinType5.mo253J0().mo290r();
            if (classifierDescriptorMo290r == null) {
                return Boolean.FALSE;
            }
            Name2 name = classifierDescriptorMo290r.getName();
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f5450a;
            return Boolean.valueOf(Intrinsics3.m34262b(name, javaToKotlinClassMap.m6384h().m29870g()) && Intrinsics3.m34262b(DescriptorUtils2.m37635h(classifierDescriptorMo290r), javaToKotlinClassMap.m6384h()));
        }
    }

    /* JADX INFO: renamed from: a8.l$b */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class b extends Lambda implements Function1<CallableMemberDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final b f13002e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0 = it.mo1442e0();
            Intrinsics3.m34264d(receiverParameterDescriptorMo1442e0);
            KotlinType2 type = receiverParameterDescriptorMo1442e0.getType();
            Intrinsics3.m34266f(type, "getType(...)");
            return type;
        }
    }

    /* JADX INFO: renamed from: a8.l$c */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class c extends Lambda implements Function1<CallableMemberDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public static final c f13003e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            KotlinType2 returnType = it.getReturnType();
            Intrinsics3.m34264d(returnType);
            return returnType;
        }
    }

    /* JADX INFO: renamed from: a8.l$d */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class d extends Lambda implements Function1<CallableMemberDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ValueParameterDescriptor f13004e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ValueParameterDescriptor valueParameterDescriptor) {
            super(1);
            this.f13004e = valueParameterDescriptor;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(CallableMemberDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            KotlinType2 type = it.mo1444i().get(this.f13004e.mo6936f()).getType();
            Intrinsics3.m34266f(type, "getType(...)");
            return type;
        }
    }

    /* JADX INFO: renamed from: a8.l$e */
    /* JADX INFO: compiled from: signatureEnhancement.kt */
    public static final class e extends Lambda implements Function1<KotlinType5, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final e f13005e = new e();

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(KotlinType5 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(it instanceof RawType);
        }
    }

    public signatureEnhancement(typeEnhancement3 typeEnhancement) {
        Intrinsics3.m34267g(typeEnhancement, "typeEnhancement");
        this.f13000a = typeEnhancement;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ KotlinType2 m14505d(signatureEnhancement signatureenhancement, CallableMemberDescriptor callableMemberDescriptor, Annotations2 annotations2, boolean z9, context4 context4Var, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z10, Function1 function1, int i10, Object obj) {
        return signatureenhancement.m14508b(callableMemberDescriptor, annotations2, z9, context4Var, annotationQualifierApplicabilityType, predefinedenhancementinfo4, (i10 & 32) != 0 ? false : z10, function1);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ KotlinType2 m14506e(signatureEnhancement signatureenhancement, signatureEnhancement2 signatureenhancement2, KotlinType2 kotlinType2, List list, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            predefinedenhancementinfo4 = null;
        }
        predefinedEnhancementInfo4 predefinedenhancementinfo5 = predefinedenhancementinfo4;
        if ((i10 & 8) != 0) {
            z9 = false;
        }
        return signatureenhancement.m14509c(signatureenhancement2, kotlinType2, list, predefinedenhancementinfo5, z9);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14507a(KotlinType2 kotlinType2) {
        return TypeUtils.m571c(kotlinType2, a.f13001e);
    }

    /* JADX INFO: renamed from: b */
    public final KotlinType2 m14508b(CallableMemberDescriptor callableMemberDescriptor, Annotations2 annotations2, boolean z9, context4 context4Var, AnnotationQualifierApplicabilityType annotationQualifierApplicabilityType, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z10, Function1<? super CallableMemberDescriptor, ? extends KotlinType2> function1) {
        signatureEnhancement2 signatureenhancement2 = new signatureEnhancement2(annotations2, z9, context4Var, annotationQualifierApplicabilityType, false, 16, null);
        KotlinType2 kotlinType2Invoke = function1.invoke(callableMemberDescriptor);
        Collection<? extends CallableMemberDescriptor> collectionMo1441e = callableMemberDescriptor.mo1441e();
        Intrinsics3.m34266f(collectionMo1441e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collectionMo1441e, 10));
        for (CallableMemberDescriptor callableMemberDescriptor2 : collectionMo1441e) {
            Intrinsics3.m34264d(callableMemberDescriptor2);
            arrayList.add(function1.invoke(callableMemberDescriptor2));
        }
        return m14509c(signatureenhancement2, kotlinType2Invoke, arrayList, predefinedenhancementinfo4, z10);
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType2 m14509c(signatureEnhancement2 signatureenhancement2, KotlinType2 kotlinType2, List<? extends KotlinType2> list, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z9) {
        return this.f13000a.m14449a(kotlinType2, signatureenhancement2.m14415b(kotlinType2, list, predefinedenhancementinfo4, z9), signatureenhancement2.mo14434u());
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0202 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a9  */
    /* JADX INFO: renamed from: f */
    public final <D extends CallableMemberDescriptor> D m14510f(D d10, context4 context4Var) {
        D d11;
        KotlinType2 type;
        predefinedEnhancementInfo2 predefinedenhancementinfo2;
        Tuples<CallableDescriptor.a<?>, ?> tuplesM27680a;
        ReceiverParameterDescriptor receiverParameterDescriptorMo1442e0;
        KotlinType2 type2;
        List<predefinedEnhancementInfo4> listM14503a;
        JavaPropertyDescriptor javaPropertyDescriptor;
        PropertyGetterDescriptorImpl getter;
        if (!(d10 instanceof JavaCallableMemberDescriptor)) {
            return d10;
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptor = (JavaCallableMemberDescriptor) d10;
        if (javaCallableMemberDescriptor.mo1446j() == CallableMemberDescriptor.a.FAKE_OVERRIDE && javaCallableMemberDescriptor.mo7899H0().mo1441e().size() == 1) {
            return d10;
        }
        context4 context4VarM12712h = context.m12712h(context4Var, m14515k(d10, context4Var));
        if (!(d10 instanceof JavaPropertyDescriptor) || (getter = (javaPropertyDescriptor = (JavaPropertyDescriptor) d10).getGetter()) == null || getter.mo6896R()) {
            d11 = d10;
        } else {
            PropertyGetterDescriptorImpl getter2 = javaPropertyDescriptor.getGetter();
            Intrinsics3.m34264d(getter2);
            d11 = getter2;
        }
        predefinedEnhancementInfo4 predefinedenhancementinfo4 = null;
        if (javaCallableMemberDescriptor.mo1442e0() != null) {
            FunctionDescriptor functionDescriptor = d11 instanceof FunctionDescriptor ? (FunctionDescriptor) d11 : null;
            type = m14514j(d10, functionDescriptor != null ? (ValueParameterDescriptor) functionDescriptor.mo1402v(JavaMethodDescriptor.f10473N) : null, context4VarM12712h, null, false, b.f13002e);
        } else {
            type = null;
        }
        JavaMethodDescriptor javaMethodDescriptor = d10 instanceof JavaMethodDescriptor ? (JavaMethodDescriptor) d10 : null;
        int i10 = 0;
        if (javaMethodDescriptor != null) {
            SignatureBuildingComponents signatureBuildingComponents = SignatureBuildingComponents.f14322a;
            DeclarationDescriptor declarationDescriptorMo1427b = javaMethodDescriptor.mo1427b();
            Intrinsics3.m34265e(declarationDescriptorMo1427b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            String strM15867a = methodSignatureBuildingUtils.m15867a(signatureBuildingComponents, (ClassDescriptor) declarationDescriptorMo1427b, methodSignatureMapping4.m15870c(javaMethodDescriptor, false, false, 3, null));
            if (strM15867a != null) {
                predefinedenhancementinfo2 = predefinedEnhancementInfo.m14474d().get(strM15867a);
            } else {
                predefinedenhancementinfo2 = null;
            }
        } else {
            predefinedenhancementinfo2 = null;
        }
        if (predefinedenhancementinfo2 != null) {
            predefinedenhancementinfo2.m14503a().size();
            javaCallableMemberDescriptor.mo1444i().size();
        }
        boolean z9 = (utils5.m10912c(context4Var.m12752a().m12724i()) || context4VarM12712h.m12752a().m12732q().mo12741b()) && utils5.m10911b(d10);
        List<ValueParameterDescriptor> listMo1444i = d11.mo1444i();
        String str = "getValueParameters(...)";
        Intrinsics3.m34266f(listMo1444i, "getValueParameters(...)");
        char c10 = '\n';
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo1444i, 10));
        for (ValueParameterDescriptor valueParameterDescriptor : listMo1444i) {
            predefinedEnhancementInfo4 predefinedenhancementinfo5 = (predefinedenhancementinfo2 == null || (listM14503a = predefinedenhancementinfo2.m14503a()) == null) ? predefinedenhancementinfo4 : (predefinedEnhancementInfo4) _Collections.m28217o0(listM14503a, valueParameterDescriptor.mo6936f());
            ArrayList arrayList2 = arrayList;
            arrayList2.add(m14514j(d10, valueParameterDescriptor, context4VarM12712h, predefinedenhancementinfo5, z9, new d(valueParameterDescriptor)));
            arrayList = arrayList2;
            i10 = i10;
            str = str;
            c10 = '\n';
            predefinedenhancementinfo4 = null;
        }
        ArrayList arrayList3 = arrayList;
        String str2 = str;
        int i11 = i10;
        PropertyDescriptor2 propertyDescriptor2 = d10 instanceof PropertyDescriptor2 ? (PropertyDescriptor2) d10 : null;
        KotlinType2 kotlinType2M14505d = m14505d(this, d10, d11, true, context4VarM12712h, (propertyDescriptor2 == null || !JavaDescriptorUtil.m13138a(propertyDescriptor2)) ? AnnotationQualifierApplicabilityType.METHOD_RETURN_TYPE : AnnotationQualifierApplicabilityType.FIELD, predefinedenhancementinfo2 != null ? predefinedenhancementinfo2.m14504b() : null, false, c.f13003e, 32, null);
        KotlinType2 returnType = javaCallableMemberDescriptor.getReturnType();
        Intrinsics3.m34264d(returnType);
        if (m14507a(returnType) || !((receiverParameterDescriptorMo1442e0 = javaCallableMemberDescriptor.mo1442e0()) == null || (type2 = receiverParameterDescriptorMo1442e0.getType()) == null || !m14507a(type2))) {
            tuplesM27680a = Tuples3.m27680a(DescriptorBasedDeprecationInfo2.m37299a(), new utils6(d10));
        } else {
            List<ValueParameterDescriptor> listMo1444i2 = javaCallableMemberDescriptor.mo1444i();
            Intrinsics3.m34266f(listMo1444i2, str2);
            if (!(listMo1444i2 instanceof Collection) || !listMo1444i2.isEmpty()) {
                Iterator<T> it = listMo1444i2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        KotlinType2 type3 = ((ValueParameterDescriptor) it.next()).getType();
                        Intrinsics3.m34266f(type3, "getType(...)");
                        if (m14507a(type3)) {
                            tuplesM27680a = Tuples3.m27680a(DescriptorBasedDeprecationInfo2.m37299a(), new utils6(d10));
                        }
                    }
                }
            }
            tuplesM27680a = null;
        }
        if (type == null && kotlinType2M14505d == null) {
            if (!arrayList3.isEmpty()) {
                Iterator it2 = arrayList3.iterator();
                do {
                    if (!it2.hasNext()) {
                        if (tuplesM27680a != null) {
                            break;
                        }
                        return d10;
                    }
                } while (((KotlinType2) it2.next()) == null);
            } else if (tuplesM27680a != null) {
                return d10;
            }
        }
        if (type == null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo1442e1 = javaCallableMemberDescriptor.mo1442e0();
            type = receiverParameterDescriptorMo1442e1 != null ? receiverParameterDescriptorMo1442e1.getType() : null;
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
        int i12 = i11;
        for (Object obj : arrayList3) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                Collections4.m28634w();
            }
            KotlinType2 type4 = (KotlinType2) obj;
            if (type4 == null) {
                type4 = javaCallableMemberDescriptor.mo1444i().get(i12).getType();
                Intrinsics3.m34266f(type4, "getType(...)");
            }
            arrayList4.add(type4);
            i12 = i13;
        }
        if (kotlinType2M14505d == null) {
            kotlinType2M14505d = javaCallableMemberDescriptor.getReturnType();
            Intrinsics3.m34264d(kotlinType2M14505d);
        }
        JavaCallableMemberDescriptor javaCallableMemberDescriptorMo11870F = javaCallableMemberDescriptor.mo11870F(type, arrayList4, kotlinType2M14505d, tuplesM27680a);
        Intrinsics3.m34265e(javaCallableMemberDescriptorMo11870F, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
        return javaCallableMemberDescriptorMo11870F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final <D extends CallableMemberDescriptor> Collection<D> m14511g(context4 c10, Collection<? extends D> platformSignatures) {
        Intrinsics3.m34267g(c10, "c");
        Intrinsics3.m34267g(platformSignatures, "platformSignatures");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(platformSignatures, 10));
        Iterator<T> it = platformSignatures.iterator();
        while (it.hasNext()) {
            arrayList.add(m14510f((CallableMemberDescriptor) it.next(), c10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public final KotlinType2 m14512h(KotlinType2 type, context4 context) {
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(context, "context");
        KotlinType2 kotlinType2M14506e = m14506e(this, new signatureEnhancement2(null, false, context, AnnotationQualifierApplicabilityType.TYPE_USE, true), type, Collections4.m28624m(), null, false, 12, null);
        return kotlinType2M14506e == null ? type : kotlinType2M14506e;
    }

    /* JADX INFO: renamed from: i */
    public final List<KotlinType2> m14513i(TypeParameterDescriptor typeParameter, List<? extends KotlinType2> bounds, context4 context) {
        Intrinsics3.m34267g(typeParameter, "typeParameter");
        Intrinsics3.m34267g(bounds, "bounds");
        Intrinsics3.m34267g(context, "context");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(bounds, 10));
        for (KotlinType2 kotlinType2 : bounds) {
            if (!TypeUtils2.m3295b(kotlinType2, e.f13005e)) {
                KotlinType2 kotlinType2M14506e = m14506e(this, new signatureEnhancement2(typeParameter, false, context, AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS, false, 16, null), kotlinType2, Collections4.m28624m(), null, false, 12, null);
                if (kotlinType2M14506e != null) {
                    kotlinType2 = kotlinType2M14506e;
                }
            }
            arrayList.add(kotlinType2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final KotlinType2 m14514j(CallableMemberDescriptor callableMemberDescriptor, ValueParameterDescriptor valueParameterDescriptor, context4 context4Var, predefinedEnhancementInfo4 predefinedenhancementinfo4, boolean z9, Function1<? super CallableMemberDescriptor, ? extends KotlinType2> function1) {
        context4 context4VarM12712h;
        return m14508b(callableMemberDescriptor, valueParameterDescriptor, false, (valueParameterDescriptor == null || (context4VarM12712h = context.m12712h(context4Var, valueParameterDescriptor.getAnnotations())) == null) ? context4Var : context4VarM12712h, AnnotationQualifierApplicabilityType.VALUE_PARAMETER, predefinedenhancementinfo4, z9, function1);
    }

    /* JADX INFO: renamed from: k */
    public final <D extends CallableMemberDescriptor> Annotations3 m14515k(D d10, context4 context4Var) {
        ClassifierDescriptor classifierDescriptorM6959a = descriptorUtil.m6959a(d10);
        if (classifierDescriptorM6959a == null) {
            return d10.getAnnotations();
        }
        LazyJavaClassDescriptor lazyJavaClassDescriptor = classifierDescriptorM6959a instanceof LazyJavaClassDescriptor ? (LazyJavaClassDescriptor) classifierDescriptorM6959a : null;
        List<InterfaceC2675a> listM13166N0 = lazyJavaClassDescriptor != null ? lazyJavaClassDescriptor.m13166N0() : null;
        if (listM13166N0 == null || listM13166N0.isEmpty()) {
            return d10.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM13166N0, 10));
        Iterator<T> it = listM13166N0.iterator();
        while (it.hasNext()) {
            arrayList.add(new LazyJavaAnnotationDescriptor(context4Var, (InterfaceC2675a) it.next(), true));
        }
        return Annotations3.f6132a.m7217a(_Collections.m28172F0(d10.getAnnotations(), arrayList));
    }
}
