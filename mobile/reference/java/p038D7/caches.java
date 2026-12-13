package p038D7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p008A7.KDeclarationContainer;
import p008A7.KType;
import p008A7.KTypeProjection;
import p018B7.KClassifiers;
import p323e7.Tuples;
import p334f7.Collections4;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.ClassBasedDeclarationContainer;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.c, reason: use source file name */
/* JADX INFO: compiled from: caches.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\"*\u0010\r\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u000b*\u0004\u0018\u00010\u00000\u00000\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f\"\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\f\"\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\f\"\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\f\"<\u0010\u001c\u001a*\u0012&\u0012$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00190\u0016j\u0002`\u001a\u0012\u0004\u0012\u00020\u00100\u00150\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\f*0\b\u0002\u0010\u001d\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00190\u00162\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00190\u0016¨\u0006\u001e"}, m34209d2 = {"", "T", "Ljava/lang/Class;", "jClass", "LD7/k;", "a", "(Ljava/lang/Class;)LD7/k;", "LA7/e;", "b", "(Ljava/lang/Class;)LA7/e;", "LD7/a;", "kotlin.jvm.PlatformType", "LD7/a;", "K_CLASS_CACHE", "LD7/t;", "K_PACKAGE_CACHE", "LA7/n;", "c", "CACHE_FOR_BASE_CLASSIFIERS", DateTokenConverter.CONVERTER_KEY, "CACHE_FOR_NULLABLE_BASE_CLASSIFIERS", "Ljava/util/concurrent/ConcurrentHashMap;", "Le7/n;", "", "LA7/p;", "", "Lkotlin/reflect/jvm/internal/Key;", "e", "CACHE_FOR_GENERIC_CLASSIFIERS", "Key", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class caches {

    /* JADX INFO: renamed from: a */
    public static final CacheByClass<KClassImpl<? extends Object>> f1194a = CacheByClass2.m1943a(d.f1202e);

    /* JADX INFO: renamed from: b */
    public static final CacheByClass<KPackageImpl> f1195b = CacheByClass2.m1943a(e.f1203e);

    /* JADX INFO: renamed from: c */
    public static final CacheByClass<KType> f1196c = CacheByClass2.m1943a(a.f1199e);

    /* JADX INFO: renamed from: d */
    public static final CacheByClass<KType> f1197d = CacheByClass2.m1943a(c.f1201e);

    /* JADX INFO: renamed from: e */
    public static final CacheByClass<ConcurrentHashMap<Tuples<List<KTypeProjection>, Boolean>, KType>> f1198e = CacheByClass2.m1943a(b.f1200e);

    /* JADX INFO: renamed from: D7.c$a */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/lang/Class;", "it", "LA7/n;", "a", "(Ljava/lang/Class;)LA7/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Class<?>, KType> {

        /* JADX INFO: renamed from: e */
        public static final a f1199e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KType invoke(Class<?> it) {
            Intrinsics3.m34267g(it, "it");
            return KClassifiers.m774b(caches.m1944a(it), Collections4.m28624m(), false, Collections4.m28624m());
        }
    }

    /* JADX INFO: renamed from: D7.c$b */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\t\u001a$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u0003j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"Ljava/lang/Class;", "it", "Ljava/util/concurrent/ConcurrentHashMap;", "Le7/n;", "", "LA7/p;", "", "Lkotlin/reflect/jvm/internal/Key;", "LA7/n;", "a", "(Ljava/lang/Class;)Ljava/util/concurrent/ConcurrentHashMap;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Class<?>, ConcurrentHashMap<Tuples<? extends List<? extends KTypeProjection>, ? extends Boolean>, KType>> {

        /* JADX INFO: renamed from: e */
        public static final b f1200e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ConcurrentHashMap<Tuples<List<KTypeProjection>, Boolean>, KType> invoke(Class<?> it) {
            Intrinsics3.m34267g(it, "it");
            return new ConcurrentHashMap<>();
        }
    }

    /* JADX INFO: renamed from: D7.c$c */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/lang/Class;", "it", "LA7/n;", "a", "(Ljava/lang/Class;)LA7/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Class<?>, KType> {

        /* JADX INFO: renamed from: e */
        public static final c f1201e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KType invoke(Class<?> it) {
            Intrinsics3.m34267g(it, "it");
            return KClassifiers.m774b(caches.m1944a(it), Collections4.m28624m(), true, Collections4.m28624m());
        }
    }

    /* JADX INFO: renamed from: D7.c$d */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0005\u001a\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Ljava/lang/Class;", "it", "LD7/k;", "", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Class;)LD7/k;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Class<?>, KClassImpl<? extends Object>> {

        /* JADX INFO: renamed from: e */
        public static final d f1202e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KClassImpl<? extends Object> invoke(Class<?> it) {
            Intrinsics3.m34267g(it, "it");
            return new KClassImpl<>(it);
        }
    }

    /* JADX INFO: renamed from: D7.c$e */
    /* JADX INFO: compiled from: caches.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/lang/Class;", "it", "LD7/t;", "a", "(Ljava/lang/Class;)LD7/t;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Class<?>, KPackageImpl> {

        /* JADX INFO: renamed from: e */
        public static final e f1203e = new e();

        public e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KPackageImpl invoke(Class<?> it) {
            Intrinsics3.m34267g(it, "it");
            return new KPackageImpl(it);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> KClassImpl<T> m1944a(Class<T> jClass) {
        Intrinsics3.m34267g(jClass, "jClass");
        ClassBasedDeclarationContainer classBasedDeclarationContainerMo1942a = f1194a.mo1942a(jClass);
        Intrinsics3.m34265e(classBasedDeclarationContainerMo1942a, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (KClassImpl) classBasedDeclarationContainerMo1942a;
    }

    /* JADX INFO: renamed from: b */
    public static final <T> KDeclarationContainer m1945b(Class<T> jClass) {
        Intrinsics3.m34267g(jClass, "jClass");
        return f1195b.mo1942a(jClass);
    }
}
