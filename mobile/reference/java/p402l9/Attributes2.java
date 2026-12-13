package p402l9;

import com.fasterxml.jackson.core.JsonPointer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jsoup.parser.ParseSettings;
import p369i9.SerializationException;
import p380j9.Validate;
import p391k9.Normalizer;
import p391k9.StringUtil2;

/* JADX INFO: renamed from: l9.b, reason: use source file name */
/* JADX INFO: compiled from: Attributes.java */
/* JADX INFO: loaded from: classes3.dex */
public class Attributes2 implements Iterable<Attribute2>, Cloneable {

    /* JADX INFO: renamed from: k */
    public static final String[] f37116k = new String[0];

    /* JADX INFO: renamed from: e */
    public int f37117e = 0;

    /* JADX INFO: renamed from: i */
    public String[] f37118i;

    /* JADX INFO: renamed from: j */
    public String[] f37119j;

    /* JADX INFO: renamed from: l9.b$a */
    /* JADX INFO: compiled from: Attributes.java */
    public class a implements Iterator<Attribute2> {

        /* JADX INFO: renamed from: e */
        public int f37120e = 0;

        public a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Attribute2 next() {
            Attributes2 attributes2 = Attributes2.this;
            String[] strArr = attributes2.f37118i;
            int i10 = this.f37120e;
            Attribute2 attribute2 = new Attribute2(strArr[i10], attributes2.f37119j[i10], attributes2);
            this.f37120e++;
            return attribute2;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (this.f37120e < Attributes2.this.f37117e) {
                Attributes2 attributes2 = Attributes2.this;
                if (!attributes2.m34688z(attributes2.f37118i[this.f37120e])) {
                    break;
                }
                this.f37120e++;
            }
            return this.f37120e < Attributes2.this.f37117e;
        }

        @Override // java.util.Iterator
        public void remove() {
            Attributes2 attributes2 = Attributes2.this;
            int i10 = this.f37120e - 1;
            this.f37120e = i10;
            attributes2.m34673F(i10);
        }
    }

    public Attributes2() {
        String[] strArr = f37116k;
        this.f37118i = strArr;
        this.f37119j = strArr;
    }

    /* JADX INFO: renamed from: j */
    public static String m34666j(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: l */
    public static String[] m34667l(String[] strArr, int i10) {
        String[] strArr2 = new String[i10];
        System.arraycopy(strArr, 0, strArr2, 0, Math.min(strArr.length, i10));
        return strArr2;
    }

    /* JADX INFO: renamed from: y */
    public static String m34668y(String str) {
        return JsonPointer.SEPARATOR + str;
    }

    /* JADX INFO: renamed from: A */
    public void m34669A() {
        for (int i10 = 0; i10 < this.f37117e; i10++) {
            String[] strArr = this.f37118i;
            strArr[i10] = Normalizer.m34188a(strArr[i10]);
        }
    }

    /* JADX INFO: renamed from: B */
    public Attributes2 m34670B(String str, String str2) {
        Validate.m33220j(str);
        int iM34686w = m34686w(str);
        if (iM34686w != -1) {
            this.f37119j[iM34686w] = str2;
        } else {
            m34674d(str, str2);
        }
        return this;
    }

    /* JADX INFO: renamed from: C */
    public Attributes2 m34671C(Attribute2 attribute2) {
        Validate.m33220j(attribute2);
        m34670B(attribute2.getKey(), attribute2.getValue());
        attribute2.f37115j = this;
        return this;
    }

    /* JADX INFO: renamed from: E */
    public void m34672E(String str, String str2) {
        int iM34687x = m34687x(str);
        if (iM34687x == -1) {
            m34674d(str, str2);
            return;
        }
        this.f37119j[iM34687x] = str2;
        if (this.f37118i[iM34687x].equals(str)) {
            return;
        }
        this.f37118i[iM34687x] = str;
    }

    /* JADX INFO: renamed from: F */
    public final void m34673F(int i10) {
        Validate.m33212b(i10 >= this.f37117e);
        int i11 = (this.f37117e - i10) - 1;
        if (i11 > 0) {
            String[] strArr = this.f37118i;
            int i12 = i10 + 1;
            System.arraycopy(strArr, i12, strArr, i10, i11);
            String[] strArr2 = this.f37119j;
            System.arraycopy(strArr2, i12, strArr2, i10, i11);
        }
        int i13 = this.f37117e - 1;
        this.f37117e = i13;
        this.f37118i[i13] = null;
        this.f37119j[i13] = null;
    }

    /* JADX INFO: renamed from: d */
    public Attributes2 m34674d(String str, String str2) {
        m34677h(this.f37117e + 1);
        String[] strArr = this.f37118i;
        int i10 = this.f37117e;
        strArr[i10] = str;
        this.f37119j[i10] = str2;
        this.f37117e = i10 + 1;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public void m34675e(Attributes2 attributes2) {
        if (attributes2.size() == 0) {
            return;
        }
        m34677h(this.f37117e + attributes2.f37117e);
        Iterator<Attribute2> it = attributes2.iterator();
        while (it.hasNext()) {
            m34671C(it.next());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attributes2 attributes2 = (Attributes2) obj;
        if (this.f37117e == attributes2.f37117e && Arrays.equals(this.f37118i, attributes2.f37118i)) {
            return Arrays.equals(this.f37119j, attributes2.f37119j);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public List<Attribute2> m34676g() {
        ArrayList arrayList = new ArrayList(this.f37117e);
        for (int i10 = 0; i10 < this.f37117e; i10++) {
            if (!m34688z(this.f37118i[i10])) {
                arrayList.add(new Attribute2(this.f37118i[i10], this.f37119j[i10], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: h */
    public final void m34677h(int i10) {
        Validate.m33214d(i10 >= this.f37117e);
        String[] strArr = this.f37118i;
        int length = strArr.length;
        if (length >= i10) {
            return;
        }
        int i11 = length >= 2 ? 2 * this.f37117e : 2;
        if (i10 <= i11) {
            i10 = i11;
        }
        this.f37118i = m34667l(strArr, i10);
        this.f37119j = m34667l(this.f37119j, i10);
    }

    public int hashCode() {
        return (((this.f37117e * 31) + Arrays.hashCode(this.f37118i)) * 31) + Arrays.hashCode(this.f37119j);
    }

    public boolean isEmpty() {
        return this.f37117e == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Attribute2> iterator() {
        return new a();
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Attributes2 clone() {
        try {
            Attributes2 attributes2 = (Attributes2) super.clone();
            attributes2.f37117e = this.f37117e;
            this.f37118i = m34667l(this.f37118i, this.f37117e);
            this.f37119j = m34667l(this.f37119j, this.f37117e);
            return attributes2;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX INFO: renamed from: m */
    public int m34679m(ParseSettings parseSettings) {
        String str;
        int i10 = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean zM36986d = parseSettings.m36986d();
        int i11 = 0;
        while (i10 < this.f37118i.length) {
            int i12 = i10 + 1;
            int i13 = i12;
            while (true) {
                String[] strArr = this.f37118i;
                if (i13 >= strArr.length || (str = strArr[i13]) == null) {
                    break;
                }
                if (zM36986d && strArr[i10].equals(str)) {
                    i11++;
                    m34673F(i13);
                    i13--;
                } else if (!zM36986d) {
                    String[] strArr2 = this.f37118i;
                    if (strArr2[i10].equalsIgnoreCase(strArr2[i13])) {
                        i11++;
                        m34673F(i13);
                        i13--;
                    }
                }
                i13++;
            }
            i10 = i12;
        }
        return i11;
    }

    /* JADX INFO: renamed from: o */
    public String m34680o(String str) {
        int iM34686w = m34686w(str);
        return iM34686w == -1 ? "" : m34666j(this.f37119j[iM34686w]);
    }

    /* JADX INFO: renamed from: q */
    public String m34681q(String str) {
        int iM34687x = m34687x(str);
        return iM34687x == -1 ? "" : m34666j(this.f37119j[iM34687x]);
    }

    /* JADX INFO: renamed from: r */
    public boolean m34682r(String str) {
        return m34686w(str) != -1;
    }

    /* JADX INFO: renamed from: s */
    public boolean m34683s(String str) {
        return m34687x(str) != -1;
    }

    public int size() {
        int i10 = 0;
        for (int i11 = 0; i11 < this.f37117e; i11++) {
            if (!m34688z(this.f37118i[i11])) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: t */
    public String m34684t() {
        StringBuilder sbM34192b = StringUtil2.m34192b();
        try {
            m34685u(sbM34192b, new Document2("").m34714R0());
            return StringUtil2.m34204n(sbM34192b);
        } catch (IOException e10) {
            throw new SerializationException(e10);
        }
    }

    public String toString() {
        return m34684t();
    }

    /* JADX INFO: renamed from: u */
    public final void m34685u(Appendable appendable, Document2.a aVar) throws IOException {
        int i10 = this.f37117e;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!m34688z(this.f37118i[i11])) {
                String str = this.f37118i[i11];
                String str2 = this.f37119j[i11];
                appendable.append(' ').append(str);
                if (!Attribute2.m34656i(str, str2, aVar)) {
                    appendable.append("=\"");
                    if (str2 == null) {
                        str2 = "";
                    }
                    Entities.m34795e(appendable, str2, aVar, true, false, false);
                    appendable.append('\"');
                }
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public int m34686w(String str) {
        Validate.m33220j(str);
        for (int i10 = 0; i10 < this.f37117e; i10++) {
            if (str.equals(this.f37118i[i10])) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    public final int m34687x(String str) {
        Validate.m33220j(str);
        for (int i10 = 0; i10 < this.f37117e; i10++) {
            if (str.equalsIgnoreCase(this.f37118i[i10])) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m34688z(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }
}
