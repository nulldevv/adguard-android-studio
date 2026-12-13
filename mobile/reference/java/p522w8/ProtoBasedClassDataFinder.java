package p522w8;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p098J7.SourceElement;
import p313d8.C7959c;
import p313d8.C7969m;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p335f8.BinaryVersion;
import p335f8.NameResolver;
import p368i8.ClassId;
import p552z7._Ranges;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.z, reason: use source file name */
/* JADX INFO: compiled from: ProtoBasedClassDataFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtoBasedClassDataFinder implements ClassDataFinder {

    /* JADX INFO: renamed from: a */
    public final NameResolver f41681a;

    /* JADX INFO: renamed from: b */
    public final BinaryVersion f41682b;

    /* JADX INFO: renamed from: c */
    public final Function1<ClassId, SourceElement> f41683c;

    /* JADX INFO: renamed from: d */
    public final Map<ClassId, C7959c> f41684d;

    /* JADX WARN: Multi-variable type inference failed */
    public ProtoBasedClassDataFinder(C7969m proto, NameResolver nameResolver, BinaryVersion metadataVersion, Function1<? super ClassId, ? extends SourceElement> classSource) {
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        Intrinsics3.m34267g(classSource, "classSource");
        this.f41681a = nameResolver;
        this.f41682b = metadataVersion;
        this.f41683c = classSource;
        List<C7959c> listM27004J = proto.m27004J();
        Intrinsics3.m34266f(listM27004J, "getClass_List(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(listM27004J, 10)), 16));
        for (Object obj : listM27004J) {
            linkedHashMap.put(NameResolverUtil.m39715a(this.f41681a, ((C7959c) obj).m26617F0()), obj);
        }
        this.f41684d = linkedHashMap;
    }

    @Override // p522w8.ClassDataFinder
    /* JADX INFO: renamed from: a */
    public ClassData mo15816a(ClassId classId) {
        Intrinsics3.m34267g(classId, "classId");
        C7959c c7959c = this.f41684d.get(classId);
        if (c7959c == null) {
            return null;
        }
        return new ClassData(this.f41681a, c7959c, this.f41682b, this.f41683c.invoke(classId));
    }

    /* JADX INFO: renamed from: b */
    public final Collection<ClassId> m39717b() {
        return this.f41684d.keySet();
    }
}
