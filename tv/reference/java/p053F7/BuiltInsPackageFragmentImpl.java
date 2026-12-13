package p053F7;

import java.io.IOException;
import java.io.InputStream;
import p044E7.DeserializedPackageFragmentImpl;
import p071H7.StorageManager;
import p133O6.BuiltInsPackageFragment;
import p160R6.ModuleDescriptor;
import p367l7.C6539m;
import p376m6.Tuples;
import p377m7.BuiltInsBinaryVersion;
import p377m7.readPackageFragment;
import p417q7.FqName;
import p497y7.DescriptorUtils2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F7.c, reason: use source file name */
/* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltInsPackageFragmentImpl extends DeserializedPackageFragmentImpl implements BuiltInsPackageFragment {

    /* JADX INFO: renamed from: v */
    public static final a f1356v = new a(null);

    /* JADX INFO: renamed from: u */
    public final boolean f1357u;

    /* JADX INFO: renamed from: F7.c$a */
    /* JADX INFO: compiled from: BuiltInsPackageFragmentImpl.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final BuiltInsPackageFragmentImpl m1666a(FqName fqName, StorageManager storageManager, ModuleDescriptor module, InputStream inputStream, boolean z9) throws IOException {
            Intrinsics.m19859f(fqName, "fqName");
            Intrinsics.m19859f(storageManager, "storageManager");
            Intrinsics.m19859f(module, "module");
            Intrinsics.m19859f(inputStream, "inputStream");
            Tuples<C6539m, BuiltInsBinaryVersion> tuplesM21682a = readPackageFragment.m21682a(inputStream);
            C6539m c6539mM21608a = tuplesM21682a.m21608a();
            BuiltInsBinaryVersion builtInsBinaryVersionM21609b = tuplesM21682a.m21609b();
            if (c6539mM21608a != null) {
                return new BuiltInsPackageFragmentImpl(fqName, storageManager, module, c6539mM21608a, builtInsBinaryVersionM21609b, z9, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + BuiltInsBinaryVersion.f18594h + ", actual " + builtInsBinaryVersionM21609b + ". Please update Kotlin");
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ BuiltInsPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor moduleDescriptor, C6539m c6539m, BuiltInsBinaryVersion builtInsBinaryVersion, boolean z9, DefaultConstructorMarker defaultConstructorMarker) {
        this(fqName, storageManager, moduleDescriptor, c6539m, builtInsBinaryVersion, z9);
    }

    @Override // p187U6.PackageFragmentDescriptorImpl, p187U6.DeclarationDescriptorImpl
    public String toString() {
        return "builtins package fragment for " + mo5767d() + " from " + DescriptorUtils2.m26268p(this);
    }

    public BuiltInsPackageFragmentImpl(FqName fqName, StorageManager storageManager, ModuleDescriptor moduleDescriptor, C6539m c6539m, BuiltInsBinaryVersion builtInsBinaryVersion, boolean z9) {
        super(fqName, storageManager, moduleDescriptor, c6539m, builtInsBinaryVersion, null);
        this.f1357u = z9;
    }
}
