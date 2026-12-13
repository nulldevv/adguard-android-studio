package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlinx.datetime.internal.dateCalculations;
import p328h8.ByteString2;
import p328h8.Utf83;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.r */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\f\u0010\u0003\u001a\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\r\u0010\u0003\u001a\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u0003\u001a\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0003\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0003\u001a\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u0003\u001a\u0019\u0010\u001c\u001a\f\u0012\b\u0012\u00060\u001aj\u0002`\u001b0\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u0003\u001a\u0019\u0010\u001f\u001a\f\u0012\b\u0012\u00060\u001dj\u0002`\u001e0\u0000H\u0000¢\u0006\u0004\b\u001f\u0010\u0003\u001a\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0000H\u0000¢\u0006\u0004\b!\u0010\u0003\u001a!\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0002\b\u0003\u0018\u00010\"0\u0000H\u0000¢\u0006\u0004\b#\u0010\u0003\u001a\u001b\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010$0\u0000H\u0000¢\u0006\u0004\b%\u0010\u0003\u001a\u0017\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0000H\u0000¢\u0006\u0004\b'\u0010\u0003\u001a\u0017\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0000H\u0000¢\u0006\u0004\b)\u0010\u0003\u001a7\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0000\"\b\b\u0000\u0010**\u00020(2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010,\u001a\u00020\u0016H\u0000¢\u0006\u0004\b-\u0010.¨\u0006/"}, m19802d2 = {"Lcom/squareup/wire/q;", "", "a", "()Lcom/squareup/wire/q;", "", "j", "u", "n", "f", "l", "", "k", "v", "o", "g", "m", "Lcom/squareup/wire/f;", "h", "()Lcom/squareup/wire/f;", "Lcom/squareup/wire/b;", "c", "()Lcom/squareup/wire/b;", "", "p", "Lh8/e;", "b", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", DateTokenConverter.CONVERTER_KEY, "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", IntegerTokenConverter.CONVERTER_KEY, "Lm6/E;", "e", "", "r", "", "q", "", "s", "", "t", "T", "delegate", "typeUrl", "w", "(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;", "wire-runtime"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C5260r {

    /* JADX INFO: renamed from: com.squareup.wire.r$a */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"com/squareup/wire/r$a", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(Z)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Z)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Z)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Boolean;", "e", "(Z)Ljava/lang/Boolean;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends AbstractC5259q<Boolean> {
        public a(FieldEncoding fieldEncoding, KClass<Boolean> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, Boolean.FALSE);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Boolean.valueOf(reader.m14202q() != 0);
        }

        /* JADX INFO: renamed from: b */
        public void m14096b(ProtoWriter writer, boolean value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14212g(value ? 1 : 0);
        }

        /* JADX INFO: renamed from: c */
        public void m14097c(ReverseProtoWriter writer, boolean value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14245o(value ? 1 : 0);
        }

        /* JADX INFO: renamed from: d */
        public int m14098d(boolean value) {
            return 1;
        }

        /* JADX INFO: renamed from: e */
        public Boolean m14099e(boolean value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Boolean bool) {
            m14096b(protoWriter, bool.booleanValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Boolean bool) {
            return m14098d(bool.booleanValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Boolean redact(Boolean bool) {
            return m14099e(bool.booleanValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Boolean bool) {
            m14097c(reverseProtoWriter, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$b */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"com/squareup/wire/r$b", "Lcom/squareup/wire/q;", "Lh8/e;", "value", "", DateTokenConverter.CONVERTER_KEY, "(Lh8/e;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Lh8/e;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Lh8/e;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Lh8/e;", "e", "(Lh8/e;)Lh8/e;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends AbstractC5259q<ByteString2> {
        public b(FieldEncoding fieldEncoding, KClass<ByteString2> kClass, Syntax syntax, ByteString2 byteString2) {
            super(fieldEncoding, kClass, (String) null, syntax, byteString2);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ByteString2 decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return reader.m14197l();
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, ByteString2 value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
            writer.m14206a(value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, ByteString2 value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
            writer.m14237g(value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(ByteString2 value) {
            Intrinsics.m19859f(value, "value");
            return value.m15459u();
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ByteString2 redact(ByteString2 value) {
            Intrinsics.m19859f(value, "value");
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$c */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u00020\u0016*\u00060\u0002j\u0002`\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\u00020\u0005*\u00060\u0002j\u0002`\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007¨\u0006\u001c"}, m19802d2 = {"com/squareup/wire/r$c", "Lcom/squareup/wire/q;", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/time/Duration;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Ljava/time/Duration;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/time/Duration;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/time/Duration;", "g", "(Ljava/time/Duration;)Ljava/time/Duration;", "", "f", "(Ljava/time/Duration;)J", "sameSignSeconds", "e", "sameSignNanos", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c extends AbstractC5259q<Duration> {
        public c(FieldEncoding fieldEncoding, KClass<Duration> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.Duration", syntax);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Duration decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            long jM14190e = reader.m14190e();
            long jLongValue = 0;
            int iIntValue = 0;
            while (true) {
                int iM14195j = reader.m14195j();
                if (iM14195j == -1) {
                    reader.m14191f(jM14190e);
                    Duration durationOfSeconds = Duration.ofSeconds(jLongValue, iIntValue);
                    Intrinsics.m19858e(durationOfSeconds, "ofSeconds(...)");
                    return durationOfSeconds;
                }
                if (iM14195j == 1) {
                    jLongValue = AbstractC5259q.INT64.decode(reader).longValue();
                } else if (iM14195j != 2) {
                    reader.m14201p(iM14195j);
                } else {
                    iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                }
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Duration value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
            long jM14110f = m14110f(value);
            if (jM14110f != 0) {
                AbstractC5259q.INT64.encodeWithTag(writer, 1, Long.valueOf(jM14110f));
            }
            int iM14109e = m14109e(value);
            if (iM14109e != 0) {
                AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(iM14109e));
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Duration value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
            int iM14109e = m14109e(value);
            if (iM14109e != 0) {
                AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(iM14109e));
            }
            long jM14110f = m14110f(value);
            if (jM14110f != 0) {
                AbstractC5259q.INT64.encodeWithTag(writer, 1, Long.valueOf(jM14110f));
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Duration value) {
            Intrinsics.m19859f(value, "value");
            long jM14110f = m14110f(value);
            int iEncodedSizeWithTag = jM14110f != 0 ? AbstractC5259q.INT64.encodedSizeWithTag(1, Long.valueOf(jM14110f)) : 0;
            int iM14109e = m14109e(value);
            return iM14109e != 0 ? iEncodedSizeWithTag + AbstractC5259q.INT32.encodedSizeWithTag(2, Integer.valueOf(iM14109e)) : iEncodedSizeWithTag;
        }

        /* JADX INFO: renamed from: e */
        public final int m14109e(Duration duration) {
            return (duration.getSeconds() >= 0 || duration.getNano() == 0) ? duration.getNano() : duration.getNano() - dateCalculations.NANOS_PER_ONE;
        }

        /* JADX INFO: renamed from: f */
        public final long m14110f(Duration duration) {
            return (duration.getSeconds() >= 0 || duration.getNano() == 0) ? duration.getSeconds() : duration.getSeconds() + 1;
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Duration redact(Duration value) {
            Intrinsics.m19859f(value, "value");
            return value;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$d */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"com/squareup/wire/r$d", "Lcom/squareup/wire/q;", "Lm6/E;", "value", "", DateTokenConverter.CONVERTER_KEY, "(Lm6/E;)I", "Lcom/squareup/wire/u;", "writer", "b", "(Lcom/squareup/wire/u;Lm6/E;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Lm6/E;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)V", "e", "(Lm6/E;)V", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d extends AbstractC5259q<Unit> {
        public d(FieldEncoding fieldEncoding, KClass<Unit> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.Empty", syntax);
        }

        /* JADX INFO: renamed from: a */
        public void m14112a(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            long jM14190e = reader.m14190e();
            while (true) {
                int iM14195j = reader.m14195j();
                if (iM14195j == -1) {
                    reader.m14191f(jM14190e);
                    return;
                }
                reader.m14201p(iM14195j);
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Unit value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Unit value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Unit value) {
            Intrinsics.m19859f(value, "value");
            return 0;
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Unit decode(ProtoReader protoReader) {
            m14112a(protoReader);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: e */
        public void m14116e(Unit value) {
            Intrinsics.m19859f(value, "value");
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Unit redact(Unit unit) {
            m14116e(unit);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$e */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"com/squareup/wire/r$e", "Lcom/squareup/wire/q;", "", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;I)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e extends AbstractC5259q<Integer> {
        public e(FieldEncoding fieldEncoding, KClass<Integer> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Integer.valueOf(reader.m14198m());
        }

        /* JADX INFO: renamed from: b */
        public void m14118b(ProtoWriter writer, int value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14207b(value);
        }

        /* JADX INFO: renamed from: c */
        public void m14119c(ReverseProtoWriter writer, int value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14238h(value);
        }

        /* JADX INFO: renamed from: d */
        public int m14120d(int value) {
            return 4;
        }

        /* JADX INFO: renamed from: e */
        public Integer m14121e(int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
            m14118b(protoWriter, num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return m14120d(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Integer redact(Integer num) {
            return m14121e(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Integer num) {
            m14119c(reverseProtoWriter, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$f */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"com/squareup/wire/r$f", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(J)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;J)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;J)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f extends AbstractC5259q<Long> {
        public f(FieldEncoding fieldEncoding, KClass<Long> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0L);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Long.valueOf(reader.m14199n());
        }

        /* JADX INFO: renamed from: b */
        public void m14123b(ProtoWriter writer, long value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14208c(value);
        }

        /* JADX INFO: renamed from: c */
        public void m14124c(ReverseProtoWriter writer, long value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14239i(value);
        }

        /* JADX INFO: renamed from: d */
        public int m14125d(long value) {
            return 8;
        }

        /* JADX INFO: renamed from: e */
        public Long m14126e(long value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l9) {
            m14123b(protoWriter, l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Long l9) {
            return m14125d(l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Long redact(Long l9) {
            return m14126e(l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Long l9) {
            m14124c(reverseProtoWriter, l9.longValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$g */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"com/squareup/wire/r$g", "Lcom/squareup/wire/q;", "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/time/Instant;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Ljava/time/Instant;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/time/Instant;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/time/Instant;", "e", "(Ljava/time/Instant;)Ljava/time/Instant;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class g extends AbstractC5259q<Instant> {
        public g(FieldEncoding fieldEncoding, KClass<Instant> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.Timestamp", syntax);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Instant decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            long jM14190e = reader.m14190e();
            long jLongValue = 0;
            int iIntValue = 0;
            while (true) {
                int iM14195j = reader.m14195j();
                if (iM14195j == -1) {
                    reader.m14191f(jM14190e);
                    Instant instantOfEpochSecond = Instant.ofEpochSecond(jLongValue, iIntValue);
                    Intrinsics.m19858e(instantOfEpochSecond, "ofEpochSecond(...)");
                    return instantOfEpochSecond;
                }
                if (iM14195j == 1) {
                    jLongValue = AbstractC5259q.INT64.decode(reader).longValue();
                } else if (iM14195j != 2) {
                    reader.m14201p(iM14195j);
                } else {
                    iIntValue = AbstractC5259q.INT32.decode(reader).intValue();
                }
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Instant value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
            long epochSecond = value.getEpochSecond();
            if (epochSecond != 0) {
                AbstractC5259q.INT64.encodeWithTag(writer, 1, Long.valueOf(epochSecond));
            }
            int nano = value.getNano();
            if (nano != 0) {
                AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(nano));
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Instant value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
            int nano = value.getNano();
            if (nano != 0) {
                AbstractC5259q.INT32.encodeWithTag(writer, 2, Integer.valueOf(nano));
            }
            long epochSecond = value.getEpochSecond();
            if (epochSecond != 0) {
                AbstractC5259q.INT64.encodeWithTag(writer, 1, Long.valueOf(epochSecond));
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Instant value) {
            Intrinsics.m19859f(value, "value");
            long epochSecond = value.getEpochSecond();
            int iEncodedSizeWithTag = epochSecond != 0 ? AbstractC5259q.INT64.encodedSizeWithTag(1, Long.valueOf(epochSecond)) : 0;
            int nano = value.getNano();
            return nano != 0 ? iEncodedSizeWithTag + AbstractC5259q.INT32.encodedSizeWithTag(2, Integer.valueOf(nano)) : iEncodedSizeWithTag;
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Instant redact(Instant value) {
            Intrinsics.m19859f(value, "value");
            return value;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$h */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"com/squareup/wire/r$h", "Lcom/squareup/wire/q;", "", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;I)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class h extends AbstractC5259q<Integer> {
        public h(FieldEncoding fieldEncoding, KClass<Integer> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Integer.valueOf(reader.m14202q());
        }

        /* JADX INFO: renamed from: b */
        public void m14133b(ProtoWriter writer, int value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14209d(value);
        }

        /* JADX INFO: renamed from: c */
        public void m14134c(ReverseProtoWriter writer, int value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14241k(value);
        }

        /* JADX INFO: renamed from: d */
        public int m14135d(int value) {
            return ProtoWriter.INSTANCE.m14218e(value);
        }

        /* JADX INFO: renamed from: e */
        public Integer m14136e(int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
            m14133b(protoWriter, num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return m14135d(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Integer redact(Integer num) {
            return m14136e(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Integer num) {
            m14134c(reverseProtoWriter, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$i */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"com/squareup/wire/r$i", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(J)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;J)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;J)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class i extends AbstractC5259q<Long> {
        public i(FieldEncoding fieldEncoding, KClass<Long> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0L);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Long.valueOf(reader.m14203r());
        }

        /* JADX INFO: renamed from: b */
        public void m14138b(ProtoWriter writer, long value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14213h(value);
        }

        /* JADX INFO: renamed from: c */
        public void m14139c(ReverseProtoWriter writer, long value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14246p(value);
        }

        /* JADX INFO: renamed from: d */
        public int m14140d(long value) {
            return ProtoWriter.INSTANCE.m14222i(value);
        }

        /* JADX INFO: renamed from: e */
        public Long m14141e(long value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l9) {
            m14138b(protoWriter, l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Long l9) {
            return m14140d(l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Long redact(Long l9) {
            return m14141e(l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Long l9) {
            m14139c(reverseProtoWriter, l9.longValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$j */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"com/squareup/wire/r$j", "Lcom/squareup/wire/q;", "", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;I)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class j extends AbstractC5259q<Integer> {
        public j(FieldEncoding fieldEncoding, KClass<Integer> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Integer.valueOf(ProtoWriter.INSTANCE.m14214a(reader.m14202q()));
        }

        /* JADX INFO: renamed from: b */
        public void m14143b(ProtoWriter writer, int value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14212g(ProtoWriter.INSTANCE.m14216c(value));
        }

        /* JADX INFO: renamed from: c */
        public void m14144c(ReverseProtoWriter writer, int value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14245o(ProtoWriter.INSTANCE.m14216c(value));
        }

        /* JADX INFO: renamed from: d */
        public int m14145d(int value) {
            ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
            return companion.m14221h(companion.m14216c(value));
        }

        /* JADX INFO: renamed from: e */
        public Integer m14146e(int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
            m14143b(protoWriter, num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return m14145d(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Integer redact(Integer num) {
            return m14146e(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Integer num) {
            m14144c(reverseProtoWriter, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$k */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"com/squareup/wire/r$k", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(J)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;J)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;J)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class k extends AbstractC5259q<Long> {
        public k(FieldEncoding fieldEncoding, KClass<Long> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0L);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Long.valueOf(ProtoWriter.INSTANCE.m14215b(reader.m14203r()));
        }

        /* JADX INFO: renamed from: b */
        public void m14148b(ProtoWriter writer, long value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14213h(ProtoWriter.INSTANCE.m14217d(value));
        }

        /* JADX INFO: renamed from: c */
        public void m14149c(ReverseProtoWriter writer, long value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14246p(ProtoWriter.INSTANCE.m14217d(value));
        }

        /* JADX INFO: renamed from: d */
        public int m14150d(long value) {
            ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
            return companion.m14222i(companion.m14217d(value));
        }

        /* JADX INFO: renamed from: e */
        public Long m14151e(long value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l9) {
            m14148b(protoWriter, l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Long l9) {
            return m14150d(l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Long redact(Long l9) {
            return m14151e(l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Long l9) {
            m14149c(reverseProtoWriter, l9.longValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$l */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"com/squareup/wire/r$l", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Ljava/lang/String;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/lang/String;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/String;", "e", "(Ljava/lang/String;)Ljava/lang/String;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class l extends AbstractC5259q<String> {
        public l(FieldEncoding fieldEncoding, KClass<String> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, "");
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return reader.m14200o();
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, String value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
            writer.m14210e(value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, String value) {
            Intrinsics.m19859f(writer, "writer");
            Intrinsics.m19859f(value, "value");
            writer.m14242l(value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(String value) {
            Intrinsics.m19859f(value, "value");
            return (int) Utf83.m15503b(value, 0, 0, 3, null);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String redact(String value) {
            Intrinsics.m19859f(value, "value");
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$m */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00022\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"com/squareup/wire/r$m", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Ljava/util/List;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/util/List;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/util/List;", "", "e", "(Ljava/util/List;)Ljava/util/List;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class m extends AbstractC5259q<List<?>> {
        public m(FieldEncoding fieldEncoding, KClass<Map<?, ?>> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.ListValue", syntax);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<?> decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            ArrayList arrayList = new ArrayList();
            long jM14190e = reader.m14190e();
            while (true) {
                int iM14195j = reader.m14195j();
                if (iM14195j == -1) {
                    reader.m14191f(jM14190e);
                    return arrayList;
                }
                if (iM14195j != 1) {
                    reader.m14204s();
                } else {
                    arrayList.add(AbstractC5259q.STRUCT_VALUE.decode(reader));
                }
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, List<?> value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null) {
                return;
            }
            Iterator<?> it = value.iterator();
            while (it.hasNext()) {
                AbstractC5259q.STRUCT_VALUE.encodeWithTag(writer, 1, it.next());
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, List<?> value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null) {
                return;
            }
            for (int size = value.size() - 1; -1 < size; size--) {
                AbstractC5259q.STRUCT_VALUE.encodeWithTag(writer, 1, value.get(size));
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(List<?> value) {
            int iEncodedSizeWithTag = 0;
            if (value == null) {
                return 0;
            }
            Iterator<?> it = value.iterator();
            while (it.hasNext()) {
                iEncodedSizeWithTag += AbstractC5259q.STRUCT_VALUE.encodedSizeWithTag(1, it.next());
            }
            return iEncodedSizeWithTag;
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<Object> redact(List<?> value) {
            if (value == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC5259q.STRUCT_VALUE.redact(it.next()));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$n */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"com/squareup/wire/r$n", "Lcom/squareup/wire/q;", "", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Ljava/util/Map;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/util/Map;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/util/Map;", "", "e", "(Ljava/util/Map;)Ljava/util/Map;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class n extends AbstractC5259q<Map<String, ?>> {
        public n(FieldEncoding fieldEncoding, KClass<Map<?, ?>> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.Struct", syntax);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, ?> decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jM14190e = reader.m14190e();
            while (true) {
                int iM14195j = reader.m14195j();
                if (iM14195j == -1) {
                    reader.m14191f(jM14190e);
                    return linkedHashMap;
                }
                if (iM14195j != 1) {
                    reader.m14204s();
                } else {
                    long jM14190e2 = reader.m14190e();
                    String strDecode = null;
                    Object objDecode = null;
                    while (true) {
                        int iM14195j2 = reader.m14195j();
                        if (iM14195j2 == -1) {
                            break;
                        }
                        if (iM14195j2 == 1) {
                            strDecode = AbstractC5259q.STRING.decode(reader);
                        } else if (iM14195j2 != 2) {
                            reader.m14201p(iM14195j2);
                        } else {
                            objDecode = AbstractC5259q.STRUCT_VALUE.decode(reader);
                        }
                    }
                    reader.m14191f(jM14190e2);
                    if (strDecode != null) {
                        linkedHashMap.put(strDecode, objDecode);
                    }
                }
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Map<String, ?> value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null) {
                return;
            }
            for (Map.Entry<String, ?> entry : value.entrySet()) {
                String key = entry.getKey();
                Object value2 = entry.getValue();
                AbstractC5259q<String> abstractC5259q = AbstractC5259q.STRING;
                int iEncodedSizeWithTag = abstractC5259q.encodedSizeWithTag(1, key);
                AbstractC5259q<Object> abstractC5259q2 = AbstractC5259q.STRUCT_VALUE;
                int iEncodedSizeWithTag2 = iEncodedSizeWithTag + abstractC5259q2.encodedSizeWithTag(2, value2);
                writer.m14211f(1, FieldEncoding.LENGTH_DELIMITED);
                writer.m14212g(iEncodedSizeWithTag2);
                abstractC5259q.encodeWithTag(writer, 1, key);
                abstractC5259q2.encodeWithTag(writer, 2, value2);
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Map<String, ?> value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null) {
                return;
            }
            Map.Entry[] entryArr = (Map.Entry[]) value.entrySet().toArray(new Map.Entry[0]);
            _Arrays.m22199f0(entryArr);
            for (Map.Entry entry : entryArr) {
                String str = (String) entry.getKey();
                Object value2 = entry.getValue();
                int iM14233c = writer.m14233c();
                AbstractC5259q.STRUCT_VALUE.encodeWithTag(writer, 2, value2);
                AbstractC5259q.STRING.encodeWithTag(writer, 1, str);
                writer.m14245o(writer.m14233c() - iM14233c);
                writer.m14243m(1, FieldEncoding.LENGTH_DELIMITED);
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Map<String, ?> value) {
            int iM14220g = 0;
            if (value == null) {
                return 0;
            }
            for (Map.Entry<String, ?> entry : value.entrySet()) {
                int iEncodedSizeWithTag = AbstractC5259q.STRING.encodedSizeWithTag(1, entry.getKey()) + AbstractC5259q.STRUCT_VALUE.encodedSizeWithTag(2, entry.getValue());
                ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
                iM14220g += companion.m14220g(1) + companion.m14221h(iEncodedSizeWithTag) + iEncodedSizeWithTag;
            }
            return iM14220g;
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map<String, Object> redact(Map<String, ?> value) {
            if (value == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(value.size()));
            Iterator<T> it = value.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), AbstractC5259q.STRUCT_VALUE.redact(entry));
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$o */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m19802d2 = {"com/squareup/wire/r$o", "Lcom/squareup/wire/q;", "", "value", "", "f", "(Ljava/lang/Void;)I", "tag", "g", "(ILjava/lang/Void;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;Ljava/lang/Void;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/lang/Void;)V", DateTokenConverter.CONVERTER_KEY, "(Lcom/squareup/wire/u;ILjava/lang/Void;)V", "e", "(Lcom/squareup/wire/w;ILjava/lang/Void;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Void;", "h", "(Ljava/lang/Void;)Ljava/lang/Void;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class o extends AbstractC5259q {
        public o(FieldEncoding fieldEncoding, KClass kClass, Syntax syntax) {
            super(fieldEncoding, (KClass<?>) kClass, "type.googleapis.com/google.protobuf.NullValue", syntax);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void decode(ProtoReader reader) throws IOException {
            Intrinsics.m19859f(reader, "reader");
            int iM14202q = reader.m14202q();
            if (iM14202q == 0) {
                return null;
            }
            throw new IOException("expected 0 but was " + iM14202q);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Void value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14212g(0);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Void value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14245o(0);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void encodeWithTag(ProtoWriter writer, int tag, Void value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14211f(tag, getFieldEncoding());
            encode(writer, value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void encodeWithTag(ReverseProtoWriter writer, int tag, Void value) {
            Intrinsics.m19859f(writer, "writer");
            encode(writer, value);
            writer.m14243m(tag, getFieldEncoding());
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Void value) {
            return ProtoWriter.INSTANCE.m14221h(0);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int encodedSizeWithTag(int tag, Void value) {
            int iEncodedSize = encodedSize(value);
            ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
            return companion.m14220g(tag) + companion.m14221h(iEncodedSize);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Void redact(Void value) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$q */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"com/squareup/wire/r$q", "Lcom/squareup/wire/q;", "", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;I)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class q extends AbstractC5259q<Integer> {
        public q(FieldEncoding fieldEncoding, KClass<Integer> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Integer.valueOf(reader.m14202q());
        }

        /* JADX INFO: renamed from: b */
        public void m14176b(ProtoWriter writer, int value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14212g(value);
        }

        /* JADX INFO: renamed from: c */
        public void m14177c(ReverseProtoWriter writer, int value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14245o(value);
        }

        /* JADX INFO: renamed from: d */
        public int m14178d(int value) {
            return ProtoWriter.INSTANCE.m14221h(value);
        }

        /* JADX INFO: renamed from: e */
        public Integer m14179e(int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
            m14176b(protoWriter, num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return m14178d(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Integer redact(Integer num) {
            return m14179e(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Integer num) {
            m14177c(reverseProtoWriter, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$r */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m19802d2 = {"com/squareup/wire/r$r", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(J)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "b", "(Lcom/squareup/wire/u;J)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;J)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class r extends AbstractC5259q<Long> {
        public r(FieldEncoding fieldEncoding, KClass<Long> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0L);
        }

        @Override // com.squareup.wire.AbstractC5259q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            return Long.valueOf(reader.m14203r());
        }

        /* JADX INFO: renamed from: b */
        public void m14181b(ProtoWriter writer, long value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14213h(value);
        }

        /* JADX INFO: renamed from: c */
        public void m14182c(ReverseProtoWriter writer, long value) {
            Intrinsics.m19859f(writer, "writer");
            writer.m14246p(value);
        }

        /* JADX INFO: renamed from: d */
        public int m14183d(long value) {
            return ProtoWriter.INSTANCE.m14222i(value);
        }

        /* JADX INFO: renamed from: e */
        public Long m14184e(long value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l9) {
            m14181b(protoWriter, l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ int encodedSize(Long l9) {
            return m14183d(l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ Long redact(Long l9) {
            return m14184e(l9.longValue());
        }

        @Override // com.squareup.wire.AbstractC5259q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Long l9) {
            m14182c(reverseProtoWriter, l9.longValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC5259q<Boolean> m14072a() {
        return new a(FieldEncoding.VARINT, Reflection.m19809b(Boolean.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC5259q<ByteString2> m14073b() {
        return new b(FieldEncoding.LENGTH_DELIMITED, Reflection.m19809b(ByteString2.class), Syntax.PROTO_2, ByteString2.f13770l);
    }

    /* JADX INFO: renamed from: c */
    public static final C5244b m14074c() {
        return new C5244b();
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC5259q<Duration> m14075d() {
        return new c(FieldEncoding.LENGTH_DELIMITED, Reflection.m19809b(Duration.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC5259q<Unit> m14076e() {
        return new d(FieldEncoding.LENGTH_DELIMITED, Reflection.m19809b(Unit.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC5259q<Integer> m14077f() {
        return new e(FieldEncoding.FIXED32, Reflection.m19809b(Integer.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC5259q<Long> m14078g() {
        return new f(FieldEncoding.FIXED64, Reflection.m19809b(Long.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: h */
    public static final C5248f m14079h() {
        return new C5248f();
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC5259q<Instant> m14080i() {
        return new g(FieldEncoding.LENGTH_DELIMITED, Reflection.m19809b(Instant.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC5259q<Integer> m14081j() {
        return new h(FieldEncoding.VARINT, Reflection.m19809b(Integer.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: k */
    public static final AbstractC5259q<Long> m14082k() {
        return new i(FieldEncoding.VARINT, Reflection.m19809b(Long.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: l */
    public static final AbstractC5259q<Integer> m14083l() {
        return m14077f();
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC5259q<Long> m14084m() {
        return m14078g();
    }

    /* JADX INFO: renamed from: n */
    public static final AbstractC5259q<Integer> m14085n() {
        return new j(FieldEncoding.VARINT, Reflection.m19809b(Integer.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: o */
    public static final AbstractC5259q<Long> m14086o() {
        return new k(FieldEncoding.VARINT, Reflection.m19809b(Long.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: p */
    public static final AbstractC5259q<String> m14087p() {
        return new l(FieldEncoding.LENGTH_DELIMITED, Reflection.m19809b(String.class), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: q */
    public static final AbstractC5259q<List<?>> m14088q() {
        return new m(FieldEncoding.LENGTH_DELIMITED, Reflection.m19809b(Map.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: r */
    public static final AbstractC5259q<Map<String, ?>> m14089r() {
        return new n(FieldEncoding.LENGTH_DELIMITED, Reflection.m19809b(Map.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: s */
    public static final AbstractC5259q m14090s() {
        return new o(FieldEncoding.VARINT, Reflection.m19809b(Void.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC5259q<Object> m14091t() {
        return new p(FieldEncoding.LENGTH_DELIMITED, Reflection.m19809b(Object.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: u */
    public static final AbstractC5259q<Integer> m14092u() {
        return new q(FieldEncoding.VARINT, Reflection.m19809b(Integer.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: v */
    public static final AbstractC5259q<Long> m14093v() {
        return new r(FieldEncoding.VARINT, Reflection.m19809b(Long.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: w */
    public static final <T> AbstractC5259q<T> m14094w(AbstractC5259q<T> delegate, String typeUrl) {
        Intrinsics.m19859f(delegate, "delegate");
        Intrinsics.m19859f(typeUrl, "typeUrl");
        return new s(typeUrl, delegate, FieldEncoding.LENGTH_DELIMITED, delegate.getType(), Syntax.PROTO_3, delegate.getIdentity());
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.squareup.wire.r$s */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u0019\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\t\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u0004\u0018\u00018\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"com/squareup/wire/r$s", "Lcom/squareup/wire/q;", "value", "", "encodedSize", "(Ljava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class s<T> extends AbstractC5259q<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC5259q<T> f12029a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str, AbstractC5259q<T> abstractC5259q, FieldEncoding fieldEncoding, KClass<?> kClass, Syntax syntax, T t9) {
            super(fieldEncoding, kClass, str, syntax, t9);
            this.f12029a = abstractC5259q;
        }

        @Override // com.squareup.wire.AbstractC5259q
        public T decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            T identity = this.f12029a.getIdentity();
            AbstractC5259q<T> abstractC5259q = this.f12029a;
            long jM14190e = reader.m14190e();
            while (true) {
                int iM14195j = reader.m14195j();
                if (iM14195j == -1) {
                    reader.m14191f(jM14190e);
                    return identity;
                }
                if (iM14195j == 1) {
                    identity = abstractC5259q.decode(reader);
                } else {
                    reader.m14201p(iM14195j);
                }
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        public void encode(ProtoWriter writer, T value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null || Intrinsics.m19854a(value, this.f12029a.getIdentity())) {
                return;
            }
            this.f12029a.encodeWithTag(writer, 1, value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        public int encodedSize(T value) {
            if (value == null || Intrinsics.m19854a(value, this.f12029a.getIdentity())) {
                return 0;
            }
            return this.f12029a.encodedSizeWithTag(1, value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        public T redact(T value) {
            if (value == null) {
                return null;
            }
            return this.f12029a.redact(value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        public void encode(ReverseProtoWriter writer, T value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null || Intrinsics.m19854a(value, this.f12029a.getIdentity())) {
                return;
            }
            this.f12029a.encodeWithTag(writer, 1, value);
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$p */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0010J)\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m19802d2 = {"com/squareup/wire/r$p", "Lcom/squareup/wire/q;", "", "value", "", "encodedSize", "(Ljava/lang/Object;)I", "tag", "encodedSizeWithTag", "(ILjava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "encodeWithTag", "(Lcom/squareup/wire/u;ILjava/lang/Object;)V", "(Lcom/squareup/wire/w;ILjava/lang/Object;)V", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class p extends AbstractC5259q<Object> {
        public p(FieldEncoding fieldEncoding, KClass<Object> kClass, Syntax syntax) {
            super(fieldEncoding, (KClass<?>) kClass, "type.googleapis.com/google.protobuf.Value", syntax);
        }

        @Override // com.squareup.wire.AbstractC5259q
        public Object decode(ProtoReader reader) {
            Intrinsics.m19859f(reader, "reader");
            long jM14190e = reader.m14190e();
            Object objDecode = null;
            while (true) {
                int iM14195j = reader.m14195j();
                if (iM14195j == -1) {
                    reader.m14191f(jM14190e);
                    return objDecode;
                }
                switch (iM14195j) {
                    case 1:
                        objDecode = AbstractC5259q.STRUCT_NULL.decode(reader);
                        break;
                    case 2:
                        objDecode = AbstractC5259q.DOUBLE.decode(reader);
                        break;
                    case 3:
                        objDecode = AbstractC5259q.STRING.decode(reader);
                        break;
                    case 4:
                        objDecode = AbstractC5259q.BOOL.decode(reader);
                        break;
                    case 5:
                        objDecode = AbstractC5259q.STRUCT_MAP.decode(reader);
                        break;
                    case 6:
                        objDecode = AbstractC5259q.STRUCT_LIST.decode(reader);
                        break;
                    default:
                        reader.m14204s();
                        break;
                }
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        public void encode(ProtoWriter writer, Object value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null) {
                AbstractC5259q.STRUCT_NULL.encodeWithTag(writer, 1, value);
                return;
            }
            if (value instanceof Number) {
                AbstractC5259q.DOUBLE.encodeWithTag(writer, 2, Double.valueOf(((Number) value).doubleValue()));
                return;
            }
            if (value instanceof String) {
                AbstractC5259q.STRING.encodeWithTag(writer, 3, value);
                return;
            }
            if (value instanceof Boolean) {
                AbstractC5259q.BOOL.encodeWithTag(writer, 4, value);
                return;
            }
            if (value instanceof Map) {
                AbstractC5259q<Map<String, ?>> abstractC5259q = AbstractC5259q.STRUCT_MAP;
                Intrinsics.m19857d(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                abstractC5259q.encodeWithTag(writer, 5, (Map<String, ?>) value);
            } else {
                if (value instanceof List) {
                    AbstractC5259q.STRUCT_LIST.encodeWithTag(writer, 6, value);
                    return;
                }
                throw new IllegalArgumentException("unexpected struct value: " + value);
            }
        }

        @Override // com.squareup.wire.AbstractC5259q
        public void encodeWithTag(ProtoWriter writer, int tag, Object value) {
            Intrinsics.m19859f(writer, "writer");
            if (value != null) {
                super.encodeWithTag(writer, tag, value);
                return;
            }
            writer.m14211f(tag, getFieldEncoding());
            writer.m14212g(encodedSize(value));
            encode(writer, value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        public int encodedSize(Object value) {
            if (value == null) {
                return AbstractC5259q.STRUCT_NULL.encodedSizeWithTag(1, value);
            }
            if (value instanceof Number) {
                return AbstractC5259q.DOUBLE.encodedSizeWithTag(2, Double.valueOf(((Number) value).doubleValue()));
            }
            if (value instanceof String) {
                return AbstractC5259q.STRING.encodedSizeWithTag(3, value);
            }
            if (value instanceof Boolean) {
                return AbstractC5259q.BOOL.encodedSizeWithTag(4, value);
            }
            if (value instanceof Map) {
                AbstractC5259q<Map<String, ?>> abstractC5259q = AbstractC5259q.STRUCT_MAP;
                Intrinsics.m19857d(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                return abstractC5259q.encodedSizeWithTag(5, (Map) value);
            }
            if (value instanceof List) {
                return AbstractC5259q.STRUCT_LIST.encodedSizeWithTag(6, value);
            }
            throw new IllegalArgumentException("unexpected struct value: " + value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        public int encodedSizeWithTag(int tag, Object value) {
            if (value != null) {
                return super.encodedSizeWithTag(tag, value);
            }
            int iEncodedSize = encodedSize(value);
            ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
            return companion.m14220g(tag) + companion.m14221h(iEncodedSize) + iEncodedSize;
        }

        @Override // com.squareup.wire.AbstractC5259q
        public Object redact(Object value) {
            if (value == null) {
                return AbstractC5259q.STRUCT_NULL.redact(value);
            }
            if (value instanceof Number) {
                return value;
            }
            if (value instanceof String) {
                return null;
            }
            if (value instanceof Boolean) {
                return value;
            }
            if (value instanceof Map) {
                AbstractC5259q<Map<String, ?>> abstractC5259q = AbstractC5259q.STRUCT_MAP;
                Intrinsics.m19857d(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                return abstractC5259q.redact((Map) value);
            }
            if (value instanceof List) {
                return AbstractC5259q.STRUCT_LIST.redact(value);
            }
            throw new IllegalArgumentException("unexpected struct value: " + value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        public void encodeWithTag(ReverseProtoWriter writer, int tag, Object value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null) {
                int iM14233c = writer.m14233c();
                encode(writer, value);
                writer.m14245o(writer.m14233c() - iM14233c);
                writer.m14243m(tag, getFieldEncoding());
                return;
            }
            super.encodeWithTag(writer, tag, value);
        }

        @Override // com.squareup.wire.AbstractC5259q
        public void encode(ReverseProtoWriter writer, Object value) {
            Intrinsics.m19859f(writer, "writer");
            if (value == null) {
                AbstractC5259q.STRUCT_NULL.encodeWithTag(writer, 1, value);
                return;
            }
            if (value instanceof Number) {
                AbstractC5259q.DOUBLE.encodeWithTag(writer, 2, Double.valueOf(((Number) value).doubleValue()));
                return;
            }
            if (value instanceof String) {
                AbstractC5259q.STRING.encodeWithTag(writer, 3, value);
                return;
            }
            if (value instanceof Boolean) {
                AbstractC5259q.BOOL.encodeWithTag(writer, 4, value);
                return;
            }
            if (value instanceof Map) {
                AbstractC5259q<Map<String, ?>> abstractC5259q = AbstractC5259q.STRUCT_MAP;
                Intrinsics.m19857d(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                abstractC5259q.encodeWithTag(writer, 5, (Map<String, ?>) value);
            } else {
                if (value instanceof List) {
                    AbstractC5259q.STRUCT_LIST.encodeWithTag(writer, 6, value);
                    return;
                }
                throw new IllegalArgumentException("unexpected struct value: " + value);
            }
        }
    }
}
