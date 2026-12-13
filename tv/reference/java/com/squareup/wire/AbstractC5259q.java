package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import p007A6.JvmClassMapping;
import p007A6.JvmPlatformAnnotations;
import p114M5.reflection;
import p197V7.Strings2;
import p328h8.Buffer;
import p328h8.BufferedSink;
import p328h8.BufferedSource;
import p328h8.ByteString2;
import p328h8.C5556g;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.q */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u0000 k*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002lmBG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0004\b\r\u0010\u0010B'\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0011B/\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0012B9\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u0013B\u001f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u0014B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0015B1\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0016B;\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u0017BC\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0018J\u0017\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u0000H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00028\u0000H&¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00028\u0000H&¢\u0006\u0004\b%\u0010&J\u001f\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020'2\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010(J)\u0010)\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b)\u0010*J)\u0010)\u001a\u00020$2\u0006\u0010#\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b)\u0010+J\u001d\u0010%\u001a\u00020$2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b%\u0010.J\u0015\u0010%\u001a\u00020/2\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b%\u00100J\u0015\u00102\u001a\u0002012\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b2\u00103J\u001d\u0010%\u001a\u00020$2\u0006\u00105\u001a\u0002042\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b%\u00106J\u0017\u00109\u001a\u00028\u00002\u0006\u00108\u001a\u000207H&¢\u0006\u0004\b9\u0010:J\u0015\u00109\u001a\u00028\u00002\u0006\u0010;\u001a\u00020/¢\u0006\u0004\b9\u0010<J\u0015\u00109\u001a\u00028\u00002\u0006\u0010;\u001a\u000201¢\u0006\u0004\b9\u0010=J\u0015\u00109\u001a\u00028\u00002\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b9\u0010@J#\u0010C\u001a\u00020$2\u0006\u00108\u001a\u0002072\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000A¢\u0006\u0004\bC\u0010DJ\u0015\u00109\u001a\u00028\u00002\u0006\u00105\u001a\u00020E¢\u0006\u0004\b9\u0010FJ\u0017\u0010G\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\bG\u0010HJ\u001b\u0010M\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010J\u001a\u00020IH\u0000¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N0\u0000¢\u0006\u0004\bO\u0010PJ\u0019\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N0\u0000¢\u0006\u0004\bQ\u0010PR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010R\u001a\u0004\bS\u0010TR\u001d\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010\u000b\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010X\u001a\u0004\ba\u0010ZR(\u0010b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N\u0018\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010PR(\u0010e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N\u0018\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010c\u001a\u0004\bf\u0010PR\u0014\u0010j\u001a\u00020g8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006n"}, m19802d2 = {"Lcom/squareup/wire/q;", "E", "", "Lcom/squareup/wire/d;", "fieldEncoding", "Lkotlin/reflect/KClass;", "type", "", "typeUrl", "Lcom/squareup/wire/y;", "syntax", "identity", "sourceFile", "<init>", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V", "Ljava/lang/Class;", "(Lcom/squareup/wire/d;Ljava/lang/Class;)V", "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;)V", "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)V", "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;)V", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;)V", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V", "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V", "value", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "encodedSize", "(Ljava/lang/Object;)I", "tag", "encodedSizeWithTag", "(ILjava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Lm6/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "encodeWithTag", "(Lcom/squareup/wire/u;ILjava/lang/Object;)V", "(Lcom/squareup/wire/w;ILjava/lang/Object;)V", "Lh8/c;", "sink", "(Lh8/c;Ljava/lang/Object;)V", "", "(Ljava/lang/Object;)[B", "Lh8/e;", "encodeByteString", "(Ljava/lang/Object;)Lh8/e;", "Ljava/io/OutputStream;", "stream", "(Ljava/io/OutputStream;Ljava/lang/Object;)V", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "bytes", "([B)Ljava/lang/Object;", "(Lh8/e;)Ljava/lang/Object;", "Lh8/d;", "source", "(Lh8/d;)Ljava/lang/Object;", "", "destination", "tryDecode", "(Lcom/squareup/wire/t;Ljava/util/List;)V", "Ljava/io/InputStream;", "(Ljava/io/InputStream;)Ljava/lang/Object;", "toString", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/squareup/wire/A$a;", "label", "withLabel$wire_runtime", "(Lcom/squareup/wire/A$a;)Lcom/squareup/wire/q;", "withLabel", "", "asPacked", "()Lcom/squareup/wire/q;", "asRepeated", "Lcom/squareup/wire/d;", "getFieldEncoding$wire_runtime", "()Lcom/squareup/wire/d;", "Lkotlin/reflect/KClass;", "getType", "()Lkotlin/reflect/KClass;", "Ljava/lang/String;", "getTypeUrl", "()Ljava/lang/String;", "Lcom/squareup/wire/y;", "getSyntax", "()Lcom/squareup/wire/y;", "Ljava/lang/Object;", "getIdentity", "()Ljava/lang/Object;", "getSourceFile", "packedAdapter", "Lcom/squareup/wire/q;", "getPackedAdapter$wire_runtime", "repeatedAdapter", "getRepeatedAdapter$wire_runtime", "", "isStruct$wire_runtime", "()Z", "isStruct", "Companion", "a", "b", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractC5259q<E> {
    public static final AbstractC5259q<Boolean> BOOL;
    public static final AbstractC5259q<Boolean> BOOL_VALUE;
    public static final AbstractC5259q<ByteString2> BYTES;
    public static final AbstractC5259q<ByteString2> BYTES_VALUE;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final AbstractC5259q<Double> DOUBLE;
    public static final AbstractC5259q<double[]> DOUBLE_ARRAY;
    public static final AbstractC5259q<Double> DOUBLE_VALUE;
    public static final AbstractC5259q<Duration> DURATION;
    public static final AbstractC5259q<Unit> EMPTY;
    public static final AbstractC5259q<Integer> FIXED32;
    public static final AbstractC5259q<int[]> FIXED32_ARRAY;
    public static final AbstractC5259q<Long> FIXED64;
    public static final AbstractC5259q<long[]> FIXED64_ARRAY;
    public static final AbstractC5259q<Float> FLOAT;
    public static final AbstractC5259q<float[]> FLOAT_ARRAY;
    public static final AbstractC5259q<Float> FLOAT_VALUE;
    public static final AbstractC5259q<Instant> INSTANT;
    public static final AbstractC5259q<Integer> INT32;
    public static final AbstractC5259q<int[]> INT32_ARRAY;
    public static final AbstractC5259q<Integer> INT32_VALUE;
    public static final AbstractC5259q<Long> INT64;
    public static final AbstractC5259q<long[]> INT64_ARRAY;
    public static final AbstractC5259q<Long> INT64_VALUE;
    public static final AbstractC5259q<Integer> SFIXED32;
    public static final AbstractC5259q<int[]> SFIXED32_ARRAY;
    public static final AbstractC5259q<Long> SFIXED64;
    public static final AbstractC5259q<long[]> SFIXED64_ARRAY;
    public static final AbstractC5259q<Integer> SINT32;
    public static final AbstractC5259q<int[]> SINT32_ARRAY;
    public static final AbstractC5259q<Long> SINT64;
    public static final AbstractC5259q<long[]> SINT64_ARRAY;
    public static final AbstractC5259q<String> STRING;
    public static final AbstractC5259q<String> STRING_VALUE;
    public static final AbstractC5259q<List<?>> STRUCT_LIST;
    public static final AbstractC5259q<Map<String, ?>> STRUCT_MAP;
    public static final AbstractC5259q STRUCT_NULL;
    public static final AbstractC5259q<Object> STRUCT_VALUE;
    public static final AbstractC5259q<Integer> UINT32;
    public static final AbstractC5259q<int[]> UINT32_ARRAY;
    public static final AbstractC5259q<Integer> UINT32_VALUE;
    public static final AbstractC5259q<Long> UINT64;
    public static final AbstractC5259q<long[]> UINT64_ARRAY;
    public static final AbstractC5259q<Long> UINT64_VALUE;
    private final FieldEncoding fieldEncoding;
    private final E identity;
    private final AbstractC5259q<List<E>> packedAdapter;
    private final AbstractC5259q<List<E>> repeatedAdapter;
    private final String sourceFile;
    private final Syntax syntax;
    private final KClass<?> type;
    private final String typeUrl;

    /* JADX INFO: renamed from: com.squareup.wire.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\u0006\"\u0004\b\u0001\u0010\u0004\"\u0004\b\u0002\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJO\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013JW\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J_\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJi\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"\"\b\b\u0001\u0010!*\u00020 2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0007¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0010\b\u0001\u0010\r*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010%\u001a\u00028\u0001H\u0007¢\u0006\u0004\b&\u0010'J)\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0001\u0010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0007¢\u0006\u0004\b(\u0010\u0013J\u001b\u0010*\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010)\u001a\u00020\u0014H\u0007¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010)\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u00100R\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u00100R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u00100R\u001e\u0010<\u001a\f\u0012\b\u0012\u00060:j\u0002`;0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u00100R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u00100R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u00100R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u00100R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u00100R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u00100R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bH\u00100R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bJ\u00100R\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u00100R\u001e\u0010N\u001a\f\u0012\b\u0012\u00060Lj\u0002`M0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u00100R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u00100R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u00100R\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u00100R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u00100R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u00100R\u001c\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bT\u00100R\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u00100R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u00100R\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u00100R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u00100R\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u00100R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u00100R\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u00100R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u00100R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00140\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u00100R\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u00100R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010_0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u00100R&\u0010a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0002\b\u0003\u0018\u00010\t0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u00100R\u001c\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u00100R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u00100R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u00100R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u00100R\u001c\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u00100R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u00100R\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u00100R\u001c\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u00100¨\u0006k"}, m19802d2 = {"Lcom/squareup/wire/q$a;", "", "<init>", "()V", "K", "V", "Lcom/squareup/wire/q;", "keyAdapter", "valueAdapter", "", "f", "(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)Lcom/squareup/wire/q;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "Ljava/lang/Class;", "type", "g", "(Ljava/lang/Class;)Lcom/squareup/wire/q;", "", "typeUrl", "h", "(Ljava/lang/Class;Ljava/lang/String;)Lcom/squareup/wire/q;", "Lcom/squareup/wire/y;", "syntax", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)Lcom/squareup/wire/q;", "Ljava/lang/ClassLoader;", "classLoader", "j", "(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q;", "Lcom/squareup/wire/z;", "E", "Lcom/squareup/wire/c;", "e", "(Ljava/lang/Class;)Lcom/squareup/wire/c;", "message", "a", "(Lcom/squareup/wire/m;)Lcom/squareup/wire/q;", "b", "adapterString", "c", "(Ljava/lang/String;)Lcom/squareup/wire/q;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q;", "", "BOOL", "Lcom/squareup/wire/q;", "BOOL_VALUE", "Lh8/e;", "BYTES", "BYTES_VALUE", "", "DOUBLE", "", "DOUBLE_ARRAY", "DOUBLE_VALUE", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "DURATION", "Lm6/E;", "EMPTY", "", "FIXED32", "", "FIXED32_ARRAY", "", "FIXED64", "", "FIXED64_ARRAY", "", "FLOAT", "", "FLOAT_ARRAY", "FLOAT_VALUE", "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", "INSTANT", "INT32", "INT32_ARRAY", "INT32_VALUE", "INT64", "INT64_ARRAY", "INT64_VALUE", "SFIXED32", "SFIXED32_ARRAY", "SFIXED64", "SFIXED64_ARRAY", "SINT32", "SINT32_ARRAY", "SINT64", "SINT64_ARRAY", "STRING", "STRING_VALUE", "", "STRUCT_LIST", "STRUCT_MAP", "", "STRUCT_NULL", "STRUCT_VALUE", "UINT32", "UINT32_ARRAY", "UINT32_VALUE", "UINT64", "UINT64_ARRAY", "UINT64_VALUE", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.squareup.wire.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoAdapter.kt */
        @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lcom/squareup/wire/q$a$a;", "Lcom/squareup/wire/q;", "", "<init>", "()V", "value", "e", "(Ljava/lang/Void;)Ljava/lang/Void;", DateTokenConverter.CONVERTER_KEY, "Lcom/squareup/wire/u;", "writer", "b", "(Lcom/squareup/wire/u;Ljava/lang/Void;)Ljava/lang/Void;", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/lang/Void;)Ljava/lang/Void;", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Void;", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class C7792a extends AbstractC5259q {
            public C7792a() {
                super(FieldEncoding.LENGTH_DELIMITED, (KClass<?>) Reflection.m19809b(Void.class));
            }

            @Override // com.squareup.wire.AbstractC5259q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void decode(ProtoReader reader) {
                Intrinsics.m19859f(reader, "reader");
                throw new IllegalStateException("Operation not supported.");
            }

            @Override // com.squareup.wire.AbstractC5259q
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void encode(ProtoWriter writer, Void value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                throw new IllegalStateException("Operation not supported.");
            }

            @Override // com.squareup.wire.AbstractC5259q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Void encode(ReverseProtoWriter writer, Void value) {
                Intrinsics.m19859f(writer, "writer");
                Intrinsics.m19859f(value, "value");
                throw new IllegalStateException("Operation not supported.");
            }

            /* JADX INFO: renamed from: d */
            public Void m14070d(Void value) {
                Intrinsics.m19859f(value, "value");
                throw new IllegalStateException("Operation not supported.");
            }

            @Override // com.squareup.wire.AbstractC5259q
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Void redact(Void value) {
                Intrinsics.m19859f(value, "value");
                throw new IllegalStateException("Operation not supported.");
            }

            @Override // com.squareup.wire.AbstractC5259q
            public /* bridge */ /* synthetic */ int encodedSize(Object obj) {
                return ((Number) m14070d((Void) obj)).intValue();
            }
        }

        public Companion() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final <M extends Message2<?, ?>> AbstractC5259q<M> m14057a(M message) {
            Intrinsics.m19859f(message, "message");
            return m14058b(message.getClass());
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final <M> AbstractC5259q<M> m14058b(Class<M> type) {
            Intrinsics.m19859f(type, "type");
            try {
                Object obj = type.getField("ADAPTER").get(null);
                Intrinsics.m19857d(obj, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<M of com.squareup.wire.ProtoAdapter.Companion.get>");
                return (AbstractC5259q) obj;
            } catch (IllegalAccessException e9) {
                throw new IllegalArgumentException("failed to access " + type.getName() + "#ADAPTER", e9);
            } catch (NoSuchFieldException e10) {
                throw new IllegalArgumentException("failed to access " + type.getName() + "#ADAPTER", e10);
            }
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: c */
        public final AbstractC5259q<?> m14059c(String adapterString) {
            Intrinsics.m19859f(adapterString, "adapterString");
            return m14060d(adapterString, AbstractC5259q.class.getClassLoader());
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final AbstractC5259q<?> m14060d(String adapterString, ClassLoader classLoader) {
            Intrinsics.m19859f(adapterString, "adapterString");
            try {
                int iM7188b0 = Strings2.m7188b0(adapterString, '#', 0, false, 6, null);
                String strSubstring = adapterString.substring(0, iM7188b0);
                Intrinsics.m19858e(strSubstring, "substring(...)");
                String strSubstring2 = adapterString.substring(iM7188b0 + 1);
                Intrinsics.m19858e(strSubstring2, "substring(...)");
                Object obj = Class.forName(strSubstring, true, classLoader).getField(strSubstring2).get(null);
                Intrinsics.m19857d(obj, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                return (AbstractC5259q) obj;
            } catch (ClassNotFoundException e9) {
                throw new IllegalArgumentException("failed to access " + adapterString, e9);
            } catch (IllegalAccessException e10) {
                throw new IllegalArgumentException("failed to access " + adapterString, e10);
            } catch (NoSuchFieldException e11) {
                throw new IllegalArgumentException("failed to access " + adapterString, e11);
            }
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: e */
        public final <E extends WireEnum> EnumAdapter<E> m14061e(Class<E> type) {
            Intrinsics.m19859f(type, "type");
            return new RuntimeEnumAdapter(type);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: f */
        public final <K, V> AbstractC5259q<Map<K, V>> m14062f(AbstractC5259q<K> keyAdapter, AbstractC5259q<V> valueAdapter) {
            Intrinsics.m19859f(keyAdapter, "keyAdapter");
            Intrinsics.m19859f(valueAdapter, "valueAdapter");
            return new C5254l(keyAdapter, valueAdapter);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: g */
        public final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC5259q<M> m14063g(Class<M> type) {
            Intrinsics.m19859f(type, "type");
            return reflection.m4184b(type, null, Syntax.PROTO_2, null, false, 24, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: h */
        public final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC5259q<M> m14064h(Class<M> type, String typeUrl) {
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(typeUrl, "typeUrl");
            return reflection.m4184b(type, typeUrl, Syntax.PROTO_2, null, false, 24, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: i */
        public final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC5259q<M> m14065i(Class<M> type, String typeUrl, Syntax syntax) {
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(typeUrl, "typeUrl");
            Intrinsics.m19859f(syntax, "syntax");
            return reflection.m4184b(type, typeUrl, syntax, null, false, 24, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: j */
        public final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC5259q<M> m14066j(Class<M> type, String typeUrl, Syntax syntax, ClassLoader classLoader) {
            Intrinsics.m19859f(type, "type");
            Intrinsics.m19859f(typeUrl, "typeUrl");
            Intrinsics.m19859f(syntax, "syntax");
            return reflection.m4184b(type, typeUrl, syntax, classLoader, false, 16, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.q$b */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lcom/squareup/wire/q$b;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "", "value", "Lkotlin/reflect/KClass;", "type", "<init>", "(ILkotlin/reflect/KClass;)V", "e", "I", "wire-runtime"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends IllegalArgumentException {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int value;

        public b(int i9, KClass<?> kClass) {
            Class clsM219b;
            StringBuilder sb = new StringBuilder();
            sb.append("Unknown enum tag ");
            sb.append(i9);
            sb.append(" for ");
            sb.append((kClass == null || (clsM219b = JvmClassMapping.m219b(kClass)) == null) ? null : clsM219b.getName());
            super(sb.toString());
            this.value = i9;
        }
    }

    static {
        AbstractC5259q<Duration> c7792a;
        AbstractC5259q<Instant> c7792a2;
        AbstractC5259q<Boolean> abstractC5259qM14072a = C5260r.m14072a();
        BOOL = abstractC5259qM14072a;
        AbstractC5259q<Integer> abstractC5259qM14081j = C5260r.m14081j();
        INT32 = abstractC5259qM14081j;
        INT32_ARRAY = new C5249g(abstractC5259qM14081j);
        AbstractC5259q<Integer> abstractC5259qM14092u = C5260r.m14092u();
        UINT32 = abstractC5259qM14092u;
        UINT32_ARRAY = new C5249g(abstractC5259qM14092u);
        AbstractC5259q<Integer> abstractC5259qM14085n = C5260r.m14085n();
        SINT32 = abstractC5259qM14085n;
        SINT32_ARRAY = new C5249g(abstractC5259qM14085n);
        AbstractC5259q<Integer> abstractC5259qM14077f = C5260r.m14077f();
        FIXED32 = abstractC5259qM14077f;
        FIXED32_ARRAY = new C5249g(abstractC5259qM14077f);
        AbstractC5259q<Integer> abstractC5259qM14083l = C5260r.m14083l();
        SFIXED32 = abstractC5259qM14083l;
        SFIXED32_ARRAY = new C5249g(abstractC5259qM14083l);
        AbstractC5259q<Long> abstractC5259qM14082k = C5260r.m14082k();
        INT64 = abstractC5259qM14082k;
        INT64_ARRAY = new C5252j(abstractC5259qM14082k);
        AbstractC5259q<Long> abstractC5259qM14093v = C5260r.m14093v();
        UINT64 = abstractC5259qM14093v;
        UINT64_ARRAY = new C5252j(abstractC5259qM14093v);
        AbstractC5259q<Long> abstractC5259qM14086o = C5260r.m14086o();
        SINT64 = abstractC5259qM14086o;
        SINT64_ARRAY = new C5252j(abstractC5259qM14086o);
        AbstractC5259q<Long> abstractC5259qM14078g = C5260r.m14078g();
        FIXED64 = abstractC5259qM14078g;
        FIXED64_ARRAY = new C5252j(abstractC5259qM14078g);
        AbstractC5259q<Long> abstractC5259qM14084m = C5260r.m14084m();
        SFIXED64 = abstractC5259qM14084m;
        SFIXED64_ARRAY = new C5252j(abstractC5259qM14084m);
        C5248f c5248fM14079h = C5260r.m14079h();
        FLOAT = c5248fM14079h;
        FLOAT_ARRAY = new C5247e(c5248fM14079h);
        C5244b c5244bM14074c = C5260r.m14074c();
        DOUBLE = c5244bM14074c;
        DOUBLE_ARRAY = new C5243a(c5244bM14074c);
        AbstractC5259q<ByteString2> abstractC5259qM14073b = C5260r.m14073b();
        BYTES = abstractC5259qM14073b;
        AbstractC5259q<String> abstractC5259qM14087p = C5260r.m14087p();
        STRING = abstractC5259qM14087p;
        EMPTY = C5260r.m14076e();
        STRUCT_MAP = C5260r.m14089r();
        STRUCT_LIST = C5260r.m14088q();
        STRUCT_NULL = C5260r.m14090s();
        STRUCT_VALUE = C5260r.m14091t();
        DOUBLE_VALUE = C5260r.m14094w(c5244bM14074c, "type.googleapis.com/google.protobuf.DoubleValue");
        FLOAT_VALUE = C5260r.m14094w(c5248fM14079h, "type.googleapis.com/google.protobuf.FloatValue");
        INT64_VALUE = C5260r.m14094w(abstractC5259qM14082k, "type.googleapis.com/google.protobuf.Int64Value");
        UINT64_VALUE = C5260r.m14094w(abstractC5259qM14093v, "type.googleapis.com/google.protobuf.UInt64Value");
        INT32_VALUE = C5260r.m14094w(abstractC5259qM14081j, "type.googleapis.com/google.protobuf.Int32Value");
        UINT32_VALUE = C5260r.m14094w(abstractC5259qM14092u, "type.googleapis.com/google.protobuf.UInt32Value");
        BOOL_VALUE = C5260r.m14094w(abstractC5259qM14072a, "type.googleapis.com/google.protobuf.BoolValue");
        STRING_VALUE = C5260r.m14094w(abstractC5259qM14087p, "type.googleapis.com/google.protobuf.StringValue");
        BYTES_VALUE = C5260r.m14094w(abstractC5259qM14073b, "type.googleapis.com/google.protobuf.BytesValue");
        try {
            c7792a = C5260r.m14075d();
        } catch (NoClassDefFoundError unused) {
            c7792a = new Companion.C7792a();
        }
        DURATION = c7792a;
        try {
            c7792a2 = C5260r.m14080i();
        } catch (NoClassDefFoundError unused2) {
            c7792a2 = new Companion.C7792a();
        }
        INSTANT = c7792a2;
    }

    public AbstractC5259q(FieldEncoding fieldEncoding, KClass<?> kClass, String str, Syntax syntax, E e9, String str2) {
        C5258p c5258p;
        FieldEncoding fieldEncoding2;
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        Intrinsics.m19859f(syntax, "syntax");
        this.fieldEncoding = fieldEncoding;
        this.type = kClass;
        this.typeUrl = str;
        this.syntax = syntax;
        this.identity = e9;
        this.sourceFile = str2;
        boolean z9 = this instanceof C5258p;
        C5264v c5264v = null;
        if (z9 || (this instanceof C5264v) || fieldEncoding == (fieldEncoding2 = FieldEncoding.LENGTH_DELIMITED)) {
            c5258p = null;
        } else {
            if (getFieldEncoding() == fieldEncoding2) {
                throw new IllegalArgumentException("Unable to pack a length-delimited type.".toString());
            }
            c5258p = new C5258p(this);
        }
        this.packedAdapter = c5258p;
        if (!(this instanceof C5264v) && !z9) {
            c5264v = new C5264v(this);
        }
        this.repeatedAdapter = c5264v;
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<?, ?>> AbstractC5259q<M> get(M m9) {
        return INSTANCE.m14057a(m9);
    }

    @JvmPlatformAnnotations
    public static final <E extends WireEnum> EnumAdapter<E> newEnumAdapter(Class<E> cls) {
        return INSTANCE.m14061e(cls);
    }

    @JvmPlatformAnnotations
    public static final <K, V> AbstractC5259q<Map<K, V>> newMapAdapter(AbstractC5259q<K> abstractC5259q, AbstractC5259q<V> abstractC5259q2) {
        return INSTANCE.m14062f(abstractC5259q, abstractC5259q2);
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC5259q<M> newMessageAdapter(Class<M> cls) {
        return INSTANCE.m14063g(cls);
    }

    public final AbstractC5259q<List<E>> asPacked() {
        if (this.fieldEncoding == FieldEncoding.LENGTH_DELIMITED) {
            throw new IllegalArgumentException("Unable to pack a length-delimited type.".toString());
        }
        AbstractC5259q<List<E>> abstractC5259q = this.packedAdapter;
        if (abstractC5259q != null) {
            return abstractC5259q;
        }
        throw new UnsupportedOperationException("Can't create a packed adapter from a packed or repeated adapter.");
    }

    public final AbstractC5259q<List<E>> asRepeated() {
        AbstractC5259q<List<E>> abstractC5259q = this.repeatedAdapter;
        if (abstractC5259q != null) {
            return abstractC5259q;
        }
        throw new UnsupportedOperationException("Can't create a repeated adapter from a repeated or packed adapter.");
    }

    public abstract E decode(ProtoReader reader);

    public final E decode(InputStream stream) {
        Intrinsics.m19859f(stream, "stream");
        return decode(C5556g.m15465b(C5556g.m15468e(stream)));
    }

    public abstract void encode(ProtoWriter writer, E value);

    public final void encode(OutputStream stream, E value) {
        Intrinsics.m19859f(stream, "stream");
        BufferedSink bufferedSinkM15464a = C5556g.m15464a(C5556g.m15467d(stream));
        encode(bufferedSinkM15464a, value);
        bufferedSinkM15464a.mo15438v();
    }

    public final ByteString2 encodeByteString(E value) {
        Buffer buffer = new Buffer();
        encode(buffer, value);
        return buffer.m15390D0();
    }

    public void encodeWithTag(ProtoWriter writer, int tag, E value) {
        Intrinsics.m19859f(writer, "writer");
        if (value != null) {
            writer.m14211f(tag, getFieldEncoding());
            if (getFieldEncoding() == FieldEncoding.LENGTH_DELIMITED) {
                writer.m14212g(encodedSize(value));
            }
            encode(writer, value);
        }
    }

    public abstract int encodedSize(E value);

    public int encodedSizeWithTag(int tag, E value) {
        if (value == null) {
            return 0;
        }
        int iEncodedSize = encodedSize(value);
        if (getFieldEncoding() == FieldEncoding.LENGTH_DELIMITED) {
            iEncodedSize += ProtoWriter.INSTANCE.m14221h(iEncodedSize);
        }
        return ProtoWriter.INSTANCE.m14220g(tag) + iEncodedSize;
    }

    /* JADX INFO: renamed from: getFieldEncoding$wire_runtime, reason: from getter */
    public final FieldEncoding getFieldEncoding() {
        return this.fieldEncoding;
    }

    public final E getIdentity() {
        return this.identity;
    }

    public final AbstractC5259q<List<E>> getPackedAdapter$wire_runtime() {
        return this.packedAdapter;
    }

    public final AbstractC5259q<List<E>> getRepeatedAdapter$wire_runtime() {
        return this.repeatedAdapter;
    }

    public final String getSourceFile() {
        return this.sourceFile;
    }

    public final Syntax getSyntax() {
        return this.syntax;
    }

    public final KClass<?> getType() {
        return this.type;
    }

    public final String getTypeUrl() {
        return this.typeUrl;
    }

    public final boolean isStruct$wire_runtime() {
        return Intrinsics.m19854a(this, STRUCT_MAP) || Intrinsics.m19854a(this, STRUCT_LIST) || Intrinsics.m19854a(this, STRUCT_VALUE) || Intrinsics.m19854a(this, STRUCT_NULL);
    }

    public abstract E redact(E value);

    public String toString(E value) {
        return String.valueOf(value);
    }

    public final void tryDecode(ProtoReader reader, List<E> destination) {
        Intrinsics.m19859f(reader, "reader");
        Intrinsics.m19859f(destination, "destination");
        if (reader.m14189d()) {
            destination.add(decode(reader));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC5259q<?> withLabel$wire_runtime(WireField.a label) {
        Intrinsics.m19859f(label, "label");
        if (label.isRepeated()) {
            return label.isPacked() ? asPacked() : asRepeated();
        }
        return this;
    }

    @JvmPlatformAnnotations
    public static final <M> AbstractC5259q<M> get(Class<M> cls) {
        return INSTANCE.m14058b(cls);
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC5259q<M> newMessageAdapter(Class<M> cls, String str) {
        return INSTANCE.m14064h(cls, str);
    }

    public final E decode(byte[] bytes) {
        Intrinsics.m19859f(bytes, "bytes");
        return decode(new Buffer().m15414V0(bytes));
    }

    @JvmPlatformAnnotations
    public static final AbstractC5259q<?> get(String str) {
        return INSTANCE.m14059c(str);
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC5259q<M> newMessageAdapter(Class<M> cls, String str, Syntax syntax) {
        return INSTANCE.m14065i(cls, str, syntax);
    }

    public final E decode(ByteString2 bytes) {
        Intrinsics.m19859f(bytes, "bytes");
        return decode(new Buffer().mo15401K(bytes));
    }

    @JvmPlatformAnnotations
    public static final AbstractC5259q<?> get(String str, ClassLoader classLoader) {
        return INSTANCE.m14060d(str, classLoader);
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC5259q<M> newMessageAdapter(Class<M> cls, String str, Syntax syntax, ClassLoader classLoader) {
        return INSTANCE.m14066j(cls, str, syntax, classLoader);
    }

    public final E decode(BufferedSource source) {
        Intrinsics.m19859f(source, "source");
        return decode(new ProtoReader(source));
    }

    public void encode(ReverseProtoWriter writer, E value) {
        Intrinsics.m19859f(writer, "writer");
        writer.m14240j(new C5261s(this, value));
    }

    public final void encode(BufferedSink sink, E value) {
        Intrinsics.m19859f(sink, "sink");
        ReverseProtoWriter reverseProtoWriter = new ReverseProtoWriter();
        encode(reverseProtoWriter, value);
        reverseProtoWriter.m14244n(sink);
    }

    public void encodeWithTag(ReverseProtoWriter writer, int tag, E value) {
        Intrinsics.m19859f(writer, "writer");
        if (value != null) {
            if (getFieldEncoding() == FieldEncoding.LENGTH_DELIMITED) {
                int iM14233c = writer.m14233c();
                encode(writer, value);
                writer.m14245o(writer.m14233c() - iM14233c);
            } else {
                encode(writer, value);
            }
            writer.m14243m(tag, getFieldEncoding());
        }
    }

    public final byte[] encode(E value) {
        Buffer buffer = new Buffer();
        encode(buffer, value);
        return buffer.m15439v0();
    }

    public /* synthetic */ AbstractC5259q(FieldEncoding fieldEncoding, KClass kClass, String str, Syntax syntax, Object obj, String str2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(fieldEncoding, (KClass<?>) kClass, str, syntax, (i9 & 16) != 0 ? null : obj, (i9 & 32) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, Class<?> type) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m222e(type));
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        Intrinsics.m19859f(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, Class<?> type, String str) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m222e(type), str, Syntax.PROTO_2);
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        Intrinsics.m19859f(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, Class<?> type, String str, Syntax syntax) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m222e(type), str, syntax);
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(syntax, "syntax");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, Class<?> type, String str, Syntax syntax, E e9) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m222e(type), str, syntax, e9, (String) null);
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(syntax, "syntax");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, KClass<?> kClass) {
        this(fieldEncoding, kClass, (String) null, Syntax.PROTO_2);
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, KClass<?> kClass, String str) {
        this(fieldEncoding, kClass, str, Syntax.PROTO_2);
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, KClass<?> kClass, String str, Syntax syntax) {
        this(fieldEncoding, kClass, str, syntax, (Object) null);
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        Intrinsics.m19859f(syntax, "syntax");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, KClass<?> kClass, String str, Syntax syntax, E e9) {
        this(fieldEncoding, kClass, str, syntax, e9, (String) null);
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        Intrinsics.m19859f(syntax, "syntax");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC5259q(FieldEncoding fieldEncoding, Class<?> type, String str, Syntax syntax, E e9, String str2) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m222e(type), str, syntax, e9, str2);
        Intrinsics.m19859f(fieldEncoding, "fieldEncoding");
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(syntax, "syntax");
    }
}
