package p040E3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E3.b, reason: use source file name */
/* JADX INFO: compiled from: Acts.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u00020\u0004B\u0019\b\u0007\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LE3/b;", "Ljava/util/ArrayList;", "LE3/a;", "Lkotlin/collections/ArrayList;", "Ljava/io/Serializable;", "", "acts", "<init>", "(Ljava/util/List;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Acts2 extends ArrayList<ActMeta> implements Serializable {
    /* JADX WARN: Multi-variable type inference failed */
    public Acts2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a */
    public /* bridge */ boolean m1140a(ActMeta actMeta) {
        return super.contains(actMeta);
    }

    /* JADX INFO: renamed from: b */
    public /* bridge */ int m1141b() {
        return super.size();
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ int m1142c(ActMeta actMeta) {
        return super.indexOf(actMeta);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ActMeta) {
            return m1140a((ActMeta) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ int m1143d(ActMeta actMeta) {
        return super.lastIndexOf(actMeta);
    }

    /* JADX INFO: renamed from: e */
    public /* bridge */ boolean m1144e(ActMeta actMeta) {
        return super.remove(actMeta);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ActMeta) {
            return m1142c((ActMeta) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ActMeta) {
            return m1143d((ActMeta) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ActMeta) {
            return m1144e((ActMeta) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m1141b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Acts2(List<ActMeta> acts) {
        super(acts);
        Intrinsics.m19859f(acts, "acts");
    }

    public /* synthetic */ Acts2(List list, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? Collections5.m22325m() : list);
    }
}
