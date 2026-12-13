package p057F6;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p325e9.Node2;

/* JADX INFO: renamed from: F6.k, reason: use source file name */
/* JADX INFO: compiled from: MarkwonSpansFactoryImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class MarkwonSpansFactoryImpl implements MarkwonSpansFactory {

    /* JADX INFO: renamed from: a */
    public final Map<Class<? extends Node2>, SpanFactory2> f2120a;

    /* JADX INFO: renamed from: F6.k$a */
    /* JADX INFO: compiled from: MarkwonSpansFactoryImpl.java */
    public static class a implements MarkwonSpansFactory.a {

        /* JADX INFO: renamed from: a */
        public final Map<Class<? extends Node2>, SpanFactory2> f2121a = new HashMap(3);

        @Override // p057F6.MarkwonSpansFactory.a
        @NonNull
        /* JADX INFO: renamed from: a */
        public <N extends Node2> MarkwonSpansFactory.a mo3229a(@NonNull Class<N> cls, @Nullable SpanFactory2 spanFactory2) {
            if (spanFactory2 == null) {
                this.f2121a.remove(cls);
            } else {
                this.f2121a.put(cls, spanFactory2);
            }
            return this;
        }

        @Override // p057F6.MarkwonSpansFactory.a
        @NonNull
        public MarkwonSpansFactory build() {
            return new MarkwonSpansFactoryImpl(Collections.unmodifiableMap(this.f2121a));
        }
    }

    public MarkwonSpansFactoryImpl(@NonNull Map<Class<? extends Node2>, SpanFactory2> map) {
        this.f2120a = map;
    }

    @Override // p057F6.MarkwonSpansFactory
    @Nullable
    public <N extends Node2> SpanFactory2 get(@NonNull Class<N> cls) {
        return this.f2120a.get(cls);
    }
}
