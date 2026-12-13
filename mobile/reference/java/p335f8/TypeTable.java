package p335f8;

import java.util.ArrayList;
import java.util.List;
import p313d8.C7973q;
import p313d8.C7976t;
import p334f7.Collections4;
import p334f7.Iterables2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f8.g, reason: use source file name */
/* JADX INFO: compiled from: TypeTable.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeTable {

    /* JADX INFO: renamed from: a */
    public final List<C7973q> f31994a;

    public TypeTable(C7976t typeTable) {
        Intrinsics3.m34267g(typeTable, "typeTable");
        List<C7973q> listM27396A = typeTable.m27396A();
        if (typeTable.m27397B()) {
            int iM27400x = typeTable.m27400x();
            List<C7973q> listM27396A2 = typeTable.m27396A();
            Intrinsics3.m34266f(listM27396A2, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM27396A2, 10));
            int i10 = 0;
            for (Object obj : listM27396A2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    Collections4.m28634w();
                }
                C7973q c7973qM27279t = (C7973q) obj;
                if (i10 >= iM27400x) {
                    c7973qM27279t = c7973qM27279t.mo26450b().m27274J(true).build();
                }
                arrayList.add(c7973qM27279t);
                i10 = i11;
            }
            listM27396A = arrayList;
        }
        Intrinsics3.m34266f(listM27396A, "run(...)");
        this.f31994a = listM27396A;
    }

    /* JADX INFO: renamed from: a */
    public final C7973q m28707a(int i10) {
        return this.f31994a.get(i10);
    }
}
