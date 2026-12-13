package p425r5;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: r5.d, reason: use source file name */
/* JADX INFO: compiled from: ECIEncoderSet.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ECIEncoderSet {

    /* JADX INFO: renamed from: c */
    public static final List<CharsetEncoder> f20103c = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final CharsetEncoder[] f20104a;

    /* JADX INFO: renamed from: b */
    public final int f20105b;

    static {
        String[] strArr = {"IBM437", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-10", "ISO-8859-11", "ISO-8859-13", "ISO-8859-14", "ISO-8859-15", "ISO-8859-16", "windows-1250", "windows-1251", "windows-1252", "windows-1256", "Shift_JIS"};
        for (int i9 = 0; i9 < 20; i9++) {
            String str = strArr[i9];
            if (CharacterSetECI.getCharacterSetECIByName(str) != null) {
                try {
                    f20103c.add(Charset.forName(str).newEncoder());
                } catch (UnsupportedCharsetException unused) {
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:54:0x006f A[SYNTHETIC] */
    public ECIEncoderSet(String str, Charset charset, int i9) {
        boolean z9;
        ArrayList arrayList = new ArrayList();
        arrayList.add(StandardCharsets.ISO_8859_1.newEncoder());
        int i10 = 0;
        boolean z10 = charset != null && charset.name().startsWith("UTF");
        for (int i11 = 0; i11 < str.length(); i11++) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z9 = false;
                    break;
                }
                CharsetEncoder charsetEncoder = (CharsetEncoder) it.next();
                char cCharAt = str.charAt(i11);
                if (cCharAt == i9 || charsetEncoder.canEncode(cCharAt)) {
                    z9 = true;
                    break;
                }
            }
            if (!z9) {
                Iterator<CharsetEncoder> it2 = f20103c.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        CharsetEncoder next = it2.next();
                        if (next.canEncode(str.charAt(i11))) {
                            arrayList.add(next);
                        }
                    } else if (!z9) {
                        z10 = true;
                    }
                }
            } else if (!z9) {
                z10 = true;
            }
        }
        if (arrayList.size() != 1 || z10) {
            this.f20104a = new CharsetEncoder[arrayList.size() + 2];
            Iterator it3 = arrayList.iterator();
            int i12 = 0;
            while (it3.hasNext()) {
                this.f20104a[i12] = (CharsetEncoder) it3.next();
                i12++;
            }
            this.f20104a[i12] = StandardCharsets.UTF_8.newEncoder();
            this.f20104a[i12 + 1] = StandardCharsets.UTF_16BE.newEncoder();
        } else {
            this.f20104a = new CharsetEncoder[]{(CharsetEncoder) arrayList.get(0)};
        }
        if (charset != null) {
            while (true) {
                CharsetEncoder[] charsetEncoderArr = this.f20104a;
                if (i10 >= charsetEncoderArr.length) {
                    break;
                } else if (charsetEncoderArr[i10] == null || !charset.name().equals(this.f20104a[i10].charset().name())) {
                    i10++;
                }
            }
            i10 = -1;
        } else {
            i10 = -1;
        }
        this.f20105b = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m23753a(char c9, int i9) {
        return this.f20104a[i9].canEncode("" + c9);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m23754b(char c9, int i9) {
        return ("" + c9).getBytes(this.f20104a[i9].charset());
    }

    /* JADX INFO: renamed from: c */
    public byte[] m23755c(String str, int i9) {
        return str.getBytes(this.f20104a[i9].charset());
    }

    /* JADX INFO: renamed from: d */
    public Charset m23756d(int i9) {
        return this.f20104a[i9].charset();
    }

    /* JADX INFO: renamed from: e */
    public int m23757e(int i9) {
        return CharacterSetECI.getCharacterSetECI(this.f20104a[i9].charset()).getValue();
    }

    /* JADX INFO: renamed from: f */
    public int m23758f() {
        return this.f20105b;
    }

    /* JADX INFO: renamed from: g */
    public int m23759g() {
        return this.f20104a.length;
    }
}
