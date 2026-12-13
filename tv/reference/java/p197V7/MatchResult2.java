package p197V7;

import java.util.List;
import p070H6.PrimitiveRanges2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.i, reason: use source file name */
/* JADX INFO: compiled from: MatchResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\rJ\u0011\u0010\u0002\u001a\u0004\u0018\u00010\u0000H&¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"LV7/i;", "", "next", "()LV7/i;", "LH6/h;", "c", "()LH6/h;", "range", "", "getValue", "()Ljava/lang/String;", "value", "", "b", "()Ljava/util/List;", "groupValues", "LV7/i$b;", "a", "()LV7/i$b;", "destructured", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface MatchResult2 {

    /* JADX INFO: renamed from: V7.i$a */
    /* JADX INFO: compiled from: MatchResult.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static b m7007a(MatchResult2 matchResult2) {
            return new b(matchResult2);
        }
    }

    /* JADX INFO: renamed from: V7.i$b */
    /* JADX INFO: compiled from: MatchResult.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"LV7/i$b;", "", "LV7/i;", "match", "<init>", "(LV7/i;)V", "a", "LV7/i;", "()LV7/i;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final MatchResult2 match;

        public b(MatchResult2 match) {
            Intrinsics.m19859f(match, "match");
            this.match = match;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final MatchResult2 getMatch() {
            return this.match;
        }
    }

    /* JADX INFO: renamed from: a */
    b mo7004a();

    /* JADX INFO: renamed from: b */
    List<String> mo7005b();

    /* JADX INFO: renamed from: c */
    PrimitiveRanges2 mo7006c();

    String getValue();

    MatchResult2 next();
}
