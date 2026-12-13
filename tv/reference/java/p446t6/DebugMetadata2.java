package p446t6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.fasterxml.jackson.core.JsonPointer;
import java.lang.reflect.Field;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t6.g, reason: use source file name */
/* JADX INFO: compiled from: DebugMetadata.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Lt6/a;", "Ljava/lang/StackTraceElement;", DateTokenConverter.CONVERTER_KEY, "(Lt6/a;)Ljava/lang/StackTraceElement;", "Lt6/f;", "b", "(Lt6/a;)Lt6/f;", "", "c", "(Lt6/a;)I", "expected", "actual", "Lm6/E;", "a", "(II)V", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DebugMetadata2 {
    /* JADX INFO: renamed from: a */
    public static final void m24789a(int i9, int i10) {
        if (i10 <= i9) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i9 + ", got " + i10 + ". Please update the Kotlin standard library.").toString());
    }

    /* JADX INFO: renamed from: b */
    public static final DebugMetadata m24790b(ContinuationImpl continuationImpl) {
        return (DebugMetadata) continuationImpl.getClass().getAnnotation(DebugMetadata.class);
    }

    /* JADX INFO: renamed from: c */
    public static final int m24791c(ContinuationImpl continuationImpl) {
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
    public static final StackTraceElement m24792d(ContinuationImpl continuationImpl) {
        String strM24784c;
        Intrinsics.m19859f(continuationImpl, "<this>");
        DebugMetadata debugMetadataM24790b = m24790b(continuationImpl);
        if (debugMetadataM24790b == null) {
            return null;
        }
        m24789a(1, debugMetadataM24790b.m24788v());
        int iM24791c = m24791c(continuationImpl);
        int i9 = iM24791c < 0 ? -1 : debugMetadataM24790b.m24786l()[iM24791c];
        String strM24797b = DebugMetadata3.f20805a.m24797b(continuationImpl);
        if (strM24797b == null) {
            strM24784c = debugMetadataM24790b.m24784c();
        } else {
            strM24784c = strM24797b + JsonPointer.SEPARATOR + debugMetadataM24790b.m24784c();
        }
        return new StackTraceElement(strM24784c, debugMetadataM24790b.m24787m(), debugMetadataM24790b.m24785f(), i9);
    }
}
