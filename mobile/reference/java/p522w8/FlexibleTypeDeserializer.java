package p522w8;

import p009A8.KotlinType2;
import p009A8.KotlinType4;
import p313d8.C7973q;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.s, reason: use source file name */
/* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface FlexibleTypeDeserializer {

    /* JADX INFO: renamed from: w8.s$a */
    /* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
    public static final class a implements FlexibleTypeDeserializer {

        /* JADX INFO: renamed from: a */
        public static final a f41643a = new a();

        @Override // p522w8.FlexibleTypeDeserializer
        /* JADX INFO: renamed from: a */
        public KotlinType2 mo15817a(C7973q proto, String flexibleId, KotlinType4 lowerBound, KotlinType4 upperBound) {
            Intrinsics3.m34267g(proto, "proto");
            Intrinsics3.m34267g(flexibleId, "flexibleId");
            Intrinsics3.m34267g(lowerBound, "lowerBound");
            Intrinsics3.m34267g(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    /* JADX INFO: renamed from: a */
    KotlinType2 mo15817a(C7973q c7973q, String str, KotlinType4 kotlinType4, KotlinType4 kotlinType5);
}
