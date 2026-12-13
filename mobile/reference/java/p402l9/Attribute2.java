package p402l9;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import p369i9.SerializationException;
import p380j9.Validate;
import p391k9.StringUtil2;

/* JADX INFO: renamed from: l9.a, reason: use source file name */
/* JADX INFO: compiled from: Attribute.java */
/* JADX INFO: loaded from: classes3.dex */
public class Attribute2 implements Map.Entry<String, String>, Cloneable {

    /* JADX INFO: renamed from: k */
    public static final String[] f37112k = {"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};

    /* JADX INFO: renamed from: e */
    public String f37113e;

    /* JADX INFO: renamed from: i */
    public String f37114i;

    /* JADX INFO: renamed from: j */
    public Attributes2 f37115j;

    public Attribute2(String str, String str2, Attributes2 attributes2) {
        Validate.m33220j(str);
        String strTrim = str.trim();
        Validate.m33218h(strTrim);
        this.f37113e = strTrim;
        this.f37114i = str2;
        this.f37115j = attributes2;
    }

    /* JADX INFO: renamed from: f */
    public static void m34654f(String str, String str2, Appendable appendable, Document2.a aVar) throws IOException {
        appendable.append(str);
        if (m34656i(str, str2, aVar)) {
            return;
        }
        appendable.append("=\"");
        Entities.m34795e(appendable, Attributes2.m34666j(str2), aVar, true, false, false);
        appendable.append('\"');
    }

    /* JADX INFO: renamed from: g */
    public static boolean m34655g(String str) {
        return Arrays.binarySearch(f37112k, str) >= 0;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m34656i(String str, String str2, Document2.a aVar) {
        return aVar.m34733k() == Document2.a.EnumC11613a.html && (str2 == null || (("".equals(str2) || str2.equalsIgnoreCase(str)) && m34655g(str)));
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Attribute2 clone() {
        try {
            return (Attribute2) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String getKey() {
        return this.f37113e;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String getValue() {
        return Attributes2.m34666j(this.f37114i);
    }

    /* JADX INFO: renamed from: d */
    public String m34660d() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        try {
            m34661e(sbM34192b, new Document2("").m34714R0());
            return StringUtil2.m34204n(sbM34192b);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m34661e(Appendable appendable, Document2.a aVar) throws IOException {
        m34654f(this.f37113e, this.f37114i, appendable, aVar);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attribute2 attribute2 = (Attribute2) obj;
        String str = this.f37113e;
        if (str == null ? attribute2.f37113e != null : !str.equals(attribute2.f37113e)) {
            return false;
        }
        String str2 = this.f37114i;
        String str3 = attribute2.f37114i;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    @Override // java.util.Map.Entry
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String setValue(String str) {
        String strM34680o = this.f37114i;
        Attributes2 attributes2 = this.f37115j;
        if (attributes2 != null) {
            strM34680o = attributes2.m34680o(this.f37113e);
            int iM34686w = this.f37115j.m34686w(this.f37113e);
            if (iM34686w != -1) {
                this.f37115j.f37119j[iM34686w] = str;
            }
        }
        this.f37114i = str;
        return Attributes2.m34666j(strM34680o);
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        String str = this.f37113e;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f37114i;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return m34660d();
    }
}
