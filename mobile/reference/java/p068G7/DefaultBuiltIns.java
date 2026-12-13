package p068G7;

import p323e7.Lazy5;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p553z8.LockBasedStorageManager;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: G7.e, reason: use source file name */
/* JADX INFO: compiled from: DefaultBuiltIns.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: h */
    public static final b f2688h = new b(null);

    /* JADX INFO: renamed from: i */
    public static final Lazy5<DefaultBuiltIns> f2689i = LazyJVM.m27662b(a.f2690e);

    /* JADX INFO: renamed from: G7.e$a */
    /* JADX INFO: compiled from: DefaultBuiltIns.kt */
    public static final class a extends Lambda implements InterfaceC10177a<DefaultBuiltIns> {

        /* JADX INFO: renamed from: e */
        public static final a f2690e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DefaultBuiltIns invoke() {
            return new DefaultBuiltIns(false, 1, null);
        }
    }

    /* JADX INFO: renamed from: G7.e$b */
    /* JADX INFO: compiled from: DefaultBuiltIns.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final DefaultBuiltIns m3898a() {
            return (DefaultBuiltIns) DefaultBuiltIns.f2689i.getValue();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DefaultBuiltIns() {
        this(false, 1, null);
    }

    public DefaultBuiltIns(boolean z9) {
        super(new LockBasedStorageManager("DefaultBuiltIns"));
        if (z9) {
            m3982f(false);
        }
    }

    public /* synthetic */ DefaultBuiltIns(boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z9);
    }
}
