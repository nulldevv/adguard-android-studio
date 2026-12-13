package p098J7;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: J7.E, reason: use source file name */
/* JADX INFO: compiled from: Modality.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum Modality {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: J7.E$a */
    /* JADX INFO: compiled from: Modality.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final Modality m6862a(boolean z9, boolean z10, boolean z11) {
            if (z9) {
                return Modality.SEALED;
            }
            if (z10) {
                return Modality.ABSTRACT;
            }
            return z11 ? Modality.OPEN : Modality.FINAL;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
