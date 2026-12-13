package p417q7;

import ch.qos.logback.core.joran.action.Action;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import p386n6._Arrays;
import p522kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: q7.d, reason: use source file name */
/* JADX INFO: compiled from: FqNameUnsafe.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FqNameUnsafe {

    /* JADX INFO: renamed from: e */
    public static final Name2 f19899e = Name2.m23596m("<root>");

    /* JADX INFO: renamed from: f */
    public static final Pattern f19900f = Pattern.compile("\\.");

    /* JADX INFO: renamed from: g */
    public static final Function1<String, Name2> f19901g = new a();

    /* JADX INFO: renamed from: a */
    public final String f19902a;

    /* JADX INFO: renamed from: b */
    public transient FqName f19903b;

    /* JADX INFO: renamed from: c */
    public transient FqNameUnsafe f19904c;

    /* JADX INFO: renamed from: d */
    public transient Name2 f19905d;

    /* JADX INFO: renamed from: q7.d$a */
    /* JADX INFO: compiled from: FqNameUnsafe.java */
    public static class a implements Function1<String, Name2> {
        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Name2 invoke(String str) {
            return Name2.m23593i(str);
        }
    }

    public FqNameUnsafe(String str, FqName fqName) {
        if (str == null) {
            m23571a(0);
        }
        if (fqName == null) {
            m23571a(1);
        }
        this.f19902a = str;
        this.f19903b = fqName;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m23571a(int i9) {
        String str;
        int i10;
        switch (i9) {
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
        switch (i9) {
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
                i10 = 2;
                break;
            case 9:
            case 15:
            case 16:
            case 17:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        if (i9 != 1) {
            switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
    public static FqNameUnsafe m23572m(Name2 name2) {
        if (name2 == null) {
            m23571a(17);
        }
        return new FqNameUnsafe(name2.m23597e(), FqName.f19896c.m23570j(), name2);
    }

    /* JADX INFO: renamed from: b */
    public String m23573b() {
        String str = this.f19902a;
        if (str == null) {
            m23571a(4);
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public FqNameUnsafe m23574c(Name2 name2) {
        String strM23597e;
        if (name2 == null) {
            m23571a(9);
        }
        if (m23576e()) {
            strM23597e = name2.m23597e();
        } else {
            strM23597e = this.f19902a + "." + name2.m23597e();
        }
        return new FqNameUnsafe(strM23597e, this, name2);
    }

    /* JADX INFO: renamed from: d */
    public final void m23575d() {
        int iLastIndexOf = this.f19902a.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            this.f19905d = Name2.m23593i(this.f19902a.substring(iLastIndexOf + 1));
            this.f19904c = new FqNameUnsafe(this.f19902a.substring(0, iLastIndexOf));
        } else {
            this.f19905d = Name2.m23593i(this.f19902a);
            this.f19904c = FqName.f19896c.m23570j();
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m23576e() {
        return this.f19902a.isEmpty();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqNameUnsafe) && this.f19902a.equals(((FqNameUnsafe) obj).f19902a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m23577f() {
        return this.f19903b != null || m23573b().indexOf(60) < 0;
    }

    /* JADX INFO: renamed from: g */
    public FqNameUnsafe m23578g() {
        FqNameUnsafe fqNameUnsafe = this.f19904c;
        if (fqNameUnsafe != null) {
            if (fqNameUnsafe == null) {
                m23571a(7);
            }
            return fqNameUnsafe;
        }
        if (m23576e()) {
            throw new IllegalStateException("root");
        }
        m23575d();
        FqNameUnsafe fqNameUnsafe2 = this.f19904c;
        if (fqNameUnsafe2 == null) {
            m23571a(8);
        }
        return fqNameUnsafe2;
    }

    /* JADX INFO: renamed from: h */
    public List<Name2> m23579h() {
        List<Name2> listEmptyList = m23576e() ? Collections.emptyList() : _Arrays.m22198e0(f19900f.split(this.f19902a), f19901g);
        if (listEmptyList == null) {
            m23571a(14);
        }
        return listEmptyList;
    }

    public int hashCode() {
        return this.f19902a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Name2 m23580i() {
        Name2 name2 = this.f19905d;
        if (name2 != null) {
            if (name2 == null) {
                m23571a(10);
            }
            return name2;
        }
        if (m23576e()) {
            throw new IllegalStateException("root");
        }
        m23575d();
        Name2 name3 = this.f19905d;
        if (name3 == null) {
            m23571a(11);
        }
        return name3;
    }

    /* JADX INFO: renamed from: j */
    public Name2 m23581j() {
        if (m23576e()) {
            Name2 name2 = f19899e;
            if (name2 == null) {
                m23571a(12);
            }
            return name2;
        }
        Name2 name2M23580i = m23580i();
        if (name2M23580i == null) {
            m23571a(13);
        }
        return name2M23580i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m23582k(Name2 name2) {
        if (name2 == null) {
            m23571a(15);
        }
        if (m23576e()) {
            return false;
        }
        int iIndexOf = this.f19902a.indexOf(46);
        String strM23597e = name2.m23597e();
        String str = this.f19902a;
        if (iIndexOf == -1) {
            iIndexOf = Math.max(str.length(), strM23597e.length());
        }
        return str.regionMatches(0, strM23597e, 0, iIndexOf);
    }

    /* JADX INFO: renamed from: l */
    public FqName m23583l() {
        FqName fqName = this.f19903b;
        if (fqName != null) {
            if (fqName == null) {
                m23571a(5);
            }
            return fqName;
        }
        FqName fqName2 = new FqName(this);
        this.f19903b = fqName2;
        return fqName2;
    }

    public String toString() {
        String strM23597e = m23576e() ? f19899e.m23597e() : this.f19902a;
        if (strM23597e == null) {
            m23571a(18);
        }
        return strM23597e;
    }

    public FqNameUnsafe(String str) {
        if (str == null) {
            m23571a(2);
        }
        this.f19902a = str;
    }

    public FqNameUnsafe(String str, FqNameUnsafe fqNameUnsafe, Name2 name2) {
        if (str == null) {
            m23571a(3);
        }
        this.f19902a = str;
        this.f19904c = fqNameUnsafe;
        this.f19905d = name2;
    }
}
