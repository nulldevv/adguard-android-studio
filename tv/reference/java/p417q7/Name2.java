package p417q7;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: renamed from: q7.f, reason: use source file name */
/* JADX INFO: compiled from: Name.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Name2 implements Comparable<Name2> {

    /* JADX INFO: renamed from: e */
    public final String f19907e;

    /* JADX INFO: renamed from: i */
    public final boolean f19908i;

    public Name2(String str, boolean z9) {
        if (str == null) {
            m23592d(0);
        }
        this.f19907e = str;
        this.f19908i = z9;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m23592d(int i9) {
        String str = (i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4) ? 2 : 3];
        if (i9 == 1 || i9 == 2 || i9 == 3 || i9 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = Action.NAME_ATTRIBUTE;
        }
        if (i9 == 1) {
            objArr[1] = "asString";
        } else if (i9 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i9 == 3 || i9 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i9) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 1 && i9 != 2 && i9 != 3 && i9 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: i */
    public static Name2 m23593i(String str) {
        if (str == null) {
            m23592d(9);
        }
        return str.startsWith("<") ? m23596m(str) : m23594j(str);
    }

    /* JADX INFO: renamed from: j */
    public static Name2 m23594j(String str) {
        if (str == null) {
            m23592d(5);
        }
        return new Name2(str, false);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m23595l(String str) {
        if (str == null) {
            m23592d(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static Name2 m23596m(String str) {
        if (str == null) {
            m23592d(8);
        }
        if (str.startsWith("<")) {
            return new Name2(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    /* JADX INFO: renamed from: e */
    public String m23597e() {
        String str = this.f19907e;
        if (str == null) {
            m23592d(1);
        }
        return str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Name2)) {
            return false;
        }
        Name2 name2 = (Name2) obj;
        return this.f19908i == name2.f19908i && this.f19907e.equals(name2.f19907e);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(Name2 name2) {
        return this.f19907e.compareTo(name2.f19907e);
    }

    /* JADX INFO: renamed from: g */
    public String m23599g() {
        if (this.f19908i) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strM23597e = m23597e();
        if (strM23597e == null) {
            m23592d(2);
        }
        return strM23597e;
    }

    public int hashCode() {
        return (this.f19907e.hashCode() * 31) + (this.f19908i ? 1 : 0);
    }

    /* JADX INFO: renamed from: k */
    public boolean m23600k() {
        return this.f19908i;
    }

    public String toString() {
        return this.f19907e;
    }
}
