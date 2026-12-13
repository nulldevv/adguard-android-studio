package com.google.crypto.tink.shaded.protobuf;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0, reason: use source file name */
/* JADX INFO: compiled from: TextFormatEscaper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TextFormatEscaper {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0$a */
    /* JADX INFO: compiled from: TextFormatEscaper.java */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ByteString f11897a;

        public a(ByteString byteString) {
            this.f11897a = byteString;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.b
        /* JADX INFO: renamed from: a */
        public byte mo13667a(int i9) {
            return this.f11897a.mo13327b(i9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.b
        public int size() {
            return this.f11897a.size();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0$b */
    /* JADX INFO: compiled from: TextFormatEscaper.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        byte mo13667a(int i9);

        int size();
    }

    /* JADX INFO: renamed from: a */
    public static String m13664a(ByteString byteString) {
        return m13665b(new a(byteString));
    }

    /* JADX INFO: renamed from: b */
    public static String m13665b(b bVar) {
        StringBuilder sb = new StringBuilder(bVar.size());
        for (int i9 = 0; i9 < bVar.size(); i9++) {
            byte bMo13667a = bVar.mo13667a(i9);
            if (bMo13667a == 34) {
                sb.append("\\\"");
            } else if (bMo13667a == 39) {
                sb.append("\\'");
            } else if (bMo13667a != 92) {
                switch (bMo13667a) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo13667a < 32 || bMo13667a > 126) {
                            sb.append(CoreConstants.ESCAPE_CHAR);
                            sb.append((char) (((bMo13667a >>> 6) & 3) + 48));
                            sb.append((char) (((bMo13667a >>> 3) & 7) + 48));
                            sb.append((char) ((bMo13667a & 7) + 48));
                        } else {
                            sb.append((char) bMo13667a);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m13666c(String str) {
        return m13664a(ByteString.m13321h(str));
    }
}
