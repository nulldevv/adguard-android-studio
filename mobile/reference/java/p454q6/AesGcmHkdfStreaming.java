package p454q6;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: q6.d, reason: use source file name */
/* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmHkdfStreaming extends NonceBasedStreamingAead {

    /* JADX INFO: renamed from: a */
    public final int f39353a;

    /* JADX INFO: renamed from: b */
    public final int f39354b;

    /* JADX INFO: renamed from: c */
    public final int f39355c;

    /* JADX INFO: renamed from: d */
    public final int f39356d;

    /* JADX INFO: renamed from: e */
    public final String f39357e;

    /* JADX INFO: renamed from: f */
    public final byte[] f39358f;

    /* JADX INFO: renamed from: q6.d$a */
    /* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
    public class a implements StreamSegmentDecrypter {

        /* JADX INFO: renamed from: a */
        public SecretKeySpec f39359a;

        /* JADX INFO: renamed from: b */
        public Cipher f39360b;

        /* JADX INFO: renamed from: c */
        public byte[] f39361c;

        public a() {
        }

        @Override // p454q6.StreamSegmentDecrypter
        /* JADX INFO: renamed from: a */
        public synchronized void mo37502a(ByteBuffer byteBuffer, byte[] bArr) {
            if (byteBuffer.remaining() != AesGcmHkdfStreaming.this.mo37491e()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (byteBuffer.get() != AesGcmHkdfStreaming.this.mo37491e()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.f39361c = new byte[7];
            byte[] bArr2 = new byte[AesGcmHkdfStreaming.this.f39353a];
            byteBuffer.get(bArr2);
            byteBuffer.get(this.f39361c);
            this.f39359a = AesGcmHkdfStreaming.this.m37527p(bArr2, bArr);
            this.f39360b = AesGcmHkdfStreaming.m37523o();
        }

        @Override // p454q6.StreamSegmentDecrypter
        /* JADX INFO: renamed from: b */
        public synchronized void mo37503b(ByteBuffer byteBuffer, int i10, boolean z9, ByteBuffer byteBuffer2) {
            this.f39360b.init(2, this.f39359a, AesGcmHkdfStreaming.m37524s(this.f39361c, i10, z9));
            this.f39360b.doFinal(byteBuffer, byteBuffer2);
        }
    }

    /* JADX INFO: renamed from: q6.d$b */
    /* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
    public class b implements StreamSegmentEncrypter {

        /* JADX INFO: renamed from: a */
        public final SecretKeySpec f39363a;

        /* JADX INFO: renamed from: b */
        public final Cipher f39364b = AesGcmHkdfStreaming.m37523o();

        /* JADX INFO: renamed from: c */
        public final byte[] f39365c;

        /* JADX INFO: renamed from: d */
        public final ByteBuffer f39366d;

        /* JADX INFO: renamed from: e */
        public long f39367e;

        public b(byte[] bArr) {
            this.f39367e = 0L;
            this.f39367e = 0L;
            byte[] bArrM37526u = AesGcmHkdfStreaming.this.m37526u();
            byte[] bArrM37525t = AesGcmHkdfStreaming.m37525t();
            this.f39365c = bArrM37525t;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(AesGcmHkdfStreaming.this.mo37491e());
            this.f39366d = byteBufferAllocate;
            byteBufferAllocate.put((byte) AesGcmHkdfStreaming.this.mo37491e());
            byteBufferAllocate.put(bArrM37526u);
            byteBufferAllocate.put(bArrM37525t);
            byteBufferAllocate.flip();
            this.f39363a = AesGcmHkdfStreaming.this.m37527p(bArrM37526u, bArr);
        }

        @Override // p454q6.StreamSegmentEncrypter
        /* JADX INFO: renamed from: a */
        public synchronized void mo37504a(ByteBuffer byteBuffer, boolean z9, ByteBuffer byteBuffer2) {
            this.f39364b.init(1, this.f39363a, AesGcmHkdfStreaming.m37524s(this.f39365c, this.f39367e, z9));
            this.f39367e++;
            this.f39364b.doFinal(byteBuffer, byteBuffer2);
        }

        @Override // p454q6.StreamSegmentEncrypter
        /* JADX INFO: renamed from: b */
        public synchronized void mo37505b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z9, ByteBuffer byteBuffer3) {
            try {
                this.f39364b.init(1, this.f39363a, AesGcmHkdfStreaming.m37524s(this.f39365c, this.f39367e, z9));
                this.f39367e++;
                if (byteBuffer2.hasRemaining()) {
                    this.f39364b.update(byteBuffer, byteBuffer3);
                    this.f39364b.doFinal(byteBuffer2, byteBuffer3);
                } else {
                    this.f39364b.doFinal(byteBuffer, byteBuffer3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // p454q6.StreamSegmentEncrypter
        /* JADX INFO: renamed from: c */
        public ByteBuffer mo37506c() {
            return this.f39366d.asReadOnlyBuffer();
        }
    }

    public AesGcmHkdfStreaming(byte[] bArr, String str, int i10, int i11, int i12) throws InvalidAlgorithmParameterException {
        if (bArr.length < 16 || bArr.length < i10) {
            throw new InvalidAlgorithmParameterException("ikm too short, must be >= " + Math.max(16, i10));
        }
        Validators.m37575a(i10);
        if (i11 <= mo37491e() + i12 + 16) {
            throw new InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
        }
        this.f39358f = Arrays.copyOf(bArr, bArr.length);
        this.f39357e = str;
        this.f39353a = i10;
        this.f39354b = i11;
        this.f39356d = i12;
        this.f39355c = i11 - 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static Cipher m37523o() {
        return EngineFactory.f39398b.m37547a("AES/GCM/NoPadding");
    }

    /* JADX INFO: renamed from: s */
    public static GCMParameterSpec m37524s(byte[] bArr, long j10, boolean z9) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        SubtleUtil.m37574c(byteBufferAllocate, j10);
        byteBufferAllocate.put(z9 ? (byte) 1 : (byte) 0);
        return new GCMParameterSpec(128, byteBufferAllocate.array());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static byte[] m37525t() {
        return Random2.m37567c(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public byte[] m37526u() {
        return Random2.m37567c(this.f39353a);
    }

    @Override // p454q6.NonceBasedStreamingAead, p282b6.StreamingAead
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ OutputStream mo15674a(OutputStream outputStream, byte[] bArr) {
        return super.mo15674a(outputStream, bArr);
    }

    @Override // p454q6.NonceBasedStreamingAead, p282b6.StreamingAead
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ InputStream mo15675b(InputStream inputStream, byte[] bArr) {
        return super.mo15675b(inputStream, bArr);
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: c */
    public int mo37489c() {
        return mo37491e() + this.f39356d;
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: d */
    public int mo37490d() {
        return this.f39354b;
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: e */
    public int mo37491e() {
        return this.f39353a + 8;
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: f */
    public int mo37492f() {
        return this.f39355c;
    }

    /* JADX INFO: renamed from: p */
    public final SecretKeySpec m37527p(byte[] bArr, byte[] bArr2) {
        return new SecretKeySpec(Hkdf.m37559a(this.f39357e, this.f39358f, bArr, bArr2, this.f39353a), "AES");
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a mo37493g() {
        return new a();
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public b mo37494h(byte[] bArr) {
        return new b(bArr);
    }
}
