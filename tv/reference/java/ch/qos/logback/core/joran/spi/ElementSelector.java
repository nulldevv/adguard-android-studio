package ch.qos.logback.core.joran.spi;

import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class ElementSelector extends ElementPath {
    public ElementSelector() {
    }

    private boolean equalityCheck(String str, String str2) {
        return str.equalsIgnoreCase(str2);
    }

    @Override // ch.qos.logback.core.joran.spi.ElementPath
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ElementSelector)) {
            return false;
        }
        ElementSelector elementSelector = (ElementSelector) obj;
        if (elementSelector.size() != size()) {
            return false;
        }
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (!equalityCheck(get(i9), elementSelector.get(i9))) {
                return false;
            }
        }
        return true;
    }

    public boolean fullPathMatch(ElementPath elementPath) {
        if (elementPath.size() != size()) {
            return false;
        }
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (!equalityCheck(get(i9), elementPath.get(i9))) {
                return false;
            }
        }
        return true;
    }

    public int getPrefixMatchLength(ElementPath elementPath) {
        if (elementPath == null) {
            return 0;
        }
        int size = this.partList.size();
        int size2 = elementPath.partList.size();
        if (size == 0 || size2 == 0) {
            return 0;
        }
        if (size > size2) {
            size = size2;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < size && equalityCheck(this.partList.get(i10), elementPath.partList.get(i10)); i10++) {
            i9++;
        }
        return i9;
    }

    public int getTailMatchLength(ElementPath elementPath) {
        int i9 = 0;
        if (elementPath == null) {
            return 0;
        }
        int size = this.partList.size();
        int size2 = elementPath.partList.size();
        if (size != 0 && size2 != 0) {
            int i10 = size <= size2 ? size : size2;
            for (int i11 = 1; i11 <= i10 && equalityCheck(this.partList.get(size - i11), elementPath.partList.get(size2 - i11)); i11++) {
                i9++;
            }
        }
        return i9;
    }

    public int hashCode() {
        int size = size();
        int iHashCode = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iHashCode ^= get(i9).toLowerCase(Locale.US).hashCode();
        }
        return iHashCode;
    }

    public boolean isContainedIn(ElementPath elementPath) {
        if (elementPath == null) {
            return false;
        }
        return elementPath.toStableString().contains(toStableString());
    }

    public ElementSelector(String str) {
        super(str);
    }

    public ElementSelector(List<String> list) {
        super(list);
    }
}
