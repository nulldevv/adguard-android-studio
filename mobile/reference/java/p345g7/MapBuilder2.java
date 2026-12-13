package p345g7;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p334f7.AbstractList;
import p334f7.PrimitiveIterators;
import p334f7._ArraysJvm;
import p499u7.KMarkers;
import p499u7.KMarkers5;
import p552z7.PrimitiveRanges2;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g7.d, reason: use source file name */
/* JADX INFO: compiled from: MapBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010'\n\u0002\b\n\b\u0000\u0018\u0000 _*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u00060\u0004j\u0002`\u0005:\u000b\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001a\u0089\u0001BG\b\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0013J\u0017\u0010&\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u001bJ\u0017\u0010'\u001a\u00020\f2\u0006\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0004\b'\u0010\"J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00028\u0001H\u0002¢\u0006\u0004\b)\u0010\"J\u0017\u0010+\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u0013J\u0017\u0010-\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u0013J\u001f\u00100\u001a\u00020\u00192\u000e\u0010/\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030.H\u0002¢\u0006\u0004\b0\u00101J#\u00104\u001a\u00020\u00192\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000102H\u0002¢\u0006\u0004\b4\u00105J)\u00108\u001a\u00020\u00192\u0018\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010206H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0019H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00192\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00192\u0006\u0010(\u001a\u00028\u0001H\u0016¢\u0006\u0004\b@\u0010?J\u001a\u0010A\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bA\u0010BJ!\u0010C\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u00002\u0006\u0010(\u001a\u00028\u0001H\u0016¢\u0006\u0004\bC\u0010DJ%\u0010E\u001a\u00020\u00142\u0014\u00107\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010.H\u0016¢\u0006\u0004\bE\u0010FJ\u0019\u0010G\u001a\u0004\u0018\u00018\u00012\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\bG\u0010BJ\u000f\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bH\u0010\u0011J\u001a\u0010J\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u00010IH\u0096\u0002¢\u0006\u0004\bJ\u0010?J\u000f\u0010K\u001a\u00020\fH\u0016¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0014H\u0000¢\u0006\u0004\bP\u0010\u0011J\u0017\u0010Q\u001a\u00020\f2\u0006\u0010 \u001a\u00028\u0000H\u0000¢\u0006\u0004\bQ\u0010\"J\u0017\u0010R\u001a\u00020\f2\u0006\u0010 \u001a\u00028\u0000H\u0000¢\u0006\u0004\bR\u0010\"J#\u0010S\u001a\u00020\u00192\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000102H\u0000¢\u0006\u0004\bS\u00105J\u001b\u0010T\u001a\u00020\u00192\n\u0010P\u001a\u0006\u0012\u0002\b\u000306H\u0000¢\u0006\u0004\bT\u00109J#\u0010U\u001a\u00020\u00192\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u000102H\u0000¢\u0006\u0004\bU\u00105J\u0017\u0010W\u001a\u00020\u00192\u0006\u0010V\u001a\u00028\u0001H\u0000¢\u0006\u0004\bW\u0010?J\u001b\u0010Y\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010XH\u0000¢\u0006\u0004\bY\u0010ZJ\u001b\u0010\\\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010[H\u0000¢\u0006\u0004\b\\\u0010]J\u001b\u0010_\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010^H\u0000¢\u0006\u0004\b_\u0010`R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010cR\u0016\u0010\u000b\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010cR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010\u0015R\u0016\u0010d\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0016\u0010e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010\u0015R$\u0010h\u001a\u00020\f2\u0006\u0010f\u001a\u00020\f8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bS\u0010\u0015\u001a\u0004\bg\u0010LR\u001e\u0010k\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010jR\u001e\u0010n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010mR$\u0010r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR$\u0010u\u001a\u00020\u00192\u0006\u0010f\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0017\u0010s\u001a\u0004\bt\u0010=R\u0014\u0010w\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bv\u0010LR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00028\u00000x8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00028\u00010|8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R)\u0010\u0082\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0080\u00010x8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010zR\u0016\u0010\u0084\u0001\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010L¨\u0006\u008a\u0001"}, m34209d2 = {"Lg7/d;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "", "keysArray", "valuesArray", "", "presenceArray", "hashArray", "", "maxProbeDistance", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "Le7/E;", "I", "n", "t", "extraCapacity", "", "Q", "(I)Z", "minCapacity", "r", "k", "()[Ljava/lang/Object;", Action.KEY_ATTRIBUTE, "D", "(Ljava/lang/Object;)I", "newHashSize", "J", IntegerTokenConverter.CONVERTER_KEY, "H", "v", "value", "w", "index", "O", "removedHash", "M", "", "other", "q", "(Ljava/util/Map;)Z", "", "entry", "G", "(Ljava/util/Map$Entry;)Z", "", "from", "F", "(Ljava/util/Collection;)Z", "l", "()Ljava/util/Map;", "isEmpty", "()Z", "containsKey", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "(Ljava/util/Map;)V", "remove", "clear", "", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "m", "j", "N", "p", "o", "L", "element", "P", "Lg7/d$e;", "E", "()Lg7/d$e;", "Lg7/d$f;", "R", "()Lg7/d$f;", "Lg7/d$b;", "u", "()Lg7/d$b;", "e", "[Ljava/lang/Object;", "[I", "hashShift", "modCount", "<set-?>", "B", "size", "Lg7/f;", "Lg7/f;", "keysView", "Lg7/g;", "Lg7/g;", "valuesView", "Lg7/e;", "s", "Lg7/e;", "entriesView", "Z", "isReadOnly$kotlin_stdlib", "isReadOnly", "z", "hashSize", "", "A", "()Ljava/util/Set;", "keys", "", "C", "()Ljava/util/Collection;", "values", "", "y", "entries", "x", "capacity", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "f", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MapBuilder2<K, V> implements Map<K, V>, Serializable, KMarkers5 {

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v */
    public static final MapBuilder2 f32406v;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public K[] keysArray;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public V[] valuesArray;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int[] presenceArray;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int[] hashArray;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int maxProbeDistance;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int length;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int hashShift;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int modCount;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public MapBuilder4<K> keysView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public MapBuilder5<V> valuesView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public MapBuilder3<K, V> entriesView;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean isReadOnly;

    /* JADX INFO: renamed from: g7.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\n\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007R&\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, m34209d2 = {"Lg7/d$a;", "", "<init>", "()V", "", "capacity", "c", "(I)I", "hashSize", DateTokenConverter.CONVERTER_KEY, "Lg7/d;", "", "Empty", "Lg7/d;", "e", "()Lg7/d;", "INITIAL_CAPACITY", "I", "INITIAL_MAX_PROBE_DISTANCE", "MAGIC", "TOMBSTONE", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: c */
        public final int m29174c(int capacity) {
            return Integer.highestOneBit(_Ranges.m40819c(capacity, 1) * 3);
        }

        /* JADX INFO: renamed from: d */
        public final int m29175d(int hashSize) {
            return Integer.numberOfLeadingZeros(hashSize) + 1;
        }

        /* JADX INFO: renamed from: e */
        public final MapBuilder2 m29176e() {
            return MapBuilder2.f32406v;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: g7.d$b */
    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00032\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00050\u0004B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0014\u001a\u00020\u00132\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lg7/d$b;", "K", "V", "Lg7/d$d;", "", "", "Lg7/d;", "map", "<init>", "(Lg7/d;)V", "Lg7/d$c;", IntegerTokenConverter.CONVERTER_KEY, "()Lg7/d$c;", "", "k", "()I", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "sb", "Le7/E;", "j", "(Ljava/lang/StringBuilder;)V", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b<K, V> extends d<K, V> implements Iterator<Map.Entry<K, V>>, KMarkers {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MapBuilder2<K, V> map) {
            super(map);
            Intrinsics3.m34267g(map, "map");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public c<K, V> next() {
            m29180a();
            if (getIndex() >= m29183d().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m29185g(index + 1);
            m29186h(index);
            c<K, V> cVar = new c<>(m29183d(), getLastIndex());
            m29184e();
            return cVar;
        }

        /* JADX INFO: renamed from: j */
        public final void m29178j(StringBuilder sb) {
            Intrinsics3.m34267g(sb, "sb");
            if (getIndex() >= m29183d().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m29185g(index + 1);
            m29186h(index);
            Object obj = m29183d().keysArray[getLastIndex()];
            if (obj == m29183d()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = m29183d().valuesArray;
            Intrinsics3.m34264d(objArr);
            Object obj2 = objArr[getLastIndex()];
            if (obj2 == m29183d()) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            m29184e();
        }

        /* JADX INFO: renamed from: k */
        public final int m29179k() {
            if (getIndex() >= m29183d().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m29185g(index + 1);
            m29186h(index);
            Object obj = m29183d().keysArray[getLastIndex()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = m29183d().valuesArray;
            Intrinsics3.m34264d(objArr);
            Object obj2 = objArr[getLastIndex()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            m29184e();
            return iHashCode2;
        }
    }

    /* JADX INFO: renamed from: g7.d$c */
    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00028\u00032\u0006\u0010\n\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00028\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001c¨\u0006 "}, m34209d2 = {"Lg7/d$c;", "K", "V", "", "Lg7/d;", "map", "", "index", "<init>", "(Lg7/d;I)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "e", "Lg7/d;", IntegerTokenConverter.CONVERTER_KEY, "I", "getKey", "()Ljava/lang/Object;", Action.KEY_ATTRIBUTE, "getValue", "value", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c<K, V> implements Map.Entry<K, V>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final MapBuilder2<K, V> map;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int index;

        public c(MapBuilder2<K, V> map, int i10) {
            Intrinsics3.m34267g(map, "map");
            this.map = map;
            this.index = i10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object other) {
            if (other instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) other;
                if (Intrinsics3.m34262b(entry.getKey(), getKey()) && Intrinsics3.m34262b(entry.getValue(), getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return (K) this.map.keysArray[this.index];
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            Object[] objArr = this.map.valuesArray;
            Intrinsics3.m34264d(objArr);
            return (V) objArr[this.index];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            V value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V newValue) {
            this.map.m29161m();
            Object[] objArrM29159k = this.map.m29159k();
            int i10 = this.index;
            V v10 = (V) objArrM29159k[i10];
            objArrM29159k[i10] = newValue;
            return v10;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getKey());
            sb.append('=');
            sb.append(getValue());
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: g7.d$d */
    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\nR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001e\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u0016\u0010 \u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0015¨\u0006!"}, m34209d2 = {"Lg7/d$d;", "K", "V", "", "Lg7/d;", "map", "<init>", "(Lg7/d;)V", "Le7/E;", "e", "()V", "", "hasNext", "()Z", "remove", "a", "Lg7/d;", DateTokenConverter.CONVERTER_KEY, "()Lg7/d;", "", IntegerTokenConverter.CONVERTER_KEY, "I", "b", "()I", "g", "(I)V", "index", "j", "c", "h", "lastIndex", "k", "expectedModCount", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static class d<K, V> {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final MapBuilder2<K, V> map;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int index;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public int lastIndex;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public int expectedModCount;

        public d(MapBuilder2<K, V> map) {
            Intrinsics3.m34267g(map, "map");
            this.map = map;
            this.lastIndex = -1;
            this.expectedModCount = map.modCount;
            m29184e();
        }

        /* JADX INFO: renamed from: a */
        public final void m29180a() {
            if (this.map.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getLastIndex() {
            return this.lastIndex;
        }

        /* JADX INFO: renamed from: d */
        public final MapBuilder2<K, V> m29183d() {
            return this.map;
        }

        /* JADX INFO: renamed from: e */
        public final void m29184e() {
            while (this.index < this.map.length) {
                int[] iArr = this.map.presenceArray;
                int i10 = this.index;
                if (iArr[i10] >= 0) {
                    return;
                } else {
                    this.index = i10 + 1;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m29185g(int i10) {
            this.index = i10;
        }

        /* JADX INFO: renamed from: h */
        public final void m29186h(int i10) {
            this.lastIndex = i10;
        }

        public final boolean hasNext() {
            return this.index < this.map.length;
        }

        public final void remove() {
            m29180a();
            if (this.lastIndex == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.".toString());
            }
            this.map.m29161m();
            this.map.m29154O(this.lastIndex);
            this.lastIndex = -1;
            this.expectedModCount = this.map.modCount;
        }
    }

    /* JADX INFO: renamed from: g7.d$e */
    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lg7/d$e;", "K", "V", "Lg7/d$d;", "", "Lg7/d;", "map", "<init>", "(Lg7/d;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e<K, V> extends d<K, V> implements Iterator<K>, KMarkers {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MapBuilder2<K, V> map) {
            super(map);
            Intrinsics3.m34267g(map, "map");
        }

        @Override // java.util.Iterator
        public K next() {
            m29180a();
            if (getIndex() >= m29183d().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m29185g(index + 1);
            m29186h(index);
            K k10 = (K) m29183d().keysArray[getLastIndex()];
            m29184e();
            return k10;
        }
    }

    /* JADX INFO: renamed from: g7.d$f */
    /* JADX INFO: compiled from: MapBuilder.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00032\b\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lg7/d$f;", "K", "V", "Lg7/d$d;", "", "Lg7/d;", "map", "<init>", "(Lg7/d;)V", "next", "()Ljava/lang/Object;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f<K, V> extends d<K, V> implements Iterator<V>, KMarkers {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MapBuilder2<K, V> map) {
            super(map);
            Intrinsics3.m34267g(map, "map");
        }

        @Override // java.util.Iterator
        public V next() {
            m29180a();
            if (getIndex() >= m29183d().length) {
                throw new NoSuchElementException();
            }
            int index = getIndex();
            m29185g(index + 1);
            m29186h(index);
            Object[] objArr = m29183d().valuesArray;
            Intrinsics3.m34264d(objArr);
            V v10 = (V) objArr[getLastIndex()];
            m29184e();
            return v10;
        }
    }

    static {
        MapBuilder2 mapBuilder2 = new MapBuilder2(0);
        mapBuilder2.isReadOnly = true;
        f32406v = mapBuilder2;
    }

    public MapBuilder2(K[] kArr, V[] vArr, int[] iArr, int[] iArr2, int i10, int i11) {
        this.keysArray = kArr;
        this.valuesArray = vArr;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i10;
        this.length = i11;
        this.hashShift = INSTANCE.m29175d(m29171z());
    }

    /* JADX INFO: renamed from: I */
    private final void m29131I() {
        this.modCount++;
    }

    /* JADX INFO: renamed from: r */
    private final void m29140r(int minCapacity) {
        if (minCapacity < 0) {
            throw new OutOfMemoryError();
        }
        if (minCapacity > m29169x()) {
            int iM28342e = AbstractList.INSTANCE.m28342e(m29169x(), minCapacity);
            this.keysArray = (K[]) ListBuilder2.m29125e(this.keysArray, iM28342e);
            V[] vArr = this.valuesArray;
            this.valuesArray = vArr != null ? (V[]) ListBuilder2.m29125e(vArr, iM28342e) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.presenceArray, iM28342e);
            Intrinsics3.m34266f(iArrCopyOf, "copyOf(...)");
            this.presenceArray = iArrCopyOf;
            int iM29174c = INSTANCE.m29174c(iM28342e);
            if (iM29174c > m29171z()) {
                m29150J(iM29174c);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m29141t(int n10) {
        if (m29156Q(n10)) {
            m29150J(m29171z());
        } else {
            m29140r(this.length + n10);
        }
    }

    /* JADX INFO: renamed from: A */
    public Set<K> m29142A() {
        MapBuilder4<K> mapBuilder4 = this.keysView;
        if (mapBuilder4 != null) {
            return mapBuilder4;
        }
        MapBuilder4<K> mapBuilder5 = new MapBuilder4<>(this);
        this.keysView = mapBuilder5;
        return mapBuilder5;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: C */
    public Collection<V> m29144C() {
        MapBuilder5<V> mapBuilder5 = this.valuesView;
        if (mapBuilder5 != null) {
            return mapBuilder5;
        }
        MapBuilder5<V> mapBuilder6 = new MapBuilder5<>(this);
        this.valuesView = mapBuilder6;
        return mapBuilder6;
    }

    /* JADX INFO: renamed from: D */
    public final int m29145D(K key) {
        return ((key != null ? key.hashCode() : 0) * (-1640531527)) >>> this.hashShift;
    }

    /* JADX INFO: renamed from: E */
    public final e<K, V> m29146E() {
        return new e<>(this);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m29147F(Collection<? extends Map.Entry<? extends K, ? extends V>> from) {
        boolean z9 = false;
        if (from.isEmpty()) {
            return false;
        }
        m29141t(from.size());
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = from.iterator();
        while (it.hasNext()) {
            if (m29148G(it.next())) {
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m29148G(Map.Entry<? extends K, ? extends V> entry) {
        int iM29158j = m29158j(entry.getKey());
        V[] vArrM29159k = m29159k();
        if (iM29158j >= 0) {
            vArrM29159k[iM29158j] = entry.getValue();
            return true;
        }
        int i10 = (-iM29158j) - 1;
        if (Intrinsics3.m34262b(entry.getValue(), vArrM29159k[i10])) {
            return false;
        }
        vArrM29159k[i10] = entry.getValue();
        return true;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m29149H(int i10) {
        int iM29145D = m29145D(this.keysArray[i10]);
        int i11 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iM29145D] == 0) {
                iArr[iM29145D] = i10 + 1;
                this.presenceArray[i10] = iM29145D;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            iM29145D = iM29145D == 0 ? m29171z() - 1 : iM29145D - 1;
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m29150J(int newHashSize) {
        m29131I();
        if (this.length > size()) {
            m29162n();
        }
        int i10 = 0;
        if (newHashSize != m29171z()) {
            this.hashArray = new int[newHashSize];
            this.hashShift = INSTANCE.m29175d(newHashSize);
        } else {
            _ArraysJvm.m28437m(this.hashArray, 0, 0, m29171z());
        }
        while (i10 < this.length) {
            int i11 = i10 + 1;
            if (!m29149H(i10)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m29151L(Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics3.m34267g(entry, "entry");
        m29161m();
        int iM29167v = m29167v(entry.getKey());
        if (iM29167v < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        Intrinsics3.m34264d(vArr);
        if (!Intrinsics3.m34262b(vArr[iM29167v], entry.getValue())) {
            return false;
        }
        m29154O(iM29167v);
        return true;
    }

    /* JADX INFO: renamed from: M */
    public final void m29152M(int removedHash) {
        int iM40822f = _Ranges.m40822f(this.maxProbeDistance * 2, m29171z() / 2);
        int i10 = 0;
        int i11 = removedHash;
        do {
            removedHash = removedHash == 0 ? m29171z() - 1 : removedHash - 1;
            i10++;
            if (i10 > this.maxProbeDistance) {
                this.hashArray[i11] = 0;
                return;
            }
            int[] iArr = this.hashArray;
            int i12 = iArr[removedHash];
            if (i12 == 0) {
                iArr[i11] = 0;
                return;
            }
            if (i12 < 0) {
                iArr[i11] = -1;
            } else {
                int i13 = i12 - 1;
                if (((m29145D(this.keysArray[i13]) - removedHash) & (m29171z() - 1)) >= i10) {
                    this.hashArray[i11] = i12;
                    this.presenceArray[i13] = i11;
                }
                iM40822f--;
            }
            i11 = removedHash;
            i10 = 0;
            iM40822f--;
        } while (iM40822f >= 0);
        this.hashArray[i11] = -1;
    }

    /* JADX INFO: renamed from: N */
    public final int m29153N(K key) {
        m29161m();
        int iM29167v = m29167v(key);
        if (iM29167v < 0) {
            return -1;
        }
        m29154O(iM29167v);
        return iM29167v;
    }

    /* JADX INFO: renamed from: O */
    public final void m29154O(int index) {
        ListBuilder2.m29126f(this.keysArray, index);
        m29152M(this.presenceArray[index]);
        this.presenceArray[index] = -1;
        this.size = size() - 1;
        m29131I();
    }

    /* JADX INFO: renamed from: P */
    public final boolean m29155P(V element) {
        m29161m();
        int iM29168w = m29168w(element);
        if (iM29168w < 0) {
            return false;
        }
        m29154O(iM29168w);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m29156Q(int extraCapacity) {
        int iM29169x = m29169x();
        int i10 = this.length;
        int i11 = iM29169x - i10;
        int size = i10 - size();
        return i11 < extraCapacity && i11 + size >= extraCapacity && size >= m29169x() / 4;
    }

    /* JADX INFO: renamed from: R */
    public final f<K, V> m29157R() {
        return new f<>(this);
    }

    @Override // java.util.Map
    public void clear() {
        m29161m();
        PrimitiveIterators it = new PrimitiveRanges2(0, this.length - 1).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            int[] iArr = this.presenceArray;
            int i10 = iArr[iNextInt];
            if (i10 >= 0) {
                this.hashArray[i10] = 0;
                iArr[iNextInt] = -1;
            }
        }
        ListBuilder2.m29127g(this.keysArray, 0, this.length);
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            ListBuilder2.m29127g(vArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        m29131I();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsKey(Object key) {
        return m29167v(key) >= 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return m29168w(value) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return m29170y();
    }

    @Override // java.util.Map
    public boolean equals(Object other) {
        return other == this || ((other instanceof Map) && m29165q((Map) other));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V get(Object key) {
        int iM29167v = m29167v(key);
        if (iM29167v < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        Intrinsics3.m34264d(vArr);
        return vArr[iM29167v];
    }

    @Override // java.util.Map
    public int hashCode() {
        b<K, V> bVarM29166u = m29166u();
        int iM29179k = 0;
        while (bVarM29166u.hasNext()) {
            iM29179k += bVarM29166u.m29179k();
        }
        return iM29179k;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final int m29158j(K key) {
        m29161m();
        while (true) {
            int iM29145D = m29145D(key);
            int iM40822f = _Ranges.m40822f(this.maxProbeDistance * 2, m29171z() / 2);
            int i10 = 0;
            while (true) {
                int i11 = this.hashArray[iM29145D];
                if (i11 <= 0) {
                    if (this.length >= m29169x()) {
                        m29141t(1);
                        break;
                    }
                    int i12 = this.length;
                    int i13 = i12 + 1;
                    this.length = i13;
                    this.keysArray[i12] = key;
                    this.presenceArray[i12] = iM29145D;
                    this.hashArray[iM29145D] = i13;
                    this.size = size() + 1;
                    m29131I();
                    if (i10 > this.maxProbeDistance) {
                        this.maxProbeDistance = i10;
                    }
                    return i12;
                }
                if (Intrinsics3.m34262b(this.keysArray[i11 - 1], key)) {
                    return -i11;
                }
                i10++;
                if (i10 > iM40822f) {
                    m29150J(m29171z() * 2);
                    break;
                }
                iM29145D = iM29145D == 0 ? m29171z() - 1 : iM29145D - 1;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final V[] m29159k() {
        V[] vArr = this.valuesArray;
        if (vArr != null) {
            return vArr;
        }
        V[] vArr2 = (V[]) ListBuilder2.m29124d(m29169x());
        this.valuesArray = vArr2;
        return vArr2;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return m29142A();
    }

    /* JADX INFO: renamed from: l */
    public final Map<K, V> m29160l() {
        m29161m();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        MapBuilder2 mapBuilder2 = f32406v;
        Intrinsics3.m34265e(mapBuilder2, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return mapBuilder2;
    }

    /* JADX INFO: renamed from: m */
    public final void m29161m() {
        if (this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m29162n() {
        int i10;
        V[] vArr = this.valuesArray;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.length;
            if (i11 >= i10) {
                break;
            }
            if (this.presenceArray[i11] >= 0) {
                K[] kArr = this.keysArray;
                kArr[i12] = kArr[i11];
                if (vArr != null) {
                    vArr[i12] = vArr[i11];
                }
                i12++;
            }
            i11++;
        }
        ListBuilder2.m29127g(this.keysArray, i12, i10);
        if (vArr != null) {
            ListBuilder2.m29127g(vArr, i12, this.length);
        }
        this.length = i12;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m29163o(Collection<?> m10) {
        Intrinsics3.m34267g(m10, "m");
        for (Object obj : m10) {
            if (obj != null) {
                try {
                    if (!m29164p((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m29164p(Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics3.m34267g(entry, "entry");
        int iM29167v = m29167v(entry.getKey());
        if (iM29167v < 0) {
            return false;
        }
        V[] vArr = this.valuesArray;
        Intrinsics3.m34264d(vArr);
        return Intrinsics3.m34262b(vArr[iM29167v], entry.getValue());
    }

    @Override // java.util.Map
    public V put(K key, V value) {
        m29161m();
        int iM29158j = m29158j(key);
        V[] vArrM29159k = m29159k();
        if (iM29158j >= 0) {
            vArrM29159k[iM29158j] = value;
            return null;
        }
        int i10 = (-iM29158j) - 1;
        V v10 = vArrM29159k[i10];
        vArrM29159k[i10] = value;
        return v10;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> from) {
        Intrinsics3.m34267g(from, "from");
        m29161m();
        m29147F(from.entrySet());
    }

    /* JADX INFO: renamed from: q */
    public final boolean m29165q(Map<?, ?> other) {
        return size() == other.size() && m29163o(other.entrySet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Map
    public V remove(Object key) {
        int iM29153N = m29153N(key);
        if (iM29153N < 0) {
            return null;
        }
        V[] vArr = this.valuesArray;
        Intrinsics3.m34264d(vArr);
        V v10 = vArr[iM29153N];
        ListBuilder2.m29126f(vArr, iM29153N);
        return v10;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        b<K, V> bVarM29166u = m29166u();
        int i10 = 0;
        while (bVarM29166u.hasNext()) {
            if (i10 > 0) {
                sb.append(", ");
            }
            bVarM29166u.m29178j(sb);
            i10++;
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: u */
    public final b<K, V> m29166u() {
        return new b<>(this);
    }

    /* JADX INFO: renamed from: v */
    public final int m29167v(K key) {
        int iM29145D = m29145D(key);
        int i10 = this.maxProbeDistance;
        while (true) {
            int i11 = this.hashArray[iM29145D];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (Intrinsics3.m34262b(this.keysArray[i12], key)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iM29145D = iM29145D == 0 ? m29171z() - 1 : iM29145D - 1;
        }
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return m29144C();
    }

    /* JADX INFO: renamed from: w */
    public final int m29168w(V value) {
        int i10 = this.length;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.presenceArray[i10] >= 0) {
                V[] vArr = this.valuesArray;
                Intrinsics3.m34264d(vArr);
                if (Intrinsics3.m34262b(vArr[i10], value)) {
                    return i10;
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public final int m29169x() {
        return this.keysArray.length;
    }

    /* JADX INFO: renamed from: y */
    public Set<Map.Entry<K, V>> m29170y() {
        MapBuilder3<K, V> mapBuilder3 = this.entriesView;
        if (mapBuilder3 != null) {
            return mapBuilder3;
        }
        MapBuilder3<K, V> mapBuilder4 = new MapBuilder3<>(this);
        this.entriesView = mapBuilder4;
        return mapBuilder4;
    }

    /* JADX INFO: renamed from: z */
    public final int m29171z() {
        return this.hashArray.length;
    }

    public MapBuilder2() {
        this(8);
    }

    public MapBuilder2(int i10) {
        this(ListBuilder2.m29124d(i10), null, new int[i10], new int[INSTANCE.m29174c(i10)], 2, 0);
    }
}
