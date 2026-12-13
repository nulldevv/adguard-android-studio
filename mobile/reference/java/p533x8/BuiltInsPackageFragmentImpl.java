package p533x8;

import java.io.IOException;
import java.io.InputStream;
import p068G7.BuiltInsPackageFragment;
import p098J7.ModuleDescriptor;
import p313d8.C7969m;
import p323e7.Tuples;
import p324e8.BuiltInsBinaryVersion;
import p324e8.readPackageFragment;
import p368i8.FqName;
import p456q8.DescriptorUtils2;
import p522w8.DeserializedPackageFragmentImpl;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x8.c, reason: use source file name */
/* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInsPackageFragmentImpl extends DeserializedPackageFragmentImpl implements BuiltInsPackageFragment {

    /* JADX INFO: renamed from: v */
    public static final a f41839v = new a(null);

    /* JADX INFO: renamed from: u */
    public final boolean f41840u;

    /* JADX INFO: renamed from: x8.c$a */
    /* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final BuiltInsPackageFragmentImpl m40015a(FqName fqName, StorageManager storageManager, ModuleDescriptor module, InputStream inputStream, boolean z9) throws IOException {
            Intrinsics3.m34267g(fqName, "fqName");
            Intrinsics3.m34267g(storageManager, "storageManager");
            Intrinsics3.m34267g(module, "module");
            Intrinsics3.m34267g(inputStream, "inputStream");
            Tuples<C7969m, BuiltInsBinaryVersion> tuplesM27738a = readPackageFragment.m27738a(inputStream);
            C7969m c7969mM27664a = tuplesM27738a.m27664a();
            BuiltInsBinaryVersion builtInsBinaryVersionM27665b = tuplesM27738a.m27665b();
            if (c7969mM27664a != null) {
                return new BuiltInsPackageFragmentImpl(fqName, storageManager, module, c7969mM27664a, builtInsBinaryVersionM27665b, z9, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + BuiltInsBinaryVersion.f31275h + ", actual " + builtInsBinaryVersionM27665b + ". Please update Kotlin");
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ BuiltInsPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor moduleDescriptor, C7969m c7969m, BuiltInsBinaryVersion builtInsBinaryVersion, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(fqName, storageManager, moduleDescriptor, c7969m, builtInsBinaryVersion, z9);
    }

    @Override // p128M7.PackageFragmentDescriptorImpl, p128M7.DeclarationDescriptorImpl
    public String toString() {
        return "builtins package fragment for " + mo6879d() + " from " + DescriptorUtils2.m37643p(this);
    }

    public BuiltInsPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor moduleDescriptor, C7969m c7969m, BuiltInsBinaryVersion builtInsBinaryVersion, boolean z9) {
        super(fqName, storageManager, moduleDescriptor, c7969m, builtInsBinaryVersion, null);
        this.f41840u = z9;
    }
}
