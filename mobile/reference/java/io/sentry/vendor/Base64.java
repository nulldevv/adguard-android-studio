package io.sentry.vendor;

import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: io.sentry.vendor.a, reason: use source file name */
/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes3.dex */
public class Base64 {

    /* JADX INFO: renamed from: io.sentry.vendor.a$a */
    /* JADX INFO: compiled from: Base64.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a */
        public byte[] f35889a;

        /* JADX INFO: renamed from: b */
        public int f35890b;
    }

    /* JADX INFO: renamed from: io.sentry.vendor.a$b */
    /* JADX INFO: compiled from: Base64.java */
    public static class b extends a {

        /* JADX INFO: renamed from: j */
        public static final byte[] f35891j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* JADX INFO: renamed from: k */
        public static final byte[] f35892k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* JADX INFO: renamed from: c */
        public final byte[] f35893c;

        /* JADX INFO: renamed from: d */
        public int f35894d;

        /* JADX INFO: renamed from: e */
        public int f35895e;

        /* JADX INFO: renamed from: f */
        public final boolean f35896f;

        /* JADX INFO: renamed from: g */
        public final boolean f35897g;

        /* JADX INFO: renamed from: h */
        public final boolean f35898h;

        /* JADX INFO: renamed from: i */
        public final byte[] f35899i;

        public b(int i10, byte[] bArr) {
            this.f35889a = bArr;
            this.f35896f = (i10 & 1) == 0;
            boolean z9 = (i10 & 2) == 0;
            this.f35897g = z9;
            this.f35898h = (i10 & 4) != 0;
            this.f35899i = (i10 & 8) == 0 ? f35891j : f35892k;
            this.f35893c = new byte[2];
            this.f35894d = 0;
            this.f35895e = z9 ? 19 : -1;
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
        public boolean m32798a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instruction units count: 479
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.vendor.Base64.b.m32798a(byte[], int, int, boolean):boolean");
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m32795a(byte[] bArr, int i10) {
        return m32796b(bArr, 0, bArr.length, i10);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m32796b(byte[] bArr, int i10, int i11, int i12) {
        b bVar = new b(i12, null);
        int i13 = (i11 / 3) * 4;
        if (!bVar.f35896f) {
            int i14 = i11 % 3;
            if (i14 == 1) {
                i13 += 2;
            } else if (i14 == 2) {
                i13 += 3;
            }
        } else if (i11 % 3 > 0) {
            i13 += 4;
        }
        if (bVar.f35897g && i11 > 0) {
            i13 += (((i11 - 1) / 57) + 1) * (bVar.f35898h ? 2 : 1);
        }
        bVar.f35889a = new byte[i13];
        bVar.m32798a(bArr, i10, i11, true);
        return bVar.f35889a;
    }

    /* JADX INFO: renamed from: c */
    public static String m32797c(byte[] bArr, int i10) {
        try {
            return new String(m32795a(bArr, i10), "US-ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }
}
