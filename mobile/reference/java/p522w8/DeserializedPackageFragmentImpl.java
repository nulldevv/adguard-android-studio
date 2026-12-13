package p522w8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p098J7.ModuleDescriptor;
import p098J7.SourceElement;
import p313d8.C7968l;
import p313d8.C7969m;
import p313d8.C7971o;
import p313d8.C7972p;
import p334f7.Iterables2;
import p335f8.BinaryVersion;
import p335f8.NameResolverImpl;
import p368i8.ClassId;
import p368i8.FqName;
import p368i8.Name2;
import p488t7.InterfaceC10177a;
import p489t8.MemberScope3;
import p543y8.DeserializedContainerSource2;
import p543y8.DeserializedPackageMemberScope;
import p553z8.StorageManager;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: w8.p, reason: use source file name */
/* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment {

    /* JADX INFO: renamed from: o */
    public final BinaryVersion f41633o;

    /* JADX INFO: renamed from: p */
    public final DeserializedContainerSource2 f41634p;

    /* JADX INFO: renamed from: q */
    public final NameResolverImpl f41635q;

    /* JADX INFO: renamed from: r */
    public final ProtoBasedClassDataFinder f41636r;

    /* JADX INFO: renamed from: s */
    public C7969m f41637s;

    /* JADX INFO: renamed from: t */
    public MemberScope3 f41638t;

    /* JADX INFO: renamed from: w8.p$a */
    /* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
    public static final class a extends Lambda implements Function1<ClassId, SourceElement> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SourceElement invoke(ClassId it) {
            Intrinsics3.m34267g(it, "it");
            DeserializedContainerSource2 deserializedContainerSource2 = DeserializedPackageFragmentImpl.this.f41634p;
            if (deserializedContainerSource2 != null) {
                return deserializedContainerSource2;
            }
            SourceElement NO_SOURCE = SourceElement.f5860a;
            Intrinsics3.m34266f(NO_SOURCE, "NO_SOURCE");
            return NO_SOURCE;
        }
    }

    /* JADX INFO: renamed from: w8.p$b */
    /* JADX INFO: compiled from: DeserializedPackageFragmentImpl.kt */
    public static final class b extends Lambda implements InterfaceC10177a<Collection<? extends Name2>> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Collection<Name2> invoke() {
            Collection<ClassId> collectionM39717b = DeserializedPackageFragmentImpl.this.mo39686G0().m39717b();
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionM39717b) {
                ClassId classId = (ClassId) obj;
                if (!classId.m29862l() && !ClassDeserializer.f41590c.m39642a().contains(classId)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((ClassId) it.next()).m29860j());
            }
            return arrayList2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor module, C7969m proto, BinaryVersion metadataVersion, DeserializedContainerSource2 deserializedContainerSource2) {
        super(fqName, storageManager, module);
        Intrinsics3.m34267g(fqName, "fqName");
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(module, "module");
        Intrinsics3.m34267g(proto, "proto");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        this.f41633o = metadataVersion;
        this.f41634p = deserializedContainerSource2;
        C7972p c7972pM27008O = proto.m27008O();
        Intrinsics3.m34266f(c7972pM27008O, "getStrings(...)");
        C7971o c7971oM27007N = proto.m27007N();
        Intrinsics3.m34266f(c7971oM27007N, "getQualifiedNames(...)");
        NameResolverImpl nameResolverImpl = new NameResolverImpl(c7972pM27008O, c7971oM27007N);
        this.f41635q = nameResolverImpl;
        this.f41636r = new ProtoBasedClassDataFinder(proto, nameResolverImpl, metadataVersion, new a());
        this.f41637s = proto;
    }

    @Override // p522w8.DeserializedPackageFragment
    /* JADX INFO: renamed from: I0 */
    public void mo39688I0(context5 components) {
        Intrinsics3.m34267g(components, "components");
        C7969m c7969m = this.f41637s;
        if (c7969m == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString());
        }
        this.f41637s = null;
        C7968l c7968lM27006M = c7969m.m27006M();
        Intrinsics3.m34266f(c7968lM27006M, "getPackage(...)");
        this.f41638t = new DeserializedPackageMemberScope(this, c7968lM27006M, this.f41635q, this.f41633o, this.f41634p, components, "scope of " + this, new b());
    }

    @Override // p522w8.DeserializedPackageFragment
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public ProtoBasedClassDataFinder mo39686G0() {
        return this.f41636r;
    }

    @Override // p098J7.PackageFragmentDescriptor
    /* JADX INFO: renamed from: p */
    public MemberScope3 mo6451p() {
        MemberScope3 memberScope3 = this.f41638t;
        if (memberScope3 != null) {
            return memberScope3;
        }
        Intrinsics3.m34284x("_memberScope");
        return null;
    }
}
