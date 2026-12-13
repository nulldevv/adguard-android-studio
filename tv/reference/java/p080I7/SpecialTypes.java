package p080I7;

import p016B6.InterfaceC0107a;
import p071H7.StorageManager;
import p071H7.storage5;
import p089J7.KotlinTypeRefiner;
import p116M7.InterfaceC1000i;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I7.J, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialTypes extends KotlinType6 {

    /* JADX INFO: renamed from: i */
    public final StorageManager f2218i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC0107a<KotlinType2> f2219j;

    /* JADX INFO: renamed from: k */
    public final storage5<KotlinType2> f2220k;

    /* JADX INFO: renamed from: I7.J$a */
    /* JADX INFO: compiled from: SpecialTypes.kt */
    public static final class a extends Lambda implements InterfaceC0107a<KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KotlinTypeRefiner f2221e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SpecialTypes f2222i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KotlinTypeRefiner kotlinTypeRefiner, SpecialTypes specialTypes) {
            super(0);
            this.f2221e = kotlinTypeRefiner;
            this.f2222i = specialTypes;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            return this.f2221e.mo2713a((InterfaceC1000i) this.f2222i.f2219j.invoke());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SpecialTypes(StorageManager storageManager, InterfaceC0107a<? extends KotlinType2> computation) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(computation, "computation");
        this.f2218i = storageManager;
        this.f2219j = computation;
        this.f2220k = storageManager.mo2302a(computation);
    }

    @Override // p080I7.KotlinType6
    /* JADX INFO: renamed from: N0 */
    public KotlinType2 mo2547N0() {
        return this.f2220k.invoke();
    }

    @Override // p080I7.KotlinType6
    /* JADX INFO: renamed from: O0 */
    public boolean mo2548O0() {
        return this.f2220k.m2342i();
    }

    @Override // p080I7.KotlinType2
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public SpecialTypes mo2559T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new SpecialTypes(this.f2218i, new a(kotlinTypeRefiner, this));
    }
}
