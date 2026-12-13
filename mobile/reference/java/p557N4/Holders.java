package p557N4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Iterables2;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: N4.c, reason: use source file name */
/* JADX INFO: compiled from: Holders.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u000022\u0012.\u0012,\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\u00040\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007JB\u0010\u000b\u001a\u00020\n20\u0010\t\u001a,\u0012(\u0012&\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\b\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00050\b0\u00030\u0002H\u0086\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LN4/c;", "LC5/b;", "", "Le7/n;", "Ljava/lang/Class;", "LN4/S;", "<init>", "()V", "Lkotlin/reflect/KClass;", "list", "Le7/E;", "g", "(Ljava/util/List;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Holders extends OptionalHolder<List<? extends Tuples<? extends Class<? extends AbstractC1350S<?>>, ? extends Class<? extends AbstractC1350S<?>>>>> {
    public Holders() {
        super(null, 1, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m8759g(List<? extends Tuples<? extends KClass<? extends AbstractC1350S<?>>, ? extends KClass<? extends AbstractC1350S<?>>>> list) {
        Intrinsics3.m34267g(list, "list");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Tuples tuples = (Tuples) it.next();
            arrayList.add(Tuples3.m27680a(JvmClassMapping.m37983b((KClass) tuples.m27666c()), JvmClassMapping.m37983b((KClass) tuples.m27667d())));
        }
        m1368f(arrayList);
    }
}
