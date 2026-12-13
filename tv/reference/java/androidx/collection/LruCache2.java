package androidx.collection;

import ch.qos.logback.core.joran.action.Action;
import p016B6.InterfaceC0122p;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.collection.LruCacheKt, reason: use source file name */
/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0096\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u001a\b\u0006\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00052\u0016\b\u0006\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00072(\b\u0006\u0010\f\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\u000b0\tH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"", "K", "V", "", "maxSize", "Lkotlin/Function2;", "sizeOf", "Lkotlin/Function1;", "create", "Lkotlin/Function4;", "", "Lm6/E;", "onEntryRemoved", "Landroidx/collection/LruCache;", "lruCache", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;LB6/p;)Landroidx/collection/LruCache;", "collection-ktx"}, m19803k = 2, m19804mv = {1, 4, 0})
public final class LruCache2 {

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$1 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m19800bv = {1, 0, 3}, m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u0006\u001a\u0002H\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"<anonymous>", "", "K", "", "V", "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, m19803k = 3, m19804mv = {1, 1, 13})
    public static final class C23261 extends Lambda implements Function2 {
        public static final C23261 INSTANCE = new C23261();

        public C23261() {
            super(2);
        }

        public final int invoke(Object obj, Object obj2) {
            Intrinsics.m19860g(obj, "<anonymous parameter 0>");
            Intrinsics.m19860g(obj2, "<anonymous parameter 1>");
            return 1;
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object mo26418invoke(Object obj, Object obj2) {
            return Integer.valueOf(invoke(obj, obj2));
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$2 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m19800bv = {1, 0, 3}, m19801d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"<anonymous>", "V", "K", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 1, 13})
    public static final class C23272 extends Lambda implements Function1 {
        public static final C23272 INSTANCE = new C23272();

        public C23272() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final Object invoke(Object it) {
            Intrinsics.m19860g(it, "it");
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$3 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001H\n¢\u0006\u0004\b\t\u0010\n"}, m19802d2 = {"", "K", "V", "", "<anonymous parameter 0>", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "Lm6/E;", "invoke", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 4, 0})
    public static final class C23283 extends Lambda implements InterfaceC0122p {
        public static final C23283 INSTANCE = new C23283();

        public C23283() {
            super(4);
        }

        @Override // p016B6.InterfaceC0122p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke(((Boolean) obj).booleanValue(), obj2, obj3, obj4);
            return Unit.f18551a;
        }

        public final void invoke(boolean z9, Object obj, Object obj2, Object obj3) {
            Intrinsics.m19860g(obj, "<anonymous parameter 1>");
            Intrinsics.m19860g(obj2, "<anonymous parameter 2>");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$4 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m19801d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\f\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"androidx/collection/LruCacheKt$lruCache$4", "Landroidx/collection/LruCache;", Action.KEY_ATTRIBUTE, "value", "", "sizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "create", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "evicted", "oldValue", "newValue", "Lm6/E;", "entryRemoved", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "collection-ktx"}, m19803k = 1, m19804mv = {1, 4, 0})
    public static final class C23294<K, V> extends LruCache<K, V> {
        final /* synthetic */ Function1 $create;
        final /* synthetic */ int $maxSize;
        final /* synthetic */ InterfaceC0122p $onEntryRemoved;
        final /* synthetic */ Function2 $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23294(Function2 function2, Function1 function1, InterfaceC0122p interfaceC0122p, int i9, int i10) {
            super(i10);
            this.$sizeOf = function2;
            this.$create = function1;
            this.$onEntryRemoved = interfaceC0122p;
            this.$maxSize = i9;
        }

        @Override // androidx.collection.LruCache
        public V create(K key) {
            Intrinsics.m19860g(key, "key");
            return (V) this.$create.invoke(key);
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean evicted, K key, V oldValue, V newValue) {
            Intrinsics.m19860g(key, "key");
            Intrinsics.m19860g(oldValue, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(evicted), key, oldValue, newValue);
        }

        @Override // androidx.collection.LruCache
        public int sizeOf(K key, V value) {
            Intrinsics.m19860g(key, "key");
            Intrinsics.m19860g(value, "value");
            return ((Number) this.$sizeOf.mo26418invoke(key, value)).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i9, Function2<? super K, ? super V, Integer> sizeOf, Function1<? super K, ? extends V> create, InterfaceC0122p<? super Boolean, ? super K, ? super V, ? super V, Unit> onEntryRemoved) {
        Intrinsics.m19860g(sizeOf, "sizeOf");
        Intrinsics.m19860g(create, "create");
        Intrinsics.m19860g(onEntryRemoved, "onEntryRemoved");
        return new C23294(sizeOf, create, onEntryRemoved, i9, i9);
    }

    public static /* synthetic */ LruCache lruCache$default(int i9, Function2 function2, Function1 function1, InterfaceC0122p interfaceC0122p, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function2 = C23261.INSTANCE;
        }
        Function2 sizeOf = function2;
        if ((i10 & 4) != 0) {
            function1 = C23272.INSTANCE;
        }
        Function1 create = function1;
        if ((i10 & 8) != 0) {
            interfaceC0122p = C23283.INSTANCE;
        }
        InterfaceC0122p onEntryRemoved = interfaceC0122p;
        Intrinsics.m19860g(sizeOf, "sizeOf");
        Intrinsics.m19860g(create, "create");
        Intrinsics.m19860g(onEntryRemoved, "onEntryRemoved");
        return new C23294(sizeOf, create, onEntryRemoved, i9, i9);
    }
}
