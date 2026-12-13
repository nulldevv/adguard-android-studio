package io.sentry;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: io.sentry.t, reason: use source file name */
/* JADX INFO: compiled from: EnvelopeReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EnvelopeReader implements IEnvelopeReader {

    /* JADX INFO: renamed from: b */
    public static final Charset f15931b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final ISerializer f15932a;

    public EnvelopeReader(ISerializer iSerializer) {
        this.f15932a = iSerializer;
    }

    @Override // io.sentry.IEnvelopeReader
    /* JADX INFO: renamed from: a */
    public SentryEnvelope mo16093a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i9 = 0;
        int i10 = -1;
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 <= 0) {
                    break;
                }
                for (int i12 = 0; i10 == -1 && i12 < i11; i12++) {
                    if (bArr[i12] == 10) {
                        i10 = i9 + i12;
                        break;
                    }
                }
                byteArrayOutputStream.write(bArr, 0, i11);
                i9 += i11;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length == 0) {
            throw new IllegalArgumentException("Empty stream.");
        }
        if (i10 == -1) {
            throw new IllegalArgumentException("Envelope contains no header.");
        }
        SentryEnvelopeHeader sentryEnvelopeHeaderM18353b = m18353b(byteArray, 0, i10);
        if (sentryEnvelopeHeaderM18353b == null) {
            throw new IllegalArgumentException("Envelope header is null.");
        }
        int i13 = i10 + 1;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i14 = i13;
            while (true) {
                if (i14 >= byteArray.length) {
                    i14 = -1;
                    break;
                }
                if (byteArray[i14] == 10) {
                    break;
                }
                i14++;
            }
            if (i14 == -1) {
                throw new IllegalArgumentException("Invalid envelope. Item at index '" + arrayList.size() + "'. has no header delimiter.");
            }
            SentryEnvelopeItemHeader sentryEnvelopeItemHeaderM18354c = m18354c(byteArray, i13, i14 - i13);
            if (sentryEnvelopeItemHeaderM18354c == null || sentryEnvelopeItemHeaderM18354c.m16388a() <= 0) {
                throw new IllegalArgumentException("Item header at index '" + arrayList.size() + "' is null or empty.");
            }
            int iM16388a = sentryEnvelopeItemHeaderM18354c.m16388a() + i14;
            int i15 = iM16388a + 1;
            if (i15 > byteArray.length) {
                throw new IllegalArgumentException("Invalid length for item at index '" + arrayList.size() + "'. Item is '" + i15 + "' bytes. There are '" + byteArray.length + "' in the buffer.");
            }
            arrayList.add(new SentryEnvelopeItem(sentryEnvelopeItemHeaderM18354c, Arrays.copyOfRange(byteArray, i14 + 1, i15)));
            if (i15 == byteArray.length) {
                break;
            }
            i13 = iM16388a + 2;
            if (i13 == byteArray.length) {
                if (byteArray[i15] == 10) {
                    break;
                }
                throw new IllegalArgumentException("Envelope has invalid data following an item.");
            }
        }
        SentryEnvelope sentryEnvelope = new SentryEnvelope(sentryEnvelopeHeaderM18353b, arrayList);
        byteArrayOutputStream.close();
        return sentryEnvelope;
    }

    /* JADX INFO: renamed from: b */
    public final SentryEnvelopeHeader m18353b(byte[] bArr, int i9, int i10) {
        StringReader stringReader = new StringReader(new String(bArr, i9, i10, f15931b));
        try {
            SentryEnvelopeHeader sentryEnvelopeHeader = (SentryEnvelopeHeader) this.f15932a.mo16001c(stringReader, SentryEnvelopeHeader.class);
            stringReader.close();
            return sentryEnvelopeHeader;
        } catch (Throwable th) {
            try {
                stringReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final SentryEnvelopeItemHeader m18354c(byte[] bArr, int i9, int i10) {
        StringReader stringReader = new StringReader(new String(bArr, i9, i10, f15931b));
        try {
            SentryEnvelopeItemHeader sentryEnvelopeItemHeader = (SentryEnvelopeItemHeader) this.f15932a.mo16001c(stringReader, SentryEnvelopeItemHeader.class);
            stringReader.close();
            return sentryEnvelopeItemHeader;
        } catch (Throwable th) {
            try {
                stringReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
