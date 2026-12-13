package p148O7;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p109K8.deserializationHelpers;
import p128M7.EmptyPackageFragmentDesciptor;
import p284b8.DeserializedDescriptorResolver;
import p284b8.KotlinClassFinder2;
import p284b8.KotlinJvmBinaryClass;
import p295c8.KotlinClassHeader;
import p334f7.CollectionsJVM;
import p334f7._Collections;
import p368i8.ClassId;
import p368i8.FqName;
import p467r8.JvmClassName;
import p489t8.ChainedMemberScope;
import p489t8.MemberScope3;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.a, reason: use source file name */
/* JADX INFO: compiled from: PackagePartScopeCache.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PackagePartScopeCache {

    /* JADX INFO: renamed from: a */
    public final DeserializedDescriptorResolver f7959a;

    /* JADX INFO: renamed from: b */
    public final ReflectKotlinClassFinder f7960b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap<ClassId, MemberScope3> f7961c;

    public PackagePartScopeCache(DeserializedDescriptorResolver resolver, ReflectKotlinClassFinder kotlinClassFinder) {
        Intrinsics3.m34267g(resolver, "resolver");
        Intrinsics3.m34267g(kotlinClassFinder, "kotlinClassFinder");
        this.f7959a = resolver;
        this.f7960b = kotlinClassFinder;
        this.f7961c = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final MemberScope3 m9290a(ReflectKotlinClass2 fileClass) {
        Collection collectionM28616e;
        Intrinsics3.m34267g(fileClass, "fileClass");
        ConcurrentHashMap<ClassId, MemberScope3> concurrentHashMap = this.f7961c;
        ClassId classIdMo9309j = fileClass.mo9309j();
        MemberScope3 memberScope3 = concurrentHashMap.get(classIdMo9309j);
        if (memberScope3 == null) {
            FqName fqNameM29858h = fileClass.mo9309j().m29858h();
            Intrinsics3.m34266f(fqNameM29858h, "getPackageFqName(...)");
            if (fileClass.mo9306b().m16393c() == KotlinClassHeader.a.MULTIFILE_CLASS) {
                List<String> listM16396f = fileClass.mo9306b().m16396f();
                collectionM28616e = new ArrayList();
                Iterator<T> it = listM16396f.iterator();
                while (it.hasNext()) {
                    ClassId classIdM29853m = ClassId.m29853m(JvmClassName.m37798d((String) it.next()).m37799e());
                    Intrinsics3.m34266f(classIdM29853m, "topLevel(...)");
                    KotlinJvmBinaryClass kotlinJvmBinaryClassM15859b = KotlinClassFinder2.m15859b(this.f7960b, classIdM29853m, deserializationHelpers.m7244a(this.f7959a.m15803d().m39652g()));
                    if (kotlinJvmBinaryClassM15859b != null) {
                        collectionM28616e.add(kotlinJvmBinaryClassM15859b);
                    }
                }
            } else {
                collectionM28616e = CollectionsJVM.m28616e(fileClass);
            }
            EmptyPackageFragmentDesciptor emptyPackageFragmentDesciptor = new EmptyPackageFragmentDesciptor(this.f7959a.m15803d().m39662q(), fqNameM29858h);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collectionM28616e.iterator();
            while (it2.hasNext()) {
                MemberScope3 memberScope3M15801b = this.f7959a.m15801b(emptyPackageFragmentDesciptor, (KotlinJvmBinaryClass) it2.next());
                if (memberScope3M15801b != null) {
                    arrayList.add(memberScope3M15801b);
                }
            }
            List listM28194Z0 = _Collections.m28194Z0(arrayList);
            MemberScope3 memberScope3M38183a = ChainedMemberScope.f40006d.m38183a("package " + fqNameM29858h + " (" + fileClass + CoreConstants.RIGHT_PARENTHESIS_CHAR, listM28194Z0);
            MemberScope3 memberScope3PutIfAbsent = concurrentHashMap.putIfAbsent(classIdMo9309j, memberScope3M38183a);
            memberScope3 = memberScope3PutIfAbsent == null ? memberScope3M38183a : memberScope3PutIfAbsent;
        }
        Intrinsics3.m34266f(memberScope3, "getOrPut(...)");
        return memberScope3;
    }
}
