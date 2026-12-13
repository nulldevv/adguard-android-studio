package p133O6;

import p016B6.InterfaceC0107a;
import p071H7.LockBasedStorageManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: O6.e, reason: use source file name */
/* JADX INFO: compiled from: DefaultBuiltIns.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DefaultBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: h */
    public static final b f4022h = new b(null);

    /* JADX INFO: renamed from: i */
    public static final Lazy5<DefaultBuiltIns> f4023i = LazyJVM.m21605a(a.f4024e);

    /* JADX INFO: renamed from: O6.e$a */
    /* JADX INFO: compiled from: DefaultBuiltIns.kt */
    public static final class a extends Lambda implements InterfaceC0107a<DefaultBuiltIns> {

        /* JADX INFO: renamed from: e */
        public static final a f4024e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final DefaultBuiltIns invoke() {
            return new DefaultBuiltIns(false, 1, null);
        }
    }

    /* JADX INFO: renamed from: O6.e$b */
    /* JADX INFO: compiled from: DefaultBuiltIns.kt */
    public static final class b {
        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final DefaultBuiltIns m4839a() {
            return (DefaultBuiltIns) DefaultBuiltIns.f4023i.getValue();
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
            m4923f(false);
        }
    }

    public /* synthetic */ DefaultBuiltIns(boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? true : z9);
    }
}
