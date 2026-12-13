package p098J7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p009A8.TypeProjection;
import p029C8.ErrorUtils;
import p129M8.Sequence2;
import p129M8._Sequences;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p412m8.DescriptorUtils;
import p456q8.DescriptorUtils2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: J7.h0, reason: use source file name */
/* JADX INFO: compiled from: typeParameterUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeParameterUtils3 {

    /* JADX INFO: renamed from: J7.h0$a */
    /* JADX INFO: compiled from: typeParameterUtils.kt */
    public static final class a extends Lambda implements Function1<DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f5866e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(DeclarationDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(it instanceof CallableDescriptor);
        }
    }

    /* JADX INFO: renamed from: J7.h0$b */
    /* JADX INFO: compiled from: typeParameterUtils.kt */
    public static final class b extends Lambda implements Function1<DeclarationDescriptor, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f5867e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(DeclarationDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(!(it instanceof ConstructorDescriptor));
        }
    }

    /* JADX INFO: renamed from: J7.h0$c */
    /* JADX INFO: compiled from: typeParameterUtils.kt */
    public static final class c extends Lambda implements Function1<DeclarationDescriptor, Sequence2<? extends TypeParameterDescriptor>> {

        /* JADX INFO: renamed from: e */
        public static final c f5868e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence2<TypeParameterDescriptor> invoke(DeclarationDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            List<TypeParameterDescriptor> typeParameters = ((CallableDescriptor) it).getTypeParameters();
            Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
            return _Collections.m28193Z(typeParameters);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final typeParameterUtils m6922a(KotlinType2 kotlinType2) {
        Intrinsics3.m34267g(kotlinType2, "<this>");
        ClassifierDescriptor classifierDescriptorMo290r = kotlinType2.mo253J0().mo290r();
        return m6923b(kotlinType2, classifierDescriptorMo290r instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) classifierDescriptorMo290r : null, 0);
    }

    /* JADX INFO: renamed from: b */
    public static final typeParameterUtils m6923b(KotlinType2 kotlinType2, ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, int i10) {
        if (classifierDescriptorWithTypeParameters == null || ErrorUtils.m1471m(classifierDescriptorWithTypeParameters)) {
            return null;
        }
        int size = classifierDescriptorWithTypeParameters.mo4440t().size() + i10;
        if (classifierDescriptorWithTypeParameters.mo4423K()) {
            List<TypeProjection> listSubList = kotlinType2.mo251H0().subList(i10, size);
            DeclarationDescriptor declarationDescriptorMo1427b = classifierDescriptorWithTypeParameters.mo1427b();
            return new typeParameterUtils(classifierDescriptorWithTypeParameters, listSubList, m6923b(kotlinType2, declarationDescriptorMo1427b instanceof ClassifierDescriptorWithTypeParameters ? (ClassifierDescriptorWithTypeParameters) declarationDescriptorMo1427b : null, size));
        }
        if (size != kotlinType2.mo251H0().size()) {
            DescriptorUtils.m35170E(classifierDescriptorWithTypeParameters);
        }
        return new typeParameterUtils(classifierDescriptorWithTypeParameters, kotlinType2.mo251H0().subList(i10, kotlinType2.mo251H0().size()), null);
    }

    /* JADX INFO: renamed from: c */
    public static final typeParameterUtils2 m6924c(TypeParameterDescriptor typeParameterDescriptor, DeclarationDescriptor declarationDescriptor, int i10) {
        return new typeParameterUtils2(typeParameterDescriptor, declarationDescriptor, i10);
    }

    /* JADX INFO: renamed from: d */
    public static final List<TypeParameterDescriptor> m6925d(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters) {
        List<TypeParameterDescriptor> listM28624m;
        DeclarationDescriptor next;
        TypeConstructor typeConstructorMo4437h;
        Intrinsics3.m34267g(classifierDescriptorWithTypeParameters, "<this>");
        List<TypeParameterDescriptor> listMo4440t = classifierDescriptorWithTypeParameters.mo4440t();
        Intrinsics3.m34266f(listMo4440t, "getDeclaredTypeParameters(...)");
        if (!classifierDescriptorWithTypeParameters.mo4423K() && !(classifierDescriptorWithTypeParameters.mo1427b() instanceof CallableDescriptor)) {
            return listMo4440t;
        }
        List listM8222F = _Sequences.m8222F(_Sequences.m8233s(_Sequences.m8229o(_Sequences.m8220D(DescriptorUtils2.m37645r(classifierDescriptorWithTypeParameters), a.f5866e), b.f5867e), c.f5868e));
        Iterator<DeclarationDescriptor> it = DescriptorUtils2.m37645r(classifierDescriptorWithTypeParameters).iterator();
        do {
            listM28624m = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof ClassDescriptor));
        ClassDescriptor classDescriptor = (ClassDescriptor) next;
        if (classDescriptor != null && (typeConstructorMo4437h = classDescriptor.mo4437h()) != null) {
            listM28624m = typeConstructorMo4437h.getParameters();
        }
        if (listM28624m == null) {
            listM28624m = Collections4.m28624m();
        }
        if (listM8222F.isEmpty() && listM28624m.isEmpty()) {
            List<TypeParameterDescriptor> listMo4440t2 = classifierDescriptorWithTypeParameters.mo4440t();
            Intrinsics3.m34266f(listMo4440t2, "getDeclaredTypeParameters(...)");
            return listMo4440t2;
        }
        List<TypeParameterDescriptor> listM28174H0 = _Collections.m28174H0(listM8222F, listM28624m);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28174H0, 10));
        for (TypeParameterDescriptor typeParameterDescriptor : listM28174H0) {
            Intrinsics3.m34264d(typeParameterDescriptor);
            arrayList.add(m6924c(typeParameterDescriptor, classifierDescriptorWithTypeParameters, listMo4440t.size()));
        }
        return _Collections.m28174H0(listMo4440t, arrayList);
    }
}
