package p208U7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;
import p098J7.CallableDescriptor;
import p098J7.ClassDescriptor;
import p098J7.SourceElement;
import p098J7.ValueParameterDescriptor;
import p108K7.Annotations3;
import p128M7.ValueParameterDescriptorImpl;
import p228W7.LazyJavaStaticClassScope;
import p323e7.Tuples;
import p334f7.Iterables2;
import p334f7._Collections;
import p368i8.Name2;
import p456q8.DescriptorUtils2;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U7.h, reason: use source file name */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class util3 {
    /* JADX INFO: renamed from: a */
    public static final List<ValueParameterDescriptor> m11883a(Collection<? extends KotlinType2> newValueParameterTypes, Collection<? extends ValueParameterDescriptor> oldValueParameters, CallableDescriptor newOwner) {
        Intrinsics3.m34267g(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics3.m34267g(oldValueParameters, "oldValueParameters");
        Intrinsics3.m34267g(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List<Tuples> listM28210h1 = _Collections.m28210h1(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28210h1, 10));
        for (Tuples tuples : listM28210h1) {
            KotlinType2 kotlinType2 = (KotlinType2) tuples.m27664a();
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) tuples.m27665b();
            int iMo6936f = valueParameterDescriptor.mo6936f();
            Annotations3 annotations = valueParameterDescriptor.getAnnotations();
            Name2 name = valueParameterDescriptor.getName();
            Intrinsics3.m34266f(name, "getName(...)");
            boolean zMo6937m0 = valueParameterDescriptor.mo6937m0();
            boolean zMo6934W = valueParameterDescriptor.mo6934W();
            boolean zMo6933U = valueParameterDescriptor.mo6933U();
            KotlinType2 kotlinType2M3987k = valueParameterDescriptor.mo6935d0() != null ? DescriptorUtils2.m37643p(newOwner).mo1431o().m3987k(kotlinType2) : null;
            SourceElement source = valueParameterDescriptor.getSource();
            Intrinsics3.m34266f(source, "getSource(...)");
            arrayList.add(new ValueParameterDescriptorImpl(newOwner, null, iMo6936f, annotations, name, kotlinType2, zMo6937m0, zMo6934W, zMo6933U, kotlinType2M3987k, source));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final LazyJavaStaticClassScope m11884b(ClassDescriptor classDescriptor) {
        Intrinsics3.m34267g(classDescriptor, "<this>");
        ClassDescriptor classDescriptorM37648u = DescriptorUtils2.m37648u(classDescriptor);
        if (classDescriptorM37648u == null) {
            return null;
        }
        MemberScope3 memberScope3Mo4426O = classDescriptorM37648u.mo4426O();
        LazyJavaStaticClassScope lazyJavaStaticClassScope = memberScope3Mo4426O instanceof LazyJavaStaticClassScope ? (LazyJavaStaticClassScope) memberScope3Mo4426O : null;
        return lazyJavaStaticClassScope == null ? m11884b(classDescriptorM37648u) : lazyJavaStaticClassScope;
    }
}
