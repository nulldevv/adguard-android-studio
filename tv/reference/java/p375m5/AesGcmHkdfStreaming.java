package p375m5;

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

/* JADX INFO: renamed from: m5.d, reason: use source file name */
/* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmHkdfStreaming extends NonceBasedStreamingAead {

    /* JADX INFO: renamed from: a */
    public final int f18457a;

    /* JADX INFO: renamed from: b */
    public final int f18458b;

    /* JADX INFO: renamed from: c */
    public final int f18459c;

    /* JADX INFO: renamed from: d */
    public final int f18460d;

    /* JADX INFO: renamed from: e */
    public final String f18461e;

    /* JADX INFO: renamed from: f */
    public final byte[] f18462f;

    /* JADX INFO: renamed from: m5.d$a */
    /* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
    public class a implements StreamSegmentDecrypter {

        /* JADX INFO: renamed from: a */
        public SecretKeySpec f18463a;

        /* JADX INFO: renamed from: b */
        public Cipher f18464b;

        /* JADX INFO: renamed from: c */
        public byte[] f18465c;

        public a() {
        }

        @Override // p375m5.StreamSegmentDecrypter
        /* JADX INFO: renamed from: a */
        public synchronized void mo21497a(ByteBuffer byteBuffer, byte[] bArr) {
            if (byteBuffer.remaining() != AesGcmHkdfStreaming.this.mo21486e()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (byteBuffer.get() != AesGcmHkdfStreaming.this.mo21486e()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.f18465c = new byte[7];
            byte[] bArr2 = new byte[AesGcmHkdfStreaming.this.f18457a];
            byteBuffer.get(bArr2);
            byteBuffer.get(this.f18465c);
            this.f18463a = AesGcmHkdfStreaming.this.m21522p(bArr2, bArr);
            this.f18464b = AesGcmHkdfStreaming.m21518o();
        }

        @Override // p375m5.StreamSegmentDecrypter
        /* JADX INFO: renamed from: b */
        public synchronized void mo21498b(ByteBuffer byteBuffer, int i9, boolean z9, ByteBuffer byteBuffer2) {
            this.f18464b.init(2, this.f18463a, AesGcmHkdfStreaming.m21519s(this.f18465c, i9, z9));
            this.f18464b.doFinal(byteBuffer, byteBuffer2);
        }
    }

    /* JADX INFO: renamed from: m5.d$b */
    /* JADX INFO: compiled from: AesGcmHkdfStreaming.java */
    public class b implements StreamSegmentEncrypter {

        /* JADX INFO: renamed from: a */
        public final SecretKeySpec f18467a;

        /* JADX INFO: renamed from: b */
        public final Cipher f18468b = AesGcmHkdfStreaming.m21518o();

        /* JADX INFO: renamed from: c */
        public final byte[] f18469c;

        /* JADX INFO: renamed from: d */
        public final ByteBuffer f18470d;

        /* JADX INFO: renamed from: e */
        public long f18471e;

        public b(byte[] bArr) {
            this.f18471e = 0L;
            this.f18471e = 0L;
            byte[] bArrM21521u = AesGcmHkdfStreaming.this.m21521u();
            byte[] bArrM21520t = AesGcmHkdfStreaming.m21520t();
            this.f18469c = bArrM21520t;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(AesGcmHkdfStreaming.this.mo21486e());
            this.f18470d = byteBufferAllocate;
            byteBufferAllocate.put((byte) AesGcmHkdfStreaming.this.mo21486e());
            byteBufferAllocate.put(bArrM21521u);
            byteBufferAllocate.put(bArrM21520t);
            byteBufferAllocate.flip();
            this.f18467a = AesGcmHkdfStreaming.this.m21522p(bArrM21521u, bArr);
        }

        @Override // p375m5.StreamSegmentEncrypter
        /* JADX INFO: renamed from: a */
        public synchronized void mo21499a(ByteBuffer byteBuffer, boolean z9, ByteBuffer byteBuffer2) {
            this.f18468b.init(1, this.f18467a, AesGcmHkdfStreaming.m21519s(this.f18469c, this.f18471e, z9));
            this.f18471e++;
            this.f18468b.doFinal(byteBuffer, byteBuffer2);
        }

        @Override // p375m5.StreamSegmentEncrypter
        /* JADX INFO: renamed from: b */
        public synchronized void mo21500b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z9, ByteBuffer byteBuffer3) {
            try {
                this.f18468b.init(1, this.f18467a, AesGcmHkdfStreaming.m21519s(this.f18469c, this.f18471e, z9));
                this.f18471e++;
                if (byteBuffer2.hasRemaining()) {
                    this.f18468b.update(byteBuffer, byteBuffer3);
                    this.f18468b.doFinal(byteBuffer2, byteBuffer3);
                } else {
                    this.f18468b.doFinal(byteBuffer, byteBuffer3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // p375m5.StreamSegmentEncrypter
        /* JADX INFO: renamed from: c */
        public ByteBuffer mo21501c() {
            return this.f18470d.asReadOnlyBuffer();
        }
    }

    public AesGcmHkdfStreaming(byte[] bArr, String str, int i9, int i10, int i11) throws InvalidAlgorithmParameterException {
        if (bArr.length < 16 || bArr.length < i9) {
            throw new InvalidAlgorithmParameterException("ikm too short, must be >= " + Math.max(16, i9));
        }
        Validators.m21570a(i9);
        if (i10 <= mo21486e() + i11 + 16) {
            throw new InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
        }
        this.f18462f = Arrays.copyOf(bArr, bArr.length);
        this.f18461e = str;
        this.f18457a = i9;
        this.f18458b = i10;
        this.f18460d = i11;
        this.f18459c = i10 - 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static Cipher m21518o() {
        return EngineFactory.f18502b.m21542a("AES/GCM/NoPadding");
    }

    /* JADX INFO: renamed from: s */
    public static GCMParameterSpec m21519s(byte[] bArr, long j9, boolean z9) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        SubtleUtil.m21569c(byteBufferAllocate, j9);
        byteBufferAllocate.put(z9 ? (byte) 1 : (byte) 0);
        return new GCMParameterSpec(128, byteBufferAllocate.array());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static byte[] m21520t() {
        return Random4.m21562c(7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public byte[] m21521u() {
        return Random4.m21562c(this.f18457a);
    }

    @Override // p375m5.NonceBasedStreamingAead, p212X4.StreamingAead
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ OutputStream mo7666a(OutputStream outputStream, byte[] bArr) {
        return super.mo7666a(outputStream, bArr);
    }

    @Override // p375m5.NonceBasedStreamingAead, p212X4.StreamingAead
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ InputStream mo7667b(InputStream inputStream, byte[] bArr) {
        return super.mo7667b(inputStream, bArr);
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: c */
    public int mo21484c() {
        return mo21486e() + this.f18460d;
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: d */
    public int mo21485d() {
        return this.f18458b;
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: e */
    public int mo21486e() {
        return this.f18457a + 8;
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: f */
    public int mo21487f() {
        return this.f18459c;
    }

    /* JADX INFO: renamed from: p */
    public final SecretKeySpec m21522p(byte[] bArr, byte[] bArr2) {
        return new SecretKeySpec(Hkdf.m21554a(this.f18461e, this.f18462f, bArr, bArr2, this.f18457a), "AES");
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public a mo21488g() {
        return new a();
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public b mo21489h(byte[] bArr) {
        return new b(bArr);
    }
}
