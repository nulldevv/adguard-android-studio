package com.fasterxml.jackson.core.sym;

import androidx.lifecycle.e;
import com.fasterxml.jackson.core.JsonFactory$Feature;
import com.fasterxml.jackson.core.sym.ByteQuadsCanonicalizer$TableInfo;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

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
    protected final AtomicReference _tableInfo;
    protected int _tertiaryShift;
    protected int _tertiaryStart;

    private ByteQuadsCanonicalizer(int number, boolean flag, int number2, boolean flag2) {
        this._parent = null;
        this._seed = number2;
        this._intern = flag;
        this._failOnDoS = flag2;
        byte octet = 16;
        if (number < 16) {
            number2 = octet;
        } else {
            number2 = number;
            if ((number - 1 & number) != 0) {
                while (true) {
                    number2 = octet;
                    if (octet >= number) {
                        break;
                    }

                    octet += octet;
                }
            }
        }

        this._tableInfo = new AtomicReference(ByteQuadsCanonicalizer$TableInfo.createInitial(number2));
    }

    private ByteQuadsCanonicalizer(ByteQuadsCanonicalizer byteQuadsCanonicalizer, boolean flag, int number, boolean flag2, ByteQuadsCanonicalizer$TableInfo tableInfo) {
        this._parent = byteQuadsCanonicalizer;
        this._seed = number;
        this._intern = flag;
        this._failOnDoS = flag2;
        this._tableInfo = null;
        this._count = tableInfo.count;
        number = tableInfo.size;
        this._hashSize = number;
        number <<= 2;
        this._secondaryStart = number;
        this._tertiaryStart = number + (number >> 1);
        this._tertiaryShift = tableInfo.tertiaryShift;
        this._hashArea = tableInfo.mainHash;
        this._names = tableInfo.names;
        this._spilloverEnd = tableInfo.spilloverEnd;
        this._longNameOffset = tableInfo.longNameOffset;
        this._hashShared = true;
    }

    private int _appendLongName(int[] indices, int number) {
        int number2 = this._longNameOffset;
        int number3 = number2 + number;
        int[] indices2 = this._hashArea;
        if (number3 > indices2.length) {
            int number4 = indices2.length;
            int number5 = Math.min(4096, this._hashSize);
            int number6 = this._hashArea.length;
            number4 = Math.max(number3 - number4, number5);
            this._hashArea = Arrays.copyOf(this._hashArea, number6 + number4);
        }

        System.arraycopy(indices, 0, this._hashArea, number2, number);
        this._longNameOffset += number;
        return number2;
    }

    private final int _calcOffset(int number) {
        return (number & this._hashSize - 1) << 2;
    }

    public static int _calcTertiaryShift(int number) {
        number >>= 2;
        if (number < 64) {
            return 4;
        } else if (number <= 256) {
            return 5;
        } else {
            return number <= 1024 ? 6 : 7;
        }
    }

    private boolean _checkNeedForRehash() {
        if (this._count > this._hashSize >> 1) {
            int number = this._spilloverEnd;
            int number2 = this._spilloverStart();
            int number3 = this._count;
            if (number - number2 >> 2 > number3 + 1 >> 7 || number3 > this._hashSize * 0.8) {
                return true;
            }
        }

        return false;
    }

    private int _findOffsetForAdd(int number) {
        int number2 = this._calcOffset(number);
        int[] indices = this._hashArea;
        if (indices[number2 + 3] == 0) {
            return number2;
        } else if (this._checkNeedForRehash()) {
            return this._resizeAndFindOffsetForAdd(number);
        } else {
            int number3 = this._secondaryStart + (number2 >> 3 << 2);
            if (indices[number3 + 3] == 0) {
                return number3;
            } else {
                number3 = this._tertiaryStart;
                int number4 = this._tertiaryShift;
                number3 += number2 >> number4 + 2 << number4;

                for (int index = number3; index < (1 << number4) + number3; index += 4) {
                    if (indices[index + 3] == 0) {
                        return index;
                    }
                }

                number2 = this._spilloverEnd;
                number3 = number2 + 4;
                this._spilloverEnd = number3;
                if (number3 >= this._hashSize << 3) {
                    if (this._failOnDoS) {
                        this._reportTooManyCollisions();
                    }

                    return this._resizeAndFindOffsetForAdd(number);
                } else {
                    return number2;
                }
            }
        }
    }

    private String _findSecondary(int number, int number2) {
        int number3 = this._tertiaryStart;
        int number4 = this._tertiaryShift;
        number3 += number >> number4 + 2 << number4;
        int[] indices = this._hashArea;

        for (int index = number3; index < (1 << number4) + number3; index += 4) {
            int number5 = indices[index + 3];
            if (number2 == indices[index] && 1 == number5) {
                return this._names[index >> 2];
            }

            if (number5 == 0) {
                return null;
            }
        }

        for (int index2 = this._spilloverStart(); index2 < this._spilloverEnd; index2 += 4) {
            if (number2 == indices[index2] && 1 == indices[index2 + 3]) {
                return this._names[index2 >> 2];
            }
        }

        return null;
    }

    private String _findSecondary(int number, int number2, int number3) {
        int number4 = this._tertiaryStart;
        int number5 = this._tertiaryShift;
        number4 += number >> number5 + 2 << number5;
        int[] indices = this._hashArea;

        for (int index = number4; index < (1 << number5) + number4; index += 4) {
            int number6 = indices[index + 3];
            if (number2 == indices[index] && number3 == indices[index + 1] && 2 == number6) {
                return this._names[index >> 2];
            }

            if (number6 == 0) {
                return null;
            }
        }

        for (int index2 = this._spilloverStart(); index2 < this._spilloverEnd; index2 += 4) {
            if (number2 == indices[index2] && number3 == indices[index2 + 1] && 2 == indices[index2 + 3]) {
                return this._names[index2 >> 2];
            }
        }

        return null;
    }

    private String _findSecondary(int number, int number2, int number3, int number4) {
        int number5 = this._tertiaryStart;
        int number6 = this._tertiaryShift;
        number5 += number >> number6 + 2 << number6;
        int[] indices = this._hashArea;

        for (int index = number5; index < (1 << number6) + number5; index += 4) {
            int number7 = indices[index + 3];
            if (number2 == indices[index] && number3 == indices[index + 1] && number4 == indices[index + 2] && 3 == number7) {
                return this._names[index >> 2];
            }

            if (number7 == 0) {
                return null;
            }
        }

        for (int index2 = this._spilloverStart(); index2 < this._spilloverEnd; index2 += 4) {
            if (number2 == indices[index2] && number3 == indices[index2 + 1] && number4 == indices[index2 + 2] && 3 == indices[index2 + 3]) {
                return this._names[index2 >> 2];
            }
        }

        return null;
    }

    private String _findSecondary(int number, int number2, int[] indices, int number3) {
        int number4 = this._tertiaryStart;
        int number5 = this._tertiaryShift;
        number4 += number >> number5 + 2 << number5;
        int[] indices2 = this._hashArea;

        for (int index = number4; index < (1 << number5) + number4; index += 4) {
            int number6 = indices2[index + 3];
            if (number2 == indices2[index] && number3 == number6 && this._verifyLongName(indices, number3, indices2[index + 1])) {
                return this._names[index >> 2];
            }

            if (number6 == 0) {
                return null;
            }
        }

        for (int index2 = this._spilloverStart(); index2 < this._spilloverEnd; index2 += 4) {
            if (number2 == indices2[index2] && number3 == indices2[index2 + 3] && this._verifyLongName(indices, number3, indices2[index2 + 1])) {
                return this._names[index2 >> 2];
            }
        }

        return null;
    }

    private int _resizeAndFindOffsetForAdd(int number) {
        this.rehash();
        number = this._calcOffset(number);
        int[] indices = this._hashArea;
        if (indices[number + 3] == 0) {
            return number;
        } else {
            int number2 = this._secondaryStart + (number >> 3 << 2);
            if (indices[number2 + 3] == 0) {
                return number2;
            } else {
                number2 = this._tertiaryStart;
                int number3 = this._tertiaryShift;
                number2 += number >> number3 + 2 << number3;

                for (int index = number2; index < (1 << number3) + number2; index += 4) {
                    if (indices[index + 3] == 0) {
                        return index;
                    }
                }

                number = this._spilloverEnd;
                this._spilloverEnd = number + 4;
                return number;
            }
        }
    }

    private final int _spilloverStart() {
        int number = this._hashSize;
        return (number << 3) - number;
    }

    private boolean _verifyLongName(int[] indices, int number, int number2) {
        int[] indices2;
        label72: {
            label66: {
                label67: {
                    indices2 = this._hashArea;
                    byte octet;
                    switch (number) {
                        case 4:
                            number = 0;
                            break label72;
                        case 5:
                            number = 0;
                            break label66;
                        case 6:
                            number = 0;
                            break label67;
                        case 7:
                            octet = 0;
                            break;
                        case 8:
                            if (indices[0] != indices2[number2]) {
                                return false;
                            }

                            octet = 1;
                            number2++;
                            break;
                        default:
                            return this._verifyLongName2(indices, number, number2);
                    }

                    int number3 = octet + 1;
                    if (indices[octet] != indices2[number2]) {
                        return false;
                    }

                    number2++;
                    number = number3;
                }

                int number4 = number + 1;
                if (indices[number] != indices2[number2]) {
                    return false;
                }

                number2++;
                number = number4;
            }

            int number5 = number + 1;
            if (indices[number] != indices2[number2]) {
                return false;
            }

            number2++;
            number = number5;
        }

        if (indices[number] != indices2[number2]) {
            return false;
        } else if (indices[number + 1] != indices2[number2 + 1]) {
            return false;
        } else {
            return indices[number + 2] != indices2[number2 + 2] ? false : indices[number + 3] == indices2[number2 + 3];
        }
    }

    private boolean _verifyLongName2(int[] indices, int number, int number2) {
        int number3 = 0;

        while (true) {
            int number4 = number3 + 1;
            if (indices[number3] != this._hashArea[number2]) {
                return false;
            }

            if (number4 >= number) {
                return true;
            }

            number3 = number4;
            number2++;
        }
    }

    private void _verifySharing() {
        if (this._hashShared) {
            int[] indices = this._hashArea;
            this._hashArea = Arrays.copyOf(indices, indices.length);
            String[] strings = this._names;
            this._names = (String[])Arrays.copyOf((Object[])strings, strings.length);
            this._hashShared = false;
        }
    }

    public static ByteQuadsCanonicalizer createRoot() {
        long number = System.currentTimeMillis();
        return createRoot((int)number + (int)(number >>> 32) | 1);
    }

    public static ByteQuadsCanonicalizer createRoot(int number) {
        return new ByteQuadsCanonicalizer(64, true, number, true);
    }

    private void mergeChild(ByteQuadsCanonicalizer$TableInfo tableInfo) {
        int number = tableInfo.count;
        ByteQuadsCanonicalizer$TableInfo tableInfo2 = (ByteQuadsCanonicalizer$TableInfo)this._tableInfo.get();
        if (number != tableInfo2.count) {
            if (number > 6000) {
                tableInfo = ByteQuadsCanonicalizer$TableInfo.createInitial(64);
            }

            e.a(this._tableInfo, tableInfo2, tableInfo);
        }
    }

    private void nukeSymbols(boolean flag) {
        this._count = 0;
        this._spilloverEnd = this._spilloverStart();
        this._longNameOffset = this._hashSize << 3;
        if (flag) {
            Arrays.fill(this._hashArea, 0);
            Arrays.fill(this._names, null);
        }
    }

    private void rehash() {
        this._hashShared = false;
        int[] indices = this._hashArea;
        String[] strings = this._names;
        int number = this._hashSize;
        int number2 = this._count;
        int number3 = number + number;
        int number4 = this._spilloverEnd;
        if (number3 > 65536) {
            this.nukeSymbols(true);
        } else {
            this._hashArea = new int[indices.length + (number << 3)];
            this._hashSize = number3;
            number = number3 << 2;
            this._secondaryStart = number;
            this._tertiaryStart = number + (number >> 1);
            this._tertiaryShift = _calcTertiaryShift(number3);
            this._names = new String[strings.length << 1];
            this.nukeSymbols(false);
            int[] indices2 = new int[16];
            byte octet = 0;
            number = 0;

            while (octet < number4) {
                int number5 = indices[octet + 3];
                int[] indices3;
                if (number5 == 0) {
                    indices3 = indices2;
                } else {
                    number++;
                    String text = strings[octet >> 2];
                    if (number5 != 1) {
                        if (number5 != 2) {
                            if (number5 != 3) {
                                indices3 = indices2;
                                if (number5 > indices2.length) {
                                    indices3 = new int[number5];
                                }

                                System.arraycopy(indices, indices[octet + 1], indices3, 0, number5);
                                this.addName(text, indices3, number5);
                            } else {
                                indices2[0] = indices[octet];
                                indices2[1] = indices[octet + 1];
                                indices2[2] = indices[octet + 2];
                                this.addName(text, indices2, 3);
                                indices3 = indices2;
                            }
                        } else {
                            indices2[0] = indices[octet];
                            indices2[1] = indices[octet + 1];
                            this.addName(text, indices2, 2);
                            indices3 = indices2;
                        }
                    } else {
                        indices2[0] = indices[octet];
                        this.addName(text, indices2, 1);
                        indices3 = indices2;
                    }
                }

                octet += 4;
                indices2 = indices3;
            }

            if (number != number2) {
                StringBuilder builder = new StringBuilder();
                builder.append("Failed rehash(): old count=");
                builder.append(number2);
                builder.append(", copyCount=");
                builder.append(number);
                throw new IllegalStateException(builder.toString());
            }
        }
    }

    public void _reportTooManyCollisions() {
        if (this._hashSize > 1024) {
            StringBuilder builder = new StringBuilder();
            builder.append("Spill-over slots in symbol table with ");
            builder.append(this._count);
            builder.append(" entries, hash area of ");
            builder.append(this._hashSize);
            builder.append(" slots is now full (all ");
            builder.append(this._hashSize >> 3);
            builder.append(
                " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`"
            );
            throw new IllegalStateException(builder.toString());
        }
    }

    public String addName(String text, int number) {
        this._verifySharing();
        String text2 = text;
        if (this._intern) {
            text2 = InternCache.instance.intern(text);
        }

        int number2 = this._findOffsetForAdd(this.calcHash(number));
        int[] indices = this._hashArea;
        indices[number2] = number;
        indices[number2 + 3] = 1;
        this._names[number2 >> 2] = text2;
        this._count++;
        return text2;
    }

    public String addName(String text, int number, int number2) {
        this._verifySharing();
        String text2 = text;
        if (this._intern) {
            text2 = InternCache.instance.intern(text);
        }

        int number3;
        if (number2 == 0) {
            number3 = this.calcHash(number);
        } else {
            number3 = this.calcHash(number, number2);
        }

        number3 = this._findOffsetForAdd(number3);
        int[] indices = this._hashArea;
        indices[number3] = number;
        indices[number3 + 1] = number2;
        indices[number3 + 3] = 2;
        this._names[number3 >> 2] = text2;
        this._count++;
        return text2;
    }

    public String addName(String text, int number, int number2, int number3) {
        this._verifySharing();
        String text2 = text;
        if (this._intern) {
            text2 = InternCache.instance.intern(text);
        }

        int number4 = this._findOffsetForAdd(this.calcHash(number, number2, number3));
        int[] indices = this._hashArea;
        indices[number4] = number;
        indices[number4 + 1] = number2;
        indices[number4 + 2] = number3;
        indices[number4 + 3] = 3;
        this._names[number4 >> 2] = text2;
        this._count++;
        return text2;
    }

    public String addName(String text, int[] indices, int number) {
        this._verifySharing();
        String text2 = text;
        if (this._intern) {
            text2 = InternCache.instance.intern(text);
        }

        if (number != 1) {
            if (number != 2) {
                if (number != 3) {
                    int number2 = this.calcHash(indices, number);
                    int number3 = this._findOffsetForAdd(number2);
                    this._hashArea[number3] = number2;
                    number2 = this._appendLongName(indices, number);
                    int[] indices2 = this._hashArea;
                    indices2[number3 + 1] = number2;
                    indices2[number3 + 3] = number;
                    number = number3;
                } else {
                    number = this._findOffsetForAdd(this.calcHash(indices[0], indices[1], indices[2]));
                    int[] indices3 = this._hashArea;
                    indices3[number] = indices[0];
                    indices3[number + 1] = indices[1];
                    indices3[number + 2] = indices[2];
                    indices3[number + 3] = 3;
                }
            } else {
                number = this._findOffsetForAdd(this.calcHash(indices[0], indices[1]));
                int[] indices4 = this._hashArea;
                indices4[number] = indices[0];
                indices4[number + 1] = indices[1];
                indices4[number + 3] = 2;
            }
        } else {
            number = this._findOffsetForAdd(this.calcHash(indices[0]));
            int[] indices5 = this._hashArea;
            indices5[number] = indices[0];
            indices5[number + 3] = 1;
        }

        this._names[number >> 2] = text2;
        this._count++;
        return text2;
    }

    public int bucketCount() {
        return this._hashSize;
    }

    public int calcHash(int number) {
        number ^= this._seed;
        number += number >>> 16;
        number ^= number << 3;
        return number + (number >>> 12);
    }

    public int calcHash(int number, int number2) {
        number += number >>> 15;
        number = (number ^ number >>> 9) + number2 * 33 ^ this._seed;
        number += number >>> 16;
        number ^= number >>> 4;
        return number + (number << 3);
    }

    public int calcHash(int number, int number2, int number3) {
        number ^= this._seed;
        number = ((number + (number >>> 9)) * 31 + number2) * 33;
        number = number + (number >>> 15) ^ number3;
        number += number >>> 4;
        number += number >>> 15;
        return number ^ number << 9;
    }

    public int calcHash(int[] indices, int number) {
        if (number < 4) {
            throw new IllegalArgumentException();
        } else {
            int number2 = indices[0] ^ this._seed;
            number2 = number2 + (number2 >>> 9) + indices[1];
            number2 = (number2 + (number2 >>> 15)) * 33 ^ indices[2];
            int number3 = number2 + (number2 >>> 4);

            for (int index = 3; index < number; index++) {
                int number4 = indices[index];
                number3 += number4 ^ number4 >> 21;
            }

            number = number3 * 65599;
            number += number >>> 19;
            return number << 5 ^ number;
        }
    }

    public String findName(int number) {
        int number2 = this._calcOffset(this.calcHash(number));
        int[] indices = this._hashArea;
        int number3 = indices[number2 + 3];
        if (number3 == 1) {
            if (indices[number2] == number) {
                return this._names[number2 >> 2];
            }
        } else if (number3 == 0) {
            return null;
        }

        number3 = this._secondaryStart + (number2 >> 3 << 2);
        int number4 = indices[number3 + 3];
        if (number4 == 1) {
            if (indices[number3] == number) {
                return this._names[number3 >> 2];
            }
        } else if (number4 == 0) {
            return null;
        }

        return this._findSecondary(number2, number);
    }

    public String findName(int number, int number2) {
        int number3 = this._calcOffset(this.calcHash(number, number2));
        int[] indices = this._hashArea;
        int number4 = indices[number3 + 3];
        if (number4 == 2) {
            if (number == indices[number3] && number2 == indices[number3 + 1]) {
                return this._names[number3 >> 2];
            }
        } else if (number4 == 0) {
            return null;
        }

        int number5 = this._secondaryStart + (number3 >> 3 << 2);
        number4 = indices[number5 + 3];
        if (number4 == 2) {
            if (number == indices[number5] && number2 == indices[number5 + 1]) {
                return this._names[number5 >> 2];
            }
        } else if (number4 == 0) {
            return null;
        }

        return this._findSecondary(number3, number, number2);
    }

    public String findName(int number, int number2, int number3) {
        int number4 = this._calcOffset(this.calcHash(number, number2, number3));
        int[] indices = this._hashArea;
        int number5 = indices[number4 + 3];
        if (number5 == 3) {
            if (number == indices[number4] && indices[number4 + 1] == number2 && indices[number4 + 2] == number3) {
                return this._names[number4 >> 2];
            }
        } else if (number5 == 0) {
            return null;
        }

        int number6 = this._secondaryStart + (number4 >> 3 << 2);
        number5 = indices[number6 + 3];
        if (number5 == 3) {
            if (number == indices[number6] && indices[number6 + 1] == number2 && indices[number6 + 2] == number3) {
                return this._names[number6 >> 2];
            }
        } else if (number5 == 0) {
            return null;
        }

        return this._findSecondary(number4, number, number2, number3);
    }

    public String findName(int[] indices, int number) {
        if (number < 4) {
            if (number != 1) {
                if (number != 2) {
                    return number != 3 ? "" : this.findName(indices[0], indices[1], indices[2]);
                } else {
                    return this.findName(indices[0], indices[1]);
                }
            } else {
                return this.findName(indices[0]);
            }
        } else {
            int number2 = this.calcHash(indices, number);
            int number3 = this._calcOffset(number2);
            int[] indices2 = this._hashArea;
            int number4 = indices2[number3 + 3];
            if (number2 == indices2[number3] && number4 == number && this._verifyLongName(indices, number, indices2[number3 + 1])) {
                return this._names[number3 >> 2];
            } else if (number4 == 0) {
                return null;
            } else {
                number4 = this._secondaryStart + (number3 >> 3 << 2);
                int number5 = indices2[number4 + 3];
                return number2 == indices2[number4] && number5 == number && this._verifyLongName(indices, number, indices2[number4 + 1])
                    ? this._names[number4 >> 2]
                    : this._findSecondary(number3, number2, indices, number);
            }
        }
    }

    public int hashSeed() {
        return this._seed;
    }

    public ByteQuadsCanonicalizer makeChild(int number) {
        return new ByteQuadsCanonicalizer(
            this,
            JsonFactory$Feature.INTERN_FIELD_NAMES.enabledIn(number),
            this._seed,
            JsonFactory$Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(number),
            (ByteQuadsCanonicalizer$TableInfo)this._tableInfo.get()
        );
    }

    public boolean maybeDirty() {
        return this._hashShared ^ true;
    }

    public int primaryCount() {
        int number = this._secondaryStart;
        int number2 = 0;
        byte octet = 3;

        while (octet < number) {
            int number3 = number2;
            if (this._hashArea[octet] != 0) {
                number3 = number2 + 1;
            }

            octet += 4;
            number2 = number3;
        }

        return number2;
    }

    public void release() {
        if (this._parent != null && this.maybeDirty()) {
            this._parent.mergeChild(new ByteQuadsCanonicalizer$TableInfo(this));
            this._hashShared = true;
        }
    }

    public int secondaryCount() {
        int number = this._secondaryStart + 3;
        int number2 = this._tertiaryStart;
        int number3 = 0;

        while (number < number2) {
            int number4 = number3;
            if (this._hashArea[number] != 0) {
                number4 = number3 + 1;
            }

            number += 4;
            number3 = number4;
        }

        return number3;
    }

    public int size() {
        AtomicReference atomicReference = this._tableInfo;
        return atomicReference != null ? ((ByteQuadsCanonicalizer$TableInfo)atomicReference.get()).count : this._count;
    }

    public int spilloverCount() {
        return this._spilloverEnd - this._spilloverStart() >> 2;
    }

    public int tertiaryCount() {
        int number = this._tertiaryStart + 3;
        int number2 = this._hashSize;
        int number3 = 0;
        int number4 = number;

        while (number4 < number2 + number) {
            int number5 = number3;
            if (this._hashArea[number4] != 0) {
                number5 = number3 + 1;
            }

            number4 += 4;
            number3 = number5;
        }

        return number3;
    }

    public String toString() {
        int number = this.primaryCount();
        int number2 = this.secondaryCount();
        int number3 = this.tertiaryCount();
        int number4 = this.spilloverCount();
        int number5 = this.totalCount();
        return String.format(
            "[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]",
            ByteQuadsCanonicalizer.class.getName(),
            this._count,
            this._hashSize,
            number,
            number2,
            number3,
            number4,
            number + number2 + number3 + number4,
            number5
        );
    }

    public int totalCount() {
        int number = this._hashSize;
        byte octet = 3;
        int number2 = 0;

        while (octet < number << 3) {
            int number3 = number2;
            if (this._hashArea[octet] != 0) {
                number3 = number2 + 1;
            }

            octet += 4;
            number2 = number3;
        }

        return number2;
    }
}
