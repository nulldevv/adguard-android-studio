package p259Z8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import p334f7.AbstractList;
import p334f7.Collections4;
import p334f7.MutableCollectionsJVM;
import p334f7._Arrays;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.j, reason: use source file name */
/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0017B!\b\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m34209d2 = {"LZ8/j;", "Lf7/c;", "LZ8/e;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "byteStrings", "", "trie", "<init>", "([LZ8/e;[I)V", "", "index", "c", "(I)LZ8/e;", IntegerTokenConverter.CONVERTER_KEY, "[LZ8/e;", DateTokenConverter.CONVERTER_KEY, "()[LZ8/e;", "j", "[I", "e", "()[I", "a", "()I", "size", "k", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Options extends AbstractList<ByteString> implements RandomAccess {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ByteString[] byteStrings;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int[] trie;

    /* JADX INFO: renamed from: Z8.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Options.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ[\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0019\u001a\u00020\n*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"LZ8/j$a;", "", "<init>", "()V", "", "LZ8/e;", "byteStrings", "LZ8/j;", DateTokenConverter.CONVERTER_KEY, "([LZ8/e;)LZ8/j;", "", "nodeOffset", "LZ8/b;", "node", "", "byteStringOffset", "", "fromIndex", "toIndex", "indexes", "Le7/E;", "a", "(JLZ8/b;ILjava/util/List;IILjava/util/List;)V", "c", "(LZ8/b;)J", "intCount", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m14201b(Companion companion, long j10, Buffer buffer, int i10, List list, int i11, int i12, List list2, int i13, Object obj) {
            companion.m14202a((i13 & 1) != 0 ? 0L : j10, buffer, (i13 & 4) != 0 ? 0 : i10, list, (i13 & 16) != 0 ? 0 : i11, (i13 & 32) != 0 ? list.size() : i12, list2);
        }

        /* JADX INFO: renamed from: a */
        public final void m14202a(long nodeOffset, Buffer node, int byteStringOffset, List<? extends ByteString> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) {
            int i10;
            int i11;
            int i12;
            int i13 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i14 = fromIndex; i14 < toIndex; i14++) {
                if (byteStrings.get(i14).m14179u() < i13) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            ByteString byteString = byteStrings.get(fromIndex);
            ByteString byteString2 = byteStrings.get(toIndex - 1);
            int i15 = -1;
            if (i13 == byteString.m14179u()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i16 = fromIndex + 1;
                ByteString byteString3 = byteStrings.get(i16);
                i10 = i16;
                i11 = iIntValue;
                byteString = byteString3;
            } else {
                i10 = fromIndex;
                i11 = -1;
            }
            if (byteString.m14167f(i13) == byteString2.m14167f(i13)) {
                int iMin = Math.min(byteString.m14179u(), byteString2.m14179u());
                int i17 = 0;
                for (int i18 = i13; i18 < iMin && byteString.m14167f(i18) == byteString2.m14167f(i18); i18++) {
                    i17++;
                }
                long jM14203c = nodeOffset + m14203c(node) + ((long) 2) + ((long) i17) + 1;
                node.m14137d1(-i17);
                node.m14137d1(i11);
                int i19 = i17 + i13;
                while (i13 < i19) {
                    node.m14137d1(byteString.m14167f(i13) & 255);
                    i13++;
                }
                if (i10 + 1 == toIndex) {
                    if (i19 != byteStrings.get(i10).m14179u()) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    node.m14137d1(indexes.get(i10).intValue());
                    return;
                } else {
                    Buffer buffer = new Buffer();
                    node.m14137d1(((int) (m14203c(buffer) + jM14203c)) * (-1));
                    m14202a(jM14203c, buffer, i19, byteStrings, i10, toIndex, indexes);
                    node.mo14106A0(buffer);
                    return;
                }
            }
            int i20 = 1;
            for (int i21 = i10 + 1; i21 < toIndex; i21++) {
                if (byteStrings.get(i21 - 1).m14167f(i13) != byteStrings.get(i21).m14167f(i13)) {
                    i20++;
                }
            }
            long jM14203c2 = nodeOffset + m14203c(node) + ((long) 2) + ((long) (i20 * 2));
            node.m14137d1(i20);
            node.m14137d1(i11);
            for (int i22 = i10; i22 < toIndex; i22++) {
                byte bM14167f = byteStrings.get(i22).m14167f(i13);
                if (i22 == i10 || bM14167f != byteStrings.get(i22 - 1).m14167f(i13)) {
                    node.m14137d1(bM14167f & 255);
                }
            }
            Buffer buffer2 = new Buffer();
            while (i10 < toIndex) {
                byte bM14167f2 = byteStrings.get(i10).m14167f(i13);
                int i23 = i10 + 1;
                int i24 = i23;
                while (true) {
                    if (i24 >= toIndex) {
                        i12 = toIndex;
                        break;
                    } else {
                        if (bM14167f2 != byteStrings.get(i24).m14167f(i13)) {
                            i12 = i24;
                            break;
                        }
                        i24++;
                    }
                }
                if (i23 == i12 && i13 + 1 == byteStrings.get(i10).m14179u()) {
                    node.m14137d1(indexes.get(i10).intValue());
                } else {
                    node.m14137d1(((int) (jM14203c2 + m14203c(buffer2))) * i15);
                    m14202a(jM14203c2, buffer2, i13 + 1, byteStrings, i10, i12, indexes);
                }
                buffer2 = buffer2;
                i10 = i12;
                i15 = -1;
            }
            node.mo14106A0(buffer2);
        }

        /* JADX INFO: renamed from: c */
        public final long m14203c(Buffer buffer) {
            return buffer.getSize() / ((long) 4);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final Options m14204d(ByteString... byteStrings) {
            Intrinsics3.m34267g(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i10 = 0;
            if (byteStrings.length == 0) {
                return new Options(new ByteString[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listM28467H0 = _Arrays.m28467H0(byteStrings);
            MutableCollectionsJVM.m28638A(listM28467H0);
            ArrayList arrayList = new ArrayList(byteStrings.length);
            for (ByteString byteString : byteStrings) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List listM28630s = Collections4.m28630s(Arrays.copyOf(numArr, numArr.length));
            int length = byteStrings.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                listM28630s.set(Collections4.m28623l(listM28467H0, byteStrings[i11], 0, 0, 6, null), Integer.valueOf(i12));
                i11++;
                i12++;
            }
            if (((ByteString) listM28467H0.get(0)).m14179u() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i13 = 0;
            while (i13 < listM28467H0.size()) {
                ByteString byteString2 = (ByteString) listM28467H0.get(i13);
                int i14 = i13 + 1;
                int i15 = i14;
                while (i15 < listM28467H0.size()) {
                    ByteString byteString3 = (ByteString) listM28467H0.get(i15);
                    if (!byteString3.m14180v(byteString2)) {
                        break;
                    }
                    if (byteString3.m14179u() == byteString2.m14179u()) {
                        throw new IllegalArgumentException(("duplicate option: " + byteString3).toString());
                    }
                    if (((Number) listM28630s.get(i15)).intValue() > ((Number) listM28630s.get(i13)).intValue()) {
                        listM28467H0.remove(i15);
                        listM28630s.remove(i15);
                    } else {
                        i15++;
                    }
                }
                i13 = i14;
            }
            Buffer buffer = new Buffer();
            m14201b(this, 0L, buffer, 0, listM28467H0, 0, 0, listM28630s, 53, null);
            int[] iArr = new int[(int) m14203c(buffer)];
            while (!buffer.mo14114I()) {
                iArr[i10] = buffer.m14121Q0();
                i10++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics3.m34266f(objArrCopyOf, "copyOf(...)");
            return new Options((ByteString[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringArr, iArr);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: j */
    public static final Options m14194j(ByteString... byteStringArr) {
        return INSTANCE.m14204d(byteStringArr);
    }

    @Override // p334f7.AbstractCollection
    /* JADX INFO: renamed from: a */
    public int get_size() {
        return this.byteStrings.length;
    }

    /* JADX INFO: renamed from: b */
    public /* bridge */ boolean m14195b(ByteString byteString) {
        return super.contains(byteString);
    }

    @Override // p334f7.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteString get(int index) {
        return this.byteStrings[index];
    }

    @Override // p334f7.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return m14195b((ByteString) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ByteString[] getByteStrings() {
        return this.byteStrings;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    /* JADX INFO: renamed from: g */
    public /* bridge */ int m14199g(ByteString byteString) {
        return super.indexOf(byteString);
    }

    /* JADX INFO: renamed from: h */
    public /* bridge */ int m14200h(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }

    @Override // p334f7.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m14199g((ByteString) obj);
        }
        return -1;
    }

    @Override // p334f7.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m14200h((ByteString) obj);
        }
        return -1;
    }

    public Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }
}
