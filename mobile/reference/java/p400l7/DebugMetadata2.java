package p400l7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import java.lang.reflect.Field;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l7.g, reason: use source file name */
/* JADX INFO: compiled from: DebugMetadata.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Ll7/a;", "Ljava/lang/StackTraceElement;", DateTokenConverter.CONVERTER_KEY, "(Ll7/a;)Ljava/lang/StackTraceElement;", "Ll7/f;", "b", "(Ll7/a;)Ll7/f;", "", "c", "(Ll7/a;)I", "expected", "actual", "Le7/E;", "a", "(II)V", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DebugMetadata2 {
    /* JADX INFO: renamed from: a */
    public static final void m34390a(int i10, int i11) {
        if (i11 <= i10) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i10 + ", got " + i11 + ". Please update the Kotlin standard library.").toString());
    }

    /* JADX INFO: renamed from: b */
    public static final DebugMetadata m34391b(ContinuationImpl continuationImpl) {
        return (DebugMetadata) continuationImpl.getClass().getAnnotation(DebugMetadata.class);
    }

    /* JADX INFO: renamed from: c */
    public static final int m34392c(ContinuationImpl continuationImpl) {
        try {
            Field declaredField = continuationImpl.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(continuationImpl);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final StackTraceElement m34393d(ContinuationImpl continuationImpl) {
        String strM34385c;
        Intrinsics3.m34267g(continuationImpl, "<this>");
        DebugMetadata debugMetadataM34391b = m34391b(continuationImpl);
        if (debugMetadataM34391b == null) {
            return null;
        }
        m34390a(1, debugMetadataM34391b.m34389v());
        int iM34392c = m34392c(continuationImpl);
        int i10 = iM34392c < 0 ? -1 : debugMetadataM34391b.m34387l()[iM34392c];
        String strM34398b = DebugMetadata3.f37011a.m34398b(continuationImpl);
        if (strM34398b == null) {
            strM34385c = debugMetadataM34391b.m34385c();
        } else {
            strM34385c = strM34398b + JsonPointer.SEPARATOR + debugMetadataM34391b.m34385c();
        }
        return new StackTraceElement(strM34385c, debugMetadataM34391b.m34388m(), debugMetadataM34391b.m34386f(), i10);
    }
}
