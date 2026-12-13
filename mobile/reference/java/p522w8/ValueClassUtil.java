package p522w8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p049E8.InterfaceC0512j;
import p098J7.InlineClassRepresentation;
import p098J7.MultiFieldValueClassRepresentation;
import p098J7.ValueClassRepresentation;
import p313d8.C7959c;
import p313d8.C7973q;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p334f7._Collections;
import p335f8.NameResolver;
import p335f8.TypeTable;
import p335f8.protoTypeTableUtil;
import p368i8.Name2;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.G, reason: use source file name */
/* JADX INFO: compiled from: ValueClassUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ValueClassUtil {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <T extends InterfaceC0512j> ValueClassRepresentation<T> m39615a(C7959c c7959c, NameResolver nameResolver, TypeTable typeTable, Function1<? super C7973q, ? extends T> typeDeserializer, Function1<? super Name2, ? extends T> typeOfPublicProperty) {
        T tInvoke;
        List<C7973q> listM26630S0;
        Intrinsics3.m34267g(c7959c, "<this>");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(typeTable, "typeTable");
        Intrinsics3.m34267g(typeDeserializer, "typeDeserializer");
        Intrinsics3.m34267g(typeOfPublicProperty, "typeOfPublicProperty");
        if (c7959c.m26624M0() <= 0) {
            if (!c7959c.m26653o1()) {
                return null;
            }
            Name2 name2M39716b = NameResolverUtil.m39716b(nameResolver, c7959c.m26621J0());
            C7973q c7973qM28695i = protoTypeTableUtil.m28695i(c7959c, typeTable);
            if ((c7973qM28695i != null && (tInvoke = typeDeserializer.invoke(c7973qM28695i)) != null) || (tInvoke = typeOfPublicProperty.invoke(name2M39716b)) != null) {
                return new InlineClassRepresentation(name2M39716b, tInvoke);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + NameResolverUtil.m39716b(nameResolver, c7959c.m26617F0()) + " with property " + name2M39716b).toString());
        }
        List<Integer> listM26625N0 = c7959c.m26625N0();
        Intrinsics3.m34266f(listM26625N0, "getMultiFieldValueClassUnderlyingNameList(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM26625N0, 10));
        for (Integer num : listM26625N0) {
            Intrinsics3.m34264d(num);
            arrayList.add(NameResolverUtil.m39716b(nameResolver, num.intValue()));
        }
        Tuples tuplesM27680a = Tuples3.m27680a(Integer.valueOf(c7959c.m26628Q0()), Integer.valueOf(c7959c.m26627P0()));
        if (Intrinsics3.m34262b(tuplesM27680a, Tuples3.m27680a(Integer.valueOf(arrayList.size()), 0))) {
            List<Integer> listM26629R0 = c7959c.m26629R0();
            Intrinsics3.m34266f(listM26629R0, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            listM26630S0 = new ArrayList<>(Iterables2.m28635x(listM26629R0, 10));
            for (Integer num2 : listM26629R0) {
                Intrinsics3.m34264d(num2);
                listM26630S0.add(typeTable.m28707a(num2.intValue()));
            }
        } else {
            if (!Intrinsics3.m34262b(tuplesM27680a, Tuples3.m27680a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + NameResolverUtil.m39716b(nameResolver, c7959c.m26617F0()) + " has illegal multi-field value class representation").toString());
            }
            listM26630S0 = c7959c.m26630S0();
        }
        Intrinsics3.m34264d(listM26630S0);
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM26630S0, 10));
        Iterator<T> it = listM26630S0.iterator();
        while (it.hasNext()) {
            arrayList2.add(typeDeserializer.invoke(it.next()));
        }
        return new MultiFieldValueClassRepresentation(_Collections.m28210h1(arrayList, arrayList2));
    }
}
