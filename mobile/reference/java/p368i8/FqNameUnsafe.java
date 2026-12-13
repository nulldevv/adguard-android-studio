package p368i8;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import p334f7._Arrays;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: i8.d, reason: use source file name */
/* JADX INFO: compiled from: FqNameUnsafe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FqNameUnsafe {

    /* JADX INFO: renamed from: e */
    public static final Name2 f33761e = Name2.m29899m("<root>");

    /* JADX INFO: renamed from: f */
    public static final Pattern f33762f = Pattern.compile("\\.");

    /* JADX INFO: renamed from: g */
    public static final Function1<String, Name2> f33763g = new a();

    /* JADX INFO: renamed from: a */
    public final String f33764a;

    /* JADX INFO: renamed from: b */
    public transient FqName f33765b;

    /* JADX INFO: renamed from: c */
    public transient FqNameUnsafe f33766c;

    /* JADX INFO: renamed from: d */
    public transient Name2 f33767d;

    /* JADX INFO: renamed from: i8.d$a */
    /* JADX INFO: compiled from: FqNameUnsafe.java */
    public static class a implements Function1<String, Name2> {
        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Name2 invoke(String str) {
            return Name2.m29896i(str);
        }
    }

    public FqNameUnsafe(String str, FqName fqName) {
        if (str == null) {
            m29874a(0);
        }
        if (fqName == null) {
            m29874a(1);
        }
        this.f33764a = str;
        this.f33765b = fqName;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29874a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                i11 = 2;
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        if (i10 != 1) {
            switch (i10) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 18:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = Action.NAME_ATTRIBUTE;
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "other";
                    break;
                case 17:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 18:
                objArr[1] = "toString";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
            case 16:
                objArr[2] = "startsWith";
                break;
            case 17:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 18:
                throw new IllegalStateException(str2);
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: m */
    public static FqNameUnsafe m29875m(Name2 name2) {
        if (name2 == null) {
            m29874a(17);
        }
        return new FqNameUnsafe(name2.m29900d(), FqName.f33758c.m29873j(), name2);
    }

    /* JADX INFO: renamed from: b */
    public String m29876b() {
        String str = this.f33764a;
        if (str == null) {
            m29874a(4);
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public FqNameUnsafe m29877c(Name2 name2) {
        String strM29900d;
        if (name2 == null) {
            m29874a(9);
        }
        if (m29879e()) {
            strM29900d = name2.m29900d();
        } else {
            strM29900d = this.f33764a + "." + name2.m29900d();
        }
        return new FqNameUnsafe(strM29900d, this, name2);
    }

    /* JADX INFO: renamed from: d */
    public final void m29878d() {
        int iLastIndexOf = this.f33764a.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f33767d = Name2.m29896i(this.f33764a.substring(iLastIndexOf + 1));
            this.f33766c = new FqNameUnsafe(this.f33764a.substring(0, iLastIndexOf));
        } else {
            this.f33767d = Name2.m29896i(this.f33764a);
            this.f33766c = FqName.f33758c.m29873j();
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m29879e() {
        return this.f33764a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqNameUnsafe) && this.f33764a.equals(((FqNameUnsafe) obj).f33764a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m29880f() {
        return this.f33765b != null || m29876b().indexOf(60) < 0;
    }

    /* JADX INFO: renamed from: g */
    public FqNameUnsafe m29881g() {
        FqNameUnsafe fqNameUnsafe = this.f33766c;
        if (fqNameUnsafe != null) {
            if (fqNameUnsafe == null) {
                m29874a(7);
            }
            return fqNameUnsafe;
        }
        if (m29879e()) {
            throw new IllegalStateException("root");
        }
        m29878d();
        FqNameUnsafe fqNameUnsafe2 = this.f33766c;
        if (fqNameUnsafe2 == null) {
            m29874a(8);
        }
        return fqNameUnsafe2;
    }

    /* JADX INFO: renamed from: h */
    public List<Name2> m29882h() {
        List<Name2> listEmptyList = m29879e() ? Collections.emptyList() : _Arrays.m28500h0(f33762f.split(this.f33764a), f33763g);
        if (listEmptyList == null) {
            m29874a(14);
        }
        return listEmptyList;
    }

    public int hashCode() {
        return this.f33764a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Name2 m29883i() {
        Name2 name2 = this.f33767d;
        if (name2 != null) {
            if (name2 == null) {
                m29874a(10);
            }
            return name2;
        }
        if (m29879e()) {
            throw new IllegalStateException("root");
        }
        m29878d();
        Name2 name3 = this.f33767d;
        if (name3 == null) {
            m29874a(11);
        }
        return name3;
    }

    /* JADX INFO: renamed from: j */
    public Name2 m29884j() {
        if (m29879e()) {
            Name2 name2 = f33761e;
            if (name2 == null) {
                m29874a(12);
            }
            return name2;
        }
        Name2 name2M29883i = m29883i();
        if (name2M29883i == null) {
            m29874a(13);
        }
        return name2M29883i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m29885k(Name2 name2) {
        if (name2 == null) {
            m29874a(15);
        }
        if (m29879e()) {
            return false;
        }
        int iIndexOf = this.f33764a.indexOf(46);
        String strM29900d = name2.m29900d();
        String str = this.f33764a;
        if (iIndexOf == -1) {
            iIndexOf = Math.max(str.length(), strM29900d.length());
        }
        return str.regionMatches(0, strM29900d, 0, iIndexOf);
    }

    /* JADX INFO: renamed from: l */
    public FqName m29886l() {
        FqName fqName = this.f33765b;
        if (fqName != null) {
            if (fqName == null) {
                m29874a(5);
            }
            return fqName;
        }
        FqName fqName2 = new FqName(this);
        this.f33765b = fqName2;
        return fqName2;
    }

    public String toString() {
        String strM29900d = m29879e() ? f33761e.m29900d() : this.f33764a;
        if (strM29900d == null) {
            m29874a(18);
        }
        return strM29900d;
    }

    public FqNameUnsafe(String str) {
        if (str == null) {
            m29874a(2);
        }
        this.f33764a = str;
    }

    public FqNameUnsafe(String str, FqNameUnsafe fqNameUnsafe, Name2 name2) {
        if (str == null) {
            m29874a(3);
        }
        this.f33764a = str;
        this.f33766c = fqNameUnsafe;
        this.f33767d = name2;
    }
}
