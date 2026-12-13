package com.fasterxml.jackson.module.kotlin;

import androidx.core.app.NotificationCompat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import java.io.Closeable;
import p008A7.KParameter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: Exceptions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB%\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/fasterxml/jackson/module/kotlin/MissingKotlinParameterException;", "Lcom/fasterxml/jackson/databind/exc/MismatchedInputException;", "LA7/j;", "parameter", "Lcom/fasterxml/jackson/core/JsonParser;", "processor", "", NotificationCompat.CATEGORY_MESSAGE, "<init>", "(LA7/j;Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;)V", "Ljava/io/Closeable;", "(LA7/j;Ljava/io/Closeable;Ljava/lang/String;)V", "LA7/j;", "getParameter", "()LA7/j;", "jackson-module-kotlin"}, m34210k = 1, m34211mv = {1, 4, 0})
public final class MissingKotlinParameterException extends MismatchedInputException {
    private final KParameter parameter;

    public /* synthetic */ MissingKotlinParameterException(KParameter kParameter, JsonParser jsonParser, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kParameter, (i10 & 2) != 0 ? null : jsonParser, str);
    }

    public final KParameter getParameter() {
        return this.parameter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MissingKotlinParameterException(KParameter parameter, JsonParser jsonParser, String msg) {
        super(jsonParser, msg);
        Intrinsics3.m34267g(parameter, "parameter");
        Intrinsics3.m34267g(msg, "msg");
        this.parameter = parameter;
    }

    public /* synthetic */ MissingKotlinParameterException(KParameter kParameter, Closeable closeable, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kParameter, (i10 & 2) != 0 ? null : closeable, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MissingKotlinParameterException(KParameter parameter, Closeable closeable, String msg) {
        this(parameter, (JsonParser) closeable, msg);
        Intrinsics3.m34267g(parameter, "parameter");
        Intrinsics3.m34267g(msg, "msg");
        if (closeable == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.fasterxml.jackson.core.JsonParser");
        }
    }
}
