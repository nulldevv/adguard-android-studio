package p151Q6;

import java.util.List;
import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p071H7.storage5;
import p071H7.storage7;
import p079I6.KProperty4;
import p133O6.KotlinBuiltIns;
import p160R6.ModuleDescriptor;
import p178T6.AdditionalClassPartsProvider;
import p178T6.ClassDescriptorFactory;
import p178T6.PlatformDependentDeclarationFilter;
import p187U6.ModuleDescriptorImpl3;
import p386n6._Collections;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.PropertyReference1Impl;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q6.f, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltIns.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ KProperty4<Object>[] f4913k = {Reflection.m19815h(new PropertyReference1Impl(Reflection.m19809b(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* JADX INFO: renamed from: h */
    public final a f4914h;

    /* JADX INFO: renamed from: i */
    public InterfaceC0107a<b> f4915i;

    /* JADX INFO: renamed from: j */
    public final storage5 f4916j;

    /* JADX INFO: renamed from: Q6.f$a */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    }

    /* JADX INFO: renamed from: Q6.f$b */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final ModuleDescriptor f4917a;

        /* JADX INFO: renamed from: b */
        public final boolean f4918b;

        public b(ModuleDescriptor ownerModuleDescriptor, boolean z9) {
            Intrinsics.m19859f(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f4917a = ownerModuleDescriptor;
            this.f4918b = z9;
        }

        /* JADX INFO: renamed from: a */
        public final ModuleDescriptor m5570a() {
            return this.f4917a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m5571b() {
            return this.f4918b;
        }
    }

    /* JADX INFO: renamed from: Q6.f$c */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4919a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.FROM_DEPENDENCIES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.FROM_CLASS_LOADER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.FALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4919a = iArr;
        }
    }

    /* JADX INFO: renamed from: Q6.f$d */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class d extends Lambda implements InterfaceC0107a<JvmBuiltInsCustomizer2> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageManager f4921i;

        /* JADX INFO: renamed from: Q6.f$d$a */
        /* JADX INFO: compiled from: JvmBuiltIns.kt */
        public static final class a extends Lambda implements InterfaceC0107a<b> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ JvmBuiltIns f4922e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(JvmBuiltIns jvmBuiltIns) {
                super(0);
                this.f4922e = jvmBuiltIns;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b invoke() {
                InterfaceC0107a interfaceC0107a = this.f4922e.f4915i;
                if (interfaceC0107a == null) {
                    throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                }
                b bVar = (b) interfaceC0107a.invoke();
                this.f4922e.f4915i = null;
                return bVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(StorageManager storageManager) {
            super(0);
            this.f4921i = storageManager;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JvmBuiltInsCustomizer2 invoke() {
            ModuleDescriptorImpl3 moduleDescriptorImpl3M4935r = JvmBuiltIns.this.m4935r();
            Intrinsics.m19858e(moduleDescriptorImpl3M4935r, "getBuiltInsModule(...)");
            return new JvmBuiltInsCustomizer2(moduleDescriptorImpl3M4935r, this.f4921i, new a(JvmBuiltIns.this));
        }
    }

    /* JADX INFO: renamed from: Q6.f$e */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class e extends Lambda implements InterfaceC0107a<b> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ModuleDescriptor f4923e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4924i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ModuleDescriptor moduleDescriptor, boolean z9) {
            super(0);
            this.f4923e = moduleDescriptor;
            this.f4924i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return new b(this.f4923e, this.f4924i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns(StorageManager storageManager, a kind) {
        super(storageManager);
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(kind, "kind");
        this.f4914h = kind;
        this.f4916j = storageManager.mo2302a(new d(storageManager));
        int i9 = c.f4919a[kind.ordinal()];
        if (i9 == 2) {
            m4923f(false);
        } else {
            if (i9 != 3) {
                return;
            }
            m4923f(true);
        }
    }

    @Override // p133O6.KotlinBuiltIns
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public List<ClassDescriptorFactory> mo4939v() {
        Iterable<ClassDescriptorFactory> iterableMo4939v = super.mo4939v();
        Intrinsics.m19858e(iterableMo4939v, "getClassDescriptorFactories(...)");
        StorageManager storageManagerM4917U = m4917U();
        Intrinsics.m19858e(storageManagerM4917U, "getStorageManager(...)");
        ModuleDescriptorImpl3 moduleDescriptorImpl3M4935r = m4935r();
        Intrinsics.m19858e(moduleDescriptorImpl3M4935r, "getBuiltInsModule(...)");
        return _Collections.m21881G0(iterableMo4939v, new JvmBuiltInClassDescriptorFactory(storageManagerM4917U, moduleDescriptorImpl3M4935r, null, 4, null));
    }

    /* JADX INFO: renamed from: I0 */
    public final JvmBuiltInsCustomizer2 m5567I0() {
        return (JvmBuiltInsCustomizer2) storage7.m2346a(this.f4916j, this, f4913k[0]);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m5568J0(ModuleDescriptor moduleDescriptor, boolean z9) {
        Intrinsics.m19859f(moduleDescriptor, "moduleDescriptor");
        m5569K0(new e(moduleDescriptor, z9));
    }

    /* JADX INFO: renamed from: K0 */
    public final void m5569K0(InterfaceC0107a<b> computation) {
        Intrinsics.m19859f(computation, "computation");
        this.f4915i = computation;
    }

    @Override // p133O6.KotlinBuiltIns
    /* JADX INFO: renamed from: M */
    public PlatformDependentDeclarationFilter mo4912M() {
        return m5567I0();
    }

    @Override // p133O6.KotlinBuiltIns
    /* JADX INFO: renamed from: g */
    public AdditionalClassPartsProvider mo4924g() {
        return m5567I0();
    }
}
