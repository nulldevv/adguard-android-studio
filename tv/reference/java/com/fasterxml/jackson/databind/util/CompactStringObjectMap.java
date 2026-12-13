package com.fasterxml.jackson.databind.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class CompactStringObjectMap implements Serializable {
    private static final CompactStringObjectMap EMPTY = new CompactStringObjectMap(1, 0, new Object[4]);
    private static final long serialVersionUID = 1;
    private final Object[] _hashArea;
    private final int _hashMask;
    private final int _spillCount;

    private CompactStringObjectMap(int i9, int i10, Object[] objArr) {
        this._hashMask = i9;
        this._spillCount = i10;
        this._hashArea = objArr;
    }

    private final Object _find2(String str, int i9, Object obj) {
        if (obj == null) {
            return null;
        }
        int i10 = this._hashMask + 1;
        int i11 = ((i9 >> 1) + i10) << 1;
        Object obj2 = this._hashArea[i11];
        if (str.equals(obj2)) {
            return this._hashArea[i11 + 1];
        }
        if (obj2 != null) {
            int i12 = (i10 + (i10 >> 1)) << 1;
            int i13 = this._spillCount + i12;
            while (i12 < i13) {
                Object obj3 = this._hashArea[i12];
                if (obj3 == str || str.equals(obj3)) {
                    return this._hashArea[i12 + 1];
                }
                i12 += 2;
            }
        }
        return null;
    }

    public static <T> CompactStringObjectMap construct(Map<String, T> map) {
        if (map.isEmpty()) {
            return EMPTY;
        }
        int iFindSize = findSize(map.size());
        int i9 = iFindSize - 1;
        int i10 = (iFindSize >> 1) + iFindSize;
        Object[] objArrCopyOf = new Object[i10 * 2];
        int i11 = 0;
        for (Map.Entry<String, T> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                int iHashCode = key.hashCode() & i9;
                int i12 = iHashCode + iHashCode;
                if (objArrCopyOf[i12] != null) {
                    i12 = ((iHashCode >> 1) + iFindSize) << 1;
                    if (objArrCopyOf[i12] != null) {
                        i12 = (i10 << 1) + i11;
                        i11 += 2;
                        if (i12 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i12] = key;
                objArrCopyOf[i12 + 1] = entry.getValue();
            }
        }
        return new CompactStringObjectMap(i9, i11, objArrCopyOf);
    }

    private static final int findSize(int i9) {
        if (i9 <= 5) {
            return 8;
        }
        if (i9 <= 12) {
            return 16;
        }
        int i10 = 32;
        while (i10 < i9 + (i9 >> 2)) {
            i10 += i10;
        }
        return i10;
    }

    public Object find(String str) {
        int iHashCode = str.hashCode() & this._hashMask;
        int i9 = iHashCode << 1;
        Object obj = this._hashArea[i9];
        return (obj == str || str.equals(obj)) ? this._hashArea[i9 + 1] : _find2(str, iHashCode, obj);
    }

    public Object findCaseInsensitive(String str) {
        int length = this._hashArea.length;
        for (int i9 = 0; i9 < length; i9 += 2) {
            Object obj = this._hashArea[i9];
            if (obj != null && ((String) obj).equalsIgnoreCase(str)) {
                return this._hashArea[i9 + 1];
            }
        }
        return null;
    }

    public List<String> keys() {
        int length = this._hashArea.length;
        ArrayList arrayList = new ArrayList(length >> 2);
        for (int i9 = 0; i9 < length; i9 += 2) {
            Object obj = this._hashArea[i9];
            if (obj != null) {
                arrayList.add((String) obj);
            }
        }
        return arrayList;
    }
}
