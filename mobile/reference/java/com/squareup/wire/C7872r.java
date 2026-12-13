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
import p259Z8.ByteString;
import p259Z8.Utf82;
import p323e7.Unit;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Arrays;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.r */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\f\u0010\u0003\u001a\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\r\u0010\u0003\u001a\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u0003\u001a\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0003\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0003\u001a\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u0003\u001a\u0019\u0010\u001c\u001a\f\u0012\b\u0012\u00060\u001aj\u0002`\u001b0\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u0003\u001a\u0019\u0010\u001f\u001a\f\u0012\b\u0012\u00060\u001dj\u0002`\u001e0\u0000H\u0000¢\u0006\u0004\b\u001f\u0010\u0003\u001a\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0000H\u0000¢\u0006\u0004\b!\u0010\u0003\u001a!\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0002\b\u0003\u0018\u00010\"0\u0000H\u0000¢\u0006\u0004\b#\u0010\u0003\u001a\u001b\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010$0\u0000H\u0000¢\u0006\u0004\b%\u0010\u0003\u001a\u0017\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0000H\u0000¢\u0006\u0004\b'\u0010\u0003\u001a\u0017\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0000H\u0000¢\u0006\u0004\b)\u0010\u0003\u001a7\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0000\"\b\b\u0000\u0010**\u00020(2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010,\u001a\u00020\u0016H\u0000¢\u0006\u0004\b-\u0010.¨\u0006/"}, m34209d2 = {"Lcom/squareup/wire/q;", "", "a", "()Lcom/squareup/wire/q;", "", "j", "u", "n", "f", "l", "", "k", "v", "o", "g", "m", "Lcom/squareup/wire/f;", "h", "()Lcom/squareup/wire/f;", "Lcom/squareup/wire/b;", "c", "()Lcom/squareup/wire/b;", "", "p", "LZ8/e;", "b", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", DateTokenConverter.CONVERTER_KEY, "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", IntegerTokenConverter.CONVERTER_KEY, "Le7/E;", "e", "", "r", "", "q", "", "s", "", "t", "T", "delegate", "typeUrl", "w", "(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;", "wire-runtime"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C7872r {

    /* JADX INFO: renamed from: com.squareup.wire.r$a */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"com/squareup/wire/r$a", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(Z)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Z)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Z)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Boolean;", "e", "(Z)Ljava/lang/Boolean;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends AbstractC7871q<Boolean> {
        public a(FieldEncoding fieldEncoding, KClass<Boolean> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, Boolean.FALSE);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Boolean.valueOf(reader.m26277q() != 0);
        }

        /* JADX INFO: renamed from: b */
        public void m26171b(ProtoWriter writer, boolean value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26287g(value ? 1 : 0);
        }

        /* JADX INFO: renamed from: c */
        public void m26172c(ReverseProtoWriter writer, boolean value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26320o(value ? 1 : 0);
        }

        /* JADX INFO: renamed from: d */
        public int m26173d(boolean value) {
            return 1;
        }

        /* JADX INFO: renamed from: e */
        public Boolean m26174e(boolean value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Boolean bool) {
            m26171b(protoWriter, bool.booleanValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Boolean bool) {
            return m26173d(bool.booleanValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Boolean redact(Boolean bool) {
            return m26174e(bool.booleanValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Boolean bool) {
            m26172c(reverseProtoWriter, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$b */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"com/squareup/wire/r$b", "Lcom/squareup/wire/q;", "LZ8/e;", "value", "", DateTokenConverter.CONVERTER_KEY, "(LZ8/e;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;LZ8/e;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;LZ8/e;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)LZ8/e;", "e", "(LZ8/e;)LZ8/e;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends AbstractC7871q<ByteString> {
        public b(FieldEncoding fieldEncoding, KClass<ByteString> kClass, Syntax syntax, ByteString byteString) {
            super(fieldEncoding, kClass, (String) null, syntax, byteString);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ByteString decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return reader.m26272l();
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, ByteString value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
            writer.m26281a(value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, ByteString value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
            writer.m26312g(value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(ByteString value) {
            Intrinsics3.m34267g(value, "value");
            return value.m14179u();
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ByteString redact(ByteString value) {
            Intrinsics3.m34267g(value, "value");
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$c */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0019\u001a\u00020\u0016*\u00060\u0002j\u0002`\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001b\u001a\u00020\u0005*\u00060\u0002j\u0002`\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0007¨\u0006\u001c"}, m34209d2 = {"com/squareup/wire/r$c", "Lcom/squareup/wire/q;", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/time/Duration;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/time/Duration;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/time/Duration;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/time/Duration;", "g", "(Ljava/time/Duration;)Ljava/time/Duration;", "", "f", "(Ljava/time/Duration;)J", "sameSignSeconds", "e", "sameSignNanos", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends AbstractC7871q<Duration> {
        public c(FieldEncoding fieldEncoding, KClass<Duration> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.Duration", syntax);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Duration decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            long jM26265e = reader.m26265e();
            long jLongValue = 0;
            int iIntValue = 0;
            while (true) {
                int iM26270j = reader.m26270j();
                if (iM26270j == -1) {
                    reader.m26266f(jM26265e);
                    Duration durationOfSeconds = Duration.ofSeconds(jLongValue, iIntValue);
                    Intrinsics3.m34266f(durationOfSeconds, "ofSeconds(...)");
                    return durationOfSeconds;
                }
                if (iM26270j == 1) {
                    jLongValue = AbstractC7871q.INT64.decode(reader).longValue();
                } else if (iM26270j != 2) {
                    reader.m26276p(iM26270j);
                } else {
                    iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                }
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Duration value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
            long jM26185f = m26185f(value);
            if (jM26185f != 0) {
                AbstractC7871q.INT64.encodeWithTag(writer, 1, Long.valueOf(jM26185f));
            }
            int iM26184e = m26184e(value);
            if (iM26184e != 0) {
                AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(iM26184e));
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Duration value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
            int iM26184e = m26184e(value);
            if (iM26184e != 0) {
                AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(iM26184e));
            }
            long jM26185f = m26185f(value);
            if (jM26185f != 0) {
                AbstractC7871q.INT64.encodeWithTag(writer, 1, Long.valueOf(jM26185f));
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Duration value) {
            Intrinsics3.m34267g(value, "value");
            long jM26185f = m26185f(value);
            int iEncodedSizeWithTag = jM26185f != 0 ? AbstractC7871q.INT64.encodedSizeWithTag(1, Long.valueOf(jM26185f)) : 0;
            int iM26184e = m26184e(value);
            return iM26184e != 0 ? iEncodedSizeWithTag + AbstractC7871q.INT32.encodedSizeWithTag(2, Integer.valueOf(iM26184e)) : iEncodedSizeWithTag;
        }

        /* JADX INFO: renamed from: e */
        public final int m26184e(Duration duration) {
            return (duration.getSeconds() >= 0 || duration.getNano() == 0) ? duration.getNano() : duration.getNano() - dateCalculations.NANOS_PER_ONE;
        }

        /* JADX INFO: renamed from: f */
        public final long m26185f(Duration duration) {
            return (duration.getSeconds() >= 0 || duration.getNano() == 0) ? duration.getSeconds() : duration.getSeconds() + 1;
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Duration redact(Duration value) {
            Intrinsics3.m34267g(value, "value");
            return value;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$d */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"com/squareup/wire/r$d", "Lcom/squareup/wire/q;", "Le7/E;", "value", "", DateTokenConverter.CONVERTER_KEY, "(Le7/E;)I", "Lcom/squareup/wire/u;", "writer", "b", "(Lcom/squareup/wire/u;Le7/E;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Le7/E;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)V", "e", "(Le7/E;)V", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends AbstractC7871q<Unit> {
        public d(FieldEncoding fieldEncoding, KClass<Unit> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.Empty", syntax);
        }

        /* JADX INFO: renamed from: a */
        public void m26187a(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            long jM26265e = reader.m26265e();
            while (true) {
                int iM26270j = reader.m26270j();
                if (iM26270j == -1) {
                    reader.m26266f(jM26265e);
                    return;
                }
                reader.m26276p(iM26270j);
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Unit value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Unit value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Unit value) {
            Intrinsics3.m34267g(value, "value");
            return 0;
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Unit decode(ProtoReader protoReader) {
            m26187a(protoReader);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: e */
        public void m26191e(Unit value) {
            Intrinsics3.m34267g(value, "value");
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Unit redact(Unit unit) {
            m26191e(unit);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$e */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"com/squareup/wire/r$e", "Lcom/squareup/wire/q;", "", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;I)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends AbstractC7871q<Integer> {
        public e(FieldEncoding fieldEncoding, KClass<Integer> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Integer.valueOf(reader.m26273m());
        }

        /* JADX INFO: renamed from: b */
        public void m26193b(ProtoWriter writer, int value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26282b(value);
        }

        /* JADX INFO: renamed from: c */
        public void m26194c(ReverseProtoWriter writer, int value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26313h(value);
        }

        /* JADX INFO: renamed from: d */
        public int m26195d(int value) {
            return 4;
        }

        /* JADX INFO: renamed from: e */
        public Integer m26196e(int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
            m26193b(protoWriter, num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return m26195d(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Integer redact(Integer num) {
            return m26196e(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Integer num) {
            m26194c(reverseProtoWriter, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$f */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"com/squareup/wire/r$f", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(J)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;J)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;J)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends AbstractC7871q<Long> {
        public f(FieldEncoding fieldEncoding, KClass<Long> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0L);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Long.valueOf(reader.m26274n());
        }

        /* JADX INFO: renamed from: b */
        public void m26198b(ProtoWriter writer, long value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26283c(value);
        }

        /* JADX INFO: renamed from: c */
        public void m26199c(ReverseProtoWriter writer, long value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26314i(value);
        }

        /* JADX INFO: renamed from: d */
        public int m26200d(long value) {
            return 8;
        }

        /* JADX INFO: renamed from: e */
        public Long m26201e(long value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l10) {
            m26198b(protoWriter, l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Long l10) {
            return m26200d(l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Long redact(Long l10) {
            return m26201e(l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Long l10) {
            m26199c(reverseProtoWriter, l10.longValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$g */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r2\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00060\u0002j\u0002`\u00032\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"com/squareup/wire/r$g", "Lcom/squareup/wire/q;", "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/time/Instant;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/time/Instant;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/time/Instant;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/time/Instant;", "e", "(Ljava/time/Instant;)Ljava/time/Instant;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g extends AbstractC7871q<Instant> {
        public g(FieldEncoding fieldEncoding, KClass<Instant> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.Timestamp", syntax);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Instant decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            long jM26265e = reader.m26265e();
            long jLongValue = 0;
            int iIntValue = 0;
            while (true) {
                int iM26270j = reader.m26270j();
                if (iM26270j == -1) {
                    reader.m26266f(jM26265e);
                    Instant instantOfEpochSecond = Instant.ofEpochSecond(jLongValue, iIntValue);
                    Intrinsics3.m34266f(instantOfEpochSecond, "ofEpochSecond(...)");
                    return instantOfEpochSecond;
                }
                if (iM26270j == 1) {
                    jLongValue = AbstractC7871q.INT64.decode(reader).longValue();
                } else if (iM26270j != 2) {
                    reader.m26276p(iM26270j);
                } else {
                    iIntValue = AbstractC7871q.INT32.decode(reader).intValue();
                }
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Instant value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
            long epochSecond = value.getEpochSecond();
            if (epochSecond != 0) {
                AbstractC7871q.INT64.encodeWithTag(writer, 1, Long.valueOf(epochSecond));
            }
            int nano = value.getNano();
            if (nano != 0) {
                AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(nano));
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Instant value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
            int nano = value.getNano();
            if (nano != 0) {
                AbstractC7871q.INT32.encodeWithTag(writer, 2, Integer.valueOf(nano));
            }
            long epochSecond = value.getEpochSecond();
            if (epochSecond != 0) {
                AbstractC7871q.INT64.encodeWithTag(writer, 1, Long.valueOf(epochSecond));
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Instant value) {
            Intrinsics3.m34267g(value, "value");
            long epochSecond = value.getEpochSecond();
            int iEncodedSizeWithTag = epochSecond != 0 ? AbstractC7871q.INT64.encodedSizeWithTag(1, Long.valueOf(epochSecond)) : 0;
            int nano = value.getNano();
            return nano != 0 ? iEncodedSizeWithTag + AbstractC7871q.INT32.encodedSizeWithTag(2, Integer.valueOf(nano)) : iEncodedSizeWithTag;
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Instant redact(Instant value) {
            Intrinsics3.m34267g(value, "value");
            return value;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$h */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"com/squareup/wire/r$h", "Lcom/squareup/wire/q;", "", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;I)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class h extends AbstractC7871q<Integer> {
        public h(FieldEncoding fieldEncoding, KClass<Integer> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Integer.valueOf(reader.m26277q());
        }

        /* JADX INFO: renamed from: b */
        public void m26208b(ProtoWriter writer, int value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26284d(value);
        }

        /* JADX INFO: renamed from: c */
        public void m26209c(ReverseProtoWriter writer, int value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26316k(value);
        }

        /* JADX INFO: renamed from: d */
        public int m26210d(int value) {
            return ProtoWriter.INSTANCE.m26293e(value);
        }

        /* JADX INFO: renamed from: e */
        public Integer m26211e(int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
            m26208b(protoWriter, num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return m26210d(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Integer redact(Integer num) {
            return m26211e(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Integer num) {
            m26209c(reverseProtoWriter, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$i */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"com/squareup/wire/r$i", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(J)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;J)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;J)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class i extends AbstractC7871q<Long> {
        public i(FieldEncoding fieldEncoding, KClass<Long> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0L);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Long.valueOf(reader.m26278r());
        }

        /* JADX INFO: renamed from: b */
        public void m26213b(ProtoWriter writer, long value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26288h(value);
        }

        /* JADX INFO: renamed from: c */
        public void m26214c(ReverseProtoWriter writer, long value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26321p(value);
        }

        /* JADX INFO: renamed from: d */
        public int m26215d(long value) {
            return ProtoWriter.INSTANCE.m26297i(value);
        }

        /* JADX INFO: renamed from: e */
        public Long m26216e(long value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l10) {
            m26213b(protoWriter, l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Long l10) {
            return m26215d(l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Long redact(Long l10) {
            return m26216e(l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Long l10) {
            m26214c(reverseProtoWriter, l10.longValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$j */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"com/squareup/wire/r$j", "Lcom/squareup/wire/q;", "", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;I)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class j extends AbstractC7871q<Integer> {
        public j(FieldEncoding fieldEncoding, KClass<Integer> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Integer.valueOf(ProtoWriter.INSTANCE.m26289a(reader.m26277q()));
        }

        /* JADX INFO: renamed from: b */
        public void m26218b(ProtoWriter writer, int value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26287g(ProtoWriter.INSTANCE.m26291c(value));
        }

        /* JADX INFO: renamed from: c */
        public void m26219c(ReverseProtoWriter writer, int value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26320o(ProtoWriter.INSTANCE.m26291c(value));
        }

        /* JADX INFO: renamed from: d */
        public int m26220d(int value) {
            ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
            return companion.m26296h(companion.m26291c(value));
        }

        /* JADX INFO: renamed from: e */
        public Integer m26221e(int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
            m26218b(protoWriter, num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return m26220d(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Integer redact(Integer num) {
            return m26221e(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Integer num) {
            m26219c(reverseProtoWriter, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$k */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"com/squareup/wire/r$k", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(J)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;J)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;J)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class k extends AbstractC7871q<Long> {
        public k(FieldEncoding fieldEncoding, KClass<Long> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0L);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Long.valueOf(ProtoWriter.INSTANCE.m26290b(reader.m26278r()));
        }

        /* JADX INFO: renamed from: b */
        public void m26223b(ProtoWriter writer, long value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26288h(ProtoWriter.INSTANCE.m26292d(value));
        }

        /* JADX INFO: renamed from: c */
        public void m26224c(ReverseProtoWriter writer, long value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26321p(ProtoWriter.INSTANCE.m26292d(value));
        }

        /* JADX INFO: renamed from: d */
        public int m26225d(long value) {
            ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
            return companion.m26297i(companion.m26292d(value));
        }

        /* JADX INFO: renamed from: e */
        public Long m26226e(long value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l10) {
            m26223b(protoWriter, l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Long l10) {
            return m26225d(l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Long redact(Long l10) {
            return m26226e(l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Long l10) {
            m26224c(reverseProtoWriter, l10.longValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$l */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"com/squareup/wire/r$l", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/lang/String;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/lang/String;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/String;", "e", "(Ljava/lang/String;)Ljava/lang/String;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class l extends AbstractC7871q<String> {
        public l(FieldEncoding fieldEncoding, KClass<String> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, "");
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return reader.m26275o();
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, String value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
            writer.m26285e(value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, String value) {
            Intrinsics3.m34267g(writer, "writer");
            Intrinsics3.m34267g(value, "value");
            writer.m26317l(value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(String value) {
            Intrinsics3.m34267g(value, "value");
            return (int) Utf82.m14223b(value, 0, 0, 3, null);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String redact(String value) {
            Intrinsics3.m34267g(value, "value");
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$m */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00022\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"com/squareup/wire/r$m", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/util/List;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/util/List;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/util/List;", "", "e", "(Ljava/util/List;)Ljava/util/List;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class m extends AbstractC7871q<List<?>> {
        public m(FieldEncoding fieldEncoding, KClass<Map<?, ?>> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.ListValue", syntax);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<?> decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            ArrayList arrayList = new ArrayList();
            long jM26265e = reader.m26265e();
            while (true) {
                int iM26270j = reader.m26270j();
                if (iM26270j == -1) {
                    reader.m26266f(jM26265e);
                    return arrayList;
                }
                if (iM26270j != 1) {
                    reader.m26279s();
                } else {
                    arrayList.add(AbstractC7871q.STRUCT_VALUE.decode(reader));
                }
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, List<?> value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null) {
                return;
            }
            Iterator<?> it = value.iterator();
            while (it.hasNext()) {
                AbstractC7871q.STRUCT_VALUE.encodeWithTag(writer, 1, it.next());
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, List<?> value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null) {
                return;
            }
            for (int size = value.size() - 1; -1 < size; size--) {
                AbstractC7871q.STRUCT_VALUE.encodeWithTag(writer, 1, value.get(size));
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(List<?> value) {
            int iEncodedSizeWithTag = 0;
            if (value == null) {
                return 0;
            }
            Iterator<?> it = value.iterator();
            while (it.hasNext()) {
                iEncodedSizeWithTag += AbstractC7871q.STRUCT_VALUE.encodedSizeWithTag(1, it.next());
            }
            return iEncodedSizeWithTag;
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public List<Object> redact(List<?> value) {
            if (value == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC7871q.STRUCT_VALUE.redact(it.next()));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$n */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000A\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\r2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"com/squareup/wire/r$n", "Lcom/squareup/wire/q;", "", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/util/Map;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/util/Map;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/util/Map;", "", "e", "(Ljava/util/Map;)Ljava/util/Map;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class n extends AbstractC7871q<Map<String, ?>> {
        public n(FieldEncoding fieldEncoding, KClass<Map<?, ?>> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, "type.googleapis.com/google.protobuf.Struct", syntax);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<String, ?> decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jM26265e = reader.m26265e();
            while (true) {
                int iM26270j = reader.m26270j();
                if (iM26270j == -1) {
                    reader.m26266f(jM26265e);
                    return linkedHashMap;
                }
                if (iM26270j != 1) {
                    reader.m26279s();
                } else {
                    long jM26265e2 = reader.m26265e();
                    String strDecode = null;
                    Object objDecode = null;
                    while (true) {
                        int iM26270j2 = reader.m26270j();
                        if (iM26270j2 == -1) {
                            break;
                        }
                        if (iM26270j2 == 1) {
                            strDecode = AbstractC7871q.STRING.decode(reader);
                        } else if (iM26270j2 != 2) {
                            reader.m26276p(iM26270j2);
                        } else {
                            objDecode = AbstractC7871q.STRUCT_VALUE.decode(reader);
                        }
                    }
                    reader.m26266f(jM26265e2);
                    if (strDecode != null) {
                        linkedHashMap.put(strDecode, objDecode);
                    }
                }
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Map<String, ?> value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null) {
                return;
            }
            for (Map.Entry<String, ?> entry : value.entrySet()) {
                String key = entry.getKey();
                Object value2 = entry.getValue();
                AbstractC7871q<String> abstractC7871q = AbstractC7871q.STRING;
                int iEncodedSizeWithTag = abstractC7871q.encodedSizeWithTag(1, key);
                AbstractC7871q<Object> abstractC7871q2 = AbstractC7871q.STRUCT_VALUE;
                int iEncodedSizeWithTag2 = iEncodedSizeWithTag + abstractC7871q2.encodedSizeWithTag(2, value2);
                writer.m26286f(1, FieldEncoding.LENGTH_DELIMITED);
                writer.m26287g(iEncodedSizeWithTag2);
                abstractC7871q.encodeWithTag(writer, 1, key);
                abstractC7871q2.encodeWithTag(writer, 2, value2);
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Map<String, ?> value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null) {
                return;
            }
            Map.Entry[] entryArr = (Map.Entry[]) value.entrySet().toArray(new Map.Entry[0]);
            _Arrays.m28501i0(entryArr);
            for (Map.Entry entry : entryArr) {
                String str = (String) entry.getKey();
                Object value2 = entry.getValue();
                int iM26308c = writer.m26308c();
                AbstractC7871q.STRUCT_VALUE.encodeWithTag(writer, 2, value2);
                AbstractC7871q.STRING.encodeWithTag(writer, 1, str);
                writer.m26320o(writer.m26308c() - iM26308c);
                writer.m26318m(1, FieldEncoding.LENGTH_DELIMITED);
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Map<String, ?> value) {
            int iM26295g = 0;
            if (value == null) {
                return 0;
            }
            for (Map.Entry<String, ?> entry : value.entrySet()) {
                int iEncodedSizeWithTag = AbstractC7871q.STRING.encodedSizeWithTag(1, entry.getKey()) + AbstractC7871q.STRUCT_VALUE.encodedSizeWithTag(2, entry.getValue());
                ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
                iM26295g += companion.m26295g(1) + companion.m26296h(iEncodedSizeWithTag) + iEncodedSizeWithTag;
            }
            return iM26295g;
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map<String, Object> redact(Map<String, ?> value) {
            if (value == null) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(value.size()));
            Iterator<T> it = value.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), AbstractC7871q.STRUCT_VALUE.redact(entry));
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$o */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"com/squareup/wire/r$o", "Lcom/squareup/wire/q;", "", "value", "", "f", "(Ljava/lang/Void;)I", "tag", "g", "(ILjava/lang/Void;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;Ljava/lang/Void;)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/lang/Void;)V", DateTokenConverter.CONVERTER_KEY, "(Lcom/squareup/wire/u;ILjava/lang/Void;)V", "e", "(Lcom/squareup/wire/w;ILjava/lang/Void;)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Void;", "h", "(Ljava/lang/Void;)Ljava/lang/Void;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class o extends AbstractC7871q {
        public o(FieldEncoding fieldEncoding, KClass kClass, Syntax syntax) {
            super(fieldEncoding, (KClass<?>) kClass, "type.googleapis.com/google.protobuf.NullValue", syntax);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void decode(ProtoReader reader) throws IOException {
            Intrinsics3.m34267g(reader, "reader");
            int iM26277q = reader.m26277q();
            if (iM26277q == 0) {
                return null;
            }
            throw new IOException("expected 0 but was " + iM26277q);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void encode(ProtoWriter writer, Void value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26287g(0);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void encode(ReverseProtoWriter writer, Void value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26320o(0);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void encodeWithTag(ProtoWriter writer, int tag, Void value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26286f(tag, getFieldEncoding());
            encode(writer, value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void encodeWithTag(ReverseProtoWriter writer, int tag, Void value) {
            Intrinsics3.m34267g(writer, "writer");
            encode(writer, value);
            writer.m26318m(tag, getFieldEncoding());
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public int encodedSize(Void value) {
            return ProtoWriter.INSTANCE.m26296h(0);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public int encodedSizeWithTag(int tag, Void value) {
            int iEncodedSize = encodedSize(value);
            ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
            return companion.m26295g(tag) + companion.m26296h(iEncodedSize);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Void redact(Void value) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$q */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"com/squareup/wire/r$q", "Lcom/squareup/wire/q;", "", "value", DateTokenConverter.CONVERTER_KEY, "(I)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;I)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;I)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Integer;", "e", "(I)Ljava/lang/Integer;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class q extends AbstractC7871q<Integer> {
        public q(FieldEncoding fieldEncoding, KClass<Integer> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Integer.valueOf(reader.m26277q());
        }

        /* JADX INFO: renamed from: b */
        public void m26251b(ProtoWriter writer, int value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26287g(value);
        }

        /* JADX INFO: renamed from: c */
        public void m26252c(ReverseProtoWriter writer, int value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26320o(value);
        }

        /* JADX INFO: renamed from: d */
        public int m26253d(int value) {
            return ProtoWriter.INSTANCE.m26296h(value);
        }

        /* JADX INFO: renamed from: e */
        public Integer m26254e(int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Integer num) {
            m26251b(protoWriter, num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Integer num) {
            return m26253d(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Integer redact(Integer num) {
            return m26254e(num.intValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Integer num) {
            m26252c(reverseProtoWriter, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$r */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"com/squareup/wire/r$r", "Lcom/squareup/wire/q;", "", "value", "", DateTokenConverter.CONVERTER_KEY, "(J)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "b", "(Lcom/squareup/wire/u;J)V", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;J)V", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Long;", "e", "(J)Ljava/lang/Long;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class r extends AbstractC7871q<Long> {
        public r(FieldEncoding fieldEncoding, KClass<Long> kClass, Syntax syntax) {
            super(fieldEncoding, kClass, (String) null, syntax, 0L);
        }

        @Override // com.squareup.wire.AbstractC7871q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            return Long.valueOf(reader.m26278r());
        }

        /* JADX INFO: renamed from: b */
        public void m26256b(ProtoWriter writer, long value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26288h(value);
        }

        /* JADX INFO: renamed from: c */
        public void m26257c(ReverseProtoWriter writer, long value) {
            Intrinsics3.m34267g(writer, "writer");
            writer.m26321p(value);
        }

        /* JADX INFO: renamed from: d */
        public int m26258d(long value) {
            return ProtoWriter.INSTANCE.m26297i(value);
        }

        /* JADX INFO: renamed from: e */
        public Long m26259e(long value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ProtoWriter protoWriter, Long l10) {
            m26256b(protoWriter, l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ int encodedSize(Long l10) {
            return m26258d(l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ Long redact(Long l10) {
            return m26259e(l10.longValue());
        }

        @Override // com.squareup.wire.AbstractC7871q
        public /* bridge */ /* synthetic */ void encode(ReverseProtoWriter reverseProtoWriter, Long l10) {
            m26257c(reverseProtoWriter, l10.longValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC7871q<Boolean> m26147a() {
        return new a(FieldEncoding.VARINT, Reflection.m34216b(Boolean.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC7871q<ByteString> m26148b() {
        return new b(FieldEncoding.LENGTH_DELIMITED, Reflection.m34216b(ByteString.class), Syntax.PROTO_2, ByteString.f12757l);
    }

    /* JADX INFO: renamed from: c */
    public static final C7856b m26149c() {
        return new C7856b();
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC7871q<Duration> m26150d() {
        return new c(FieldEncoding.LENGTH_DELIMITED, Reflection.m34216b(Duration.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC7871q<Unit> m26151e() {
        return new d(FieldEncoding.LENGTH_DELIMITED, Reflection.m34216b(Unit.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC7871q<Integer> m26152f() {
        return new e(FieldEncoding.FIXED32, Reflection.m34216b(Integer.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: g */
    public static final AbstractC7871q<Long> m26153g() {
        return new f(FieldEncoding.FIXED64, Reflection.m34216b(Long.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: h */
    public static final C7860f m26154h() {
        return new C7860f();
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC7871q<Instant> m26155i() {
        return new g(FieldEncoding.LENGTH_DELIMITED, Reflection.m34216b(Instant.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC7871q<Integer> m26156j() {
        return new h(FieldEncoding.VARINT, Reflection.m34216b(Integer.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: k */
    public static final AbstractC7871q<Long> m26157k() {
        return new i(FieldEncoding.VARINT, Reflection.m34216b(Long.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: l */
    public static final AbstractC7871q<Integer> m26158l() {
        return m26152f();
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC7871q<Long> m26159m() {
        return m26153g();
    }

    /* JADX INFO: renamed from: n */
    public static final AbstractC7871q<Integer> m26160n() {
        return new j(FieldEncoding.VARINT, Reflection.m34216b(Integer.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: o */
    public static final AbstractC7871q<Long> m26161o() {
        return new k(FieldEncoding.VARINT, Reflection.m34216b(Long.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: p */
    public static final AbstractC7871q<String> m26162p() {
        return new l(FieldEncoding.LENGTH_DELIMITED, Reflection.m34216b(String.class), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: q */
    public static final AbstractC7871q<List<?>> m26163q() {
        return new m(FieldEncoding.LENGTH_DELIMITED, Reflection.m34216b(Map.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: r */
    public static final AbstractC7871q<Map<String, ?>> m26164r() {
        return new n(FieldEncoding.LENGTH_DELIMITED, Reflection.m34216b(Map.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: s */
    public static final AbstractC7871q m26165s() {
        return new o(FieldEncoding.VARINT, Reflection.m34216b(Void.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: t */
    public static final AbstractC7871q<Object> m26166t() {
        return new p(FieldEncoding.LENGTH_DELIMITED, Reflection.m34216b(Object.class), Syntax.PROTO_3);
    }

    /* JADX INFO: renamed from: u */
    public static final AbstractC7871q<Integer> m26167u() {
        return new q(FieldEncoding.VARINT, Reflection.m34216b(Integer.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: v */
    public static final AbstractC7871q<Long> m26168v() {
        return new r(FieldEncoding.VARINT, Reflection.m34216b(Long.TYPE), Syntax.PROTO_2);
    }

    /* JADX INFO: renamed from: w */
    public static final <T> AbstractC7871q<T> m26169w(AbstractC7871q<T> delegate, String typeUrl) {
        Intrinsics3.m34267g(delegate, "delegate");
        Intrinsics3.m34267g(typeUrl, "typeUrl");
        return new s(typeUrl, delegate, FieldEncoding.LENGTH_DELIMITED, delegate.getType(), Syntax.PROTO_3, delegate.getIdentity());
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.squareup.wire.r$s */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001J\u0019\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\t\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u0004\u0018\u00018\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"com/squareup/wire/r$s", "Lcom/squareup/wire/q;", "value", "", "encodedSize", "(Ljava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class s<T> extends AbstractC7871q<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC7871q<T> f26532a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(String str, AbstractC7871q<T> abstractC7871q, FieldEncoding fieldEncoding, KClass<?> kClass, Syntax syntax, T t10) {
            super(fieldEncoding, kClass, str, syntax, t10);
            this.f26532a = abstractC7871q;
        }

        @Override // com.squareup.wire.AbstractC7871q
        public T decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            T identity = this.f26532a.getIdentity();
            AbstractC7871q<T> abstractC7871q = this.f26532a;
            long jM26265e = reader.m26265e();
            while (true) {
                int iM26270j = reader.m26270j();
                if (iM26270j == -1) {
                    reader.m26266f(jM26265e);
                    return identity;
                }
                if (iM26270j == 1) {
                    identity = abstractC7871q.decode(reader);
                } else {
                    reader.m26276p(iM26270j);
                }
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        public void encode(ProtoWriter writer, T value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null || Intrinsics3.m34262b(value, this.f26532a.getIdentity())) {
                return;
            }
            this.f26532a.encodeWithTag(writer, 1, value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        public int encodedSize(T value) {
            if (value == null || Intrinsics3.m34262b(value, this.f26532a.getIdentity())) {
                return 0;
            }
            return this.f26532a.encodedSizeWithTag(1, value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        public T redact(T value) {
            if (value == null) {
                return null;
            }
            return this.f26532a.redact(value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        public void encode(ReverseProtoWriter writer, T value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null || Intrinsics3.m34262b(value, this.f26532a.getIdentity())) {
                return;
            }
            this.f26532a.encodeWithTag(writer, 1, value);
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.r$p */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0010J)\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"com/squareup/wire/r$p", "Lcom/squareup/wire/q;", "", "value", "", "encodedSize", "(Ljava/lang/Object;)I", "tag", "encodedSizeWithTag", "(ILjava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "encodeWithTag", "(Lcom/squareup/wire/u;ILjava/lang/Object;)V", "(Lcom/squareup/wire/w;ILjava/lang/Object;)V", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class p extends AbstractC7871q<Object> {
        public p(FieldEncoding fieldEncoding, KClass<Object> kClass, Syntax syntax) {
            super(fieldEncoding, (KClass<?>) kClass, "type.googleapis.com/google.protobuf.Value", syntax);
        }

        @Override // com.squareup.wire.AbstractC7871q
        public Object decode(ProtoReader reader) {
            Intrinsics3.m34267g(reader, "reader");
            long jM26265e = reader.m26265e();
            Object objDecode = null;
            while (true) {
                int iM26270j = reader.m26270j();
                if (iM26270j == -1) {
                    reader.m26266f(jM26265e);
                    return objDecode;
                }
                switch (iM26270j) {
                    case 1:
                        objDecode = AbstractC7871q.STRUCT_NULL.decode(reader);
                        break;
                    case 2:
                        objDecode = AbstractC7871q.DOUBLE.decode(reader);
                        break;
                    case 3:
                        objDecode = AbstractC7871q.STRING.decode(reader);
                        break;
                    case 4:
                        objDecode = AbstractC7871q.BOOL.decode(reader);
                        break;
                    case 5:
                        objDecode = AbstractC7871q.STRUCT_MAP.decode(reader);
                        break;
                    case 6:
                        objDecode = AbstractC7871q.STRUCT_LIST.decode(reader);
                        break;
                    default:
                        reader.m26279s();
                        break;
                }
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        public void encode(ProtoWriter writer, Object value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null) {
                AbstractC7871q.STRUCT_NULL.encodeWithTag(writer, 1, value);
                return;
            }
            if (value instanceof Number) {
                AbstractC7871q.DOUBLE.encodeWithTag(writer, 2, Double.valueOf(((Number) value).doubleValue()));
                return;
            }
            if (value instanceof String) {
                AbstractC7871q.STRING.encodeWithTag(writer, 3, value);
                return;
            }
            if (value instanceof Boolean) {
                AbstractC7871q.BOOL.encodeWithTag(writer, 4, value);
                return;
            }
            if (value instanceof Map) {
                AbstractC7871q<Map<String, ?>> abstractC7871q = AbstractC7871q.STRUCT_MAP;
                Intrinsics3.m34265e(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                abstractC7871q.encodeWithTag(writer, 5, (Map<String, ?>) value);
            } else {
                if (value instanceof List) {
                    AbstractC7871q.STRUCT_LIST.encodeWithTag(writer, 6, value);
                    return;
                }
                throw new IllegalArgumentException("unexpected struct value: " + value);
            }
        }

        @Override // com.squareup.wire.AbstractC7871q
        public void encodeWithTag(ProtoWriter writer, int tag, Object value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value != null) {
                super.encodeWithTag(writer, tag, value);
                return;
            }
            writer.m26286f(tag, getFieldEncoding());
            writer.m26287g(encodedSize(value));
            encode(writer, value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        public int encodedSize(Object value) {
            if (value == null) {
                return AbstractC7871q.STRUCT_NULL.encodedSizeWithTag(1, value);
            }
            if (value instanceof Number) {
                return AbstractC7871q.DOUBLE.encodedSizeWithTag(2, Double.valueOf(((Number) value).doubleValue()));
            }
            if (value instanceof String) {
                return AbstractC7871q.STRING.encodedSizeWithTag(3, value);
            }
            if (value instanceof Boolean) {
                return AbstractC7871q.BOOL.encodedSizeWithTag(4, value);
            }
            if (value instanceof Map) {
                AbstractC7871q<Map<String, ?>> abstractC7871q = AbstractC7871q.STRUCT_MAP;
                Intrinsics3.m34265e(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                return abstractC7871q.encodedSizeWithTag(5, (Map) value);
            }
            if (value instanceof List) {
                return AbstractC7871q.STRUCT_LIST.encodedSizeWithTag(6, value);
            }
            throw new IllegalArgumentException("unexpected struct value: " + value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        public int encodedSizeWithTag(int tag, Object value) {
            if (value != null) {
                return super.encodedSizeWithTag(tag, value);
            }
            int iEncodedSize = encodedSize(value);
            ProtoWriter.Companion companion = ProtoWriter.INSTANCE;
            return companion.m26295g(tag) + companion.m26296h(iEncodedSize) + iEncodedSize;
        }

        @Override // com.squareup.wire.AbstractC7871q
        public Object redact(Object value) {
            if (value == null) {
                return AbstractC7871q.STRUCT_NULL.redact(value);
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
                AbstractC7871q<Map<String, ?>> abstractC7871q = AbstractC7871q.STRUCT_MAP;
                Intrinsics3.m34265e(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                return abstractC7871q.redact((Map) value);
            }
            if (value instanceof List) {
                return AbstractC7871q.STRUCT_LIST.redact(value);
            }
            throw new IllegalArgumentException("unexpected struct value: " + value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        public void encodeWithTag(ReverseProtoWriter writer, int tag, Object value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null) {
                int iM26308c = writer.m26308c();
                encode(writer, value);
                writer.m26320o(writer.m26308c() - iM26308c);
                writer.m26318m(tag, getFieldEncoding());
                return;
            }
            super.encodeWithTag(writer, tag, value);
        }

        @Override // com.squareup.wire.AbstractC7871q
        public void encode(ReverseProtoWriter writer, Object value) {
            Intrinsics3.m34267g(writer, "writer");
            if (value == null) {
                AbstractC7871q.STRUCT_NULL.encodeWithTag(writer, 1, value);
                return;
            }
            if (value instanceof Number) {
                AbstractC7871q.DOUBLE.encodeWithTag(writer, 2, Double.valueOf(((Number) value).doubleValue()));
                return;
            }
            if (value instanceof String) {
                AbstractC7871q.STRING.encodeWithTag(writer, 3, value);
                return;
            }
            if (value instanceof Boolean) {
                AbstractC7871q.BOOL.encodeWithTag(writer, 4, value);
                return;
            }
            if (value instanceof Map) {
                AbstractC7871q<Map<String, ?>> abstractC7871q = AbstractC7871q.STRUCT_MAP;
                Intrinsics3.m34265e(value, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
                abstractC7871q.encodeWithTag(writer, 5, (Map<String, ?>) value);
            } else {
                if (value instanceof List) {
                    AbstractC7871q.STRUCT_LIST.encodeWithTag(writer, 6, value);
                    return;
                }
                throw new IllegalArgumentException("unexpected struct value: " + value);
            }
        }
    }
}
