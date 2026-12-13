package p328h8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import p007A6.JvmPlatformAnnotations;
import p386n6.AbstractList;
import p386n6.Collections5;
import p386n6.MutableCollectionsJVM;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.j, reason: use source file name */
/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0017B!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m19802d2 = {"Lh8/j;", "Ln6/c;", "Lh8/e;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([Lh8/e;[I)V", "", "index", "c", "(I)Lh8/e;", IntegerTokenConverter.CONVERTER_KEY, "[Lh8/e;", DateTokenConverter.CONVERTER_KEY, "()[Lh8/e;", "j", "[I", "e", "()[I", "a", "()I", "size", "k", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Options extends AbstractList<ByteString2> implements RandomAccess {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ByteString2[] byteStrings;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int[] trie;

    /* JADX INFO: renamed from: h8.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Options.kt */
    @Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ[\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\n*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"Lh8/j$a;", "", "<init>", "()V", "", "Lh8/e;", "byteStrings", "Lh8/j;", DateTokenConverter.CONVERTER_KEY, "([Lh8/e;)Lh8/j;", "", "nodeOffset", "Lh8/b;", "node", "", "byteStringOffset", "", "fromIndex", "toIndex", "indexes", "Lm6/E;", "a", "(JLh8/b;ILjava/util/List;IILjava/util/List;)V", "c", "(Lh8/b;)J", "intCount", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m15481b(Companion companion, long j9, Buffer buffer, int i9, List list, int i10, int i11, List list2, int i12, Object obj) {
            companion.m15482a((i12 & 1) != 0 ? 0L : j9, buffer, (i12 & 4) != 0 ? 0 : i9, list, (i12 & 16) != 0 ? 0 : i10, (i12 & 32) != 0 ? list.size() : i11, list2);
        }

        /* JADX INFO: renamed from: a */
        public final void m15482a(long nodeOffset, Buffer node, int byteStringOffset, List<? extends ByteString2> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) {
            int i9;
            int i10;
            int i11;
            int i12 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i13 = fromIndex; i13 < toIndex; i13++) {
                if (byteStrings.get(i13).m15459u() < i12) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            ByteString2 byteString2 = byteStrings.get(fromIndex);
            ByteString2 byteString3 = byteStrings.get(toIndex - 1);
            int i14 = -1;
            if (i12 == byteString2.m15459u()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i15 = fromIndex + 1;
                ByteString2 byteString4 = byteStrings.get(i15);
                i9 = i15;
                i10 = iIntValue;
                byteString2 = byteString4;
            } else {
                i9 = fromIndex;
                i10 = -1;
            }
            if (byteString2.m15447g(i12) == byteString3.m15447g(i12)) {
                int iMin = Math.min(byteString2.m15459u(), byteString3.m15459u());
                int i16 = 0;
                for (int i17 = i12; i17 < iMin && byteString2.m15447g(i17) == byteString3.m15447g(i17); i17++) {
                    i16++;
                }
                long jM15483c = nodeOffset + m15483c(node) + ((long) 2) + ((long) i16) + 1;
                node.m15417Y0(-i16);
                node.m15417Y0(i10);
                int i18 = i16 + i12;
                while (i12 < i18) {
                    node.m15417Y0(byteString2.m15447g(i12) & 255);
                    i12++;
                }
                if (i9 + 1 == toIndex) {
                    if (i18 != byteStrings.get(i9).m15459u()) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    node.m15417Y0(indexes.get(i9).intValue());
                    return;
                } else {
                    Buffer buffer = new Buffer();
                    node.m15417Y0(((int) (m15483c(buffer) + jM15483c)) * (-1));
                    m15482a(jM15483c, buffer, i18, byteStrings, i9, toIndex, indexes);
                    node.mo15389C(buffer);
                    return;
                }
            }
            int i19 = 1;
            for (int i20 = i9 + 1; i20 < toIndex; i20++) {
                if (byteStrings.get(i20 - 1).m15447g(i12) != byteStrings.get(i20).m15447g(i12)) {
                    i19++;
                }
            }
            long jM15483c2 = nodeOffset + m15483c(node) + ((long) 2) + ((long) (i19 * 2));
            node.m15417Y0(i19);
            node.m15417Y0(i10);
            for (int i21 = i9; i21 < toIndex; i21++) {
                byte bM15447g = byteStrings.get(i21).m15447g(i12);
                if (i21 == i9 || bM15447g != byteStrings.get(i21 - 1).m15447g(i12)) {
                    node.m15417Y0(bM15447g & 255);
                }
            }
            Buffer buffer2 = new Buffer();
            while (i9 < toIndex) {
                byte bM15447g2 = byteStrings.get(i9).m15447g(i12);
                int i22 = i9 + 1;
                int i23 = i22;
                while (true) {
                    if (i23 >= toIndex) {
                        i11 = toIndex;
                        break;
                    } else {
                        if (bM15447g2 != byteStrings.get(i23).m15447g(i12)) {
                            i11 = i23;
                            break;
                        }
                        i23++;
                    }
                }
                if (i22 == i11 && i12 + 1 == byteStrings.get(i9).m15459u()) {
                    node.m15417Y0(indexes.get(i9).intValue());
                } else {
                    node.m15417Y0(((int) (jM15483c2 + m15483c(buffer2))) * i14);
                    m15482a(jM15483c2, buffer2, i12 + 1, byteStrings, i9, i11, indexes);
                }
                buffer2 = buffer2;
                i9 = i11;
                i14 = -1;
            }
            node.mo15389C(buffer2);
        }

        /* JADX INFO: renamed from: c */
        public final long m15483c(Buffer buffer) {
            return buffer.getSize() / ((long) 4);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final Options m15484d(ByteString2... byteStrings) {
            Intrinsics.m19859f(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i9 = 0;
            if (byteStrings.length == 0) {
                return new Options(new ByteString2[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listM22165D0 = _Arrays.m22165D0(byteStrings);
            MutableCollectionsJVM.m22339A(listM22165D0);
            ArrayList arrayList = new ArrayList(byteStrings.length);
            for (ByteString2 byteString2 : byteStrings) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List listM22331s = Collections5.m22331s(Arrays.copyOf(numArr, numArr.length));
            int length = byteStrings.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                listM22331s.set(Collections5.m22324l(listM22165D0, byteStrings[i10], 0, 0, 6, null), Integer.valueOf(i11));
                i10++;
                i11++;
            }
            if (((ByteString2) listM22165D0.get(0)).m15459u() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i12 = 0;
            while (i12 < listM22165D0.size()) {
                ByteString2 byteString3 = (ByteString2) listM22165D0.get(i12);
                int i13 = i12 + 1;
                int i14 = i13;
                while (i14 < listM22165D0.size()) {
                    ByteString2 byteString4 = (ByteString2) listM22165D0.get(i14);
                    if (!byteString4.m15460v(byteString3)) {
                        break;
                    }
                    if (byteString4.m15459u() == byteString3.m15459u()) {
                        throw new IllegalArgumentException(("duplicate option: " + byteString4).toString());
                    }
                    if (((Number) listM22331s.get(i14)).intValue() > ((Number) listM22331s.get(i12)).intValue()) {
                        listM22165D0.remove(i14);
                        listM22331s.remove(i14);
                    } else {
                        i14++;
                    }
                }
                i12 = i13;
            }
            Buffer buffer = new Buffer();
            m15481b(this, 0L, buffer, 0, listM22165D0, 0, 0, listM22331s, 53, null);
            int[] iArr = new int[(int) m15483c(buffer)];
            while (!buffer.mo15394G()) {
                iArr[i9] = buffer.m15402L0();
                i9++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics.m19858e(objArrCopyOf, "copyOf(...)");
            return new Options((ByteString2[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ Options(ByteString2[] byteString2Arr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteString2Arr, iArr);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: j */
    public static final Options m15474j(ByteString2... byteString2Arr) {
        return INSTANCE.m15484d(byteString2Arr);
    }

    @Override // p386n6.AbstractCollection
    /* JADX INFO: renamed from: a */
    public int get_size() {
        return this.byteStrings.length;
    }

    /* JADX INFO: renamed from: b */
    public /* bridge */ boolean m15475b(ByteString2 byteString2) {
        return super.contains(byteString2);
    }

    @Override // p386n6.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteString2 get(int index) {
        return this.byteStrings[index];
    }

    @Override // p386n6.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString2) {
            return m15475b((ByteString2) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ByteString2[] getByteStrings() {
        return this.byteStrings;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    /* JADX INFO: renamed from: g */
    public /* bridge */ int m15479g(ByteString2 byteString2) {
        return super.indexOf(byteString2);
    }

    /* JADX INFO: renamed from: h */
    public /* bridge */ int m15480h(ByteString2 byteString2) {
        return super.lastIndexOf(byteString2);
    }

    @Override // p386n6.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString2) {
            return m15479g((ByteString2) obj);
        }
        return -1;
    }

    @Override // p386n6.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString2) {
            return m15480h((ByteString2) obj);
        }
        return -1;
    }

    public Options(ByteString2[] byteString2Arr, int[] iArr) {
        this.byteStrings = byteString2Arr;
        this.trie = iArr;
    }
}
