package p151Q6;

import p071H7.LockBasedStorageManager;
import p133O6.KotlinBuiltIns;
import p178T6.PlatformDependentDeclarationFilter;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Q6.b, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsCustomizer extends KotlinBuiltIns {

    /* JADX INFO: renamed from: h */
    public static final a f4879h = new a(null);

    /* JADX INFO: renamed from: i */
    public static final KotlinBuiltIns f4880i = new JvmBuiltInsCustomizer();

    /* JADX INFO: renamed from: Q6.b$a */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinBuiltIns m5527a() {
            return JvmBuiltInsCustomizer.f4880i;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public JvmBuiltInsCustomizer() {
        super(new LockBasedStorageManager("FallbackBuiltIns"));
        m4923f(true);
    }

    @Override // p133O6.KotlinBuiltIns
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public PlatformDependentDeclarationFilter.a mo4912M() {
        return PlatformDependentDeclarationFilter.a.f5511a;
    }
}
