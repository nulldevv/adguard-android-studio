package p386n6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.l, reason: use source file name */
/* JADX INFO: compiled from: _ArraysJvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001aS\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u0010\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0016\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a9\u0010\u001a\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0018\u001a\u00028\u00002\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\u0019*\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001d\u001a6\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001H\u0086\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010!\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0086\u0002¢\u0006\u0004\b!\u0010\"\u001a\u001c\u0010#\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0086\u0002¢\u0006\u0004\b#\u0010$\u001a\u001c\u0010&\u001a\u00020%*\u00020%2\u0006\u0010\u001e\u001a\u00020%H\u0086\u0002¢\u0006\u0004\b&\u0010'\u001a\u001c\u0010)\u001a\u00020(*\u00020(2\u0006\u0010\u001e\u001a\u00020(H\u0086\u0002¢\u0006\u0004\b)\u0010*\u001a\u001c\u0010,\u001a\u00020+*\u00020+2\u0006\u0010\u001e\u001a\u00020+H\u0086\u0002¢\u0006\u0004\b,\u0010-\u001a\u001f\u0010.\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001¢\u0006\u0004\b.\u0010/\u001a;\u00103\u001a\u00020\u0019\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00012\u001a\u00102\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u000000j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`1¢\u0006\u0004\b3\u00104¨\u00065"}, m19802d2 = {"T", "", "", "f", "([Ljava/lang/Object;)Ljava/util/List;", "", "", "e", "([I)Ljava/util/List;", "destination", "destinationOffset", "startIndex", "endIndex", "h", "([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;", "", "g", "([B[BIII)[B", "fromIndex", "toIndex", "l", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "k", "([BII)[B", "element", "Lm6/E;", "n", "([Ljava/lang/Object;Ljava/lang/Object;II)V", "m", "([IIII)V", "elements", "t", "([Ljava/lang/Object;[Ljava/lang/Object;)[Ljava/lang/Object;", "p", "([B[B)[B", "r", "([I[I)[I", "", "s", "([J[J)[J", "", "q", "([F[F)[F", "", "u", "([Z[Z)[Z", "v", "([Ljava/lang/Object;)V", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "w", "([Ljava/lang/Object;Ljava/util/Comparator;)V", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/collections/ArraysKt")
public class _ArraysJvm extends Arrays {

    /* JADX INFO: renamed from: n6.l$a */
    /* JADX INFO: compiled from: _ArraysJvm.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"n6/l$a", "Ln6/c;", "", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "isEmpty", "()Z", "element", "b", "(I)Z", "index", "c", "(I)Ljava/lang/Integer;", DateTokenConverter.CONVERTER_KEY, "(I)I", "e", "a", "()I", "size", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends AbstractList<Integer> implements RandomAccess {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int[] f18826i;

        public a(int[] iArr) {
            this.f18826i = iArr;
        }

        @Override // p386n6.AbstractCollection
        /* JADX INFO: renamed from: a */
        public int get_size() {
            return this.f18826i.length;
        }

        /* JADX INFO: renamed from: b */
        public boolean m22154b(int element) {
            return _Arrays.m22160B(this.f18826i, element);
        }

        @Override // p386n6.AbstractList, java.util.List
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(int index) {
            return Integer.valueOf(this.f18826i[index]);
        }

        @Override // p386n6.AbstractCollection, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return m22154b(((Number) obj).intValue());
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        public int m22156d(int element) {
            return _Arrays.m22185R(this.f18826i, element);
        }

        /* JADX INFO: renamed from: e */
        public int m22157e(int element) {
            return _Arrays.m22197d0(this.f18826i, element);
        }

        @Override // p386n6.AbstractList, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return m22156d(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // p386n6.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return this.f18826i.length == 0;
        }

        @Override // p386n6.AbstractList, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return m22157e(((Number) obj).intValue());
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    public static List<Integer> m22135e(int[] iArr) {
        Intrinsics.m19859f(iArr, "<this>");
        return new a(iArr);
    }

    /* JADX INFO: renamed from: f */
    public static <T> List<T> m22136f(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        List<T> listM22224a = ArraysUtilJVM.m22224a(tArr);
        Intrinsics.m19858e(listM22224a, "asList(...)");
        return listM22224a;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m22137g(byte[] bArr, byte[] destination, int i9, int i10, int i11) {
        Intrinsics.m19859f(bArr, "<this>");
        Intrinsics.m19859f(destination, "destination");
        System.arraycopy(bArr, i10, destination, i9, i11 - i10);
        return destination;
    }

    /* JADX INFO: renamed from: h */
    public static <T> T[] m22138h(T[] tArr, T[] destination, int i9, int i10, int i11) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(destination, "destination");
        System.arraycopy(tArr, i10, destination, i9, i11 - i10);
        return destination;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ byte[] m22139i(byte[] bArr, byte[] bArr2, int i9, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i9 = 0;
        }
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = bArr.length;
        }
        return m22137g(bArr, bArr2, i9, i10, i11);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object[] m22140j(Object[] objArr, Object[] objArr2, int i9, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i9 = 0;
        }
        if ((i12 & 4) != 0) {
            i10 = 0;
        }
        if ((i12 & 8) != 0) {
            i11 = objArr.length;
        }
        return m22138h(objArr, objArr2, i9, i10, i11);
    }

    /* JADX INFO: renamed from: k */
    public static byte[] m22141k(byte[] bArr, int i9, int i10) {
        Intrinsics.m19859f(bArr, "<this>");
        ArraysJVM.m22133c(i10, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i9, i10);
        Intrinsics.m19858e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: l */
    public static <T> T[] m22142l(T[] tArr, int i9, int i10) {
        Intrinsics.m19859f(tArr, "<this>");
        ArraysJVM.m22133c(i10, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i9, i10);
        Intrinsics.m19858e(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    /* JADX INFO: renamed from: m */
    public static void m22143m(int[] iArr, int i9, int i10, int i11) {
        Intrinsics.m19859f(iArr, "<this>");
        Arrays.fill(iArr, i10, i11, i9);
    }

    /* JADX INFO: renamed from: n */
    public static final <T> void m22144n(T[] tArr, T t9, int i9, int i10) {
        Intrinsics.m19859f(tArr, "<this>");
        Arrays.fill(tArr, i9, i10, t9);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m22145o(Object[] objArr, Object obj, int i9, int i10, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            i9 = 0;
        }
        if ((i11 & 4) != 0) {
            i10 = objArr.length;
        }
        m22144n(objArr, obj, i9, i10);
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m22146p(byte[] bArr, byte[] elements) {
        Intrinsics.m19859f(bArr, "<this>");
        Intrinsics.m19859f(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, bArrCopyOf, length, length2);
        Intrinsics.m19856c(bArrCopyOf);
        return bArrCopyOf;
    }

    /* JADX INFO: renamed from: q */
    public static float[] m22147q(float[] fArr, float[] elements) {
        Intrinsics.m19859f(fArr, "<this>");
        Intrinsics.m19859f(elements, "elements");
        int length = fArr.length;
        int length2 = elements.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
        System.arraycopy(elements, 0, fArrCopyOf, length, length2);
        Intrinsics.m19856c(fArrCopyOf);
        return fArrCopyOf;
    }

    /* JADX INFO: renamed from: r */
    public static int[] m22148r(int[] iArr, int[] elements) {
        Intrinsics.m19859f(iArr, "<this>");
        Intrinsics.m19859f(elements, "elements");
        int length = iArr.length;
        int length2 = elements.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(elements, 0, iArrCopyOf, length, length2);
        Intrinsics.m19856c(iArrCopyOf);
        return iArrCopyOf;
    }

    /* JADX INFO: renamed from: s */
    public static long[] m22149s(long[] jArr, long[] elements) {
        Intrinsics.m19859f(jArr, "<this>");
        Intrinsics.m19859f(elements, "elements");
        int length = jArr.length;
        int length2 = elements.length;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
        System.arraycopy(elements, 0, jArrCopyOf, length, length2);
        Intrinsics.m19856c(jArrCopyOf);
        return jArrCopyOf;
    }

    /* JADX INFO: renamed from: t */
    public static <T> T[] m22150t(T[] tArr, T[] elements) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(elements, "elements");
        int length = tArr.length;
        int length2 = elements.length;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, length + length2);
        System.arraycopy(elements, 0, tArr2, length, length2);
        Intrinsics.m19856c(tArr2);
        return tArr2;
    }

    /* JADX INFO: renamed from: u */
    public static boolean[] m22151u(boolean[] zArr, boolean[] elements) {
        Intrinsics.m19859f(zArr, "<this>");
        Intrinsics.m19859f(elements, "elements");
        int length = zArr.length;
        int length2 = elements.length;
        boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
        System.arraycopy(elements, 0, zArrCopyOf, length, length2);
        Intrinsics.m19856c(zArrCopyOf);
        return zArrCopyOf;
    }

    /* JADX INFO: renamed from: v */
    public static final <T> void m22152v(T[] tArr) {
        Intrinsics.m19859f(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final <T> void m22153w(T[] tArr, Comparator<? super T> comparator) {
        Intrinsics.m19859f(tArr, "<this>");
        Intrinsics.m19859f(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
