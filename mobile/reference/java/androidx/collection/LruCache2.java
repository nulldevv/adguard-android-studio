package androidx.collection;

import ch.qos.logback.core.joran.action.Action;
import p323e7.Unit;
import p488t7.InterfaceC10192p;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.collection.LruCacheKt, reason: use source file name */
/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0096\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u001a\b\u0006\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00052\u0016\b\u0006\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00072(\b\u0006\u0010\f\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\u000b0\tH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"", "K", "V", "", "maxSize", "Lkotlin/Function2;", "sizeOf", "Lkotlin/Function1;", "create", "Lkotlin/Function4;", "", "Le7/E;", "onEntryRemoved", "Landroidx/collection/LruCache;", "lruCache", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lt7/p;)Landroidx/collection/LruCache;", "collection-ktx"}, m34210k = 2, m34211mv = {1, 4, 0})
public final class LruCache2 {

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$1 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m34207bv = {1, 0, 3}, m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u0006\u001a\u0002H\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"<anonymous>", "", "K", "", "V", "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, m34210k = 3, m34211mv = {1, 1, 13})
    public static final class C30471 extends Lambda implements Function2 {
        public static final C30471 INSTANCE = new C30471();

        public C30471() {
            super(2);
        }

        public final int invoke(Object obj, Object obj2) {
            Intrinsics3.m34268h(obj, "<anonymous parameter 0>");
            Intrinsics3.m34268h(obj2, "<anonymous parameter 1>");
            return 1;
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ Object mo40893invoke(Object obj, Object obj2) {
            return Integer.valueOf(invoke(obj, obj2));
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$2 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m34207bv = {1, 0, 3}, m34208d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"<anonymous>", "V", "K", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 1, 13})
    public static final class C30482 extends Lambda implements Function1 {
        public static final C30482 INSTANCE = new C30482();

        public C30482() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Object invoke(Object it) {
            Intrinsics3.m34268h(it, "it");
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$3 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"", "K", "V", "", "<anonymous parameter 0>", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "Le7/E;", "invoke", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 4, 0})
    public static final class C30493 extends Lambda implements InterfaceC10192p {
        public static final C30493 INSTANCE = new C30493();

        public C30493() {
            super(4);
        }

        @Override // p488t7.InterfaceC10192p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke(((Boolean) obj).booleanValue(), obj2, obj3, obj4);
            return Unit.f31232a;
        }

        public final void invoke(boolean z9, Object obj, Object obj2, Object obj3) {
            Intrinsics3.m34268h(obj, "<anonymous parameter 1>");
            Intrinsics3.m34268h(obj2, "<anonymous parameter 2>");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$4 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\f\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"androidx/collection/LruCacheKt$lruCache$4", "Landroidx/collection/LruCache;", Action.KEY_ATTRIBUTE, "value", "", "sizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "create", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "evicted", "oldValue", "newValue", "Le7/E;", "entryRemoved", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "collection-ktx"}, m34210k = 1, m34211mv = {1, 4, 0})
    public static final class C30504<K, V> extends LruCache<K, V> {
        final /* synthetic */ Function1 $create;
        final /* synthetic */ int $maxSize;
        final /* synthetic */ InterfaceC10192p $onEntryRemoved;
        final /* synthetic */ Function2 $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C30504(Function2 function2, Function1 function1, InterfaceC10192p interfaceC10192p, int i10, int i11) {
            super(i11);
            this.$sizeOf = function2;
            this.$create = function1;
            this.$onEntryRemoved = interfaceC10192p;
            this.$maxSize = i10;
        }

        @Override // androidx.collection.LruCache
        public V create(K key) {
            Intrinsics3.m34268h(key, "key");
            return (V) this.$create.invoke(key);
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean evicted, K key, V oldValue, V newValue) {
            Intrinsics3.m34268h(key, "key");
            Intrinsics3.m34268h(oldValue, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(evicted), key, oldValue, newValue);
        }

        @Override // androidx.collection.LruCache
        public int sizeOf(K key, V value) {
            Intrinsics3.m34268h(key, "key");
            Intrinsics3.m34268h(value, "value");
            return ((Number) this.$sizeOf.mo40893invoke(key, value)).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i10, Function2<? super K, ? super V, Integer> sizeOf, Function1<? super K, ? extends V> create, InterfaceC10192p<? super Boolean, ? super K, ? super V, ? super V, Unit> onEntryRemoved) {
        Intrinsics3.m34268h(sizeOf, "sizeOf");
        Intrinsics3.m34268h(create, "create");
        Intrinsics3.m34268h(onEntryRemoved, "onEntryRemoved");
        return new C30504(sizeOf, create, onEntryRemoved, i10, i10);
    }

    public static /* synthetic */ LruCache lruCache$default(int i10, Function2 function2, Function1 function1, InterfaceC10192p interfaceC10192p, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function2 = C30471.INSTANCE;
        }
        Function2 sizeOf = function2;
        if ((i11 & 4) != 0) {
            function1 = C30482.INSTANCE;
        }
        Function1 create = function1;
        if ((i11 & 8) != 0) {
            interfaceC10192p = C30493.INSTANCE;
        }
        InterfaceC10192p onEntryRemoved = interfaceC10192p;
        Intrinsics3.m34268h(sizeOf, "sizeOf");
        Intrinsics3.m34268h(create, "create");
        Intrinsics3.m34268h(onEntryRemoved, "onEntryRemoved");
        return new C30504(sizeOf, create, onEntryRemoved, i10, i10);
    }
}
