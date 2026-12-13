package com.adguard.flm.extensions;

import com.adguard.flm.driver.RustResponse;
import com.adguard.flm.logging.FlmLogger;
import com.squareup.wire.AbstractC7871q;
import com.squareup.wire.Message2;
import java.nio.ByteBuffer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: MessageCompanionExtensions.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a7\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/squareup/wire/m;", "T", "Lcom/squareup/wire/q;", "Lcom/adguard/flm/driver/RustResponse;", "response", "decodeFromResponse", "(Lcom/squareup/wire/q;Lcom/adguard/flm/driver/RustResponse;)Lcom/squareup/wire/m;", "flm_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class MessageCompanionExtensions_androidKt {
    public static final <T extends Message2<T, ?>> T decodeFromResponse(AbstractC7871q<T> abstractC7871q, RustResponse response) {
        Intrinsics3.m34267g(abstractC7871q, "<this>");
        Intrinsics3.m34267g(response, "response");
        ByteBuffer resultDataBuffer = response.getResultDataBuffer();
        if (resultDataBuffer == null) {
            return null;
        }
        byte[] bArr = new byte[resultDataBuffer.remaining()];
        resultDataBuffer.get(bArr);
        try {
            return abstractC7871q.decode(bArr);
        } catch (Throwable unused) {
            FlmLogger.error$flm_release$default(FlmLogger.INSTANCE, "The error occurred while decoding from response " + response.getResponseType(), null, 2, null);
            return null;
        }
    }
}
