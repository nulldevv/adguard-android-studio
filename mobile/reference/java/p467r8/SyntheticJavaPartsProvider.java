package p467r8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p098J7.ClassConstructorDescriptor;
import p098J7.ClassDescriptor;
import p098J7.SimpleFunctionDescriptor;
import p128M7.PropertyDescriptorImpl;
import p218V7.context4;
import p334f7.MutableCollections;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r8.a, reason: use source file name */
/* JADX INFO: compiled from: SyntheticJavaPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SyntheticJavaPartsProvider implements SyntheticJavaPartsProvider2 {

    /* JADX INFO: renamed from: b */
    public final List<SyntheticJavaPartsProvider2> f39583b;

    /* JADX WARN: Multi-variable type inference failed */
    public SyntheticJavaPartsProvider(List<? extends SyntheticJavaPartsProvider2> inner) {
        Intrinsics3.m34267g(inner, "inner");
        this.f39583b = inner;
    }

    @Override // p467r8.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: a */
    public List<Name2> mo37779a(context4 context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics3.m34267g(context_receiver_0, "$context_receiver_0");
        Intrinsics3.m34267g(thisDescriptor, "thisDescriptor");
        List<SyntheticJavaPartsProvider2> list = this.f39583b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList, ((SyntheticJavaPartsProvider2) it.next()).mo37779a(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // p467r8.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: b */
    public PropertyDescriptorImpl mo37780b(context4 context_receiver_0, ClassDescriptor thisDescriptor, PropertyDescriptorImpl propertyDescriptor) {
        Intrinsics3.m34267g(context_receiver_0, "$context_receiver_0");
        Intrinsics3.m34267g(thisDescriptor, "thisDescriptor");
        Intrinsics3.m34267g(propertyDescriptor, "propertyDescriptor");
        Iterator<T> it = this.f39583b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((SyntheticJavaPartsProvider2) it.next()).mo37780b(context_receiver_0, thisDescriptor, propertyDescriptor);
        }
        return propertyDescriptor;
    }

    @Override // p467r8.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: c */
    public void mo37781c(context4 context_receiver_0, ClassDescriptor thisDescriptor, Name2 name, Collection<SimpleFunctionDescriptor> result) {
        Intrinsics3.m34267g(context_receiver_0, "$context_receiver_0");
        Intrinsics3.m34267g(thisDescriptor, "thisDescriptor");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(result, "result");
        Iterator<T> it = this.f39583b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider2) it.next()).mo37781c(context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p467r8.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: d */
    public List<Name2> mo37782d(context4 context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics3.m34267g(context_receiver_0, "$context_receiver_0");
        Intrinsics3.m34267g(thisDescriptor, "thisDescriptor");
        List<SyntheticJavaPartsProvider2> list = this.f39583b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList, ((SyntheticJavaPartsProvider2) it.next()).mo37782d(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // p467r8.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: e */
    public void mo37783e(context4 context_receiver_0, ClassDescriptor thisDescriptor, Name2 name, List<ClassDescriptor> result) {
        Intrinsics3.m34267g(context_receiver_0, "$context_receiver_0");
        Intrinsics3.m34267g(thisDescriptor, "thisDescriptor");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(result, "result");
        Iterator<T> it = this.f39583b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider2) it.next()).mo37783e(context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p467r8.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: f */
    public List<Name2> mo37784f(context4 context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics3.m34267g(context_receiver_0, "$context_receiver_0");
        Intrinsics3.m34267g(thisDescriptor, "thisDescriptor");
        List<SyntheticJavaPartsProvider2> list = this.f39583b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MutableCollections.m28640C(arrayList, ((SyntheticJavaPartsProvider2) it.next()).mo37784f(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // p467r8.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: g */
    public void mo37785g(context4 context_receiver_0, ClassDescriptor thisDescriptor, Name2 name, Collection<SimpleFunctionDescriptor> result) {
        Intrinsics3.m34267g(context_receiver_0, "$context_receiver_0");
        Intrinsics3.m34267g(thisDescriptor, "thisDescriptor");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(result, "result");
        Iterator<T> it = this.f39583b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider2) it.next()).mo37785g(context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p467r8.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: h */
    public void mo37786h(context4 context_receiver_0, ClassDescriptor thisDescriptor, List<ClassConstructorDescriptor> result) {
        Intrinsics3.m34267g(context_receiver_0, "$context_receiver_0");
        Intrinsics3.m34267g(thisDescriptor, "thisDescriptor");
        Intrinsics3.m34267g(result, "result");
        Iterator<T> it = this.f39583b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider2) it.next()).mo37786h(context_receiver_0, thisDescriptor, result);
        }
    }
}
