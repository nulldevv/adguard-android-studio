package p415q5;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import p425r5.BitArray;
import p425r5.CharacterSetECI;

/* JADX INFO: renamed from: q5.d, reason: use source file name */
/* JADX INFO: compiled from: HighLevelEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HighLevelEncoder {

    /* JADX INFO: renamed from: c */
    public static final String[] f19866c = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: d */
    public static final int[][] f19867d = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: e */
    public static final int[][] f19868e;

    /* JADX INFO: renamed from: f */
    public static final int[][] f19869f;

    /* JADX INFO: renamed from: a */
    public final byte[] f19870a;

    /* JADX INFO: renamed from: b */
    public final Charset f19871b;

    /* JADX INFO: renamed from: q5.d$a */
    /* JADX INFO: compiled from: HighLevelEncoder.java */
    public class a implements Comparator<State5> {
        public a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(State5 state5, State5 state6) {
            return state5.m23527f() - state6.m23527f();
        }
    }

    static {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 5, 256);
        f19868e = iArr;
        iArr[0][32] = 1;
        for (int i9 = 65; i9 <= 90; i9++) {
            f19868e[0][i9] = i9 - 63;
        }
        f19868e[1][32] = 1;
        for (int i10 = 97; i10 <= 122; i10++) {
            f19868e[1][i10] = i10 - 95;
        }
        f19868e[2][32] = 1;
        for (int i11 = 48; i11 <= 57; i11++) {
            f19868e[2][i11] = i11 - 46;
        }
        int[] iArr2 = f19868e[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i12 = 0; i12 < 28; i12++) {
            f19868e[3][iArr3[i12]] = i12;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i13 = 0; i13 < 31; i13++) {
            int i14 = iArr4[i13];
            if (i14 > 0) {
                f19868e[4][i14] = i13;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 6, 6);
        f19869f = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f19869f;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public HighLevelEncoder(byte[] bArr, Charset charset) {
        this.f19870a = bArr;
        this.f19871b = charset;
    }

    /* JADX INFO: renamed from: b */
    public static Collection<State5> m23515b(Iterable<State5> iterable) {
        LinkedList linkedList = new LinkedList();
        for (State5 state5 : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedList.addFirst(state5);
                    break;
                }
                State5 state6 = (State5) it.next();
                if (state6.m23529h(state5)) {
                    break;
                }
                if (state5.m23529h(state6)) {
                    it.remove();
                }
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: d */
    public static void m23516d(State5 state5, int i9, int i10, Collection<State5> collection) {
        State5 state5M23525d = state5.m23525d(i9);
        collection.add(state5M23525d.m23530i(4, i10));
        if (state5.m23528g() != 4) {
            collection.add(state5M23525d.m23531j(4, i10));
        }
        if (i10 == 3 || i10 == 4) {
            collection.add(state5M23525d.m23530i(2, 16 - i10).m23530i(2, 1));
        }
        if (state5.m23526e() > 0) {
            collection.add(state5.m23523a(i9).m23523a(i9 + 1));
        }
    }

    /* JADX INFO: renamed from: f */
    public static Collection<State5> m23517f(Iterable<State5> iterable, int i9, int i10) {
        LinkedList linkedList = new LinkedList();
        Iterator<State5> it = iterable.iterator();
        while (it.hasNext()) {
            m23516d(it.next(), i9, i10, linkedList);
        }
        return m23515b(linkedList);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX INFO: renamed from: a */
    public BitArray m23518a() {
        int i9;
        State5 state5M23524b = State5.f19875f;
        Charset charset = this.f19871b;
        if (charset != null) {
            CharacterSetECI characterSetECI = CharacterSetECI.getCharacterSetECI(charset);
            if (characterSetECI == null) {
                throw new IllegalArgumentException("No ECI code for character set " + this.f19871b);
            }
            state5M23524b = state5M23524b.m23524b(characterSetECI.getValue());
        }
        Collection<State5> collectionSingletonList = Collections.singletonList(state5M23524b);
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f19870a;
            if (i10 >= bArr.length) {
                return ((State5) Collections.min(collectionSingletonList, new a())).m23532k(this.f19870a);
            }
            int i11 = i10 + 1;
            byte b9 = i11 < bArr.length ? bArr[i11] : (byte) 0;
            byte b10 = bArr[i10];
            if (b10 != 13) {
                if (b10 != 44) {
                    if (b10 != 46) {
                        if (b10 == 58 && b9 == 32) {
                            i9 = 5;
                        } else {
                            i9 = 0;
                        }
                    } else if (b9 == 32) {
                        i9 = 3;
                    } else {
                        i9 = 0;
                    }
                } else if (b9 == 32) {
                    i9 = 4;
                } else {
                    i9 = 0;
                }
            } else if (b9 == 10) {
                i9 = 2;
            } else {
                i9 = 0;
            }
            if (i9 > 0) {
                collectionSingletonList = m23517f(collectionSingletonList, i10, i9);
                i10 = i11;
            } else {
                collectionSingletonList = m23520e(collectionSingletonList, i10);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m23519c(State5 state5, int i9, Collection<State5> collection) {
        char c9 = (char) (this.f19870a[i9] & 255);
        boolean z9 = f19868e[state5.m23528g()][c9] > 0;
        State5 state5M23525d = null;
        for (int i10 = 0; i10 <= 4; i10++) {
            int i11 = f19868e[i10][c9];
            if (i11 > 0) {
                if (state5M23525d == null) {
                    state5M23525d = state5.m23525d(i9);
                }
                if (!z9 || i10 == state5.m23528g() || i10 == 2) {
                    collection.add(state5M23525d.m23530i(i10, i11));
                }
                if (!z9 && f19869f[state5.m23528g()][i10] >= 0) {
                    collection.add(state5M23525d.m23531j(i10, i11));
                }
            }
        }
        if (state5.m23526e() > 0 || f19868e[state5.m23528g()][c9] == 0) {
            collection.add(state5.m23523a(i9));
        }
    }

    /* JADX INFO: renamed from: e */
    public final Collection<State5> m23520e(Iterable<State5> iterable, int i9) {
        LinkedList linkedList = new LinkedList();
        Iterator<State5> it = iterable.iterator();
        while (it.hasNext()) {
            m23519c(it.next(), i9, linkedList);
        }
        return m23515b(linkedList);
    }
}
