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
/* JADX INFO: loaded from: classes3.dex */
public final class EnvelopeReader implements IEnvelopeReader {

    /* JADX INFO: renamed from: b */
    public static final Charset f35783b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final ISerializer f35784a;

    public EnvelopeReader(ISerializer iSerializer) {
        this.f35784a = iSerializer;
    }

    @Override // io.sentry.IEnvelopeReader
    /* JADX INFO: renamed from: a */
    public SentryEnvelope mo30273a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        int i11 = -1;
        while (true) {
            try {
                int i12 = inputStream.read(bArr);
                if (i12 <= 0) {
                    break;
                }
                for (int i13 = 0; i11 == -1 && i13 < i12; i13++) {
                    if (bArr[i13] == 10) {
                        i11 = i10 + i13;
                        break;
                    }
                }
                byteArrayOutputStream.write(bArr, 0, i12);
                i10 += i12;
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
        if (i11 == -1) {
            throw new IllegalArgumentException("Envelope contains no header.");
        }
        SentryEnvelopeHeader sentryEnvelopeHeaderM32533b = m32533b(byteArray, 0, i11);
        if (sentryEnvelopeHeaderM32533b == null) {
            throw new IllegalArgumentException("Envelope header is null.");
        }
        int i14 = i11 + 1;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i15 = i14;
            while (true) {
                if (i15 >= byteArray.length) {
                    i15 = -1;
                    break;
                }
                if (byteArray[i15] == 10) {
                    break;
                }
                i15++;
            }
            if (i15 == -1) {
                throw new IllegalArgumentException("Invalid envelope. Item at index '" + arrayList.size() + "'. has no header delimiter.");
            }
            SentryEnvelopeItemHeader sentryEnvelopeItemHeaderM32534c = m32534c(byteArray, i14, i15 - i14);
            if (sentryEnvelopeItemHeaderM32534c == null || sentryEnvelopeItemHeaderM32534c.m30568a() <= 0) {
                throw new IllegalArgumentException("Item header at index '" + arrayList.size() + "' is null or empty.");
            }
            int iM30568a = sentryEnvelopeItemHeaderM32534c.m30568a() + i15;
            int i16 = iM30568a + 1;
            if (i16 > byteArray.length) {
                throw new IllegalArgumentException("Invalid length for item at index '" + arrayList.size() + "'. Item is '" + i16 + "' bytes. There are '" + byteArray.length + "' in the buffer.");
            }
            arrayList.add(new SentryEnvelopeItem(sentryEnvelopeItemHeaderM32534c, Arrays.copyOfRange(byteArray, i15 + 1, i16)));
            if (i16 == byteArray.length) {
                break;
            }
            i14 = iM30568a + 2;
            if (i14 == byteArray.length) {
                if (byteArray[i16] == 10) {
                    break;
                }
                throw new IllegalArgumentException("Envelope has invalid data following an item.");
            }
        }
        SentryEnvelope sentryEnvelope = new SentryEnvelope(sentryEnvelopeHeaderM32533b, arrayList);
        byteArrayOutputStream.close();
        return sentryEnvelope;
    }

    /* JADX INFO: renamed from: b */
    public final SentryEnvelopeHeader m32533b(byte[] bArr, int i10, int i11) {
        StringReader stringReader = new StringReader(new String(bArr, i10, i11, f35783b));
        try {
            SentryEnvelopeHeader sentryEnvelopeHeader = (SentryEnvelopeHeader) this.f35784a.mo30181c(stringReader, SentryEnvelopeHeader.class);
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
    public final SentryEnvelopeItemHeader m32534c(byte[] bArr, int i10, int i11) {
        StringReader stringReader = new StringReader(new String(bArr, i10, i11, f35783b));
        try {
            SentryEnvelopeItemHeader sentryEnvelopeItemHeader = (SentryEnvelopeItemHeader) this.f35784a.mo30181c(stringReader, SentryEnvelopeItemHeader.class);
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
