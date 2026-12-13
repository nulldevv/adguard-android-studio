package p477w7;

import java.util.List;
import p080I7.KotlinType2;
import p160R6.ModuleDescriptor;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: w7.w */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C7400w extends C7379b {

    /* JADX INFO: renamed from: c */
    public final KotlinType2 f21315c;

    /* JADX INFO: renamed from: w7.w$a */
    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KotlinType2 f21316e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KotlinType2 kotlinType2) {
            super(1);
            this.f21316e = kotlinType2;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ModuleDescriptor it) {
            Intrinsics.m19859f(it, "it");
            return this.f21316e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7400w(List<? extends AbstractC7384g<?>> value, KotlinType2 type) {
        super(value, new a(type));
        Intrinsics.m19859f(value, "value");
        Intrinsics.m19859f(type, "type");
        this.f21315c = type;
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType2 m25695c() {
        return this.f21315c;
    }
}
