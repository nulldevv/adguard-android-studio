package p009A8;

import p019B8.KotlinTypeRefiner;
import p049E8.InterfaceC0511i;
import p488t7.InterfaceC10177a;
import p553z8.StorageManager;
import p553z8.storage5;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A8.J, reason: use source file name */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SpecialTypes extends KotlinType6 {

    /* JADX INFO: renamed from: i */
    public final StorageManager f301i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC10177a<KotlinType2> f302j;

    /* JADX INFO: renamed from: k */
    public final storage5<KotlinType2> f303k;

    /* JADX INFO: renamed from: A8.J$a */
    /* JADX INFO: compiled from: SpecialTypes.kt */
    public static final class a extends Lambda implements InterfaceC10177a<KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KotlinTypeRefiner f304e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SpecialTypes f305i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KotlinTypeRefiner kotlinTypeRefiner, SpecialTypes specialTypes) {
            super(0);
            this.f304e = kotlinTypeRefiner;
            this.f305i = specialTypes;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke() {
            return this.f304e.mo486a((InterfaceC0511i) this.f305i.f302j.invoke());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SpecialTypes(StorageManager storageManager, InterfaceC10177a<? extends KotlinType2> computation) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(computation, "computation");
        this.f301i = storageManager;
        this.f302j = computation;
        this.f303k = storageManager.mo40849f(computation);
    }

    @Override // p009A8.KotlinType6
    /* JADX INFO: renamed from: N0 */
    public KotlinType2 mo317N0() {
        return this.f303k.invoke();
    }

    @Override // p009A8.KotlinType6
    /* JADX INFO: renamed from: O0 */
    public boolean mo318O0() {
        return this.f303k.m40884k();
    }

    @Override // p009A8.KotlinType2
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public SpecialTypes mo329T0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new SpecialTypes(this.f301i, new a(kotlinTypeRefiner, this));
    }
}
