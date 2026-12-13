package p139N8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p552z7.PrimitiveRanges2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N8.i, reason: use source file name */
/* JADX INFO: compiled from: MatchResult.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\u0011\u0010\u0002\u001a\u0004\u0018\u00010\u0000H&¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"LN8/i;", "", "next", "()LN8/i;", "Lz7/h;", DateTokenConverter.CONVERTER_KEY, "()Lz7/h;", "range", "", "getValue", "()Ljava/lang/String;", "value", "LN8/h;", "c", "()LN8/h;", "groups", "", "b", "()Ljava/util/List;", "groupValues", "LN8/i$b;", "a", "()LN8/i$b;", "destructured", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface MatchResult2 {

    /* JADX INFO: renamed from: N8.i$a */
    /* JADX INFO: compiled from: MatchResult.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static b m8858a(MatchResult2 matchResult2) {
            return new b(matchResult2);
        }
    }

    /* JADX INFO: renamed from: N8.i$b */
    /* JADX INFO: compiled from: MatchResult.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LN8/i$b;", "", "LN8/i;", "match", "<init>", "(LN8/i;)V", "a", "LN8/i;", "()LN8/i;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final MatchResult2 match;

        public b(MatchResult2 match) {
            Intrinsics3.m34267g(match, "match");
            this.match = match;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final MatchResult2 getMatch() {
            return this.match;
        }
    }

    /* JADX INFO: renamed from: a */
    b mo8854a();

    /* JADX INFO: renamed from: b */
    List<String> mo8855b();

    /* JADX INFO: renamed from: c */
    MatchResult mo8856c();

    /* JADX INFO: renamed from: d */
    PrimitiveRanges2 mo8857d();

    String getValue();

    MatchResult2 next();
}
