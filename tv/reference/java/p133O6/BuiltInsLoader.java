package p133O6;

import java.util.ServiceLoader;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p160R6.ModuleDescriptor;
import p160R6.PackageFragmentProvider;
import p178T6.AdditionalClassPartsProvider;
import p178T6.ClassDescriptorFactory;
import p178T6.PlatformDependentDeclarationFilter;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p386n6._Collections;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: O6.a, reason: use source file name */
/* JADX INFO: compiled from: BuiltInsLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface BuiltInsLoader {

    /* JADX INFO: renamed from: a */
    public static final a f4016a = a.f4017a;

    /* JADX INFO: renamed from: O6.a$a */
    /* JADX INFO: compiled from: BuiltInsLoader.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f4017a = new a();

        /* JADX INFO: renamed from: b */
        public static final Lazy5<BuiltInsLoader> f4018b = LazyJVM.m21606b(Lazy7.PUBLICATION, C7704a.f4019e);

        /* JADX INFO: renamed from: O6.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BuiltInsLoader.kt */
        public static final class C7704a extends Lambda implements InterfaceC0107a<BuiltInsLoader> {

            /* JADX INFO: renamed from: e */
            public static final C7704a f4019e = new C7704a();

            public C7704a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BuiltInsLoader invoke() {
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(BuiltInsLoader.class, BuiltInsLoader.class.getClassLoader());
                Intrinsics.m19856c(serviceLoaderLoad);
                BuiltInsLoader builtInsLoader = (BuiltInsLoader) _Collections.m21924n0(serviceLoaderLoad);
                if (builtInsLoader != null) {
                    return builtInsLoader;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
        }

        /* JADX INFO: renamed from: a */
        public final BuiltInsLoader m4832a() {
            return f4018b.getValue();
        }
    }

    /* JADX INFO: renamed from: a */
    PackageFragmentProvider mo1663a(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Iterable<? extends ClassDescriptorFactory> iterable, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z9);
}
