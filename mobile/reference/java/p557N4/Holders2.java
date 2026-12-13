package p557N4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p334f7.Iterables2;
import p477s7.JvmClassMapping;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: N4.d, reason: use source file name */
/* JADX INFO: compiled from: Holders.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00050\u00040\u0003B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000b\u001a\u00020\n2\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\b0\u0004H\u0086\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"LN4/d;", "", "T", "LC5/b;", "", "Ljava/lang/Class;", "<init>", "()V", "Lkotlin/reflect/KClass;", "list", "Le7/E;", "g", "(Ljava/util/List;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Holders2<T> extends OptionalHolder<List<? extends Class<? extends T>>> {
    public Holders2() {
        super(null, 1, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m8766g(List<? extends KClass<? extends T>> list) {
        Intrinsics3.m34267g(list, "list");
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(JvmClassMapping.m37983b((KClass) it.next()));
        }
        m1368f(arrayList);
    }
}
