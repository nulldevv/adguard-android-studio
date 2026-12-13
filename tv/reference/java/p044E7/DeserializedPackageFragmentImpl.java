package p044E7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p016B6.InterfaceC0107a;
import p017B7.MemberScope3;
import p062G7.DeserializedContainerSource2;
import p062G7.DeserializedPackageMemberScope;
import p071H7.StorageManager;
import p160R6.ModuleDescriptor;
import p160R6.SourceElement;
import p367l7.C6538l;
import p367l7.C6539m;
import p367l7.C6541o;
import p367l7.C6542p;
import p386n6.Iterables2;
import p387n7.BinaryVersion;
import p387n7.NameResolverImpl;
import p417q7.ClassId;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: E7.p, reason: use source file name */
/* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment {

    /* JADX INFO: renamed from: o */
    public final BinaryVersion f1091o;

    /* JADX INFO: renamed from: p */
    public final DeserializedContainerSource2 f1092p;

    /* JADX INFO: renamed from: q */
    public final NameResolverImpl f1093q;

    /* JADX INFO: renamed from: r */
    public final ProtoBasedClassDataFinder f1094r;

    /* JADX INFO: renamed from: s */
    public C6539m f1095s;

    /* JADX INFO: renamed from: t */
    public MemberScope3 f1096t;

    /* JADX INFO: renamed from: E7.p$a */
    /* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
    public static final class a extends Lambda implements Function1<ClassId, SourceElement> {
        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SourceElement invoke(ClassId it) {
            Intrinsics.m19859f(it, "it");
            DeserializedContainerSource2 deserializedContainerSource2 = DeserializedPackageFragmentImpl.this.f1092p;
            if (deserializedContainerSource2 != null) {
                return deserializedContainerSource2;
            }
            SourceElement NO_SOURCE = SourceElement.f5097a;
            Intrinsics.m19858e(NO_SOURCE, "NO_SOURCE");
            return NO_SOURCE;
        }
    }

    /* JADX INFO: renamed from: E7.p$b */
    /* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
    public static final class b extends Lambda implements InterfaceC0107a<Collection<? extends Name2>> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<Name2> invoke() {
            Collection<ClassId> collectionM1358b = DeserializedPackageFragmentImpl.this.mo1322G0().m1358b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionM1358b) {
                ClassId classId = (ClassId) obj;
                if (!classId.m23559l() && !ClassDeserializer.f1048c.m1278a().contains(classId)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ClassId) it.next()).m23557j());
            }
            return arrayList2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor module, C6539m proto, BinaryVersion metadataVersion, DeserializedContainerSource2 deserializedContainerSource2) {
        super(fqName, storageManager, module);
        Intrinsics.m19859f(fqName, "fqName");
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(module, "module");
        Intrinsics.m19859f(proto, "proto");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        this.f1091o = metadataVersion;
        this.f1092p = deserializedContainerSource2;
        C6542p c6542pM20621O = proto.m20621O();
        Intrinsics.m19858e(c6542pM20621O, "getStrings(...)");
        C6541o c6541oM20620N = proto.m20620N();
        Intrinsics.m19858e(c6541oM20620N, "getQualifiedNames(...)");
        NameResolverImpl nameResolverImpl = new NameResolverImpl(c6542pM20621O, c6541oM20620N);
        this.f1093q = nameResolverImpl;
        this.f1094r = new ProtoBasedClassDataFinder(proto, nameResolverImpl, metadataVersion, new a());
        this.f1095s = proto;
    }

    @Override // p044E7.DeserializedPackageFragment
    /* JADX INFO: renamed from: I0 */
    public void mo1324I0(context components) {
        Intrinsics.m19859f(components, "components");
        C6539m c6539m = this.f1095s;
        if (c6539m == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
        }
        this.f1095s = null;
        C6538l c6538lM20619M = c6539m.m20619M();
        Intrinsics.m19858e(c6538lM20619M, "getPackage(...)");
        this.f1096t = new DeserializedPackageMemberScope(this, c6538lM20619M, this.f1093q, this.f1091o, this.f1092p, components, "scope of " + this, new b());
    }

    @Override // p044E7.DeserializedPackageFragment
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public ProtoBasedClassDataFinder mo1322G0() {
        return this.f1094r;
    }

    @Override // p160R6.PackageFragmentDescriptor
    /* JADX INFO: renamed from: o */
    public MemberScope3 mo1327o() {
        MemberScope3 memberScope3 = this.f1096t;
        if (memberScope3 != null) {
            return memberScope3;
        }
        Intrinsics.m19876w("_memberScope");
        return null;
    }
}
