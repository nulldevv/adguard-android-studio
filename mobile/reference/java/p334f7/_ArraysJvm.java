package p334f7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.l, reason: use source file name */
/* JADX INFO: compiled from: _ArraysJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001aS\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u0010\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0016\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u001a\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0018\u001a\u00028\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\u0019*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001d\u001a6\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010!\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001c\u0010#\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b#\u0010$\u001a\u001c\u0010&\u001a\u00020%*\u00020%2\u0006\u0010\u001e\u001a\u00020%H\u0086\u0002¢\u0006\u0004\b&\u0010'\u001a\u001c\u0010)\u001a\u00020(*\u00020(2\u0006\u0010\u001e\u001a\u00020(H\u0086\u0002¢\u0006\u0004\b)\u0010*\u001a\u001c\u0010,\u001a\u00020+*\u00020+2\u0006\u0010\u001e\u001a\u00020+H\u0086\u0002¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010.\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b.\u0010/\u001a;\u00103\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u00102\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u000000j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`1¢\u0006\u0004\b3\u00104¨\u00065"}, m34209d2 = {"T", "", "", "f", "([Ljava/lang/Object;)Ljava/util/List;", "", "", "e", "([I)Ljava/util/List;", "destination", "destinationOffset", "startIndex", "endIndex", "h", "([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;", "", "g", "([B[BIII)[B", "fromIndex", "toIndex", "l", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "k", "([BII)[B", "element", "Le7/E;", "n", "([Ljava/lang/Object;Ljava/lang/Object;II)V", "m", "([IIII)V", "elements", "t", "([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;", "p", "([B[B)[B", "r", "([I[I)[I", "", "s", "([J[J)[J", "", "q", "([F[F)[F", "", "u", "([Z[Z)[Z", "v", "([Ljava/lang/Object;)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "w", "([Ljava/lang/Object;Ljava/util/Comparator;)V", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/collections/ArraysKt")
public class _ArraysJvm extends Arrays {

    /* JADX INFO: renamed from: f7.l$a */
    /* JADX INFO: compiled from: _ArraysJvm.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"f7/l$a", "Lf7/c;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "isEmpty", "()Z", "element", "b", "(I)Z", "index", "c", "(I)Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "(I)I", "e", "a", "()I", "size", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends AbstractList<Integer> implements RandomAccess {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int[] f31936i;

        public a(int[] iArr) {
            this.f31936i = iArr;
        }

        @Override // p334f7.AbstractCollection
        /* JADX INFO: renamed from: a */
        public int get_size() {
            return this.f31936i.length;
        }

        /* JADX INFO: renamed from: b */
        public boolean m28448b(int element) {
            return _Arrays.m28454B(this.f31936i, element);
        }

        @Override // p334f7.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(int index) {
            return Integer.valueOf(this.f31936i[index]);
        }

        @Override // p334f7.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return m28448b(((Number) obj).intValue());
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public int m28450d(int element) {
            return _Arrays.m28484R(this.f31936i, element);
        }

        /* JADX INFO: renamed from: e */
        public int m28451e(int element) {
            return _Arrays.m28499g0(this.f31936i, element);
        }

        @Override // p334f7.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return m28450d(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // p334f7.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f31936i.length == 0;
        }

        @Override // p334f7.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return m28451e(((Number) obj).intValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<Integer> m28429e(int[] iArr) {
        Intrinsics3.m34267g(iArr, "<this>");
        return new a(iArr);
    }

    /* JADX INFO: renamed from: f */
    public static <T> List<T> m28430f(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        List<T> listM28523a = ArraysUtilJVM.m28523a(tArr);
        Intrinsics3.m34266f(listM28523a, "asList(...)");
        return listM28523a;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m28431g(byte[] bArr, byte[] destination, int i10, int i11, int i12) {
        Intrinsics3.m34267g(bArr, "<this>");
        Intrinsics3.m34267g(destination, "destination");
        System.arraycopy(bArr, i11, destination, i10, i12 - i11);
        return destination;
    }

    /* JADX INFO: renamed from: h */
    public static <T> T[] m28432h(T[] tArr, T[] destination, int i10, int i11, int i12) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(destination, "destination");
        System.arraycopy(tArr, i11, destination, i10, i12 - i11);
        return destination;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ byte[] m28433i(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = bArr.length;
        }
        return m28431g(bArr, bArr2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object[] m28434j(Object[] objArr, Object[] objArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        return m28432h(objArr, objArr2, i10, i11, i12);
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m28435k(byte[] bArr, int i10, int i11) {
        Intrinsics3.m34267g(bArr, "<this>");
        ArraysJVM.m28427c(i11, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        Intrinsics3.m34266f(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: l */
    public static <T> T[] m28436l(T[] tArr, int i10, int i11) {
        Intrinsics3.m34267g(tArr, "<this>");
        ArraysJVM.m28427c(i11, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i10, i11);
        Intrinsics3.m34266f(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    /* JADX INFO: renamed from: m */
    public static void m28437m(int[] iArr, int i10, int i11, int i12) {
        Intrinsics3.m34267g(iArr, "<this>");
        Arrays.fill(iArr, i11, i12, i10);
    }

    /* JADX INFO: renamed from: n */
    public static final <T> void m28438n(T[] tArr, T t10, int i10, int i11) {
        Intrinsics3.m34267g(tArr, "<this>");
        Arrays.fill(tArr, i10, i11, t10);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m28439o(Object[] objArr, Object obj, int i10, int i11, int i12, Object obj2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = objArr.length;
        }
        m28438n(objArr, obj, i10, i11);
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m28440p(byte[] bArr, byte[] elements) {
        Intrinsics3.m34267g(bArr, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, bArrCopyOf, length, length2);
        Intrinsics3.m34264d(bArrCopyOf);
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: q */
    public static float[] m28441q(float[] fArr, float[] elements) {
        Intrinsics3.m34267g(fArr, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        int length = fArr.length;
        int length2 = elements.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(elements, 0, fArrCopyOf, length, length2);
        Intrinsics3.m34264d(fArrCopyOf);
        return fArrCopyOf;
    }

    /* JADX INFO: renamed from: r */
    public static int[] m28442r(int[] iArr, int[] elements) {
        Intrinsics3.m34267g(iArr, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        Intrinsics3.m34264d(iArrCopyOf);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: s */
    public static long[] m28443s(long[] jArr, long[] elements) {
        Intrinsics3.m34267g(jArr, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        int length = jArr.length;
        int length2 = elements.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(elements, 0, jArrCopyOf, length, length2);
        Intrinsics3.m34264d(jArrCopyOf);
        return jArrCopyOf;
    }

    /* JADX INFO: renamed from: t */
    public static <T> T[] m28444t(T[] tArr, T[] elements) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        int length = tArr.length;
        int length2 = elements.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(elements, 0, tArr2, length, length2);
        Intrinsics3.m34264d(tArr2);
        return tArr2;
    }

    /* JADX INFO: renamed from: u */
    public static boolean[] m28445u(boolean[] zArr, boolean[] elements) {
        Intrinsics3.m34267g(zArr, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        int length = zArr.length;
        int length2 = elements.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(elements, 0, zArrCopyOf, length, length2);
        Intrinsics3.m34264d(zArrCopyOf);
        return zArrCopyOf;
    }

    /* JADX INFO: renamed from: v */
    public static final <T> void m28446v(T[] tArr) {
        Intrinsics3.m34267g(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final <T> void m28447w(T[] tArr, Comparator<? super T> comparator) {
        Intrinsics3.m34267g(tArr, "<this>");
        Intrinsics3.m34267g(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
