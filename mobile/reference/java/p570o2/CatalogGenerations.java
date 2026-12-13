package p570o2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.j, reason: use source file name */
/* JADX INFO: compiled from: CatalogGenerations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m34209d2 = {"Lo2/j;", "", "<init>", "()V", "Lo2/A0;", Action.KEY_ATTRIBUTE, "Le7/E;", "b", "(Lo2/A0;)V", "", DateTokenConverter.CONVERTER_KEY, "(Lo2/A0;)J", "Ljava/util/concurrent/ConcurrentHashMap;", "a", "Ljava/util/concurrent/ConcurrentHashMap;", "generations", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CatalogGenerations {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConcurrentHashMap<SettingKey, Long> generations = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: o2.j$a */
    /* JADX INFO: compiled from: CatalogGenerations.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function2<Long, Long, Long> {

        /* JADX INFO: renamed from: e */
        public static final a f38399e = new a();

        public a() {
            super(2, Long.TYPE, "plus", "plus(J)J", 0);
        }

        /* JADX INFO: renamed from: b */
        public final Long m35987b(long j10, long j11) {
            return Long.valueOf(j10 + j11);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Long mo40893invoke(Long l10, Long l11) {
            return m35987b(l10.longValue(), l11.longValue());
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Long m35984c(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics3.m34267g(tmp0, "$tmp0");
        return (Long) tmp0.mo40893invoke(obj, obj2);
    }

    /* JADX INFO: renamed from: b */
    public final void m35985b(SettingKey key) {
        Intrinsics3.m34267g(key, "key");
        ConcurrentHashMap<SettingKey, Long> concurrentHashMap = this.generations;
        final a aVar = a.f38399e;
        concurrentHashMap.merge(key, 1L, new BiFunction() { // from class: o2.i
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return CatalogGenerations.m35984c(aVar, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final long m35986d(SettingKey key) {
        Intrinsics3.m34267g(key, "key");
        Long l10 = this.generations.get(key);
        if (l10 == null) {
            return 0L;
        }
        return l10.longValue();
    }
}
