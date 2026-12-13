package p507z7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p160R6.ClassConstructorDescriptor;
import p160R6.ClassDescriptor;
import p160R6.SimpleFunctionDescriptor;
import p187U6.PropertyDescriptorImpl;
import p287d7.context6;
import p386n6.MutableCollections;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z7.a, reason: use source file name */
/* JADX INFO: compiled from: SyntheticJavaPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SyntheticJavaPartsProvider implements SyntheticJavaPartsProvider2 {

    /* JADX INFO: renamed from: b */
    public final List<SyntheticJavaPartsProvider2> f21993b;

    /* JADX WARN: Multi-variable type inference failed */
    public SyntheticJavaPartsProvider(List<? extends SyntheticJavaPartsProvider2> inner) {
        Intrinsics.m19859f(inner, "inner");
        this.f21993b = inner;
    }

    @Override // p507z7.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: a */
    public PropertyDescriptorImpl mo26384a(context6 context_receiver_0, ClassDescriptor thisDescriptor, PropertyDescriptorImpl propertyDescriptor) {
        Intrinsics.m19859f(context_receiver_0, "$context_receiver_0");
        Intrinsics.m19859f(thisDescriptor, "thisDescriptor");
        Intrinsics.m19859f(propertyDescriptor, "propertyDescriptor");
        Iterator<T> it = this.f21993b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((SyntheticJavaPartsProvider2) it.next()).mo26384a(context_receiver_0, thisDescriptor, propertyDescriptor);
        }
        return propertyDescriptor;
    }

    @Override // p507z7.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: b */
    public List<Name2> mo26385b(context6 context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics.m19859f(context_receiver_0, "$context_receiver_0");
        Intrinsics.m19859f(thisDescriptor, "thisDescriptor");
        List<SyntheticJavaPartsProvider2> list = this.f21993b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(arrayList, ((SyntheticJavaPartsProvider2) it.next()).mo26385b(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // p507z7.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: c */
    public void mo26386c(context6 context_receiver_0, ClassDescriptor thisDescriptor, Name2 name, Collection<SimpleFunctionDescriptor> result) {
        Intrinsics.m19859f(context_receiver_0, "$context_receiver_0");
        Intrinsics.m19859f(thisDescriptor, "thisDescriptor");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(result, "result");
        Iterator<T> it = this.f21993b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider2) it.next()).mo26386c(context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p507z7.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: d */
    public List<Name2> mo26387d(context6 context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics.m19859f(context_receiver_0, "$context_receiver_0");
        Intrinsics.m19859f(thisDescriptor, "thisDescriptor");
        List<SyntheticJavaPartsProvider2> list = this.f21993b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(arrayList, ((SyntheticJavaPartsProvider2) it.next()).mo26387d(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }

    @Override // p507z7.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: e */
    public void mo26388e(context6 context_receiver_0, ClassDescriptor thisDescriptor, Name2 name, Collection<SimpleFunctionDescriptor> result) {
        Intrinsics.m19859f(context_receiver_0, "$context_receiver_0");
        Intrinsics.m19859f(thisDescriptor, "thisDescriptor");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(result, "result");
        Iterator<T> it = this.f21993b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider2) it.next()).mo26388e(context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p507z7.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: f */
    public void mo26389f(context6 context_receiver_0, ClassDescriptor thisDescriptor, List<ClassConstructorDescriptor> result) {
        Intrinsics.m19859f(context_receiver_0, "$context_receiver_0");
        Intrinsics.m19859f(thisDescriptor, "thisDescriptor");
        Intrinsics.m19859f(result, "result");
        Iterator<T> it = this.f21993b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider2) it.next()).mo26389f(context_receiver_0, thisDescriptor, result);
        }
    }

    @Override // p507z7.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: g */
    public void mo26390g(context6 context_receiver_0, ClassDescriptor thisDescriptor, Name2 name, List<ClassDescriptor> result) {
        Intrinsics.m19859f(context_receiver_0, "$context_receiver_0");
        Intrinsics.m19859f(thisDescriptor, "thisDescriptor");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(result, "result");
        Iterator<T> it = this.f21993b.iterator();
        while (it.hasNext()) {
            ((SyntheticJavaPartsProvider2) it.next()).mo26390g(context_receiver_0, thisDescriptor, name, result);
        }
    }

    @Override // p507z7.SyntheticJavaPartsProvider2
    /* JADX INFO: renamed from: h */
    public List<Name2> mo26391h(context6 context_receiver_0, ClassDescriptor thisDescriptor) {
        Intrinsics.m19859f(context_receiver_0, "$context_receiver_0");
        Intrinsics.m19859f(thisDescriptor, "thisDescriptor");
        List<SyntheticJavaPartsProvider2> list = this.f21993b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            MutableCollections.m22341C(arrayList, ((SyntheticJavaPartsProvider2) it.next()).mo26391h(context_receiver_0, thisDescriptor));
        }
        return arrayList;
    }
}
