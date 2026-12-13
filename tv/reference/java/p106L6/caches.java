package p106L6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p079I6.KAnnotatedElement;
import p079I6.KDeclarationContainer;
import p079I6.KType;
import p079I6.KTypeProjection;
import p088J6.KClassifiers;
import p376m6.Tuples;
import p386n6.Collections5;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.c, reason: use source file name */
/* JADX INFO: compiled from: caches.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\"*\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010\u00000\u00000\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f\"\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\f\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\f\"<\u0010\u001c\u001a*\u0012&\u0012$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00190\u0016j\u0002`\u001a\u0012\u0004\u0012\u00020\u00100\u00150\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\f*0\b\u0002\u0010\u001d\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00190\u00162\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00190\u0016¨\u0006\u001e"}, m19802d2 = {"", "T", "Ljava/lang/Class;", "jClass", "LL6/k;", "a", "(Ljava/lang/Class;)LL6/k;", "LI6/e;", "b", "(Ljava/lang/Class;)LI6/e;", "LL6/a;", "kotlin.jvm.PlatformType", "LL6/a;", "K_CLASS_CACHE", "LL6/t;", "K_PACKAGE_CACHE", "LI6/n;", "c", "CACHE_FOR_BASE_CLASSIFIERS", DateTokenConverter.CONVERTER_KEY, "CACHE_FOR_NULLABLE_BASE_CLASSIFIERS", "Ljava/util/concurrent/ConcurrentHashMap;", "Lm6/n;", "", "LI6/p;", "", "Lkotlin/reflect/jvm/internal/Key;", "e", "CACHE_FOR_GENERIC_CLASSIFIERS", "Key", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class caches {

    /* JADX INFO: renamed from: a */
    public static final CacheByClass<KClassImpl<? extends Object>> f3082a = CacheByClass2.m3787a(d.f3090e);

    /* JADX INFO: renamed from: b */
    public static final CacheByClass<KPackageImpl> f3083b = CacheByClass2.m3787a(e.f3091e);

    /* JADX INFO: renamed from: c */
    public static final CacheByClass<KType> f3084c = CacheByClass2.m3787a(a.f3087e);

    /* JADX INFO: renamed from: d */
    public static final CacheByClass<KType> f3085d = CacheByClass2.m3787a(c.f3089e);

    /* JADX INFO: renamed from: e */
    public static final CacheByClass<ConcurrentHashMap<Tuples<List<KTypeProjection>, Boolean>, KType>> f3086e = CacheByClass2.m3787a(b.f3088e);

    /* JADX INFO: renamed from: L6.c$a */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ljava/lang/Class;", "it", "LI6/n;", "a", "(Ljava/lang/Class;)LI6/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Class<?>, KType> {

        /* JADX INFO: renamed from: e */
        public static final a f3087e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KType invoke(Class<?> it) {
            Intrinsics.m19859f(it, "it");
            return KClassifiers.m2960b(caches.m3788a(it), Collections5.m22325m(), false, Collections5.m22325m());
        }
    }

    /* JADX INFO: renamed from: L6.c$b */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\t\u0010\n"}, m19802d2 = {"Ljava/lang/Class;", "it", "Ljava/util/concurrent/ConcurrentHashMap;", "Lm6/n;", "", "LI6/p;", "", "Lkotlin/reflect/jvm/internal/Key;", "LI6/n;", "a", "(Ljava/lang/Class;)Ljava/util/concurrent/ConcurrentHashMap;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Class<?>, ConcurrentHashMap<Tuples<? extends List<? extends KTypeProjection>, ? extends Boolean>, KType>> {

        /* JADX INFO: renamed from: e */
        public static final b f3088e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConcurrentHashMap<Tuples<List<KTypeProjection>, Boolean>, KType> invoke(Class<?> it) {
            Intrinsics.m19859f(it, "it");
            return new ConcurrentHashMap<>();
        }
    }

    /* JADX INFO: renamed from: L6.c$c */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ljava/lang/Class;", "it", "LI6/n;", "a", "(Ljava/lang/Class;)LI6/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Class<?>, KType> {

        /* JADX INFO: renamed from: e */
        public static final c f3089e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KType invoke(Class<?> it) {
            Intrinsics.m19859f(it, "it");
            return KClassifiers.m2960b(caches.m3788a(it), Collections5.m22325m(), true, Collections5.m22325m());
        }
    }

    /* JADX INFO: renamed from: L6.c$d */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001a\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"Ljava/lang/Class;", "it", "LL6/k;", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Class;)LL6/k;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Class<?>, KClassImpl<? extends Object>> {

        /* JADX INFO: renamed from: e */
        public static final d f3090e = new d();

        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KClassImpl<? extends Object> invoke(Class<?> it) {
            Intrinsics.m19859f(it, "it");
            return new KClassImpl<>(it);
        }
    }

    /* JADX INFO: renamed from: L6.c$e */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ljava/lang/Class;", "it", "LL6/t;", "a", "(Ljava/lang/Class;)LL6/t;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Class<?>, KPackageImpl> {

        /* JADX INFO: renamed from: e */
        public static final e f3091e = new e();

        public e() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KPackageImpl invoke(Class<?> it) {
            Intrinsics.m19859f(it, "it");
            return new KPackageImpl(it);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> KClassImpl<T> m3788a(Class<T> jClass) {
        Intrinsics.m19859f(jClass, "jClass");
        KAnnotatedElement kAnnotatedElementMo3786a = f3082a.mo3786a(jClass);
        Intrinsics.m19857d(kAnnotatedElementMo3786a, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (KClassImpl) kAnnotatedElementMo3786a;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> KDeclarationContainer m3789b(Class<T> jClass) {
        Intrinsics.m19859f(jClass, "jClass");
        return f3083b.mo3786a(jClass);
    }
}
