package ch.qos.logback.core.joran.spi;

import ch.qos.logback.core.joran.spi.ElementPath;
import java.util.List;
import java.util.Locale;

public class ElementSelector extends ElementPath {
    public ElementSelector() {
    }

    public ElementSelector(String string2) {
        super(string2);
    }

    public ElementSelector(List list) {
        super(list);
    }

    private boolean equalityCheck(String string2, String string3) {
        return string2.equalsIgnoreCase(string3);
    }

    public boolean equals(Object object) {
        if (object != null && object instanceof ElementSelector) {
            if (((ElementPath)(object = (ElementSelector)object)).size() != this.size()) {
                return false;
            }
            int n2 = this.size();
            for (int i3 = 0; i3 < n2; ++i3) {
                if (this.equalityCheck(this.get(i3), ((ElementPath)object).get(i3))) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean fullPathMatch(ElementPath elementPath) {
        if (elementPath.size() != this.size()) {
            return false;
        }
        int n2 = this.size();
        for (int i3 = 0; i3 < n2; ++i3) {
            if (this.equalityCheck(this.get(i3), elementPath.get(i3))) continue;
            return false;
        }
        return true;
    }

    public int getPrefixMatchLength(ElementPath elementPath) {
        int n2 = 0;
        if (elementPath == null) {
            return 0;
        }
        int n3 = this.partList.size();
        int n4 = elementPath.partList.size();
        if (n3 != 0 && n4 != 0) {
            if (n3 <= n4) {
                n4 = n3;
            }
            n3 = 0;
            while (n2 < n4 && this.equalityCheck((String)this.partList.get(n2), (String)elementPath.partList.get(n2))) {
                ++n3;
                ++n2;
            }
            return n3;
        }
        return 0;
    }

    public int getTailMatchLength(ElementPath elementPath) {
        int n2 = 0;
        int n3 = 0;
        if (elementPath == null) {
            return 0;
        }
        int n4 = this.partList.size();
        int n5 = elementPath.partList.size();
        int n6 = n2;
        if (n4 != 0) {
            if (n5 == 0) {
                n6 = n2;
            } else {
                n2 = n4 <= n5 ? n4 : n5;
                int n7 = 1;
                while (true) {
                    n6 = n3;
                    if (n7 > n2) break;
                    n6 = n3++;
                    if (!this.equalityCheck((String)this.partList.get(n4 - n7), (String)elementPath.partList.get(n5 - n7))) break;
                    ++n7;
                }
            }
        }
        return n6;
    }

    public int hashCode() {
        int n2 = this.size();
        int n3 = 0;
        for (int i3 = 0; i3 < n2; ++i3) {
            n3 ^= this.get(i3).toLowerCase(Locale.US).hashCode();
        }
        return n3;
    }

    public boolean isContainedIn(ElementPath elementPath) {
        if (elementPath == null) {
            return false;
        }
        return elementPath.toStableString().contains(this.toStableString());
    }
}
