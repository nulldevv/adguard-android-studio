package p088I7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p009A8.KotlinType4;
import p009A8.TypeSubstitution2;
import p059F8.TypeUtils2;
import p098J7.ClassDescriptor;
import p098J7.TypeParameterDescriptor;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7._Collections;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I7.m, reason: use source file name */
/* JADX INFO: compiled from: mappingUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class mappingUtil {
    /* JADX INFO: renamed from: a */
    public static final TypeSubstitution2 m6476a(ClassDescriptor from, ClassDescriptor to) {
        Intrinsics3.m34267g(from, "from");
        Intrinsics3.m34267g(to, "to");
        from.mo4440t().size();
        to.mo4440t().size();
        TypeSubstitution2.a aVar = TypeSubstitution2.f383c;
        List<TypeParameterDescriptor> listMo4440t = from.mo4440t();
        Intrinsics3.m34266f(listMo4440t, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listMo4440t, 10));
        Iterator<T> it = listMo4440t.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeParameterDescriptor) it.next()).mo4437h());
        }
        List<TypeParameterDescriptor> listMo4440t2 = to.mo4440t();
        Intrinsics3.m34266f(listMo4440t2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listMo4440t2, 10));
        Iterator<T> it2 = listMo4440t2.iterator();
        while (it2.hasNext()) {
            KotlinType4 kotlinType4Mo6912r = ((TypeParameterDescriptor) it2.next()).mo6912r();
            Intrinsics3.m34266f(kotlinType4Mo6912r, "getDefaultType(...)");
            arrayList2.add(TypeUtils2.m3294a(kotlinType4Mo6912r));
        }
        return TypeSubstitution2.a.m489e(aVar, Maps2.m28289s(_Collections.m28210h1(arrayList, arrayList2)), false, 2, null);
    }
}
