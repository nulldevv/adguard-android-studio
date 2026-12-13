package androidx.core.util;

import android.util.LruCache;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.net.SyslogConstants;
import p323e7.Unit;
import p488t7.InterfaceC10192p;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.core.util.LruCacheKt, reason: use source file name */
/* JADX INFO: compiled from: LruCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0096\u0001\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u001a\b\u0006\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00030\u00052\u0016\b\u0006\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00072(\b\u0006\u0010\f\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0004\u0012\u00020\u000b0\tH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"", "K", "V", "", "maxSize", "Lkotlin/Function2;", "sizeOf", "Lkotlin/Function1;", "create", "Lkotlin/Function4;", "", "Le7/E;", "onEntryRemoved", "Landroid/util/LruCache;", "lruCache", "(ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lt7/p;)Landroid/util/LruCache;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class LruCache3 {

    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$1 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u0006\u001a\u0002H\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"<anonymous>", "", "K", "", "V", "<anonymous parameter 0>", "<anonymous parameter 1>", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C32361 extends Lambda implements Function2 {
        public static final C32361 INSTANCE = new C32361();

        public C32361() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public final Integer mo40893invoke(Object obj, Object obj2) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$2 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"<anonymous>", "V", "K", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = SyslogConstants.LOG_LOCAL6)
    public static final class C32372 extends Lambda implements Function1 {
        public static final C32372 INSTANCE = new C32372();

        public C32372() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$3 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u000b\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"", "K", "V", "", "<anonymous parameter 0>", "<anonymous parameter 1>", "<anonymous parameter 2>", "<anonymous parameter 3>", "Le7/E;", "invoke", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class C32383 extends Lambda implements InterfaceC10192p {
        public static final C32383 INSTANCE = new C32383();

        public C32383() {
            super(4);
        }

        public final void invoke(boolean z9, Object obj, Object obj2, Object obj3) {
        }

        @Override // p488t7.InterfaceC10192p
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke(((Boolean) obj).booleanValue(), obj2, obj3, obj4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.core.util.LruCacheKt$lruCache$4 */
    /* JADX INFO: compiled from: LruCache.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0001H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u00012\b\u0010\f\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"androidx/core/util/LruCacheKt$lruCache$4", "Landroid/util/LruCache;", Action.KEY_ATTRIBUTE, "value", "", "sizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "create", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "evicted", "oldValue", "newValue", "Le7/E;", "entryRemoved", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 8, 0})
    public static final class C32394<K, V> extends LruCache<K, V> {
        final /* synthetic */ Function1<K, V> $create;
        final /* synthetic */ InterfaceC10192p<Boolean, K, V, V, Unit> $onEntryRemoved;
        final /* synthetic */ Function2<K, V, Integer> $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C32394(int i10, Function2<? super K, ? super V, Integer> function2, Function1<? super K, ? extends V> function1, InterfaceC10192p<? super Boolean, ? super K, ? super V, ? super V, Unit> interfaceC10192p) {
            super(i10);
            this.$sizeOf = function2;
            this.$create = function1;
            this.$onEntryRemoved = interfaceC10192p;
        }

        @Override // android.util.LruCache
        public V create(K key) {
            return this.$create.invoke(key);
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean evicted, K key, V oldValue, V newValue) {
            this.$onEntryRemoved.invoke(Boolean.valueOf(evicted), key, oldValue, newValue);
        }

        @Override // android.util.LruCache
        public int sizeOf(K key, V value) {
            return this.$sizeOf.mo40893invoke(key, value).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i10, Function2<? super K, ? super V, Integer> function2, Function1<? super K, ? extends V> function1, InterfaceC10192p<? super Boolean, ? super K, ? super V, ? super V, Unit> interfaceC10192p) {
        return new C32394(i10, function2, function1, interfaceC10192p);
    }

    public static /* synthetic */ LruCache lruCache$default(int i10, Function2 function2, Function1 function1, InterfaceC10192p interfaceC10192p, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function2 = C32361.INSTANCE;
        }
        if ((i11 & 4) != 0) {
            function1 = C32372.INSTANCE;
        }
        if ((i11 & 8) != 0) {
            interfaceC10192p = C32383.INSTANCE;
        }
        return new C32394(i10, function2, function1, interfaceC10192p);
    }
}
