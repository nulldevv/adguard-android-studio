package p375m5;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p264c5.TinkFipsUtil;

/* JADX INFO: renamed from: m5.a, reason: use source file name */
/* JADX INFO: compiled from: AesCtrHmacStreaming.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesCtrHmacStreaming extends NonceBasedStreamingAead {

    /* JADX INFO: renamed from: i */
    public static final TinkFipsUtil.b f18422i = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a */
    public final int f18423a;

    /* JADX INFO: renamed from: b */
    public final String f18424b;

    /* JADX INFO: renamed from: c */
    public final int f18425c;

    /* JADX INFO: renamed from: d */
    public final int f18426d;

    /* JADX INFO: renamed from: e */
    public final int f18427e;

    /* JADX INFO: renamed from: f */
    public final int f18428f;

    /* JADX INFO: renamed from: g */
    public final String f18429g;

    /* JADX INFO: renamed from: h */
    public final byte[] f18430h;

    /* JADX INFO: renamed from: m5.a$a */
    /* JADX INFO: compiled from: AesCtrHmacStreaming.java */
    public class a implements StreamSegmentDecrypter {

        /* JADX INFO: renamed from: a */
        public SecretKeySpec f18431a;

        /* JADX INFO: renamed from: b */
        public SecretKeySpec f18432b;

        /* JADX INFO: renamed from: c */
        public Cipher f18433c;

        /* JADX INFO: renamed from: d */
        public Mac f18434d;

        /* JADX INFO: renamed from: e */
        public byte[] f18435e;

        public a() {
        }

        @Override // p375m5.StreamSegmentDecrypter
        /* JADX INFO: renamed from: a */
        public synchronized void mo21497a(ByteBuffer byteBuffer, byte[] bArr) {
            if (byteBuffer.remaining() != AesCtrHmacStreaming.this.mo21486e()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (byteBuffer.get() != AesCtrHmacStreaming.this.mo21486e()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.f18435e = new byte[7];
            byte[] bArr2 = new byte[AesCtrHmacStreaming.this.f18423a];
            byteBuffer.get(bArr2);
            byteBuffer.get(this.f18435e);
            byte[] bArrM21491u = AesCtrHmacStreaming.this.m21491u(bArr2, bArr);
            this.f18431a = AesCtrHmacStreaming.this.m21492v(bArrM21491u);
            this.f18432b = AesCtrHmacStreaming.this.m21490t(bArrM21491u);
            this.f18433c = AesCtrHmacStreaming.m21481s();
            this.f18434d = AesCtrHmacStreaming.this.m21493w();
        }

        @Override // p375m5.StreamSegmentDecrypter
        /* JADX INFO: renamed from: b */
        public synchronized void mo21498b(ByteBuffer byteBuffer, int i9, boolean z9, ByteBuffer byteBuffer2) {
            int iPosition = byteBuffer.position();
            byte[] bArrM21496z = AesCtrHmacStreaming.this.m21496z(this.f18435e, i9, z9);
            int iRemaining = byteBuffer.remaining();
            if (iRemaining < AesCtrHmacStreaming.this.f18425c) {
                throw new GeneralSecurityException("Ciphertext too short");
            }
            int i10 = iPosition + (iRemaining - AesCtrHmacStreaming.this.f18425c);
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.limit(i10);
            ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
            byteBufferDuplicate2.position(i10);
            this.f18434d.init(this.f18432b);
            this.f18434d.update(bArrM21496z);
            this.f18434d.update(byteBufferDuplicate);
            byte[] bArrCopyOf = Arrays.copyOf(this.f18434d.doFinal(), AesCtrHmacStreaming.this.f18425c);
            byte[] bArr = new byte[AesCtrHmacStreaming.this.f18425c];
            byteBufferDuplicate2.get(bArr);
            if (!Bytes.m21536b(bArr, bArrCopyOf)) {
                throw new GeneralSecurityException("Tag mismatch");
            }
            byteBuffer.limit(i10);
            this.f18433c.init(1, this.f18431a, new IvParameterSpec(bArrM21496z));
            this.f18433c.doFinal(byteBuffer, byteBuffer2);
        }
    }

    /* JADX INFO: renamed from: m5.a$b */
    /* JADX INFO: compiled from: AesCtrHmacStreaming.java */
    public class b implements StreamSegmentEncrypter {

        /* JADX INFO: renamed from: a */
        public final SecretKeySpec f18437a;

        /* JADX INFO: renamed from: b */
        public final SecretKeySpec f18438b;

        /* JADX INFO: renamed from: c */
        public final Cipher f18439c = AesCtrHmacStreaming.m21481s();

        /* JADX INFO: renamed from: d */
        public final Mac f18440d;

        /* JADX INFO: renamed from: e */
        public final byte[] f18441e;

        /* JADX INFO: renamed from: f */
        public ByteBuffer f18442f;

        /* JADX INFO: renamed from: g */
        public long f18443g;

        public b(byte[] bArr) {
            this.f18443g = 0L;
            this.f18440d = AesCtrHmacStreaming.this.m21493w();
            this.f18443g = 0L;
            byte[] bArrM21483B = AesCtrHmacStreaming.this.m21483B();
            byte[] bArrM21482A = AesCtrHmacStreaming.this.m21482A();
            this.f18441e = bArrM21482A;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(AesCtrHmacStreaming.this.mo21486e());
            this.f18442f = byteBufferAllocate;
            byteBufferAllocate.put((byte) AesCtrHmacStreaming.this.mo21486e());
            this.f18442f.put(bArrM21483B);
            this.f18442f.put(bArrM21482A);
            this.f18442f.flip();
            byte[] bArrM21491u = AesCtrHmacStreaming.this.m21491u(bArrM21483B, bArr);
            this.f18437a = AesCtrHmacStreaming.this.m21492v(bArrM21491u);
            this.f18438b = AesCtrHmacStreaming.this.m21490t(bArrM21491u);
        }

        @Override // p375m5.StreamSegmentEncrypter
        /* JADX INFO: renamed from: a */
        public synchronized void mo21499a(ByteBuffer byteBuffer, boolean z9, ByteBuffer byteBuffer2) {
            int iPosition = byteBuffer2.position();
            byte[] bArrM21496z = AesCtrHmacStreaming.this.m21496z(this.f18441e, this.f18443g, z9);
            this.f18439c.init(1, this.f18437a, new IvParameterSpec(bArrM21496z));
            this.f18443g++;
            this.f18439c.doFinal(byteBuffer, byteBuffer2);
            ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
            byteBufferDuplicate.flip();
            byteBufferDuplicate.position(iPosition);
            this.f18440d.init(this.f18438b);
            this.f18440d.update(bArrM21496z);
            this.f18440d.update(byteBufferDuplicate);
            byteBuffer2.put(this.f18440d.doFinal(), 0, AesCtrHmacStreaming.this.f18425c);
        }

        @Override // p375m5.StreamSegmentEncrypter
        /* JADX INFO: renamed from: b */
        public synchronized void mo21500b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z9, ByteBuffer byteBuffer3) {
            int iPosition = byteBuffer3.position();
            byte[] bArrM21496z = AesCtrHmacStreaming.this.m21496z(this.f18441e, this.f18443g, z9);
            this.f18439c.init(1, this.f18437a, new IvParameterSpec(bArrM21496z));
            this.f18443g++;
            this.f18439c.update(byteBuffer, byteBuffer3);
            this.f18439c.doFinal(byteBuffer2, byteBuffer3);
            ByteBuffer byteBufferDuplicate = byteBuffer3.duplicate();
            byteBufferDuplicate.flip();
            byteBufferDuplicate.position(iPosition);
            this.f18440d.init(this.f18438b);
            this.f18440d.update(bArrM21496z);
            this.f18440d.update(byteBufferDuplicate);
            byteBuffer3.put(this.f18440d.doFinal(), 0, AesCtrHmacStreaming.this.f18425c);
        }

        @Override // p375m5.StreamSegmentEncrypter
        /* JADX INFO: renamed from: c */
        public ByteBuffer mo21501c() {
            return this.f18442f.asReadOnlyBuffer();
        }
    }

    public AesCtrHmacStreaming(byte[] bArr, String str, int i9, String str2, int i10, int i11, int i12) throws GeneralSecurityException {
        if (!f18422i.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC streaming in FIPS-mode.");
        }
        m21470C(bArr.length, i9, str2, i10, i11, i12);
        this.f18430h = Arrays.copyOf(bArr, bArr.length);
        this.f18429g = str;
        this.f18423a = i9;
        this.f18424b = str2;
        this.f18425c = i10;
        this.f18426d = i11;
        this.f18428f = i12;
        this.f18427e = i11 - i10;
    }

    /* JADX INFO: renamed from: C */
    public static void m21470C(int i9, int i10, String str, int i11, int i12, int i13) throws InvalidAlgorithmParameterException {
        if (i9 < 16 || i9 < i10) {
            throw new InvalidAlgorithmParameterException("ikm too short, must be >= " + Math.max(16, i10));
        }
        Validators.m21570a(i10);
        if (i11 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small " + i11);
        }
        if ((str.equals("HmacSha1") && i11 > 20) || ((str.equals("HmacSha256") && i11 > 32) || (str.equals("HmacSha512") && i11 > 64))) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        if ((((i12 - i13) - i11) - i10) - 8 <= 0) {
            throw new InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
        }
    }

    /* JADX INFO: renamed from: s */
    public static Cipher m21481s() {
        return EngineFactory.f18502b.m21542a("AES/CTR/NoPadding");
    }

    /* JADX INFO: renamed from: A */
    public final byte[] m21482A() {
        return Random4.m21562c(7);
    }

    /* JADX INFO: renamed from: B */
    public final byte[] m21483B() {
        return Random4.m21562c(this.f18423a);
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
        return mo21486e() + this.f18428f;
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: d */
    public int mo21485d() {
        return this.f18426d;
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: e */
    public int mo21486e() {
        return this.f18423a + 8;
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: f */
    public int mo21487f() {
        return this.f18427e;
    }

    /* JADX INFO: renamed from: t */
    public final SecretKeySpec m21490t(byte[] bArr) {
        return new SecretKeySpec(bArr, this.f18423a, 32, this.f18424b);
    }

    /* JADX INFO: renamed from: u */
    public final byte[] m21491u(byte[] bArr, byte[] bArr2) {
        return Hkdf.m21554a(this.f18429g, this.f18430h, bArr, bArr2, this.f18423a + 32);
    }

    /* JADX INFO: renamed from: v */
    public final SecretKeySpec m21492v(byte[] bArr) {
        return new SecretKeySpec(bArr, 0, this.f18423a, "AES");
    }

    /* JADX INFO: renamed from: w */
    public final Mac m21493w() {
        return EngineFactory.f18503c.m21542a(this.f18424b);
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public a mo21488g() {
        return new a();
    }

    @Override // p375m5.NonceBasedStreamingAead
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b mo21489h(byte[] bArr) {
        return new b(bArr);
    }

    /* JADX INFO: renamed from: z */
    public final byte[] m21496z(byte[] bArr, long j9, boolean z9) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        SubtleUtil.m21569c(byteBufferAllocate, j9);
        byteBufferAllocate.put(z9 ? (byte) 1 : (byte) 0);
        byteBufferAllocate.putInt(0);
        return byteBufferAllocate.array();
    }
}
