package io.sentry.vendor;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: io.sentry.vendor.a, reason: use source file name */
/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes2.dex */
public class Base64 {

    /* JADX INFO: renamed from: io.sentry.vendor.a$a */
    /* JADX INFO: compiled from: Base64.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        public byte[] f16037a;

        /* JADX INFO: renamed from: b */
        public int f16038b;
    }

    /* JADX INFO: renamed from: io.sentry.vendor.a$b */
    /* JADX INFO: compiled from: Base64.java */
    public static class b extends a {

        /* JADX INFO: renamed from: j */
        public static final byte[] f16039j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: k */
        public static final byte[] f16040k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: c */
        public final byte[] f16041c;

        /* JADX INFO: renamed from: d */
        public int f16042d;

        /* JADX INFO: renamed from: e */
        public int f16043e;

        /* JADX INFO: renamed from: f */
        public final boolean f16044f;

        /* JADX INFO: renamed from: g */
        public final boolean f16045g;

        /* JADX INFO: renamed from: h */
        public final boolean f16046h;

        /* JADX INFO: renamed from: i */
        public final byte[] f16047i;

        public b(int i9, byte[] bArr) {
            this.f16037a = bArr;
            this.f16044f = (i9 & 1) == 0;
            boolean z9 = (i9 & 2) == 0;
            this.f16045g = z9;
            this.f16046h = (i9 & 4) != 0;
            this.f16047i = (i9 & 8) == 0 ? f16039j : f16040k;
            this.f16041c = new byte[2];
            this.f16042d = 0;
            this.f16043e = z9 ? 19 : -1;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0050  */
        /* JADX WARN: Code duplicated, block: B:27:0x0094  */
        /* JADX WARN: Code duplicated, block: B:31:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dd A[EDGE_INSN: B:32:0x00dd->B:22:0x008a BREAK  A[LOOP:0: B:25:0x0090->B:33:0x00e3]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00e3 A[LOOP:0: B:25:0x0090->B:33:0x00e3, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:89:0x00d4 A[SYNTHETIC] */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: a */
        public boolean m18618a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instruction units count: 479
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.Base64.b.m18618a(byte[], int, int, boolean):boolean");
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m18615a(byte[] bArr, int i9) {
        return m18616b(bArr, 0, bArr.length, i9);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m18616b(byte[] bArr, int i9, int i10, int i11) {
        b bVar = new b(i11, null);
        int i12 = (i10 / 3) * 4;
        if (!bVar.f16044f) {
            int i13 = i10 % 3;
            if (i13 == 1) {
                i12 += 2;
            } else if (i13 == 2) {
                i12 += 3;
            }
        } else if (i10 % 3 > 0) {
            i12 += 4;
        }
        if (bVar.f16045g && i10 > 0) {
            i12 += (((i10 - 1) / 57) + 1) * (bVar.f16046h ? 2 : 1);
        }
        bVar.f16037a = new byte[i12];
        bVar.m18618a(bArr, i9, i10, true);
        return bVar.f16037a;
    }

    /* JADX INFO: renamed from: c */
    public static String m18617c(byte[] bArr, int i9) {
        try {
            return new String(m18615a(bArr, i9), "US-ASCII");
        } catch (UnsupportedEncodingException e9) {
            throw new AssertionError(e9);
        }
    }
}
