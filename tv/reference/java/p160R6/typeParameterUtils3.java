package p160R6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p080I7.TypeProjection;
import p098K7.ErrorUtils;
import p188U7.Sequence2;
import p188U7._Sequences;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Collections;
import p457u7.DescriptorUtils;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: R6.h0, reason: use source file name */
/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeParameterUtils3 {

    /* JADX INFO: renamed from: R6.h0$a */
    /* JADX INFO: compiled from: typeParameterUtils.kt */
    public static final class a extends Lambda implements Function1<DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f5103e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(DeclarationDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(it instanceof CallableDescriptor);
        }
    }

    /* JADX INFO: renamed from: R6.h0$b */
    /* JADX INFO: compiled from: typeParameterUtils.kt */
    public static final class b extends Lambda implements Function1<DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f5104e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(DeclarationDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return Boolean.valueOf(!(it instanceof ConstructorDescriptor));
        }
    }

    /* JADX INFO: renamed from: R6.h0$c */
    /* JADX INFO: compiled from: typeParameterUtils.kt */
    public static final class c extends Lambda implements Function1<DeclarationDescriptor, Sequence2<? extends TypeParameterDescriptor>> {

        /* JADX INFO: renamed from: e */
        public static final c f5105e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<TypeParameterDescriptor> invoke(DeclarationDescriptor it) {
            Intrinsics.m19859f(it, "it");
            List<TypeParameterDescriptor> typeParameters = ((CallableDescriptor) it).getTypeParameters();
            Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
            return _Collections.m21901Z(typeParameters);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final typeParameterUtils m5801a(KotlinType2 kotlinType2) {
        Intrinsics.m19859f(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo1839w = kotlinType2.mo2485J0().mo1839w();
        return m5802b(kotlinType2, classifierDescriptorMo1839w instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo1839w : null, 0);
    }

    /* JADX INFO: renamed from: b */
    public static final typeParameterUtils m5802b(KotlinType2 kotlinType2, ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, int i9) {
        if (classifierDescriptorWithTypeParameters == null || ErrorUtils.m3456m(classifierDescriptorWithTypeParameters)) {
            return null;
        }
        int size = classifierDescriptorWithTypeParameters.mo1816t().size() + i9;
        if (classifierDescriptorWithTypeParameters.mo1791J()) {
            List<TypeProjection> listSubList = kotlinType2.mo2483H0().subList(i9, size);
            DeclarationDescriptor declarationDescriptorMo1806b = classifierDescriptorWithTypeParameters.mo1806b();
            return new typeParameterUtils(classifierDescriptorWithTypeParameters, listSubList, m5802b(kotlinType2, declarationDescriptorMo1806b instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) declarationDescriptorMo1806b : null, size));
        }
        if (size != kotlinType2.mo2483H0().size()) {
            DescriptorUtils.m25297E(classifierDescriptorWithTypeParameters);
        }
        return new typeParameterUtils(classifierDescriptorWithTypeParameters, kotlinType2.mo2483H0().subList(i9, kotlinType2.mo2483H0().size()), null);
    }

    /* JADX INFO: renamed from: c */
    public static final typeParameterUtils2 m5803c(TypeParameterDescriptor typeParameterDescriptor, DeclarationDescriptor declarationDescriptor, int i9) {
        return new typeParameterUtils2(typeParameterDescriptor, declarationDescriptor, i9);
    }

    /* JADX INFO: renamed from: d */
    public static final List<TypeParameterDescriptor> m5804d(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters) {
        List<TypeParameterDescriptor> listM22325m;
        DeclarationDescriptor next;
        TypeConstructor typeConstructorMo1811h;
        Intrinsics.m19859f(classifierDescriptorWithTypeParameters, "<this>");
        List<TypeParameterDescriptor> listMo1816t = classifierDescriptorWithTypeParameters.mo1816t();
        Intrinsics.m19858e(listMo1816t, "getDeclaredTypeParameters(...)");
        if (!classifierDescriptorWithTypeParameters.mo1791J() && !(classifierDescriptorWithTypeParameters.mo1806b() instanceof CallableDescriptor)) {
            return listMo1816t;
        }
        List listM6910E = _Sequences.m6910E(_Sequences.m6921s(_Sequences.m6917o(_Sequences.m6908C(DescriptorUtils2.m26270r(classifierDescriptorWithTypeParameters), a.f5103e), b.f5104e), c.f5105e));
        Iterator<DeclarationDescriptor> it = DescriptorUtils2.m26270r(classifierDescriptorWithTypeParameters).iterator();
        do {
            listM22325m = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof ClassDescriptor));
        ClassDescriptor classDescriptor = (ClassDescriptor) next;
        if (classDescriptor != null && (typeConstructorMo1811h = classDescriptor.mo1811h()) != null) {
            listM22325m = typeConstructorMo1811h.getParameters();
        }
        if (listM22325m == null) {
            listM22325m = Collections5.m22325m();
        }
        if (listM6910E.isEmpty() && listM22325m.isEmpty()) {
            List<TypeParameterDescriptor> listMo1816t2 = classifierDescriptorWithTypeParameters.mo1816t();
            Intrinsics.m19858e(listMo1816t2, "getDeclaredTypeParameters(...)");
            return listMo1816t2;
        }
        List<TypeParameterDescriptor> listM21882H0 = _Collections.m21882H0(listM6910E, listM22325m);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21882H0, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : listM21882H0) {
            Intrinsics.m19856c(typeParameterDescriptor);
            arrayList.add(m5803c(typeParameterDescriptor, classifierDescriptorWithTypeParameters, listMo1816t.size()));
        }
        return _Collections.m21882H0(listMo1816t, arrayList);
    }
}
