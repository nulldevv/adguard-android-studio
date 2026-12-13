package p088I7;

import java.util.List;
import p008A7.KProperty4;
import p068G7.KotlinBuiltIns;
import p098J7.ModuleDescriptor;
import p118L7.AdditionalClassPartsProvider;
import p118L7.ClassDescriptorFactory;
import p118L7.PlatformDependentDeclarationFilter;
import p128M7.ModuleDescriptorImpl3;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p553z8.storage5;
import p553z8.storage7;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PropertyReference1Impl;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I7.f, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltIns.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ KProperty4<Object>[] f5482k = {Reflection.m34222h(new PropertyReference1Impl(Reflection.m34216b(JvmBuiltIns.class), "customizer", "getCustomizer()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltInsCustomizer;"))};

    /* JADX INFO: renamed from: h */
    public final a f5483h;

    /* JADX INFO: renamed from: i */
    public InterfaceC10177a<b> f5484i;

    /* JADX INFO: renamed from: j */
    public final storage5 f5485j;

    /* JADX INFO: renamed from: I7.f$a */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public enum a {
        FROM_DEPENDENCIES,
        FROM_CLASS_LOADER,
        FALLBACK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    }

    /* JADX INFO: renamed from: I7.f$b */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final ModuleDescriptor f5486a;

        /* JADX INFO: renamed from: b */
        public final boolean f5487b;

        public b(ModuleDescriptor ownerModuleDescriptor, boolean z9) {
            Intrinsics3.m34267g(ownerModuleDescriptor, "ownerModuleDescriptor");
            this.f5486a = ownerModuleDescriptor;
            this.f5487b = z9;
        }

        /* JADX INFO: renamed from: a */
        public final ModuleDescriptor m6419a() {
            return this.f5486a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m6420b() {
            return this.f5487b;
        }
    }

    /* JADX INFO: renamed from: I7.f$c */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5488a;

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
            f5488a = iArr;
        }
    }

    /* JADX INFO: renamed from: I7.f$d */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class d extends Lambda implements InterfaceC10177a<JvmBuiltInsCustomizer2> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ StorageManager f5490i;

        /* JADX INFO: renamed from: I7.f$d$a */
        /* JADX INFO: compiled from: JvmBuiltIns.kt */
        public static final class a extends Lambda implements InterfaceC10177a<b> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ JvmBuiltIns f5491e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(JvmBuiltIns jvmBuiltIns) {
                super(0);
                this.f5491e = jvmBuiltIns;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b invoke() {
                InterfaceC10177a interfaceC10177a = this.f5491e.f5484i;
                if (interfaceC10177a == null) {
                    throw new AssertionError("JvmBuiltins instance has not been initialized properly");
                }
                b bVar = (b) interfaceC10177a.invoke();
                this.f5491e.f5484i = null;
                return bVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(StorageManager storageManager) {
            super(0);
            this.f5490i = storageManager;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final JvmBuiltInsCustomizer2 invoke() {
            ModuleDescriptorImpl3 moduleDescriptorImpl3M3994r = JvmBuiltIns.this.m3994r();
            Intrinsics3.m34266f(moduleDescriptorImpl3M3994r, "getBuiltInsModule(...)");
            return new JvmBuiltInsCustomizer2(moduleDescriptorImpl3M3994r, this.f5490i, new a(JvmBuiltIns.this));
        }
    }

    /* JADX INFO: renamed from: I7.f$e */
    /* JADX INFO: compiled from: JvmBuiltIns.kt */
    public static final class e extends Lambda implements InterfaceC10177a<b> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ModuleDescriptor f5492e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5493i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ModuleDescriptor moduleDescriptor, boolean z9) {
            super(0);
            this.f5492e = moduleDescriptor;
            this.f5493i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b invoke() {
            return new b(this.f5492e, this.f5493i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns(StorageManager storageManager, a kind) {
        super(storageManager);
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(kind, "kind");
        this.f5483h = kind;
        this.f5485j = storageManager.mo40849f(new d(storageManager));
        int i10 = c.f5488a[kind.ordinal()];
        if (i10 == 2) {
            m3982f(false);
        } else {
            if (i10 != 3) {
                return;
            }
            m3982f(true);
        }
    }

    @Override // p068G7.KotlinBuiltIns
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public List<ClassDescriptorFactory> mo3998v() {
        Iterable<ClassDescriptorFactory> iterableMo3998v = super.mo3998v();
        Intrinsics3.m34266f(iterableMo3998v, "getClassDescriptorFactories(...)");
        StorageManager storageManagerM3976U = m3976U();
        Intrinsics3.m34266f(storageManagerM3976U, "getStorageManager(...)");
        ModuleDescriptorImpl3 moduleDescriptorImpl3M3994r = m3994r();
        Intrinsics3.m34266f(moduleDescriptorImpl3M3994r, "getBuiltInsModule(...)");
        return _Collections.m28173G0(iterableMo3998v, new JvmBuiltInClassDescriptorFactory(storageManagerM3976U, moduleDescriptorImpl3M3994r, null, 4, null));
    }

    /* JADX INFO: renamed from: I0 */
    public final JvmBuiltInsCustomizer2 m6416I0() {
        return (JvmBuiltInsCustomizer2) storage7.m40888a(this.f5485j, this, f5482k[0]);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m6417J0(ModuleDescriptor moduleDescriptor, boolean z9) {
        Intrinsics3.m34267g(moduleDescriptor, "moduleDescriptor");
        m6418K0(new e(moduleDescriptor, z9));
    }

    /* JADX INFO: renamed from: K0 */
    public final void m6418K0(InterfaceC10177a<b> computation) {
        Intrinsics3.m34267g(computation, "computation");
        this.f5484i = computation;
    }

    @Override // p068G7.KotlinBuiltIns
    /* JADX INFO: renamed from: M */
    public PlatformDependentDeclarationFilter mo3971M() {
        return m6416I0();
    }

    @Override // p068G7.KotlinBuiltIns
    /* JADX INFO: renamed from: g */
    public AdditionalClassPartsProvider mo3983g() {
        return m6416I0();
    }
}
