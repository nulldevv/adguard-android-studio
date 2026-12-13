package p044E7;

import p080I7.KotlinType2;
import p080I7.KotlinType4;
import p367l7.C6543q;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.s, reason: use source file name */
/* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface FlexibleTypeDeserializer {

    /* JADX INFO: renamed from: E7.s$a */
    /* JADX INFO: compiled from: FlexibleTypeDeserializer.kt */
    public static final class a implements FlexibleTypeDeserializer {

        /* JADX INFO: renamed from: a */
        public static final a f1101a = new a();

        @Override // p044E7.FlexibleTypeDeserializer
        /* JADX INFO: renamed from: a */
        public KotlinType2 mo1334a(C6543q proto, String flexibleId, KotlinType4 lowerBound, KotlinType4 upperBound) {
            Intrinsics.m19859f(proto, "proto");
            Intrinsics.m19859f(flexibleId, "flexibleId");
            Intrinsics.m19859f(lowerBound, "lowerBound");
            Intrinsics.m19859f(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
    }

    /* JADX INFO: renamed from: a */
    KotlinType2 mo1334a(C6543q c6543q, String str, KotlinType4 kotlinType4, KotlinType4 kotlinType5);
}
