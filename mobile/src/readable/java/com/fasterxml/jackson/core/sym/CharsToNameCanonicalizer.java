package com.fasterxml.jackson.core.sym;

import androidx.lifecycle.e;
import com.fasterxml.jackson.core.JsonFactory$Feature;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$Bucket;
import com.fasterxml.jackson.core.sym.CharsToNameCanonicalizer$TableInfo;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;

public final class CharsToNameCanonicalizer {
    private static final int DEFAULT_T_SIZE = 64;
    public static final int HASH_MULT = 33;
    static final int MAX_COLL_CHAIN_LENGTH = 100;
    static final int MAX_ENTRIES_FOR_REUSE = 12000;
    private static final int MAX_T_SIZE = 65536;
    protected CharsToNameCanonicalizer$Bucket[] _buckets;
    protected boolean _canonicalize;
    protected final int _flags;
    protected boolean _hashShared;
    protected int _indexMask;
    protected int _longestCollisionList;
    protected BitSet _overflows;
    protected final CharsToNameCanonicalizer _parent;
    protected final int _seed;
    protected int _size;
    protected int _sizeThreshold;
    protected String[] _symbols;
    protected final AtomicReference _tableInfo;

    private CharsToNameCanonicalizer(int number) {
        this._parent = null;
        this._seed = number;
        this._canonicalize = true;
        this._flags = -1;
        this._hashShared = false;
        this._longestCollisionList = 0;
        this._tableInfo = new AtomicReference(CharsToNameCanonicalizer$TableInfo.createInitial(64));
    }

    private CharsToNameCanonicalizer(CharsToNameCanonicalizer charsToNameCanonicalizer, int number, int number2, CharsToNameCanonicalizer$TableInfo tableInfo) {
        this._parent = charsToNameCanonicalizer;
        this._seed = number2;
        this._tableInfo = null;
        this._flags = number;
        this._canonicalize = JsonFactory$Feature.CANONICALIZE_FIELD_NAMES.enabledIn(number);
        String[] strings = tableInfo.symbols;
        this._symbols = strings;
        this._buckets = tableInfo.buckets;
        this._size = tableInfo.size;
        this._longestCollisionList = tableInfo.longestCollisionList;
        number = strings.length;
        this._sizeThreshold = _thresholdSize(number);
        this._indexMask = number - 1;
        this._hashShared = true;
    }

    private String _addSymbol(char[] characters, int number, int number2, int number3, int number4) {
        if (this._hashShared) {
            this.copyArrays();
            this._hashShared = false;
        } else if (this._size >= this._sizeThreshold) {
            this.rehash();
            number4 = this._hashToIndex(this.calcHash(characters, number, number2));
        }

        String text = new String(characters, number, number2);
        String text2 = text;
        if (JsonFactory$Feature.INTERN_FIELD_NAMES.enabledIn(this._flags)) {
            text2 = InternCache.instance.intern(text);
        }

        this._size++;
        String[] strings = this._symbols;
        if (strings[number4] == null) {
            strings[number4] = text2;
        } else {
            number2 = number4 >> 1;
            CharsToNameCanonicalizer$Bucket bucket = new CharsToNameCanonicalizer$Bucket(text2, this._buckets[number2]);
            number = bucket.length;
            if (number > 100) {
                this._handleSpillOverflow(number2, bucket, number4);
            } else {
                this._buckets[number2] = bucket;
                this._longestCollisionList = Math.max(number, this._longestCollisionList);
            }
        }

        return text2;
    }

    private String _findSymbol2(char[] characters, int number, int number2, CharsToNameCanonicalizer$Bucket bucket) {
        while (bucket != null) {
            String text = bucket.has(characters, number, number2);
            if (text != null) {
                return text;
            }

            bucket = bucket.next;
        }

        return null;
    }

    private void _handleSpillOverflow(int number, CharsToNameCanonicalizer$Bucket bucket, int number2) {
        BitSet bitSet = this._overflows;
        if (bitSet == null) {
            bitSet = new BitSet();
            this._overflows = bitSet;
            bitSet.set(number);
        } else if (bitSet.get(number)) {
            if (JsonFactory$Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(this._flags)) {
                this.reportTooManyCollisions(100);
            }

            this._canonicalize = false;
        } else {
            this._overflows.set(number);
        }

        this._symbols[number2] = bucket.symbol;
        this._buckets[number] = null;
        this._size = this._size - bucket.length;
        this._longestCollisionList = -1;
    }

    private static int _thresholdSize(int number) {
        return number - (number >> 2);
    }

    private void copyArrays() {
        String[] strings = this._symbols;
        this._symbols = (String[])Arrays.copyOf((Object[])strings, strings.length);
        CharsToNameCanonicalizer$Bucket[] values = this._buckets;
        this._buckets = (CharsToNameCanonicalizer$Bucket[])Arrays.copyOf((Object[])values, values.length);
    }

    public static CharsToNameCanonicalizer createRoot() {
        long number = System.currentTimeMillis();
        return createRoot((int)number + (int)(number >>> 32) | 1);
    }

    public static CharsToNameCanonicalizer createRoot(int number) {
        return new CharsToNameCanonicalizer(number);
    }

    private void mergeChild(CharsToNameCanonicalizer$TableInfo tableInfo) {
        int number = tableInfo.size;
        CharsToNameCanonicalizer$TableInfo tableInfo2 = (CharsToNameCanonicalizer$TableInfo)this._tableInfo.get();
        if (number != tableInfo2.size) {
            if (number > 12000) {
                tableInfo = CharsToNameCanonicalizer$TableInfo.createInitial(64);
            }

            e.a(this._tableInfo, tableInfo2, tableInfo);
        }
    }

    private void rehash() {
        String[] strings = this._symbols;
        int number = strings.length;
        int number2 = number + number;
        byte octet = 0;
        if (number2 > 65536) {
            this._size = 0;
            this._canonicalize = false;
            this._symbols = new String[64];
            this._buckets = new CharsToNameCanonicalizer$Bucket[32];
            this._indexMask = 63;
            this._hashShared = false;
        } else {
            CharsToNameCanonicalizer$Bucket[] values = this._buckets;
            this._symbols = new String[number2];
            this._buckets = new CharsToNameCanonicalizer$Bucket[number2 >> 1];
            this._indexMask = number2 - 1;
            this._sizeThreshold = _thresholdSize(number2);
            int number3 = 0;
            int number4 = 0;
            number2 = number4;

            while (number3 < number) {
                String text = strings[number3];
                int number5 = number4;
                int number6 = number2;
                if (text != null) {
                    number5 = number4 + 1;
                    number4 = this._hashToIndex(this.calcHash(text));
                    String[] strings2 = this._symbols;
                    if (strings2[number4] == null) {
                        strings2[number4] = text;
                        number6 = number2;
                    } else {
                        number4 >>= 1;
                        CharsToNameCanonicalizer$Bucket bucket = new CharsToNameCanonicalizer$Bucket(text, this._buckets[number4]);
                        this._buckets[number4] = bucket;
                        number6 = Math.max(number2, bucket.length);
                    }
                }

                number3++;
                number4 = number5;
                number2 = number6;
            }

            number3 = number2;
            int number7 = number4;
            number2 = octet;

            while (number2 < number >> 1) {
                CharsToNameCanonicalizer$Bucket bucket2 = values[number2];
                number4 = number3;

                for (number3 = number7; bucket2 != null; bucket2 = bucket2.next) {
                    number3++;
                    String text2 = bucket2.symbol;
                    number7 = this._hashToIndex(this.calcHash(text2));
                    String[] strings3 = this._symbols;
                    if (strings3[number7] == null) {
                        strings3[number7] = text2;
                    } else {
                        number7 >>= 1;
                        CharsToNameCanonicalizer$Bucket bucket3 = new CharsToNameCanonicalizer$Bucket(text2, this._buckets[number7]);
                        this._buckets[number7] = bucket3;
                        number4 = Math.max(number4, bucket3.length);
                    }
                }

                number2++;
                number7 = number3;
                number3 = number4;
            }

            this._longestCollisionList = number3;
            this._overflows = null;
            if (number7 != this._size) {
                throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", this._size, number7));
            }
        }
    }

    public int _hashToIndex(int number) {
        number += number >>> 15;
        number ^= number << 7;
        return number + (number >>> 3) & this._indexMask;
    }

    public int bucketCount() {
        return this._symbols.length;
    }

    public int calcHash(String text) {
        int number = text.length();
        int number2 = this._seed;

        for (int index = 0; index < number; index++) {
            number2 = number2 * 33 + text.charAt(index);
        }

        int number3 = number2;
        if (number2 == 0) {
            number3 = 1;
        }

        return number3;
    }

    public int calcHash(char[] characters, int number, int number2) {
        int number3 = this._seed;

        for (int index = number; index < number2 + number; index++) {
            number3 = number3 * 33 + characters[index];
        }

        number = number3;
        if (number3 == 0) {
            number = 1;
        }

        return number;
    }

    public int collisionCount() {
        CharsToNameCanonicalizer$Bucket[] values = this._buckets;
        int number = values.length;
        int number2 = 0;
        int number3 = 0;

        while (number2 < number) {
            CharsToNameCanonicalizer$Bucket bucket = values[number2];
            int number4 = number3;
            if (bucket != null) {
                number4 = number3 + bucket.length;
            }

            number2++;
            number3 = number4;
        }

        return number3;
    }

    public String findSymbol(char[] characters, int number, int number2, int number3) {
        if (number2 < 1) {
            return "";
        } else if (!this._canonicalize) {
            return new String(characters, number, number2);
        } else {
            int number4 = this._hashToIndex(number3);
            String text = this._symbols[number4];
            if (text != null) {
                if (text.length() == number2) {
                    int number5 = 0;

                    while (text.charAt(number5) == characters[number + number5]) {
                        int number6 = number5 + 1;
                        number5 = number6;
                        if (number6 == number2) {
                            return text;
                        }
                    }
                }

                CharsToNameCanonicalizer$Bucket bucket = this._buckets[number4 >> 1];
                if (bucket != null) {
                    String text2 = bucket.has(characters, number, number2);
                    if (text2 != null) {
                        return text2;
                    }

                    text = this._findSymbol2(characters, number, number2, bucket.next);
                    if (text != null) {
                        return text;
                    }
                }
            }

            return this._addSymbol(characters, number, number2, number3, number4);
        }
    }

    public int hashSeed() {
        return this._seed;
    }

    public CharsToNameCanonicalizer makeChild(int number) {
        return new CharsToNameCanonicalizer(this, number, this._seed, (CharsToNameCanonicalizer$TableInfo)this._tableInfo.get());
    }

    public int maxCollisionLength() {
        return this._longestCollisionList;
    }

    public boolean maybeDirty() {
        return this._hashShared ^ true;
    }

    public void release() {
        if (this.maybeDirty()) {
            CharsToNameCanonicalizer charsToNameCanonicalizer = this._parent;
            if (charsToNameCanonicalizer != null && this._canonicalize) {
                charsToNameCanonicalizer.mergeChild(new CharsToNameCanonicalizer$TableInfo(this));
                this._hashShared = true;
            }
        }
    }

    public void reportTooManyCollisions(int number) {
        StringBuilder builder = new StringBuilder();
        builder.append("Longest collision chain in symbol table (of size ");
        builder.append(this._size);
        builder.append(") now exceeds maximum, ");
        builder.append(number);
        builder.append(" -- suspect a DoS attack based on hash collisions");
        throw new IllegalStateException(builder.toString());
    }

    public int size() {
        AtomicReference atomicReference = this._tableInfo;
        return atomicReference != null ? ((CharsToNameCanonicalizer$TableInfo)atomicReference.get()).size : this._size;
    }

    public void verifyInternalConsistency() {
        int number = this._symbols.length;
        byte octet = 0;
        int number2 = 0;
        int number3 = 0;

        while (number2 < number) {
            int number4 = number3;
            if (this._symbols[number2] != null) {
                number4 = number3 + 1;
            }

            number2++;
            number3 = number4;
        }

        number2 = number3;

        for (int index = octet; index < number >> 1; index++) {
            for (CharsToNameCanonicalizer$Bucket bucket = this._buckets[index]; bucket != null; bucket = bucket.next) {
                number2++;
            }
        }

        if (number2 != this._size) {
            throw new IllegalStateException(String.format("Internal error: expected internal size %d vs calculated count %d", this._size, number2));
        }
    }
}
