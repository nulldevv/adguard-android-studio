package p368i8;

import ch.qos.logback.core.joran.action.Action;

/* JADX INFO: renamed from: i8.f, reason: use source file name */
/* JADX INFO: compiled from: Name.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Name2 implements Comparable<Name2> {

    /* JADX INFO: renamed from: e */
    public final String f33769e;

    /* JADX INFO: renamed from: i */
    public final boolean f33770i;

    public Name2(String str, boolean z9) {
        if (str == null) {
            m29895c(0);
        }
        this.f33769e = str;
        this.f33770i = z9;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m29895c(int i10) {
        String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = Action.NAME_ATTRIBUTE;
        }
        if (i10 == 1) {
            objArr[1] = "asString";
        } else if (i10 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i10) {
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
        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: i */
    public static Name2 m29896i(String str) {
        if (str == null) {
            m29895c(9);
        }
        return str.startsWith("<") ? m29899m(str) : m29897j(str);
    }

    /* JADX INFO: renamed from: j */
    public static Name2 m29897j(String str) {
        if (str == null) {
            m29895c(5);
        }
        return new Name2(str, false);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m29898l(String str) {
        if (str == null) {
            m29895c(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static Name2 m29899m(String str) {
        if (str == null) {
            m29895c(8);
        }
        if (str.startsWith("<")) {
            return new Name2(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    /* JADX INFO: renamed from: d */
    public String m29900d() {
        String str = this.f33769e;
        if (str == null) {
            m29895c(1);
        }
        return str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int compareTo(Name2 name2) {
        return this.f33769e.compareTo(name2.f33769e);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Name2)) {
            return false;
        }
        Name2 name2 = (Name2) obj;
        return this.f33770i == name2.f33770i && this.f33769e.equals(name2.f33769e);
    }

    /* JADX INFO: renamed from: f */
    public String m29902f() {
        if (this.f33770i) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strM29900d = m29900d();
        if (strM29900d == null) {
            m29895c(2);
        }
        return strM29900d;
    }

    public int hashCode() {
        return (this.f33769e.hashCode() * 31) + (this.f33770i ? 1 : 0);
    }

    /* JADX INFO: renamed from: k */
    public boolean m29903k() {
        return this.f33770i;
    }

    public String toString() {
        return this.f33769e;
    }
}
