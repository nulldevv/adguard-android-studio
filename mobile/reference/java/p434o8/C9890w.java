package p434o8;

import java.util.List;
import p009A8.KotlinType2;
import p098J7.ModuleDescriptor;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o8.w */
/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C9890w extends C9869b {

    /* JADX INFO: renamed from: c */
    public final KotlinType2 f38867c;

    /* JADX INFO: renamed from: o8.w$a */
    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a extends Lambda implements Function1<ModuleDescriptor, KotlinType2> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KotlinType2 f38868e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(KotlinType2 kotlinType2) {
            super(1);
            this.f38868e = kotlinType2;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KotlinType2 invoke(ModuleDescriptor it) {
            Intrinsics3.m34267g(it, "it");
            return this.f38868e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9890w(List<? extends AbstractC9874g<?>> value, KotlinType2 type) {
        super(value, new a(type));
        Intrinsics3.m34267g(value, "value");
        Intrinsics3.m34267g(type, "type");
        this.f38867c = type;
    }

    /* JADX INFO: renamed from: c */
    public final KotlinType2 m36838c() {
        return this.f38867c;
    }
}
