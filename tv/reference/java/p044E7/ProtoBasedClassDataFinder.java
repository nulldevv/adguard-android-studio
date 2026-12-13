package p044E7;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p070H6._Ranges;
import p160R6.SourceElement;
import p367l7.C6529c;
import p367l7.C6539m;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p387n7.BinaryVersion;
import p387n7.NameResolver;
import p417q7.ClassId;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.z, reason: use source file name */
/* JADX INFO: compiled from: ProtoBasedClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoBasedClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    public final NameResolver f1139a;

    /* JADX INFO: renamed from: b */
    public final BinaryVersion f1140b;

    /* JADX INFO: renamed from: c */
    public final Function1<ClassId, SourceElement> f1141c;

    /* JADX INFO: renamed from: d */
    public final Map<ClassId, C6529c> f1142d;

    /* JADX WARN: Multi-variable type inference failed */
    public ProtoBasedClassDataFinder(C6539m proto, NameResolver nameResolver, BinaryVersion metadataVersion, Function1<? super ClassId, ? extends SourceElement> classSource) {
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        Intrinsics.m19859f(classSource, "classSource");
        this.f1139a = nameResolver;
        this.f1140b = metadataVersion;
        this.f1141c = classSource;
        List<C6529c> listM20617J = proto.m20617J();
        Intrinsics.m19858e(listM20617J, "getClass_List(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(listM20617J, 10)), 16));
        for (Object obj : listM20617J) {
            linkedHashMap.put(NameResolverUtil.m1356a(this.f1139a, ((C6529c) obj).m20230F0()), obj);
        }
        this.f1142d = linkedHashMap;
    }

    @Override // p044E7.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo1270a(ClassId classId) {
        Intrinsics.m19859f(classId, "classId");
        C6529c c6529c = this.f1142d.get(classId);
        if (c6529c == null) {
            return null;
        }
        return new ClassData(this.f1139a, c6529c, this.f1140b, this.f1141c.invoke(classId));
    }

    /* JADX INFO: renamed from: b */
    public final Collection<ClassId> m1358b() {
        return this.f1142d.keySet();
    }
}
