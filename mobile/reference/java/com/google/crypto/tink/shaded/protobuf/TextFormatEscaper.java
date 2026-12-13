package com.google.crypto.tink.shaded.protobuf;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0, reason: use source file name */
/* JADX INFO: compiled from: TextFormatEscaper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TextFormatEscaper {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0$a */
    /* JADX INFO: compiled from: TextFormatEscaper.java */
    public class a implements b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ByteString3 f26284a;

        public a(ByteString3 byteString3) {
            this.f26284a = byteString3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.b
        /* JADX INFO: renamed from: a */
        public byte mo25646a(int i10) {
            return this.f26284a.mo25306b(i10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.TextFormatEscaper.b
        public int size() {
            return this.f26284a.size();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m0$b */
    /* JADX INFO: compiled from: TextFormatEscaper.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        byte mo25646a(int i10);

        int size();
    }

    /* JADX INFO: renamed from: a */
    public static String m25643a(ByteString3 byteString3) {
        return m25644b(new a(byteString3));
    }

    /* JADX INFO: renamed from: b */
    public static String m25644b(b bVar) {
        StringBuilder sb = new StringBuilder(bVar.size());
        for (int i10 = 0; i10 < bVar.size(); i10++) {
            byte bMo25646a = bVar.mo25646a(i10);
            if (bMo25646a == 34) {
                sb.append("\\\"");
            } else if (bMo25646a == 39) {
                sb.append("\\'");
            } else if (bMo25646a != 92) {
                switch (bMo25646a) {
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
                        if (bMo25646a < 32 || bMo25646a > 126) {
                            sb.append(CoreConstants.ESCAPE_CHAR);
                            sb.append((char) (((bMo25646a >>> 6) & 3) + 48));
                            sb.append((char) (((bMo25646a >>> 3) & 7) + 48));
                            sb.append((char) ((bMo25646a & 7) + 48));
                        } else {
                            sb.append((char) bMo25646a);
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
    public static String m25645c(String str) {
        return m25643a(ByteString3.m25300h(str));
    }
}
