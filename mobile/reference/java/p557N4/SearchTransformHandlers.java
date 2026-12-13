package p557N4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p374j3.CacheExpire;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: N4.V, reason: use source file name */
/* JADX INFO: compiled from: SearchTransformHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\t\u001a\u00020\b2&\u0010\u0007\u001a\"\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00050\u0004¢\u0006\u0004\b\t\u0010\nRD\u0010\u0010\u001a$\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\nR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u0015\u0010\u0016R(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LN4/V;", "", "<init>", "()V", "Lkotlin/Function1;", "", "LN4/S;", "lambda", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(Lkotlin/jvm/functions/Function1;)V", "a", "Lkotlin/jvm/functions/Function1;", "c", "()Lkotlin/jvm/functions/Function1;", "setTransformLambda", "transformLambda", "Lj3/b;", "b", "Lj3/b;", "()Lj3/b;", "setCacheTime", "(Lj3/b;)V", "cacheTime", "LN4/d;", "LN4/d;", "()LN4/d;", "setResetCacheOnEvents", "(LN4/d;)V", "resetCacheOnEvents", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SearchTransformHandlers {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Function1<? super List<? extends AbstractC1350S<?>>, ? extends List<? extends AbstractC1350S<?>>> transformLambda;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public CacheExpire cacheTime = CacheExpire.c.f36034b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public Holders2<Object> resetCacheOnEvents = new Holders2<>();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CacheExpire getCacheTime() {
        return this.cacheTime;
    }

    /* JADX INFO: renamed from: b */
    public final Holders2<Object> m8676b() {
        return this.resetCacheOnEvents;
    }

    /* JADX INFO: renamed from: c */
    public final Function1<List<? extends AbstractC1350S<?>>, List<AbstractC1350S<?>>> m8677c() {
        return this.transformLambda;
    }

    /* JADX INFO: renamed from: d */
    public final void m8678d(Function1<? super List<? extends AbstractC1350S<?>>, ? extends List<? extends AbstractC1350S<?>>> lambda) {
        Intrinsics3.m34267g(lambda, "lambda");
        this.transformLambda = lambda;
    }
}
