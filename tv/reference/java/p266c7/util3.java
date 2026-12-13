package p266c7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p017B7.MemberScope3;
import p080I7.KotlinType2;
import p160R6.CallableDescriptor;
import p160R6.ClassDescriptor;
import p160R6.SourceElement;
import p160R6.ValueParameterDescriptor;
import p169S6.Annotations3;
import p187U6.ValueParameterDescriptorImpl;
import p297e7.LazyJavaStaticClassScope;
import p376m6.Tuples;
import p386n6.Iterables2;
import p386n6._Collections;
import p417q7.Name2;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c7.h, reason: use source file name */
/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class util3 {
    /* JADX INFO: renamed from: a */
    public static final List<ValueParameterDescriptor> m10305a(Collection<? extends KotlinType2> newValueParameterTypes, Collection<? extends ValueParameterDescriptor> oldValueParameters, CallableDescriptor newOwner) {
        Intrinsics.m19859f(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics.m19859f(oldValueParameters, "oldValueParameters");
        Intrinsics.m19859f(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        List<Tuples> listM21918h1 = _Collections.m21918h1(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21918h1, 10));
        for (Tuples tuples : listM21918h1) {
            KotlinType2 kotlinType2 = (KotlinType2) tuples.m21608a();
            ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) tuples.m21609b();
            int iMo5814f = valueParameterDescriptor.mo5814f();
            Annotations3 annotations = valueParameterDescriptor.getAnnotations();
            Name2 name = valueParameterDescriptor.getName();
            Intrinsics.m19858e(name, "getName(...)");
            boolean zMo5816q0 = valueParameterDescriptor.mo5816q0();
            boolean zMo5812Y = valueParameterDescriptor.mo5812Y();
            boolean zMo5811V = valueParameterDescriptor.mo5811V();
            KotlinType2 kotlinType2M4928k = valueParameterDescriptor.mo5815g0() != null ? DescriptorUtils2.m26268p(newOwner).mo3424n().m4928k(kotlinType2) : null;
            SourceElement source = valueParameterDescriptor.getSource();
            Intrinsics.m19858e(source, "getSource(...)");
            arrayList.add(new ValueParameterDescriptorImpl(newOwner, null, iMo5814f, annotations, name, kotlinType2, zMo5816q0, zMo5812Y, zMo5811V, kotlinType2M4928k, source));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final LazyJavaStaticClassScope m10306b(ClassDescriptor classDescriptor) {
        Intrinsics.m19859f(classDescriptor, "<this>");
        ClassDescriptor classDescriptorM26273u = DescriptorUtils2.m26273u(classDescriptor);
        if (classDescriptorM26273u == null) {
            return null;
        }
        MemberScope3 memberScope3Mo1793P = classDescriptorM26273u.mo1793P();
        LazyJavaStaticClassScope lazyJavaStaticClassScope = memberScope3Mo1793P instanceof LazyJavaStaticClassScope ? (LazyJavaStaticClassScope) memberScope3Mo1793P : null;
        return lazyJavaStaticClassScope == null ? m10306b(classDescriptorM26273u) : lazyJavaStaticClassScope;
    }
}
