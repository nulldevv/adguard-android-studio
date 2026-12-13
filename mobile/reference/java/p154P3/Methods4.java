package p154P3;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P3.f, reason: use source file name */
/* JADX INFO: compiled from: Methods.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0013\b\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, m34209d2 = {"LP3/f;", "", "LP3/f$a;", "cause", "<init>", "(Ljava/lang/String;ILP3/f$a;)V", JsonPOJOBuilder.DEFAULT_WITH_PREFIX, "(LP3/f$a;)LP3/f;", "LP3/f$a;", "getCause", "()LP3/f$a;", "setCause", "(LP3/f$a;)V", "a", "InProgress", "Done", "Canceled", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum Methods4 {
    InProgress(null, 1, null),
    Done(null, 1, null),
    Canceled(null, 1, null);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    private a cause;

    /* JADX INFO: renamed from: P3.f$a */
    /* JADX INFO: compiled from: Methods.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m34209d2 = {"LP3/f$a;", "", "<init>", "(Ljava/lang/String;I)V", "NoCause", "NoOpenConnection", "ByUser", "ByException", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        NoCause,
        NoOpenConnection,
        ByUser,
        ByException;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    Methods4(a aVar) {
        this.cause = aVar;
    }

    public static EnumEntries<Methods4> getEntries() {
        return $ENTRIES;
    }

    public final a getCause() {
        return this.cause;
    }

    public final void setCause(a aVar) {
        Intrinsics3.m34267g(aVar, "<set-?>");
        this.cause = aVar;
    }

    public final Methods4 with(a cause) {
        Intrinsics3.m34267g(cause, "cause");
        this.cause = cause;
        return this;
    }

    /* synthetic */ Methods4(a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? a.NoCause : aVar);
    }
}
