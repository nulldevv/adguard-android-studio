package p090J;

import p086I5.RootState;
import p323e7.NoWhenBranchMatchedException;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J.p, reason: use source file name */
/* JADX INFO: compiled from: RootGeneration.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m34209d2 = {"LJ/p;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Legacy", "Modern", "Unknown", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum RootGeneration {
    Legacy,
    Modern,
    Unknown;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: J.p$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RootGeneration.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LJ/p$a;", "", "<init>", "()V", "LI5/b$b;", "rootMethod", "", "magiskVersion", "LJ/p;", "a", "(LI5/b$b;I)LJ/p;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final RootGeneration m6690a(RootState.b rootMethod, int magiskVersion) {
            Intrinsics3.m34267g(rootMethod, "rootMethod");
            if (Intrinsics3.m34262b(rootMethod, RootState.b.C10932b.f5404a)) {
                return RootGeneration.Legacy;
            }
            if (Intrinsics3.m34262b(rootMethod, RootState.b.a.C10930a.f5402a)) {
                return RootGeneration.Modern;
            }
            if (!Intrinsics3.m34262b(rootMethod, RootState.b.a.C10931b.f5403a)) {
                throw new NoWhenBranchMatchedException();
            }
            if (magiskVersion >= 24) {
                return RootGeneration.Modern;
            }
            return (magiskVersion < 0 || magiskVersion >= 24) ? RootGeneration.Unknown : RootGeneration.Legacy;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static EnumEntries<RootGeneration> getEntries() {
        return $ENTRIES;
    }
}
