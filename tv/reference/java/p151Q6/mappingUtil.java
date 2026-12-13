package p151Q6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p080I7.KotlinType4;
import p080I7.TypeSubstitution2;
import p125N7.TypeUtils2;
import p160R6.ClassDescriptor;
import p160R6.TypeParameterDescriptor;
import p386n6.Iterables2;
import p386n6.Maps2;
import p386n6._Collections;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Q6.m, reason: use source file name */
/* JADX INFO: compiled from: mappingUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class mappingUtil {
    /* JADX INFO: renamed from: a */
    public static final TypeSubstitution2 m5625a(ClassDescriptor from, ClassDescriptor to) {
        Intrinsics.m19859f(from, "from");
        Intrinsics.m19859f(to, "to");
        from.mo1816t().size();
        to.mo1816t().size();
        TypeSubstitution2.a aVar = TypeSubstitution2.f2300c;
        List<TypeParameterDescriptor> listMo1816t = from.mo1816t();
        Intrinsics.m19858e(listMo1816t, "getDeclaredTypeParameters(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listMo1816t, 10));
        Iterator<T> it = listMo1816t.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeParameterDescriptor) it.next()).mo1811h());
        }
        List<TypeParameterDescriptor> listMo1816t2 = to.mo1816t();
        Intrinsics.m19858e(listMo1816t2, "getDeclaredTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listMo1816t2, 10));
        Iterator<T> it2 = listMo1816t2.iterator();
        while (it2.hasNext()) {
            KotlinType4 kotlinType4Mo1936r = ((TypeParameterDescriptor) it2.next()).mo1936r();
            Intrinsics.m19858e(kotlinType4Mo1936r, "getDefaultType(...)");
            arrayList2.add(TypeUtils2.m4665a(kotlinType4Mo1936r));
        }
        return TypeSubstitution2.a.m2716e(aVar, Maps2.m21997s(_Collections.m21918h1(arrayList, arrayList2)), false, 2, null);
    }
}
