package com.adguard.flm.extensions;

import com.adguard.flm.logging.FlmLogger;
import com.adguard.flm.protobuf.AGOuterError;
import com.squareup.wire.Message2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.adguard.flm.extensions.MessageCompanionExtensionsKt, reason: use source file name */
/* JADX INFO: compiled from: MessageCompanionExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\u0012\b\u0000\u0010\u0001*\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0000*\u00028\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/squareup/wire/m;", "T", "Lkotlin/Function1;", "Lcom/adguard/flm/protobuf/AGOuterError;", "errorGetter", "getOrProcessError", "(Lcom/squareup/wire/m;Lkotlin/jvm/functions/Function1;)Lcom/squareup/wire/m;", "flm_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class MessageCompanionExtensions {
    public static final <T extends Message2<T, ?>> T getOrProcessError(T t10, Function1<? super T, AGOuterError> errorGetter) {
        Intrinsics3.m34267g(t10, "<this>");
        Intrinsics3.m34267g(errorGetter, "errorGetter");
        AGOuterError aGOuterErrorInvoke = errorGetter.invoke(t10);
        if (aGOuterErrorInvoke == null) {
            return t10;
        }
        FlmLogger.error$flm_release$default(FlmLogger.INSTANCE, "The error occurred while processing " + t10 + ", error message: " + aGOuterErrorInvoke.getMessage(), null, 2, null);
        return null;
    }
}
