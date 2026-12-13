package com.fasterxml.jackson.core.sym;

import androidx.p516lifecycle.C2833e;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class ByteQuadsCanonicalizer {
    private static final int DEFAULT_T_SIZE = 64;
    static final int MAX_ENTRIES_FOR_REUSE = 6000;
    private static final int MAX_T_SIZE = 65536;
    private static final int MIN_HASH_SIZE = 16;
    private static final int MULT = 33;
    private static final int MULT2 = 65599;
    private static final int MULT3 = 31;
    protected int _count;
    protected final boolean _failOnDoS;
    protected int[] _hashArea;
    protected boolean _hashShared;
    protected int _hashSize;
    protected boolean _intern;
    protected int _longNameOffset;
    protected String[] _names;
    protected final ByteQuadsCanonicalizer _parent;
    protected int _secondaryStart;
    protected final int _seed;
    protected int _spilloverEnd;
    protected final AtomicReference<TableInfo> _tableInfo;
    protected int _tertiaryShift;
    protected int _tertiaryStart;

    private ByteQuadsCanonicalizer(int i9, boolean z9, int i10, boolean z10) {
        this._parent = null;
        this._seed = i10;
        this._intern = z9;
        this._failOnDoS = z10;
        int i11 = 16;
        if (i9 < 16) {
            i9 = i11;
        } else if (((i9 - 1) & i9) != 0) {
            while (i11 < i9) {
                i11 += i11;
            }
            i9 = i11;
        }
        this._tableInfo = new AtomicReference<>(TableInfo.createInitial(i9));
    }

    private int _appendLongName(int[] iArr, int i9) {
        int i10 = this._longNameOffset;
        int i11 = i10 + i9;
        int[] iArr2 = this._hashArea;
        if (i11 > iArr2.length) {
            this._hashArea = Arrays.copyOf(this._hashArea, this._hashArea.length + Math.max(i11 - iArr2.length, Math.min(4096, this._hashSize)));
        }
        System.arraycopy(iArr, 0, this._hashArea, i10, i9);
        this._longNameOffset += i9;
        return i10;
    }

    private final int _calcOffset(int i9) {
        return (i9 & (this._hashSize - 1)) << 2;
    }

    public static int _calcTertiaryShift(int i9) {
        int i10 = i9 >> 2;
        if (i10 < 64) {
            return 4;
        }
        if (i10 <= 256) {
            return 5;
        }
        return i10 <= 1024 ? 6 : 7;
    }

    private boolean _checkNeedForRehash() {
        if (this._count <= (this._hashSize >> 1)) {
            return false;
        }
        int i_spilloverStart = (this._spilloverEnd - _spilloverStart()) >> 2;
        int i9 = this._count;
        return i_spilloverStart > ((i9 + 1) >> 7) || ((double) i9) > ((double) this._hashSize) * 0.8d;
    }

    private int _findOffsetForAdd(int i9) {
        int i_calcOffset = _calcOffset(i9);
        int[] iArr = this._hashArea;
        if (iArr[i_calcOffset + 3] == 0) {
            return i_calcOffset;
        }
        if (_checkNeedForRehash()) {
            return _resizeAndFindOffsetForAdd(i9);
        }
        int i10 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        if (iArr[i10 + 3] == 0) {
            return i10;
        }
        int i11 = this._tertiaryStart;
        int i12 = this._tertiaryShift;
        int i13 = i11 + ((i_calcOffset >> (i12 + 2)) << i12);
        int i14 = (1 << i12) + i13;
        while (i13 < i14) {
            if (iArr[i13 + 3] == 0) {
                return i13;
            }
            i13 += 4;
        }
        int i15 = this._spilloverEnd;
        int i16 = i15 + 4;
        this._spilloverEnd = i16;
        if (i16 < (this._hashSize << 3)) {
            return i15;
        }
        if (this._failOnDoS) {
            _reportTooManyCollisions();
        }
        return _resizeAndFindOffsetForAdd(i9);
    }

    private String _findSecondary(int i9, int i10) {
        int i11 = this._tertiaryStart;
        int i12 = this._tertiaryShift;
        int i13 = i11 + ((i9 >> (i12 + 2)) << i12);
        int[] iArr = this._hashArea;
        int i14 = (1 << i12) + i13;
        while (i13 < i14) {
            int i15 = iArr[i13 + 3];
            if (i10 == iArr[i13] && 1 == i15) {
                return this._names[i13 >> 2];
            }
            if (i15 == 0) {
                return null;
            }
            i13 += 4;
        }
        for (int i_spilloverStart = _spilloverStart(); i_spilloverStart < this._spilloverEnd; i_spilloverStart += 4) {
            if (i10 == iArr[i_spilloverStart] && 1 == iArr[i_spilloverStart + 3]) {
                return this._names[i_spilloverStart >> 2];
            }
        }
        return null;
    }

    private int _resizeAndFindOffsetForAdd(int i9) {
        rehash();
        int i_calcOffset = _calcOffset(i9);
        int[] iArr = this._hashArea;
        if (iArr[i_calcOffset + 3] == 0) {
            return i_calcOffset;
        }
        int i10 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        if (iArr[i10 + 3] == 0) {
            return i10;
        }
        int i11 = this._tertiaryStart;
        int i12 = this._tertiaryShift;
        int i13 = i11 + ((i_calcOffset >> (i12 + 2)) << i12);
        int i14 = (1 << i12) + i13;
        while (i13 < i14) {
            if (iArr[i13 + 3] == 0) {
                return i13;
            }
            i13 += 4;
        }
        int i15 = this._spilloverEnd;
        this._spilloverEnd = i15 + 4;
        return i15;
    }

    private final int _spilloverStart() {
        int i9 = this._hashSize;
        return (i9 << 3) - i9;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    /* JADX WARN: Code duplicated, block: B:23:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    private boolean _verifyLongName(int[] iArr, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int[] iArr2 = this._hashArea;
        switch (i9) {
            case 4:
                i11 = 0;
                i15 = i11 + 1;
                i16 = i10 + 1;
                if (iArr[i11] != iArr2[i10]) {
                    return false;
                }
                i17 = i11 + 2;
                i18 = i10 + 2;
                if (iArr[i15] != iArr2[i16]) {
                    return false;
                }
                return iArr[i17] != iArr2[i18] && iArr[i11 + 3] == iArr2[i10 + 3];
            case 5:
                i12 = 0;
                i11 = i12 + 1;
                i19 = i10 + 1;
                if (iArr[i12] != iArr2[i10]) {
                    return false;
                }
                i10 = i19;
                i15 = i11 + 1;
                i16 = i10 + 1;
                if (iArr[i11] != iArr2[i10]) {
                    return false;
                }
                i17 = i11 + 2;
                i18 = i10 + 2;
                if (iArr[i15] != iArr2[i16]) {
                    return false;
                }
                if (iArr[i17] != iArr2[i18]) {
                    return false;
                }
            case 6:
                i13 = 0;
                i12 = i13 + 1;
                i20 = i10 + 1;
                if (iArr[i13] != iArr2[i10]) {
                    return false;
                }
                i10 = i20;
                i11 = i12 + 1;
                i19 = i10 + 1;
                if (iArr[i12] != iArr2[i10]) {
                    return false;
                }
                i10 = i19;
                i15 = i11 + 1;
                i16 = i10 + 1;
                if (iArr[i11] != iArr2[i10]) {
                    return false;
                }
                i17 = i11 + 2;
                i18 = i10 + 2;
                if (iArr[i15] != iArr2[i16]) {
                    return false;
                }
                if (iArr[i17] != iArr2[i18]) {
                    return false;
                }
            case 7:
                i14 = 0;
                i13 = i14 + 1;
                i21 = i10 + 1;
                if (iArr[i14] != iArr2[i10]) {
                    return false;
                }
                i10 = i21;
                i12 = i13 + 1;
                i20 = i10 + 1;
                if (iArr[i13] != iArr2[i10]) {
                    return false;
                }
                i10 = i20;
                i11 = i12 + 1;
                i19 = i10 + 1;
                if (iArr[i12] != iArr2[i10]) {
                    return false;
                }
                i10 = i19;
                i15 = i11 + 1;
                i16 = i10 + 1;
                if (iArr[i11] != iArr2[i10]) {
                    return false;
                }
                i17 = i11 + 2;
                i18 = i10 + 2;
                if (iArr[i15] != iArr2[i16]) {
                    return false;
                }
                if (iArr[i17] != iArr2[i18]) {
                    return false;
                }
            case 8:
                int i22 = i10 + 1;
                if (iArr[0] != iArr2[i10]) {
                    return false;
                }
                i14 = 1;
                i10 = i22;
                i13 = i14 + 1;
                i21 = i10 + 1;
                if (iArr[i14] != iArr2[i10]) {
                    return false;
                }
                i10 = i21;
                i12 = i13 + 1;
                i20 = i10 + 1;
                if (iArr[i13] != iArr2[i10]) {
                    return false;
                }
                i10 = i20;
                i11 = i12 + 1;
                i19 = i10 + 1;
                if (iArr[i12] != iArr2[i10]) {
                    return false;
                }
                i10 = i19;
                i15 = i11 + 1;
                i16 = i10 + 1;
                if (iArr[i11] != iArr2[i10]) {
                    return false;
                }
                i17 = i11 + 2;
                i18 = i10 + 2;
                if (iArr[i15] != iArr2[i16]) {
                    return false;
                }
                if (iArr[i17] != iArr2[i18]) {
                    return false;
                }
            default:
                return _verifyLongName2(iArr, i9, i10);
        }
    }

    private boolean _verifyLongName2(int[] iArr, int i9, int i10) {
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            int i13 = i10 + 1;
            if (iArr[i11] != this._hashArea[i10]) {
                return false;
            }
            if (i12 >= i9) {
                return true;
            }
            i11 = i12;
            i10 = i13;
        }
    }

    private void _verifySharing() {
        if (this._hashShared) {
            int[] iArr = this._hashArea;
            this._hashArea = Arrays.copyOf(iArr, iArr.length);
            String[] strArr = this._names;
            this._names = (String[]) Arrays.copyOf(strArr, strArr.length);
            this._hashShared = false;
        }
    }

    public static ByteQuadsCanonicalizer createRoot() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return createRoot((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    private void mergeChild(TableInfo tableInfo) {
        int i9 = tableInfo.count;
        TableInfo tableInfo2 = this._tableInfo.get();
        if (i9 == tableInfo2.count) {
            return;
        }
        if (i9 > MAX_ENTRIES_FOR_REUSE) {
            tableInfo = TableInfo.createInitial(64);
        }
        C2833e.m9462a(this._tableInfo, tableInfo2, tableInfo);
    }

    private void nukeSymbols(boolean z9) {
        this._count = 0;
        this._spilloverEnd = _spilloverStart();
        this._longNameOffset = this._hashSize << 3;
        if (z9) {
            Arrays.fill(this._hashArea, 0);
            Arrays.fill(this._names, (Object) null);
        }
    }

    private void rehash() {
        this._hashShared = false;
        int[] iArr = this._hashArea;
        String[] strArr = this._names;
        int i9 = this._hashSize;
        int i10 = this._count;
        int i11 = i9 + i9;
        int i12 = this._spilloverEnd;
        if (i11 > 65536) {
            nukeSymbols(true);
            return;
        }
        this._hashArea = new int[iArr.length + (i9 << 3)];
        this._hashSize = i11;
        int i13 = i11 << 2;
        this._secondaryStart = i13;
        this._tertiaryStart = i13 + (i13 >> 1);
        this._tertiaryShift = _calcTertiaryShift(i11);
        this._names = new String[strArr.length << 1];
        nukeSymbols(false);
        int[] iArr2 = new int[16];
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15 += 4) {
            int i16 = iArr[i15 + 3];
            if (i16 != 0) {
                i14++;
                String str = strArr[i15 >> 2];
                if (i16 == 1) {
                    iArr2[0] = iArr[i15];
                    addName(str, iArr2, 1);
                } else if (i16 == 2) {
                    iArr2[0] = iArr[i15];
                    iArr2[1] = iArr[i15 + 1];
                    addName(str, iArr2, 2);
                } else if (i16 != 3) {
                    if (i16 > iArr2.length) {
                        iArr2 = new int[i16];
                    }
                    System.arraycopy(iArr, iArr[i15 + 1], iArr2, 0, i16);
                    addName(str, iArr2, i16);
                } else {
                    iArr2[0] = iArr[i15];
                    iArr2[1] = iArr[i15 + 1];
                    iArr2[2] = iArr[i15 + 2];
                    addName(str, iArr2, 3);
                }
            }
        }
        if (i14 == i10) {
            return;
        }
        throw new IllegalStateException("Failed rehash(): old count=" + i10 + ", copyCount=" + i14);
    }

    public void _reportTooManyCollisions() {
        if (this._hashSize <= 1024) {
            return;
        }
        throw new IllegalStateException("Spill-over slots in symbol table with " + this._count + " entries, hash area of " + this._hashSize + " slots is now full (all " + (this._hashSize >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
    }

    public String addName(String str, int i9) {
        _verifySharing();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        int i_findOffsetForAdd = _findOffsetForAdd(calcHash(i9));
        int[] iArr = this._hashArea;
        iArr[i_findOffsetForAdd] = i9;
        iArr[i_findOffsetForAdd + 3] = 1;
        this._names[i_findOffsetForAdd >> 2] = str;
        this._count++;
        return str;
    }

    public int bucketCount() {
        return this._hashSize;
    }

    public int calcHash(int i9) {
        int i10 = i9 ^ this._seed;
        int i11 = i10 + (i10 >>> 16);
        int i12 = i11 ^ (i11 << 3);
        return i12 + (i12 >>> 12);
    }

    public String findName(int i9) {
        int i_calcOffset = _calcOffset(calcHash(i9));
        int[] iArr = this._hashArea;
        int i10 = iArr[i_calcOffset + 3];
        if (i10 == 1) {
            if (iArr[i_calcOffset] == i9) {
                return this._names[i_calcOffset >> 2];
            }
        } else if (i10 == 0) {
            return null;
        }
        int i11 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        int i12 = iArr[i11 + 3];
        if (i12 == 1) {
            if (iArr[i11] == i9) {
                return this._names[i11 >> 2];
            }
        } else if (i12 == 0) {
            return null;
        }
        return _findSecondary(i_calcOffset, i9);
    }

    public int hashSeed() {
        return this._seed;
    }

    public ByteQuadsCanonicalizer makeChild(int i9) {
        return new ByteQuadsCanonicalizer(this, JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(i9), this._seed, JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(i9), this._tableInfo.get());
    }

    public boolean maybeDirty() {
        return !this._hashShared;
    }

    public int primaryCount() {
        int i9 = this._secondaryStart;
        int i10 = 0;
        for (int i11 = 3; i11 < i9; i11 += 4) {
            if (this._hashArea[i11] != 0) {
                i10++;
            }
        }
        return i10;
    }

    public void release() {
        if (this._parent == null || !maybeDirty()) {
            return;
        }
        this._parent.mergeChild(new TableInfo(this));
        this._hashShared = true;
    }

    public int secondaryCount() {
        int i9 = this._tertiaryStart;
        int i10 = 0;
        for (int i11 = this._secondaryStart + 3; i11 < i9; i11 += 4) {
            if (this._hashArea[i11] != 0) {
                i10++;
            }
        }
        return i10;
    }

    public int size() {
        AtomicReference<TableInfo> atomicReference = this._tableInfo;
        return atomicReference != null ? atomicReference.get().count : this._count;
    }

    public int spilloverCount() {
        return (this._spilloverEnd - _spilloverStart()) >> 2;
    }

    public int tertiaryCount() {
        int i9 = this._tertiaryStart + 3;
        int i10 = this._hashSize + i9;
        int i11 = 0;
        while (i9 < i10) {
            if (this._hashArea[i9] != 0) {
                i11++;
            }
            i9 += 4;
        }
        return i11;
    }

    public String toString() {
        int iPrimaryCount = primaryCount();
        int iSecondaryCount = secondaryCount();
        int iTertiaryCount = tertiaryCount();
        int iSpilloverCount = spilloverCount();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", ByteQuadsCanonicalizer.class.getName(), Integer.valueOf(this._count), Integer.valueOf(this._hashSize), Integer.valueOf(iPrimaryCount), Integer.valueOf(iSecondaryCount), Integer.valueOf(iTertiaryCount), Integer.valueOf(iSpilloverCount), Integer.valueOf(iPrimaryCount + iSecondaryCount + iTertiaryCount + iSpilloverCount), Integer.valueOf(totalCount()));
    }

    public int totalCount() {
        int i9 = this._hashSize << 3;
        int i10 = 0;
        for (int i11 = 3; i11 < i9; i11 += 4) {
            if (this._hashArea[i11] != 0) {
                i10++;
            }
        }
        return i10;
    }

    public int calcHash(int i9, int i10) {
        int i11 = i9 + (i9 >>> 15);
        int i12 = ((i11 ^ (i11 >>> 9)) + (i10 * 33)) ^ this._seed;
        int i13 = i12 + (i12 >>> 16);
        int i14 = i13 ^ (i13 >>> 4);
        return i14 + (i14 << 3);
    }

    public static ByteQuadsCanonicalizer createRoot(int i9) {
        return new ByteQuadsCanonicalizer(64, true, i9, true);
    }

    public int calcHash(int i9, int i10, int i11) {
        int i12 = i9 ^ this._seed;
        int i13 = (((i12 + (i12 >>> 9)) * 31) + i10) * 33;
        int i14 = (i13 + (i13 >>> 15)) ^ i11;
        int i15 = i14 + (i14 >>> 4);
        int i16 = i15 + (i15 >>> 15);
        return i16 ^ (i16 << 9);
    }

    public int calcHash(int[] iArr, int i9) {
        if (i9 >= 4) {
            int i10 = iArr[0] ^ this._seed;
            int i11 = i10 + (i10 >>> 9) + iArr[1];
            int i12 = ((i11 + (i11 >>> 15)) * 33) ^ iArr[2];
            int i13 = i12 + (i12 >>> 4);
            for (int i14 = 3; i14 < i9; i14++) {
                int i15 = iArr[i14];
                i13 += i15 ^ (i15 >> 21);
            }
            int i16 = i13 * MULT2;
            int i17 = i16 + (i16 >>> 19);
            return (i17 << 5) ^ i17;
        }
        throw new IllegalArgumentException();
    }

    private ByteQuadsCanonicalizer(ByteQuadsCanonicalizer byteQuadsCanonicalizer, boolean z9, int i9, boolean z10, TableInfo tableInfo) {
        this._parent = byteQuadsCanonicalizer;
        this._seed = i9;
        this._intern = z9;
        this._failOnDoS = z10;
        this._tableInfo = null;
        this._count = tableInfo.count;
        int i10 = tableInfo.size;
        this._hashSize = i10;
        int i11 = i10 << 2;
        this._secondaryStart = i11;
        this._tertiaryStart = i11 + (i11 >> 1);
        this._tertiaryShift = tableInfo.tertiaryShift;
        this._hashArea = tableInfo.mainHash;
        this._names = tableInfo.names;
        this._spilloverEnd = tableInfo.spilloverEnd;
        this._longNameOffset = tableInfo.longNameOffset;
        this._hashShared = true;
    }

    public static final class TableInfo {
        public final int count;
        public final int longNameOffset;
        public final int[] mainHash;
        public final String[] names;
        public final int size;
        public final int spilloverEnd;
        public final int tertiaryShift;

        public TableInfo(int i9, int i10, int i11, int[] iArr, String[] strArr, int i12, int i13) {
            this.size = i9;
            this.count = i10;
            this.tertiaryShift = i11;
            this.mainHash = iArr;
            this.names = strArr;
            this.spilloverEnd = i12;
            this.longNameOffset = i13;
        }

        public static TableInfo createInitial(int i9) {
            int i10 = i9 << 3;
            return new TableInfo(i9, 0, ByteQuadsCanonicalizer._calcTertiaryShift(i9), new int[i10], new String[i9 << 1], i10 - i9, i10);
        }

        public TableInfo(ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
            this.size = byteQuadsCanonicalizer._hashSize;
            this.count = byteQuadsCanonicalizer._count;
            this.tertiaryShift = byteQuadsCanonicalizer._tertiaryShift;
            this.mainHash = byteQuadsCanonicalizer._hashArea;
            this.names = byteQuadsCanonicalizer._names;
            this.spilloverEnd = byteQuadsCanonicalizer._spilloverEnd;
            this.longNameOffset = byteQuadsCanonicalizer._longNameOffset;
        }
    }

    private String _findSecondary(int i9, int i10, int i11) {
        int i12 = this._tertiaryStart;
        int i13 = this._tertiaryShift;
        int i14 = i12 + ((i9 >> (i13 + 2)) << i13);
        int[] iArr = this._hashArea;
        int i15 = (1 << i13) + i14;
        while (i14 < i15) {
            int i16 = iArr[i14 + 3];
            if (i10 == iArr[i14] && i11 == iArr[i14 + 1] && 2 == i16) {
                return this._names[i14 >> 2];
            }
            if (i16 == 0) {
                return null;
            }
            i14 += 4;
        }
        for (int i_spilloverStart = _spilloverStart(); i_spilloverStart < this._spilloverEnd; i_spilloverStart += 4) {
            if (i10 == iArr[i_spilloverStart] && i11 == iArr[i_spilloverStart + 1] && 2 == iArr[i_spilloverStart + 3]) {
                return this._names[i_spilloverStart >> 2];
            }
        }
        return null;
    }

    public String addName(String str, int i9, int i10) {
        _verifySharing();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        int i_findOffsetForAdd = _findOffsetForAdd(i10 == 0 ? calcHash(i9) : calcHash(i9, i10));
        int[] iArr = this._hashArea;
        iArr[i_findOffsetForAdd] = i9;
        iArr[i_findOffsetForAdd + 1] = i10;
        iArr[i_findOffsetForAdd + 3] = 2;
        this._names[i_findOffsetForAdd >> 2] = str;
        this._count++;
        return str;
    }

    public String findName(int i9, int i10) {
        int i_calcOffset = _calcOffset(calcHash(i9, i10));
        int[] iArr = this._hashArea;
        int i11 = iArr[i_calcOffset + 3];
        if (i11 == 2) {
            if (i9 == iArr[i_calcOffset] && i10 == iArr[i_calcOffset + 1]) {
                return this._names[i_calcOffset >> 2];
            }
        } else if (i11 == 0) {
            return null;
        }
        int i12 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        int i13 = iArr[i12 + 3];
        if (i13 == 2) {
            if (i9 == iArr[i12] && i10 == iArr[i12 + 1]) {
                return this._names[i12 >> 2];
            }
        } else if (i13 == 0) {
            return null;
        }
        return _findSecondary(i_calcOffset, i9, i10);
    }

    private String _findSecondary(int i9, int i10, int i11, int i12) {
        int i13 = this._tertiaryStart;
        int i14 = this._tertiaryShift;
        int i15 = i13 + ((i9 >> (i14 + 2)) << i14);
        int[] iArr = this._hashArea;
        int i16 = (1 << i14) + i15;
        while (i15 < i16) {
            int i17 = iArr[i15 + 3];
            if (i10 == iArr[i15] && i11 == iArr[i15 + 1] && i12 == iArr[i15 + 2] && 3 == i17) {
                return this._names[i15 >> 2];
            }
            if (i17 == 0) {
                return null;
            }
            i15 += 4;
        }
        for (int i_spilloverStart = _spilloverStart(); i_spilloverStart < this._spilloverEnd; i_spilloverStart += 4) {
            if (i10 == iArr[i_spilloverStart] && i11 == iArr[i_spilloverStart + 1] && i12 == iArr[i_spilloverStart + 2] && 3 == iArr[i_spilloverStart + 3]) {
                return this._names[i_spilloverStart >> 2];
            }
        }
        return null;
    }

    public String addName(String str, int i9, int i10, int i11) {
        _verifySharing();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        int i_findOffsetForAdd = _findOffsetForAdd(calcHash(i9, i10, i11));
        int[] iArr = this._hashArea;
        iArr[i_findOffsetForAdd] = i9;
        iArr[i_findOffsetForAdd + 1] = i10;
        iArr[i_findOffsetForAdd + 2] = i11;
        iArr[i_findOffsetForAdd + 3] = 3;
        this._names[i_findOffsetForAdd >> 2] = str;
        this._count++;
        return str;
    }

    public String findName(int i9, int i10, int i11) {
        int i_calcOffset = _calcOffset(calcHash(i9, i10, i11));
        int[] iArr = this._hashArea;
        int i12 = iArr[i_calcOffset + 3];
        if (i12 == 3) {
            if (i9 == iArr[i_calcOffset] && iArr[i_calcOffset + 1] == i10 && iArr[i_calcOffset + 2] == i11) {
                return this._names[i_calcOffset >> 2];
            }
        } else if (i12 == 0) {
            return null;
        }
        int i13 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        int i14 = iArr[i13 + 3];
        if (i14 == 3) {
            if (i9 == iArr[i13] && iArr[i13 + 1] == i10 && iArr[i13 + 2] == i11) {
                return this._names[i13 >> 2];
            }
        } else if (i14 == 0) {
            return null;
        }
        return _findSecondary(i_calcOffset, i9, i10, i11);
    }

    private String _findSecondary(int i9, int i10, int[] iArr, int i11) {
        int i12 = this._tertiaryStart;
        int i13 = this._tertiaryShift;
        int i14 = i12 + ((i9 >> (i13 + 2)) << i13);
        int[] iArr2 = this._hashArea;
        int i15 = (1 << i13) + i14;
        while (i14 < i15) {
            int i16 = iArr2[i14 + 3];
            if (i10 == iArr2[i14] && i11 == i16 && _verifyLongName(iArr, i11, iArr2[i14 + 1])) {
                return this._names[i14 >> 2];
            }
            if (i16 == 0) {
                return null;
            }
            i14 += 4;
        }
        for (int i_spilloverStart = _spilloverStart(); i_spilloverStart < this._spilloverEnd; i_spilloverStart += 4) {
            if (i10 == iArr2[i_spilloverStart] && i11 == iArr2[i_spilloverStart + 3] && _verifyLongName(iArr, i11, iArr2[i_spilloverStart + 1])) {
                return this._names[i_spilloverStart >> 2];
            }
        }
        return null;
    }

    public String addName(String str, int[] iArr, int i9) {
        int i_findOffsetForAdd;
        _verifySharing();
        if (this._intern) {
            str = InternCache.instance.intern(str);
        }
        if (i9 == 1) {
            i_findOffsetForAdd = _findOffsetForAdd(calcHash(iArr[0]));
            int[] iArr2 = this._hashArea;
            iArr2[i_findOffsetForAdd] = iArr[0];
            iArr2[i_findOffsetForAdd + 3] = 1;
        } else if (i9 == 2) {
            i_findOffsetForAdd = _findOffsetForAdd(calcHash(iArr[0], iArr[1]));
            int[] iArr3 = this._hashArea;
            iArr3[i_findOffsetForAdd] = iArr[0];
            iArr3[i_findOffsetForAdd + 1] = iArr[1];
            iArr3[i_findOffsetForAdd + 3] = 2;
        } else if (i9 != 3) {
            int iCalcHash = calcHash(iArr, i9);
            i_findOffsetForAdd = _findOffsetForAdd(iCalcHash);
            this._hashArea[i_findOffsetForAdd] = iCalcHash;
            int i_appendLongName = _appendLongName(iArr, i9);
            int[] iArr4 = this._hashArea;
            iArr4[i_findOffsetForAdd + 1] = i_appendLongName;
            iArr4[i_findOffsetForAdd + 3] = i9;
        } else {
            int i_findOffsetForAdd2 = _findOffsetForAdd(calcHash(iArr[0], iArr[1], iArr[2]));
            int[] iArr5 = this._hashArea;
            iArr5[i_findOffsetForAdd2] = iArr[0];
            iArr5[i_findOffsetForAdd2 + 1] = iArr[1];
            iArr5[i_findOffsetForAdd2 + 2] = iArr[2];
            iArr5[i_findOffsetForAdd2 + 3] = 3;
            i_findOffsetForAdd = i_findOffsetForAdd2;
        }
        this._names[i_findOffsetForAdd >> 2] = str;
        this._count++;
        return str;
    }

    public String findName(int[] iArr, int i9) {
        if (i9 < 4) {
            if (i9 == 1) {
                return findName(iArr[0]);
            }
            if (i9 == 2) {
                return findName(iArr[0], iArr[1]);
            }
            if (i9 != 3) {
                return "";
            }
            return findName(iArr[0], iArr[1], iArr[2]);
        }
        int iCalcHash = calcHash(iArr, i9);
        int i_calcOffset = _calcOffset(iCalcHash);
        int[] iArr2 = this._hashArea;
        int i10 = iArr2[i_calcOffset + 3];
        if (iCalcHash == iArr2[i_calcOffset] && i10 == i9 && _verifyLongName(iArr, i9, iArr2[i_calcOffset + 1])) {
            return this._names[i_calcOffset >> 2];
        }
        if (i10 == 0) {
            return null;
        }
        int i11 = this._secondaryStart + ((i_calcOffset >> 3) << 2);
        int i12 = iArr2[i11 + 3];
        if (iCalcHash == iArr2[i11] && i12 == i9 && _verifyLongName(iArr, i9, iArr2[i11 + 1])) {
            return this._names[i11 >> 2];
        }
        return _findSecondary(i_calcOffset, iCalcHash, iArr, i9);
    }
}
