package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p259Z8.BufferedSink;
import p259Z8.ByteString;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: com.squareup.wire.u, reason: use source file name */
/* JADX INFO: compiled from: ProtoWriter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0015J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lcom/squareup/wire/u;", "", "LZ8/c;", "sink", "<init>", "(LZ8/c;)V", "LZ8/e;", "value", "Le7/E;", "a", "(LZ8/e;)V", "", "e", "(Ljava/lang/String;)V", "", "fieldNumber", "Lcom/squareup/wire/d;", "fieldEncoding", "f", "(ILcom/squareup/wire/d;)V", DateTokenConverter.CONVERTER_KEY, "(I)V", "g", "", "h", "(J)V", "b", "c", "LZ8/c;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtoWriter {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BufferedSink sink;

    /* JADX INFO: renamed from: com.squareup.wire.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProtoWriter.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0015\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lcom/squareup/wire/u$a;", "", "<init>", "()V", "", "fieldNumber", "Lcom/squareup/wire/d;", "fieldEncoding", "f", "(ILcom/squareup/wire/d;)I", "tag", "g", "(I)I", "value", "e", "h", "", IntegerTokenConverter.CONVERTER_KEY, "(J)I", "n", "c", "a", DateTokenConverter.CONVERTER_KEY, "(J)J", "b", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final int m26289a(int n10) {
            return (-(n10 & 1)) ^ (n10 >>> 1);
        }

        /* JADX INFO: renamed from: b */
        public final long m26290b(long n10) {
            return (-(n10 & 1)) ^ (n10 >>> 1);
        }

        /* JADX INFO: renamed from: c */
        public final int m26291c(int n10) {
            return (n10 >> 31) ^ (n10 << 1);
        }

        /* JADX INFO: renamed from: d */
        public final long m26292d(long n10) {
            return (n10 >> 63) ^ (n10 << 1);
        }

        /* JADX INFO: renamed from: e */
        public final int m26293e(int value) {
            if (value >= 0) {
                return m26296h(value);
            }
            return 10;
        }

        /* JADX INFO: renamed from: f */
        public final int m26294f(int fieldNumber, FieldEncoding fieldEncoding) {
            Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
            return (fieldNumber << 3) | fieldEncoding.getValue();
        }

        /* JADX INFO: renamed from: g */
        public final int m26295g(int tag) {
            return m26296h(m26294f(tag, FieldEncoding.VARINT));
        }

        /* JADX INFO: renamed from: h */
        public final int m26296h(int value) {
            if ((value & (-128)) == 0) {
                return 1;
            }
            if ((value & (-16384)) == 0) {
                return 2;
            }
            if (((-2097152) & value) == 0) {
                return 3;
            }
            return (value & (-268435456)) == 0 ? 4 : 5;
        }

        /* JADX INFO: renamed from: i */
        public final int m26297i(long value) {
            if (((-128) & value) == 0) {
                return 1;
            }
            if (((-16384) & value) == 0) {
                return 2;
            }
            if (((-2097152) & value) == 0) {
                return 3;
            }
            if (((-268435456) & value) == 0) {
                return 4;
            }
            if (((-34359738368L) & value) == 0) {
                return 5;
            }
            if (((-4398046511104L) & value) == 0) {
                return 6;
            }
            if (((-562949953421312L) & value) == 0) {
                return 7;
            }
            if (((-72057594037927936L) & value) == 0) {
                return 8;
            }
            return (value & Long.MIN_VALUE) == 0 ? 9 : 10;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ProtoWriter(BufferedSink sink) {
        Intrinsics3.m34267g(sink, "sink");
        this.sink = sink;
    }

    /* JADX INFO: renamed from: a */
    public final void m26281a(ByteString value) {
        Intrinsics3.m34267g(value, "value");
        this.sink.mo14118K0(value);
    }

    /* JADX INFO: renamed from: b */
    public final void m26282b(int value) {
        this.sink.mo14113H(value);
    }

    /* JADX INFO: renamed from: c */
    public final void m26283c(long value) {
        this.sink.mo14107C(value);
    }

    /* JADX INFO: renamed from: d */
    public final void m26284d(int value) {
        if (value >= 0) {
            m26287g(value);
        } else {
            m26288h(value);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26285e(String value) {
        Intrinsics3.m34267g(value, "value");
        this.sink.mo14134b0(value);
    }

    /* JADX INFO: renamed from: f */
    public final void m26286f(int fieldNumber, FieldEncoding fieldEncoding) {
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        m26287g(INSTANCE.m26294f(fieldNumber, fieldEncoding));
    }

    /* JADX INFO: renamed from: g */
    public final void m26287g(int value) {
        while ((value & (-128)) != 0) {
            this.sink.mo14116J((value & 127) | 128);
            value >>>= 7;
        }
        this.sink.mo14116J(value);
    }

    /* JADX INFO: renamed from: h */
    public final void m26288h(long value) {
        while (((-128) & value) != 0) {
            this.sink.mo14116J((((int) value) & 127) | 128);
            value >>>= 7;
        }
        this.sink.mo14116J((int) value);
    }
}
