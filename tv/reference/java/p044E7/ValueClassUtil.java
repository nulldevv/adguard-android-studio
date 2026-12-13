package p044E7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p116M7.InterfaceC1001j;
import p160R6.InlineClassRepresentation;
import p160R6.MultiFieldValueClassRepresentation;
import p160R6.ValueClassRepresentation;
import p367l7.C6529c;
import p367l7.C6543q;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Iterables2;
import p386n6._Collections;
import p387n7.NameResolver;
import p387n7.TypeTable;
import p387n7.protoTypeTableUtil;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.G, reason: use source file name */
/* JADX INFO: compiled from: ValueClassUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ValueClassUtil {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <T extends InterfaceC1001j> ValueClassRepresentation<T> m1234a(C6529c c6529c, NameResolver nameResolver, TypeTable typeTable, Function1<? super C6543q, ? extends T> typeDeserializer, Function1<? super Name2, ? extends T> typeOfPublicProperty) {
        T tInvoke;
        List<C6543q> listM20243S0;
        Intrinsics.m19859f(c6529c, "<this>");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(typeTable, "typeTable");
        Intrinsics.m19859f(typeDeserializer, "typeDeserializer");
        Intrinsics.m19859f(typeOfPublicProperty, "typeOfPublicProperty");
        if (c6529c.m20237M0() <= 0) {
            if (!c6529c.m20266o1()) {
                return null;
            }
            Name2 name2M1357b = NameResolverUtil.m1357b(nameResolver, c6529c.m20234J0());
            C6543q c6543qM22396i = protoTypeTableUtil.m22396i(c6529c, typeTable);
            if ((c6543qM22396i != null && (tInvoke = typeDeserializer.invoke(c6543qM22396i)) != null) || (tInvoke = typeOfPublicProperty.invoke(name2M1357b)) != null) {
                return new InlineClassRepresentation(name2M1357b, tInvoke);
            }
            throw new IllegalStateException(("cannot determine underlying type for value class " + NameResolverUtil.m1357b(nameResolver, c6529c.m20230F0()) + " with property " + name2M1357b).toString());
        }
        List<Integer> listM20238N0 = c6529c.m20238N0();
        Intrinsics.m19858e(listM20238N0, "getMultiFieldValueClassUnderlyingNameList(...)");
        ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM20238N0, 10));
        for (Integer num : listM20238N0) {
            Intrinsics.m19856c(num);
            arrayList.add(NameResolverUtil.m1357b(nameResolver, num.intValue()));
        }
        Tuples tuplesM21624a = Tuples3.m21624a(Integer.valueOf(c6529c.m20241Q0()), Integer.valueOf(c6529c.m20240P0()));
        if (Intrinsics.m19854a(tuplesM21624a, Tuples3.m21624a(Integer.valueOf(arrayList.size()), 0))) {
            List<Integer> listM20242R0 = c6529c.m20242R0();
            Intrinsics.m19858e(listM20242R0, "getMultiFieldValueClassUnderlyingTypeIdList(...)");
            listM20243S0 = new ArrayList<>(Iterables2.m22336x(listM20242R0, 10));
            for (Integer num2 : listM20242R0) {
                Intrinsics.m19856c(num2);
                listM20243S0.add(typeTable.m22408a(num2.intValue()));
            }
        } else {
            if (!Intrinsics.m19854a(tuplesM21624a, Tuples3.m21624a(0, Integer.valueOf(arrayList.size())))) {
                throw new IllegalStateException(("class " + NameResolverUtil.m1357b(nameResolver, c6529c.m20230F0()) + " has illegal multi-field value class representation").toString());
            }
            listM20243S0 = c6529c.m20243S0();
        }
        Intrinsics.m19856c(listM20243S0);
        ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(listM20243S0, 10));
        Iterator<T> it = listM20243S0.iterator();
        while (it.hasNext()) {
            arrayList2.add(typeDeserializer.invoke(it.next()));
        }
        return new MultiFieldValueClassRepresentation(_Collections.m21918h1(arrayList, arrayList2));
    }
}
