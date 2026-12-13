package p068G7;

import java.util.ServiceLoader;
import p098J7.ModuleDescriptor;
import p098J7.PackageFragmentProvider;
import p118L7.AdditionalClassPartsProvider;
import p118L7.ClassDescriptorFactory;
import p118L7.PlatformDependentDeclarationFilter;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p334f7._Collections;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G7.a, reason: use source file name */
/* JADX INFO: compiled from: BuiltInsLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface BuiltInsLoader {

    /* JADX INFO: renamed from: a */
    public static final a f2682a = a.f2683a;

    /* JADX INFO: renamed from: G7.a$a */
    /* JADX INFO: compiled from: BuiltInsLoader.kt */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a f2683a = new a();

        /* JADX INFO: renamed from: b */
        public static final Lazy5<BuiltInsLoader> f2684b = LazyJVM.m27661a(Lazy7.PUBLICATION, C10890a.f2685e);

        /* JADX INFO: renamed from: G7.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BuiltInsLoader.kt */
        public static final class C10890a extends Lambda implements InterfaceC10177a<BuiltInsLoader> {

            /* JADX INFO: renamed from: e */
            public static final C10890a f2685e = new C10890a();

            public C10890a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BuiltInsLoader invoke() {
                ServiceLoader serviceLoaderLoad = ServiceLoader.load(BuiltInsLoader.class, BuiltInsLoader.class.getClassLoader());
                Intrinsics3.m34264d(serviceLoaderLoad);
                BuiltInsLoader builtInsLoader = (BuiltInsLoader) _Collections.m28215m0(serviceLoaderLoad);
                if (builtInsLoader != null) {
                    return builtInsLoader;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
        }

        /* JADX INFO: renamed from: a */
        public final BuiltInsLoader m3891a() {
            return f2684b.getValue();
        }
    }

    /* JADX INFO: renamed from: a */
    PackageFragmentProvider mo3890a(StorageManager storageManager, ModuleDescriptor moduleDescriptor, Iterable<? extends ClassDescriptorFactory> iterable, PlatformDependentDeclarationFilter platformDependentDeclarationFilter, AdditionalClassPartsProvider additionalClassPartsProvider, boolean z9);
}
