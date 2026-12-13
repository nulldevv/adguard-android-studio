package p454q6;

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
import p344g6.TinkFipsUtil;

/* JADX INFO: renamed from: q6.a, reason: use source file name */
/* JADX INFO: compiled from: AesCtrHmacStreaming.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCtrHmacStreaming extends NonceBasedStreamingAead {

    /* JADX INFO: renamed from: i */
    public static final TinkFipsUtil.b f39318i = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: a */
    public final int f39319a;

    /* JADX INFO: renamed from: b */
    public final String f39320b;

    /* JADX INFO: renamed from: c */
    public final int f39321c;

    /* JADX INFO: renamed from: d */
    public final int f39322d;

    /* JADX INFO: renamed from: e */
    public final int f39323e;

    /* JADX INFO: renamed from: f */
    public final int f39324f;

    /* JADX INFO: renamed from: g */
    public final String f39325g;

    /* JADX INFO: renamed from: h */
    public final byte[] f39326h;

    /* JADX INFO: renamed from: q6.a$a */
    /* JADX INFO: compiled from: AesCtrHmacStreaming.java */
    public class a implements StreamSegmentDecrypter {

        /* JADX INFO: renamed from: a */
        public SecretKeySpec f39327a;

        /* JADX INFO: renamed from: b */
        public SecretKeySpec f39328b;

        /* JADX INFO: renamed from: c */
        public Cipher f39329c;

        /* JADX INFO: renamed from: d */
        public Mac f39330d;

        /* JADX INFO: renamed from: e */
        public byte[] f39331e;

        public a() {
        }

        @Override // p454q6.StreamSegmentDecrypter
        /* JADX INFO: renamed from: a */
        public synchronized void mo37502a(ByteBuffer byteBuffer, byte[] bArr) {
            if (byteBuffer.remaining() != AesCtrHmacStreaming.this.mo37491e()) {
                throw new InvalidAlgorithmParameterException("Invalid header length");
            }
            if (byteBuffer.get() != AesCtrHmacStreaming.this.mo37491e()) {
                throw new GeneralSecurityException("Invalid ciphertext");
            }
            this.f39331e = new byte[7];
            byte[] bArr2 = new byte[AesCtrHmacStreaming.this.f39319a];
            byteBuffer.get(bArr2);
            byteBuffer.get(this.f39331e);
            byte[] bArrM37496u = AesCtrHmacStreaming.this.m37496u(bArr2, bArr);
            this.f39327a = AesCtrHmacStreaming.this.m37497v(bArrM37496u);
            this.f39328b = AesCtrHmacStreaming.this.m37495t(bArrM37496u);
            this.f39329c = AesCtrHmacStreaming.m37486s();
            this.f39330d = AesCtrHmacStreaming.this.m37498w();
        }

        @Override // p454q6.StreamSegmentDecrypter
        /* JADX INFO: renamed from: b */
        public synchronized void mo37503b(ByteBuffer byteBuffer, int i10, boolean z9, ByteBuffer byteBuffer2) {
            int iPosition = byteBuffer.position();
            byte[] bArrM37501z = AesCtrHmacStreaming.this.m37501z(this.f39331e, i10, z9);
            int iRemaining = byteBuffer.remaining();
            if (iRemaining < AesCtrHmacStreaming.this.f39321c) {
                throw new GeneralSecurityException("Ciphertext too short");
            }
            int i11 = iPosition + (iRemaining - AesCtrHmacStreaming.this.f39321c);
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.limit(i11);
            ByteBuffer byteBufferDuplicate2 = byteBuffer.duplicate();
            byteBufferDuplicate2.position(i11);
            this.f39330d.init(this.f39328b);
            this.f39330d.update(bArrM37501z);
            this.f39330d.update(byteBufferDuplicate);
            byte[] bArrCopyOf = Arrays.copyOf(this.f39330d.doFinal(), AesCtrHmacStreaming.this.f39321c);
            byte[] bArr = new byte[AesCtrHmacStreaming.this.f39321c];
            byteBufferDuplicate2.get(bArr);
            if (!Bytes.m37541b(bArr, bArrCopyOf)) {
                throw new GeneralSecurityException("Tag mismatch");
            }
            byteBuffer.limit(i11);
            this.f39329c.init(1, this.f39327a, new IvParameterSpec(bArrM37501z));
            this.f39329c.doFinal(byteBuffer, byteBuffer2);
        }
    }

    /* JADX INFO: renamed from: q6.a$b */
    /* JADX INFO: compiled from: AesCtrHmacStreaming.java */
    public class b implements StreamSegmentEncrypter {

        /* JADX INFO: renamed from: a */
        public final SecretKeySpec f39333a;

        /* JADX INFO: renamed from: b */
        public final SecretKeySpec f39334b;

        /* JADX INFO: renamed from: c */
        public final Cipher f39335c = AesCtrHmacStreaming.m37486s();

        /* JADX INFO: renamed from: d */
        public final Mac f39336d;

        /* JADX INFO: renamed from: e */
        public final byte[] f39337e;

        /* JADX INFO: renamed from: f */
        public ByteBuffer f39338f;

        /* JADX INFO: renamed from: g */
        public long f39339g;

        public b(byte[] bArr) {
            this.f39339g = 0L;
            this.f39336d = AesCtrHmacStreaming.this.m37498w();
            this.f39339g = 0L;
            byte[] bArrM37488B = AesCtrHmacStreaming.this.m37488B();
            byte[] bArrM37487A = AesCtrHmacStreaming.this.m37487A();
            this.f39337e = bArrM37487A;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(AesCtrHmacStreaming.this.mo37491e());
            this.f39338f = byteBufferAllocate;
            byteBufferAllocate.put((byte) AesCtrHmacStreaming.this.mo37491e());
            this.f39338f.put(bArrM37488B);
            this.f39338f.put(bArrM37487A);
            this.f39338f.flip();
            byte[] bArrM37496u = AesCtrHmacStreaming.this.m37496u(bArrM37488B, bArr);
            this.f39333a = AesCtrHmacStreaming.this.m37497v(bArrM37496u);
            this.f39334b = AesCtrHmacStreaming.this.m37495t(bArrM37496u);
        }

        @Override // p454q6.StreamSegmentEncrypter
        /* JADX INFO: renamed from: a */
        public synchronized void mo37504a(ByteBuffer byteBuffer, boolean z9, ByteBuffer byteBuffer2) {
            int iPosition = byteBuffer2.position();
            byte[] bArrM37501z = AesCtrHmacStreaming.this.m37501z(this.f39337e, this.f39339g, z9);
            this.f39335c.init(1, this.f39333a, new IvParameterSpec(bArrM37501z));
            this.f39339g++;
            this.f39335c.doFinal(byteBuffer, byteBuffer2);
            ByteBuffer byteBufferDuplicate = byteBuffer2.duplicate();
            byteBufferDuplicate.flip();
            byteBufferDuplicate.position(iPosition);
            this.f39336d.init(this.f39334b);
            this.f39336d.update(bArrM37501z);
            this.f39336d.update(byteBufferDuplicate);
            byteBuffer2.put(this.f39336d.doFinal(), 0, AesCtrHmacStreaming.this.f39321c);
        }

        @Override // p454q6.StreamSegmentEncrypter
        /* JADX INFO: renamed from: b */
        public synchronized void mo37505b(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, boolean z9, ByteBuffer byteBuffer3) {
            int iPosition = byteBuffer3.position();
            byte[] bArrM37501z = AesCtrHmacStreaming.this.m37501z(this.f39337e, this.f39339g, z9);
            this.f39335c.init(1, this.f39333a, new IvParameterSpec(bArrM37501z));
            this.f39339g++;
            this.f39335c.update(byteBuffer, byteBuffer3);
            this.f39335c.doFinal(byteBuffer2, byteBuffer3);
            ByteBuffer byteBufferDuplicate = byteBuffer3.duplicate();
            byteBufferDuplicate.flip();
            byteBufferDuplicate.position(iPosition);
            this.f39336d.init(this.f39334b);
            this.f39336d.update(bArrM37501z);
            this.f39336d.update(byteBufferDuplicate);
            byteBuffer3.put(this.f39336d.doFinal(), 0, AesCtrHmacStreaming.this.f39321c);
        }

        @Override // p454q6.StreamSegmentEncrypter
        /* JADX INFO: renamed from: c */
        public ByteBuffer mo37506c() {
            return this.f39338f.asReadOnlyBuffer();
        }
    }

    public AesCtrHmacStreaming(byte[] bArr, String str, int i10, String str2, int i11, int i12, int i13) throws GeneralSecurityException {
        if (!f39318i.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC streaming in FIPS-mode.");
        }
        m37475C(bArr.length, i10, str2, i11, i12, i13);
        this.f39326h = Arrays.copyOf(bArr, bArr.length);
        this.f39325g = str;
        this.f39319a = i10;
        this.f39320b = str2;
        this.f39321c = i11;
        this.f39322d = i12;
        this.f39324f = i13;
        this.f39323e = i12 - i11;
    }

    /* JADX INFO: renamed from: C */
    public static void m37475C(int i10, int i11, String str, int i12, int i13, int i14) throws InvalidAlgorithmParameterException {
        if (i10 < 16 || i10 < i11) {
            throw new InvalidAlgorithmParameterException("ikm too short, must be >= " + Math.max(16, i11));
        }
        Validators.m37575a(i11);
        if (i12 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small " + i12);
        }
        if ((str.equals("HmacSha1") && i12 > 20) || ((str.equals("HmacSha256") && i12 > 32) || (str.equals("HmacSha512") && i12 > 64))) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        if ((((i13 - i14) - i12) - i11) - 8 <= 0) {
            throw new InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
        }
    }

    /* JADX INFO: renamed from: s */
    public static Cipher m37486s() {
        return EngineFactory.f39398b.m37547a("AES/CTR/NoPadding");
    }

    /* JADX INFO: renamed from: A */
    public final byte[] m37487A() {
        return Random2.m37567c(7);
    }

    /* JADX INFO: renamed from: B */
    public final byte[] m37488B() {
        return Random2.m37567c(this.f39319a);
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
        return mo37491e() + this.f39324f;
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: d */
    public int mo37490d() {
        return this.f39322d;
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: e */
    public int mo37491e() {
        return this.f39319a + 8;
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: f */
    public int mo37492f() {
        return this.f39323e;
    }

    /* JADX INFO: renamed from: t */
    public final SecretKeySpec m37495t(byte[] bArr) {
        return new SecretKeySpec(bArr, this.f39319a, 32, this.f39320b);
    }

    /* JADX INFO: renamed from: u */
    public final byte[] m37496u(byte[] bArr, byte[] bArr2) {
        return Hkdf.m37559a(this.f39325g, this.f39326h, bArr, bArr2, this.f39319a + 32);
    }

    /* JADX INFO: renamed from: v */
    public final SecretKeySpec m37497v(byte[] bArr) {
        return new SecretKeySpec(bArr, 0, this.f39319a, "AES");
    }

    /* JADX INFO: renamed from: w */
    public final Mac m37498w() {
        return EngineFactory.f39399c.m37547a(this.f39320b);
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public a mo37493g() {
        return new a();
    }

    @Override // p454q6.NonceBasedStreamingAead
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public b mo37494h(byte[] bArr) {
        return new b(bArr);
    }

    /* JADX INFO: renamed from: z */
    public final byte[] m37501z(byte[] bArr, long j10, boolean z9) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        byteBufferAllocate.put(bArr);
        SubtleUtil.m37574c(byteBufferAllocate, j10);
        byteBufferAllocate.put(z9 ? (byte) 1 : (byte) 0);
        byteBufferAllocate.putInt(0);
        return byteBufferAllocate.array();
    }
}
