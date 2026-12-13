package p035D4;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D4.b, reason: use source file name */
/* JADX INFO: compiled from: Acts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u00020\u0004B\u0019\b\u0007\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LD4/b;", "Ljava/util/ArrayList;", "LD4/a;", "Lkotlin/collections/ArrayList;", "Ljava/io/Serializable;", "", "acts", "<init>", "(Ljava/util/List;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Acts2 extends ArrayList<ActMeta> implements Serializable {
    /* JADX WARN: Multi-variable type inference failed */
    public Acts2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public /* bridge */ boolean m1739a(ActMeta actMeta) {
        return super.contains(actMeta);
    }

    /* JADX INFO: renamed from: b */
    public /* bridge */ int m1740b() {
        return super.size();
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ int m1741c(ActMeta actMeta) {
        return super.indexOf(actMeta);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ActMeta) {
            return m1739a((ActMeta) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ int m1742d(ActMeta actMeta) {
        return super.lastIndexOf(actMeta);
    }

    /* JADX INFO: renamed from: e */
    public /* bridge */ boolean m1743e(ActMeta actMeta) {
        return super.remove(actMeta);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ActMeta) {
            return m1741c((ActMeta) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ActMeta) {
            return m1742d((ActMeta) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ActMeta) {
            return m1743e((ActMeta) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m1740b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Acts2(List<ActMeta> acts) {
        super(acts);
        Intrinsics3.m34267g(acts, "acts");
    }

    public /* synthetic */ Acts2(List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Collections4.m28624m() : list);
    }
}
