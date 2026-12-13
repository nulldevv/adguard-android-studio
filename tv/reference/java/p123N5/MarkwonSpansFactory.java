package p123N5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p378m8.Node2;

/* JADX INFO: renamed from: N5.j, reason: use source file name */
/* JADX INFO: compiled from: MarkwonSpansFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public interface MarkwonSpansFactory {

    /* JADX INFO: renamed from: N5.j$a */
    /* JADX INFO: compiled from: MarkwonSpansFactory.java */
    public interface a {
        @NonNull
        /* JADX INFO: renamed from: a */
        <N extends Node2> a mo4600a(@NonNull Class<N> cls, @Nullable SpanFactory2 spanFactory2);

        @NonNull
        MarkwonSpansFactory build();
    }

    @Nullable
    <N extends Node2> SpanFactory2 get(@NonNull Class<N> cls);
}
