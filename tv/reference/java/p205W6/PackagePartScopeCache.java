package p205W6;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p017B7.ChainedMemberScope;
import p017B7.MemberScope3;
import p170S7.deserializationHelpers;
import p187U6.EmptyPackageFragmentDesciptor;
import p347j7.DeserializedDescriptorResolver;
import p347j7.KotlinClassFinder2;
import p347j7.KotlinJvmBinaryClass;
import p357k7.KotlinClassHeader;
import p386n6.CollectionsJVM;
import p386n6._Collections;
import p417q7.ClassId;
import p417q7.FqName;
import p507z7.JvmClassName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.a, reason: use source file name */
/* JADX INFO: compiled from: PackagePartScopeCache.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PackagePartScopeCache {

    /* JADX INFO: renamed from: a */
    public final DeserializedDescriptorResolver f6129a;

    /* JADX INFO: renamed from: b */
    public final ReflectKotlinClassFinder f6130b;

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap<ClassId, MemberScope3> f6131c;

    public PackagePartScopeCache(DeserializedDescriptorResolver resolver, ReflectKotlinClassFinder kotlinClassFinder) {
        Intrinsics.m19859f(resolver, "resolver");
        Intrinsics.m19859f(kotlinClassFinder, "kotlinClassFinder");
        this.f6129a = resolver;
        this.f6130b = kotlinClassFinder;
        this.f6131c = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final MemberScope3 m7359a(ReflectKotlinClass2 fileClass) {
        Collection collectionM22317e;
        Intrinsics.m19859f(fileClass, "fileClass");
        ConcurrentHashMap<ClassId, MemberScope3> concurrentHashMap = this.f6131c;
        ClassId classIdMo7378j = fileClass.mo7378j();
        MemberScope3 memberScope3 = concurrentHashMap.get(classIdMo7378j);
        if (memberScope3 == null) {
            FqName fqNameM23555h = fileClass.mo7378j().m23555h();
            Intrinsics.m19858e(fqNameM23555h, "getPackageFqName(...)");
            if (fileClass.mo7375b().m19763c() == KotlinClassHeader.a.MULTIFILE_CLASS) {
                List<String> listM19766f = fileClass.mo7375b().m19766f();
                collectionM22317e = new ArrayList();
                Iterator<T> it = listM19766f.iterator();
                while (it.hasNext()) {
                    ClassId classIdM23550m = ClassId.m23550m(JvmClassName.m26403d((String) it.next()).m26404e());
                    Intrinsics.m19858e(classIdM23550m, "topLevel(...)");
                    KotlinJvmBinaryClass kotlinJvmBinaryClassM19016b = KotlinClassFinder2.m19016b(this.f6130b, classIdM23550m, deserializationHelpers.m6170a(this.f6129a.m18963d().m1288g()));
                    if (kotlinJvmBinaryClassM19016b != null) {
                        collectionM22317e.add(kotlinJvmBinaryClassM19016b);
                    }
                }
            } else {
                collectionM22317e = CollectionsJVM.m22317e(fileClass);
            }
            EmptyPackageFragmentDesciptor emptyPackageFragmentDesciptor = new EmptyPackageFragmentDesciptor(this.f6129a.m18963d().m1298q(), fqNameM23555h);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = collectionM22317e.iterator();
            while (it2.hasNext()) {
                MemberScope3 memberScope3M18961b = this.f6129a.m18961b(emptyPackageFragmentDesciptor, (KotlinJvmBinaryClass) it2.next());
                if (memberScope3M18961b != null) {
                    arrayList.add(memberScope3M18961b);
                }
            }
            List listM21902Z0 = _Collections.m21902Z0(arrayList);
            MemberScope3 memberScope3M392a = ChainedMemberScope.f289d.m392a("package " + fqNameM23555h + " (" + fileClass + CoreConstants.RIGHT_PARENTHESIS_CHAR, listM21902Z0);
            MemberScope3 memberScope3PutIfAbsent = concurrentHashMap.putIfAbsent(classIdMo7378j, memberScope3M392a);
            memberScope3 = memberScope3PutIfAbsent == null ? memberScope3M392a : memberScope3PutIfAbsent;
        }
        Intrinsics.m19858e(memberScope3, "getOrPut(...)");
        return memberScope3;
    }
}
