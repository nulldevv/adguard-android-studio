package com.squareup.wire;

import java.net.ProtocolException;
import p007A6.JvmPlatformAnnotations;
import p376m6.NoWhenBranchMatchedException;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.squareup.wire.d, reason: use source file name */
/* JADX INFO: compiled from: FieldEncoding.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m19802d2 = {"Lcom/squareup/wire/d;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "Lcom/squareup/wire/q;", "rawProtoAdapter", "()Lcom/squareup/wire/q;", "I", "getValue$wire_runtime", "()I", "Companion", "a", "VARINT", "FIXED64", "LENGTH_DELIMITED", "FIXED32", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum FieldEncoding {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: com.squareup.wire.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FieldEncoding.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0081\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/squareup/wire/d$a;", "", "<init>", "()V", "", "value", "Lcom/squareup/wire/d;", "a", "(I)Lcom/squareup/wire/d;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final FieldEncoding m13985a(int value) throws ProtocolException {
            if (value == 0) {
                return FieldEncoding.VARINT;
            }
            if (value == 1) {
                return FieldEncoding.FIXED64;
            }
            if (value == 2) {
                return FieldEncoding.LENGTH_DELIMITED;
            }
            if (value == 5) {
                return FieldEncoding.FIXED32;
            }
            throw new ProtocolException("Unexpected FieldEncoding: " + value);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.d$b */
    /* JADX INFO: compiled from: FieldEncoding.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12001a;

        static {
            int[] iArr = new int[FieldEncoding.values().length];
            try {
                iArr[FieldEncoding.VARINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FieldEncoding.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FieldEncoding.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FieldEncoding.LENGTH_DELIMITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12001a = iArr;
        }
    }

    FieldEncoding(int i9) {
        this.value = i9;
    }

    public static EnumEntries<FieldEncoding> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getValue$wire_runtime, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    public final AbstractC5259q<?> rawProtoAdapter() {
        int i9 = b.f12001a[ordinal()];
        if (i9 == 1) {
            return AbstractC5259q.UINT64;
        }
        if (i9 == 2) {
            return AbstractC5259q.FIXED32;
        }
        if (i9 == 3) {
            return AbstractC5259q.FIXED64;
        }
        if (i9 == 4) {
            return AbstractC5259q.BYTES;
        }
        throw new NoWhenBranchMatchedException();
    }
}
