package p437s7;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: s7.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMessageLite2 implements MessageLite2 {

    /* JADX INFO: renamed from: e */
    public int f20248e = 0;

    /* JADX INFO: renamed from: g */
    public UninitializedMessageException2 m23917g() {
        return new UninitializedMessageException2(this);
    }

    /* JADX INFO: renamed from: h */
    public void m23918h(OutputStream outputStream) throws IOException {
        int iMo20064c = mo20064c();
        CodedOutputStream2 codedOutputStream2M24015J = CodedOutputStream2.m24015J(outputStream, CodedOutputStream2.m24036u(CodedOutputStream2.m24037v(iMo20064c) + iMo20064c));
        codedOutputStream2M24015J.m24073o0(iMo20064c);
        mo20067f(codedOutputStream2M24015J);
        codedOutputStream2M24015J.m24042I();
    }

    /* JADX INFO: renamed from: s7.a$a */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class a<BuilderType extends a> implements MessageLite2.a {
        /* JADX INFO: renamed from: i */
        public static UninitializedMessageException2 m23919i(MessageLite2 messageLite2) {
            return new UninitializedMessageException2(messageLite2);
        }

        @Override // 
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType mo20091g();

        @Override // p437s7.MessageLite2.a
        /* JADX INFO: renamed from: h */
        public abstract BuilderType mo20092h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2);

        /* JADX INFO: renamed from: s7.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMessageLite.java */
        public static final class C7875a extends FilterInputStream {

            /* JADX INFO: renamed from: e */
            public int f20249e;

            public C7875a(InputStream inputStream, int i9) {
                super(inputStream);
                this.f20249e = i9;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f20249e);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f20249e <= 0) {
                    return -1;
                }
                int i9 = super.read();
                if (i9 >= 0) {
                    this.f20249e--;
                }
                return i9;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j9) throws IOException {
                long jSkip = super.skip(Math.min(j9, this.f20249e));
                if (jSkip >= 0) {
                    this.f20249e = (int) (((long) this.f20249e) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i9, int i10) throws IOException {
                int i11 = this.f20249e;
                if (i11 <= 0) {
                    return -1;
                }
                int i12 = super.read(bArr, i9, Math.min(i10, i11));
                if (i12 >= 0) {
                    this.f20249e -= i12;
                }
                return i12;
            }
        }
    }
}
