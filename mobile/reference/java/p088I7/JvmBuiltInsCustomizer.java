package p088I7;

import p068G7.KotlinBuiltIns;
import p118L7.PlatformDependentDeclarationFilter;
import p553z8.LockBasedStorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: I7.b, reason: use source file name */
/* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmBuiltInsCustomizer extends KotlinBuiltIns {

    /* JADX INFO: renamed from: h */
    public static final a f5448h = new a(null);

    /* JADX INFO: renamed from: i */
    public static final KotlinBuiltIns f5449i = new JvmBuiltInsCustomizer();

    /* JADX INFO: renamed from: I7.b$a */
    /* JADX INFO: compiled from: JvmBuiltInsCustomizer.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final KotlinBuiltIns m6376a() {
            return JvmBuiltInsCustomizer.f5449i;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public JvmBuiltInsCustomizer() {
        super(new LockBasedStorageManager("FallbackBuiltIns"));
        m3982f(true);
    }

    @Override // p068G7.KotlinBuiltIns
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public PlatformDependentDeclarationFilter.a mo3971M() {
        return PlatformDependentDeclarationFilter.a.f6686a;
    }
}
