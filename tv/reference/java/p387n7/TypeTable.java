package p387n7;

import java.util.ArrayList;
import java.util.List;
import p367l7.C6543q;
import p367l7.C6546t;
import p386n6.Collections5;
import p386n6.Iterables2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n7.g, reason: use source file name */
/* JADX INFO: compiled from: TypeTable.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class TypeTable {

    /* JADX INFO: renamed from: a */
    public final List<C6543q> f18884a;

    public TypeTable(C6546t typeTable) {
        Intrinsics.m19859f(typeTable, "typeTable");
        List<C6543q> listM21009A = typeTable.m21009A();
        if (typeTable.m21010B()) {
            int iM21013x = typeTable.m21013x();
            List<C6543q> listM21009A2 = typeTable.m21009A();
            Intrinsics.m19858e(listM21009A2, "getTypeList(...)");
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(listM21009A2, 10));
            int i9 = 0;
            for (Object obj : listM21009A2) {
                int i10 = i9 + 1;
                if (i9 < 0) {
                    Collections5.m22335w();
                }
                C6543q c6543qM20892t = (C6543q) obj;
                if (i9 >= iM21013x) {
                    c6543qM20892t = c6543qM20892t.mo20063b().m20887J(true).build();
                }
                arrayList.add(c6543qM20892t);
                i9 = i10;
            }
            listM21009A = arrayList;
        }
        Intrinsics.m19858e(listM21009A, "run(...)");
        this.f18884a = listM21009A;
    }

    /* JADX INFO: renamed from: a */
    public final C6543q m22408a(int i9) {
        return this.f18884a.get(i9);
    }
}
