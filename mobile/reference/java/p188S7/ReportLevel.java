package p188S7;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: S7.G, reason: use source file name */
/* JADX INFO: compiled from: ReportLevel.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum ReportLevel {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");

    private final String description;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: S7.G$a */
    /* JADX INFO: compiled from: ReportLevel.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    ReportLevel(String str) {
        this.description = str;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean isIgnore() {
        return this == IGNORE;
    }

    public final boolean isWarning() {
        return this == WARN;
    }
}
