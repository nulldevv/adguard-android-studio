package p123N5;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p378m8.Node2;

/* JADX INFO: renamed from: N5.k, reason: use source file name */
/* JADX INFO: compiled from: MarkwonSpansFactoryImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class MarkwonSpansFactoryImpl implements MarkwonSpansFactory {

    /* JADX INFO: renamed from: a */
    public final Map<Class<? extends Node2>, SpanFactory2> f3860a;

    /* JADX INFO: renamed from: N5.k$a */
    /* JADX INFO: compiled from: MarkwonSpansFactoryImpl.java */
    public static class a implements MarkwonSpansFactory.a {

        /* JADX INFO: renamed from: a */
        public final Map<Class<? extends Node2>, SpanFactory2> f3861a = new HashMap(3);

        @Override // p123N5.MarkwonSpansFactory.a
        @NonNull
        /* JADX INFO: renamed from: a */
        public <N extends Node2> MarkwonSpansFactory.a mo4600a(@NonNull Class<N> cls, @Nullable SpanFactory2 spanFactory2) {
            if (spanFactory2 == null) {
                this.f3861a.remove(cls);
            } else {
                this.f3861a.put(cls, spanFactory2);
            }
            return this;
        }

        @Override // p123N5.MarkwonSpansFactory.a
        @NonNull
        public MarkwonSpansFactory build() {
            return new MarkwonSpansFactoryImpl(Collections.unmodifiableMap(this.f3861a));
        }
    }

    public MarkwonSpansFactoryImpl(@NonNull Map<Class<? extends Node2>, SpanFactory2> map) {
        this.f3860a = map;
    }

    @Override // p123N5.MarkwonSpansFactory
    @Nullable
    public <N extends Node2> SpanFactory2 get(@NonNull Class<N> cls) {
        return this.f3860a.get(cls);
    }
}
