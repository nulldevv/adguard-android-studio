package p390k8;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: k8.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractMessageLite2 implements MessageLite2 {

    /* JADX INFO: renamed from: e */
    public int f36569e = 0;

    /* JADX INFO: renamed from: g */
    public UninitializedMessageException2 m33857g() {
        return new UninitializedMessageException2(this);
    }

    /* JADX INFO: renamed from: h */
    public void m33858h(OutputStream outputStream) throws IOException {
        int iMo26451c = mo26451c();
        CodedOutputStream2 codedOutputStream2M33955J = CodedOutputStream2.m33955J(outputStream, CodedOutputStream2.m33976u(CodedOutputStream2.m33977v(iMo26451c) + iMo26451c));
        codedOutputStream2M33955J.m34013o0(iMo26451c);
        mo26454f(codedOutputStream2M33955J);
        codedOutputStream2M33955J.m33982I();
    }

    /* JADX INFO: renamed from: k8.a$a */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class a<BuilderType extends a> implements MessageLite2.a {
        /* JADX INFO: renamed from: i */
        public static UninitializedMessageException2 m33859i(MessageLite2 messageLite2) {
            return new UninitializedMessageException2(messageLite2);
        }

        @Override // 
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType mo26478g();

        @Override // p390k8.MessageLite2.a
        /* JADX INFO: renamed from: h */
        public abstract BuilderType mo26479h(CodedInputStream2 codedInputStream2, ExtensionRegistryLite2 extensionRegistryLite2);

        /* JADX INFO: renamed from: k8.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractMessageLite.java */
        public static final class C11604a extends FilterInputStream {

            /* JADX INFO: renamed from: e */
            public int f36570e;

            public C11604a(InputStream inputStream, int i10) {
                super(inputStream);
                this.f36570e = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() {
                return Math.min(super.available(), this.f36570e);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.f36570e <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f36570e--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f36570e));
                if (jSkip >= 0) {
                    this.f36570e = (int) (((long) this.f36570e) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f36570e;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f36570e -= i13;
                }
                return i13;
            }
        }
    }
}
