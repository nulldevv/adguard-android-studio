package com.squareup.wire;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.InputStream;
import java.io.OutputStream;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import p047E6.reflection;
import p139N8.Strings2;
import p259Z8.Buffer;
import p259Z8.BufferedSink;
import p259Z8.BufferedSource;
import p259Z8.ByteString;
import p259Z8.C2707g;
import p323e7.Unit;
import p477s7.JvmClassMapping;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.squareup.wire.q */
/* JADX INFO: compiled from: ProtoAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\b&\u0018\u0000 k*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002lmBG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eB\u001d\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f¢\u0006\u0004\b\r\u0010\u0010B'\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0011B/\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0012B9\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u0013B\u001f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u0014B)\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0015B1\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u0016B;\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u0017BC\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u000f\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u0018J\u0017\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u0000H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00028\u0000H&¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00028\u0000H&¢\u0006\u0004\b%\u0010&J\u001f\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020'2\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b%\u0010(J)\u0010)\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b)\u0010*J)\u0010)\u001a\u00020$2\u0006\u0010#\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b)\u0010+J\u001d\u0010%\u001a\u00020$2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b%\u0010.J\u0015\u0010%\u001a\u00020/2\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b%\u00100J\u0015\u00102\u001a\u0002012\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b2\u00103J\u001d\u0010%\u001a\u00020$2\u0006\u00105\u001a\u0002042\u0006\u0010\u0019\u001a\u00028\u0000¢\u0006\u0004\b%\u00106J\u0017\u00109\u001a\u00028\u00002\u0006\u00108\u001a\u000207H&¢\u0006\u0004\b9\u0010:J\u0015\u00109\u001a\u00028\u00002\u0006\u0010;\u001a\u00020/¢\u0006\u0004\b9\u0010<J\u0015\u00109\u001a\u00028\u00002\u0006\u0010;\u001a\u000201¢\u0006\u0004\b9\u0010=J\u0015\u00109\u001a\u00028\u00002\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b9\u0010@J#\u0010C\u001a\u00020$2\u0006\u00108\u001a\u0002072\f\u0010B\u001a\b\u0012\u0004\u0012\u00028\u00000A¢\u0006\u0004\bC\u0010DJ\u0015\u00109\u001a\u00028\u00002\u0006\u00105\u001a\u00020E¢\u0006\u0004\b9\u0010FJ\u0017\u0010G\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\bG\u0010HJ\u001b\u0010M\u001a\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010J\u001a\u00020IH\u0000¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N0\u0000¢\u0006\u0004\bO\u0010PJ\u0019\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N0\u0000¢\u0006\u0004\bQ\u0010PR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0004\u0010R\u001a\u0004\bS\u0010TR\u001d\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010U\u001a\u0004\bV\u0010WR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010\u000b\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u000b\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010X\u001a\u0004\ba\u0010ZR(\u0010b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N\u0018\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010PR(\u0010e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000N\u0018\u00010\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010c\u001a\u0004\bf\u0010PR\u0014\u0010j\u001a\u00020g8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006n"}, m34209d2 = {"Lcom/squareup/wire/q;", "E", "", "Lcom/squareup/wire/d;", "fieldEncoding", "Lkotlin/reflect/KClass;", "type", "", "typeUrl", "Lcom/squareup/wire/y;", "syntax", "identity", "sourceFile", "<init>", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V", "Ljava/lang/Class;", "(Lcom/squareup/wire/d;Ljava/lang/Class;)V", "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;)V", "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)V", "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;)V", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;)V", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V", "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V", "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V", "value", "redact", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "encodedSize", "(Ljava/lang/Object;)I", "tag", "encodedSizeWithTag", "(ILjava/lang/Object;)I", "Lcom/squareup/wire/u;", "writer", "Le7/E;", "encode", "(Lcom/squareup/wire/u;Ljava/lang/Object;)V", "Lcom/squareup/wire/w;", "(Lcom/squareup/wire/w;Ljava/lang/Object;)V", "encodeWithTag", "(Lcom/squareup/wire/u;ILjava/lang/Object;)V", "(Lcom/squareup/wire/w;ILjava/lang/Object;)V", "LZ8/c;", "sink", "(LZ8/c;Ljava/lang/Object;)V", "", "(Ljava/lang/Object;)[B", "LZ8/e;", "encodeByteString", "(Ljava/lang/Object;)LZ8/e;", "Ljava/io/OutputStream;", "stream", "(Ljava/io/OutputStream;Ljava/lang/Object;)V", "Lcom/squareup/wire/t;", "reader", "decode", "(Lcom/squareup/wire/t;)Ljava/lang/Object;", "bytes", "([B)Ljava/lang/Object;", "(LZ8/e;)Ljava/lang/Object;", "LZ8/d;", "source", "(LZ8/d;)Ljava/lang/Object;", "", "destination", "tryDecode", "(Lcom/squareup/wire/t;Ljava/util/List;)V", "Ljava/io/InputStream;", "(Ljava/io/InputStream;)Ljava/lang/Object;", "toString", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/squareup/wire/A$a;", "label", "withLabel$wire_runtime", "(Lcom/squareup/wire/A$a;)Lcom/squareup/wire/q;", "withLabel", "", "asPacked", "()Lcom/squareup/wire/q;", "asRepeated", "Lcom/squareup/wire/d;", "getFieldEncoding$wire_runtime", "()Lcom/squareup/wire/d;", "Lkotlin/reflect/KClass;", "getType", "()Lkotlin/reflect/KClass;", "Ljava/lang/String;", "getTypeUrl", "()Ljava/lang/String;", "Lcom/squareup/wire/y;", "getSyntax", "()Lcom/squareup/wire/y;", "Ljava/lang/Object;", "getIdentity", "()Ljava/lang/Object;", "getSourceFile", "packedAdapter", "Lcom/squareup/wire/q;", "getPackedAdapter$wire_runtime", "repeatedAdapter", "getRepeatedAdapter$wire_runtime", "", "isStruct$wire_runtime", "()Z", "isStruct", "Companion", "a", "b", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractC7871q<E> {
    public static final AbstractC7871q<Boolean> BOOL;
    public static final AbstractC7871q<Boolean> BOOL_VALUE;
    public static final AbstractC7871q<ByteString> BYTES;
    public static final AbstractC7871q<ByteString> BYTES_VALUE;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final AbstractC7871q<Double> DOUBLE;
    public static final AbstractC7871q<double[]> DOUBLE_ARRAY;
    public static final AbstractC7871q<Double> DOUBLE_VALUE;
    public static final AbstractC7871q<Duration> DURATION;
    public static final AbstractC7871q<Unit> EMPTY;
    public static final AbstractC7871q<Integer> FIXED32;
    public static final AbstractC7871q<int[]> FIXED32_ARRAY;
    public static final AbstractC7871q<Long> FIXED64;
    public static final AbstractC7871q<long[]> FIXED64_ARRAY;
    public static final AbstractC7871q<Float> FLOAT;
    public static final AbstractC7871q<float[]> FLOAT_ARRAY;
    public static final AbstractC7871q<Float> FLOAT_VALUE;
    public static final AbstractC7871q<Instant> INSTANT;
    public static final AbstractC7871q<Integer> INT32;
    public static final AbstractC7871q<int[]> INT32_ARRAY;
    public static final AbstractC7871q<Integer> INT32_VALUE;
    public static final AbstractC7871q<Long> INT64;
    public static final AbstractC7871q<long[]> INT64_ARRAY;
    public static final AbstractC7871q<Long> INT64_VALUE;
    public static final AbstractC7871q<Integer> SFIXED32;
    public static final AbstractC7871q<int[]> SFIXED32_ARRAY;
    public static final AbstractC7871q<Long> SFIXED64;
    public static final AbstractC7871q<long[]> SFIXED64_ARRAY;
    public static final AbstractC7871q<Integer> SINT32;
    public static final AbstractC7871q<int[]> SINT32_ARRAY;
    public static final AbstractC7871q<Long> SINT64;
    public static final AbstractC7871q<long[]> SINT64_ARRAY;
    public static final AbstractC7871q<String> STRING;
    public static final AbstractC7871q<String> STRING_VALUE;
    public static final AbstractC7871q<List<?>> STRUCT_LIST;
    public static final AbstractC7871q<Map<String, ?>> STRUCT_MAP;
    public static final AbstractC7871q STRUCT_NULL;
    public static final AbstractC7871q<Object> STRUCT_VALUE;
    public static final AbstractC7871q<Integer> UINT32;
    public static final AbstractC7871q<int[]> UINT32_ARRAY;
    public static final AbstractC7871q<Integer> UINT32_VALUE;
    public static final AbstractC7871q<Long> UINT64;
    public static final AbstractC7871q<long[]> UINT64_ARRAY;
    public static final AbstractC7871q<Long> UINT64_VALUE;
    private final FieldEncoding fieldEncoding;
    private final E identity;
    private final AbstractC7871q<List<E>> packedAdapter;
    private final AbstractC7871q<List<E>> repeatedAdapter;
    private final String sourceFile;
    private final Syntax syntax;
    private final KClass<?> type;
    private final String typeUrl;

    /* JADX INFO: renamed from: com.squareup.wire.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\u0006\"\u0004\b\u0001\u0010\u0004\"\u0004\b\u0002\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJO\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013JW\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J_\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJi\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0014\b\u0001\u0010\r*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\f\"\u0014\b\u0002\u0010\u000f*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"\"\b\b\u0001\u0010!*\u00020 2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0007¢\u0006\u0004\b#\u0010$J/\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0010\b\u0001\u0010\r*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f2\u0006\u0010%\u001a\u00028\u0001H\u0007¢\u0006\u0004\b&\u0010'J)\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006\"\u0004\b\u0001\u0010\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0010H\u0007¢\u0006\u0004\b(\u0010\u0013J\u001b\u0010*\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010)\u001a\u00020\u0014H\u0007¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010)\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007¢\u0006\u0004\b,\u0010-R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u00100R\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002050\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b8\u00100R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b9\u00100R\u001e\u0010<\u001a\f\u0012\b\u0012\u00060:j\u0002`;0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u00100R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b>\u00100R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b@\u00100R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bB\u00100R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u00100R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u00100R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bH\u00100R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bJ\u00100R\u001c\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bK\u00100R\u001e\u0010N\u001a\f\u0012\b\u0012\u00060Lj\u0002`M0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bN\u00100R\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u00100R\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bP\u00100R\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u00100R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u00100R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bS\u00100R\u001c\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bT\u00100R\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bU\u00100R\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u00100R\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bW\u00100R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bX\u00100R\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u00100R\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bZ\u00100R\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b[\u00100R\u001a\u0010\\\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\\\u00100R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00140\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b]\u00100R\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b^\u00100R \u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010_0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b`\u00100R&\u0010a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0002\b\u0003\u0018\u00010\t0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\ba\u00100R\u001c\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bc\u00100R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bd\u00100R\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\be\u00100R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020A0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bf\u00100R\u001c\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bg\u00100R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bh\u00100R\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020E0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bi\u00100R\u001c\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010C0\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bj\u00100¨\u0006k"}, m34209d2 = {"Lcom/squareup/wire/q$a;", "", "<init>", "()V", "K", "V", "Lcom/squareup/wire/q;", "keyAdapter", "valueAdapter", "", "f", "(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)Lcom/squareup/wire/q;", "Lcom/squareup/wire/m;", "M", "Lcom/squareup/wire/m$a;", "B", "Ljava/lang/Class;", "type", "g", "(Ljava/lang/Class;)Lcom/squareup/wire/q;", "", "typeUrl", "h", "(Ljava/lang/Class;Ljava/lang/String;)Lcom/squareup/wire/q;", "Lcom/squareup/wire/y;", "syntax", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)Lcom/squareup/wire/q;", "Ljava/lang/ClassLoader;", "classLoader", "j", "(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q;", "Lcom/squareup/wire/z;", "E", "Lcom/squareup/wire/c;", "e", "(Ljava/lang/Class;)Lcom/squareup/wire/c;", "message", "a", "(Lcom/squareup/wire/m;)Lcom/squareup/wire/q;", "b", "adapterString", "c", "(Ljava/lang/String;)Lcom/squareup/wire/q;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q;", "", "BOOL", "Lcom/squareup/wire/q;", "BOOL_VALUE", "LZ8/e;", "BYTES", "BYTES_VALUE", "", "DOUBLE", "", "DOUBLE_ARRAY", "DOUBLE_VALUE", "Ljava/time/Duration;", "Lcom/squareup/wire/Duration;", "DURATION", "Le7/E;", "EMPTY", "", "FIXED32", "", "FIXED32_ARRAY", "", "FIXED64", "", "FIXED64_ARRAY", "", "FLOAT", "", "FLOAT_ARRAY", "FLOAT_VALUE", "Ljava/time/Instant;", "Lcom/squareup/wire/Instant;", "INSTANT", "INT32", "INT32_ARRAY", "INT32_VALUE", "INT64", "INT64_ARRAY", "INT64_VALUE", "SFIXED32", "SFIXED32_ARRAY", "SFIXED64", "SFIXED64_ARRAY", "SINT32", "SINT32_ARRAY", "SINT64", "SINT64_ARRAY", "STRING", "STRING_VALUE", "", "STRUCT_LIST", "STRUCT_MAP", "", "STRUCT_NULL", "STRUCT_VALUE", "UINT32", "UINT32_ARRAY", "UINT32_VALUE", "UINT64", "UINT64_ARRAY", "UINT64_VALUE", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.squareup.wire.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProtoAdapter.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/squareup/wire/q$a$a;", "Lcom/squareup/wire/q;", "", "<init>", "()V", "value", "e", "(Ljava/lang/Void;)Ljava/lang/Void;", DateTokenConverter.CONVERTER_KEY, "Lcom/squareup/wire/u;", "writer", "b", "(Lcom/squareup/wire/u;Ljava/lang/Void;)Ljava/lang/Void;", "Lcom/squareup/wire/w;", "c", "(Lcom/squareup/wire/w;Ljava/lang/Void;)Ljava/lang/Void;", "Lcom/squareup/wire/t;", "reader", "a", "(Lcom/squareup/wire/t;)Ljava/lang/Void;", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11556a extends AbstractC7871q {
            public C11556a() {
                super(FieldEncoding.LENGTH_DELIMITED, (KClass<?>) Reflection.m34216b(Void.class));
            }

            @Override // com.squareup.wire.AbstractC7871q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void decode(ProtoReader reader) {
                Intrinsics3.m34267g(reader, "reader");
                throw new IllegalStateException("Operation not supported.");
            }

            @Override // com.squareup.wire.AbstractC7871q
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void encode(ProtoWriter writer, Void value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                throw new IllegalStateException("Operation not supported.");
            }

            @Override // com.squareup.wire.AbstractC7871q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Void encode(ReverseProtoWriter writer, Void value) {
                Intrinsics3.m34267g(writer, "writer");
                Intrinsics3.m34267g(value, "value");
                throw new IllegalStateException("Operation not supported.");
            }

            /* JADX INFO: renamed from: d */
            public Void m26145d(Void value) {
                Intrinsics3.m34267g(value, "value");
                throw new IllegalStateException("Operation not supported.");
            }

            @Override // com.squareup.wire.AbstractC7871q
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Void redact(Void value) {
                Intrinsics3.m34267g(value, "value");
                throw new IllegalStateException("Operation not supported.");
            }

            @Override // com.squareup.wire.AbstractC7871q
            public /* bridge */ /* synthetic */ int encodedSize(Object obj) {
                return ((Number) m26145d((Void) obj)).intValue();
            }
        }

        public Companion() {
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: a */
        public final <M extends Message2<?, ?>> AbstractC7871q<M> m26132a(M message) {
            Intrinsics3.m34267g(message, "message");
            return m26133b(message.getClass());
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: b */
        public final <M> AbstractC7871q<M> m26133b(Class<M> type) {
            Intrinsics3.m34267g(type, "type");
            try {
                Object obj = type.getField("ADAPTER").get(null);
                Intrinsics3.m34265e(obj, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<M of com.squareup.wire.ProtoAdapter.Companion.get>");
                return (AbstractC7871q) obj;
            } catch (IllegalAccessException e10) {
                throw new IllegalArgumentException("failed to access " + type.getName() + "#ADAPTER", e10);
            } catch (NoSuchFieldException e11) {
                throw new IllegalArgumentException("failed to access " + type.getName() + "#ADAPTER", e11);
            }
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: c */
        public final AbstractC7871q<?> m26134c(String adapterString) {
            Intrinsics3.m34267g(adapterString, "adapterString");
            return m26135d(adapterString, AbstractC7871q.class.getClassLoader());
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final AbstractC7871q<?> m26135d(String adapterString, ClassLoader classLoader) {
            Intrinsics3.m34267g(adapterString, "adapterString");
            try {
                int iM9042b0 = Strings2.m9042b0(adapterString, '#', 0, false, 6, null);
                String strSubstring = adapterString.substring(0, iM9042b0);
                Intrinsics3.m34266f(strSubstring, "substring(...)");
                String strSubstring2 = adapterString.substring(iM9042b0 + 1);
                Intrinsics3.m34266f(strSubstring2, "substring(...)");
                Object obj = Class.forName(strSubstring, true, classLoader).getField(strSubstring2).get(null);
                Intrinsics3.m34265e(obj, "null cannot be cast to non-null type com.squareup.wire.ProtoAdapter<kotlin.Any>");
                return (AbstractC7871q) obj;
            } catch (ClassNotFoundException e10) {
                throw new IllegalArgumentException("failed to access " + adapterString, e10);
            } catch (IllegalAccessException e11) {
                throw new IllegalArgumentException("failed to access " + adapterString, e11);
            } catch (NoSuchFieldException e12) {
                throw new IllegalArgumentException("failed to access " + adapterString, e12);
            }
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: e */
        public final <E extends WireEnum> EnumAdapter<E> m26136e(Class<E> type) {
            Intrinsics3.m34267g(type, "type");
            return new RuntimeEnumAdapter(type);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: f */
        public final <K, V> AbstractC7871q<Map<K, V>> m26137f(AbstractC7871q<K> keyAdapter, AbstractC7871q<V> valueAdapter) {
            Intrinsics3.m34267g(keyAdapter, "keyAdapter");
            Intrinsics3.m34267g(valueAdapter, "valueAdapter");
            return new C7866l(keyAdapter, valueAdapter);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: g */
        public final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC7871q<M> m26138g(Class<M> type) {
            Intrinsics3.m34267g(type, "type");
            return reflection.m2983b(type, null, Syntax.PROTO_2, null, false, 24, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: h */
        public final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC7871q<M> m26139h(Class<M> type, String typeUrl) {
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(typeUrl, "typeUrl");
            return reflection.m2983b(type, typeUrl, Syntax.PROTO_2, null, false, 24, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: i */
        public final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC7871q<M> m26140i(Class<M> type, String typeUrl, Syntax syntax) {
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(typeUrl, "typeUrl");
            Intrinsics3.m34267g(syntax, "syntax");
            return reflection.m2983b(type, typeUrl, syntax, null, false, 24, null);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: j */
        public final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC7871q<M> m26141j(Class<M> type, String typeUrl, Syntax syntax, ClassLoader classLoader) {
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(typeUrl, "typeUrl");
            Intrinsics3.m34267g(syntax, "syntax");
            return reflection.m2983b(type, typeUrl, syntax, classLoader, false, 16, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.q$b */
    /* JADX INFO: compiled from: ProtoAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/squareup/wire/q$b;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "", "value", "Lkotlin/reflect/KClass;", "type", "<init>", "(ILkotlin/reflect/KClass;)V", "e", "I", "wire-runtime"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends IllegalArgumentException {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int value;

        public b(int i10, KClass<?> kClass) {
            Class clsM37983b;
            StringBuilder sb = new StringBuilder();
            sb.append("Unknown enum tag ");
            sb.append(i10);
            sb.append(" for ");
            sb.append((kClass == null || (clsM37983b = JvmClassMapping.m37983b(kClass)) == null) ? null : clsM37983b.getName());
            super(sb.toString());
            this.value = i10;
        }
    }

    static {
        AbstractC7871q<Duration> c11556a;
        AbstractC7871q<Instant> c11556a2;
        AbstractC7871q<Boolean> abstractC7871qM26147a = C7872r.m26147a();
        BOOL = abstractC7871qM26147a;
        AbstractC7871q<Integer> abstractC7871qM26156j = C7872r.m26156j();
        INT32 = abstractC7871qM26156j;
        INT32_ARRAY = new C7861g(abstractC7871qM26156j);
        AbstractC7871q<Integer> abstractC7871qM26167u = C7872r.m26167u();
        UINT32 = abstractC7871qM26167u;
        UINT32_ARRAY = new C7861g(abstractC7871qM26167u);
        AbstractC7871q<Integer> abstractC7871qM26160n = C7872r.m26160n();
        SINT32 = abstractC7871qM26160n;
        SINT32_ARRAY = new C7861g(abstractC7871qM26160n);
        AbstractC7871q<Integer> abstractC7871qM26152f = C7872r.m26152f();
        FIXED32 = abstractC7871qM26152f;
        FIXED32_ARRAY = new C7861g(abstractC7871qM26152f);
        AbstractC7871q<Integer> abstractC7871qM26158l = C7872r.m26158l();
        SFIXED32 = abstractC7871qM26158l;
        SFIXED32_ARRAY = new C7861g(abstractC7871qM26158l);
        AbstractC7871q<Long> abstractC7871qM26157k = C7872r.m26157k();
        INT64 = abstractC7871qM26157k;
        INT64_ARRAY = new C7864j(abstractC7871qM26157k);
        AbstractC7871q<Long> abstractC7871qM26168v = C7872r.m26168v();
        UINT64 = abstractC7871qM26168v;
        UINT64_ARRAY = new C7864j(abstractC7871qM26168v);
        AbstractC7871q<Long> abstractC7871qM26161o = C7872r.m26161o();
        SINT64 = abstractC7871qM26161o;
        SINT64_ARRAY = new C7864j(abstractC7871qM26161o);
        AbstractC7871q<Long> abstractC7871qM26153g = C7872r.m26153g();
        FIXED64 = abstractC7871qM26153g;
        FIXED64_ARRAY = new C7864j(abstractC7871qM26153g);
        AbstractC7871q<Long> abstractC7871qM26159m = C7872r.m26159m();
        SFIXED64 = abstractC7871qM26159m;
        SFIXED64_ARRAY = new C7864j(abstractC7871qM26159m);
        C7860f c7860fM26154h = C7872r.m26154h();
        FLOAT = c7860fM26154h;
        FLOAT_ARRAY = new C7859e(c7860fM26154h);
        C7856b c7856bM26149c = C7872r.m26149c();
        DOUBLE = c7856bM26149c;
        DOUBLE_ARRAY = new C7855a(c7856bM26149c);
        AbstractC7871q<ByteString> abstractC7871qM26148b = C7872r.m26148b();
        BYTES = abstractC7871qM26148b;
        AbstractC7871q<String> abstractC7871qM26162p = C7872r.m26162p();
        STRING = abstractC7871qM26162p;
        EMPTY = C7872r.m26151e();
        STRUCT_MAP = C7872r.m26164r();
        STRUCT_LIST = C7872r.m26163q();
        STRUCT_NULL = C7872r.m26165s();
        STRUCT_VALUE = C7872r.m26166t();
        DOUBLE_VALUE = C7872r.m26169w(c7856bM26149c, "type.googleapis.com/google.protobuf.DoubleValue");
        FLOAT_VALUE = C7872r.m26169w(c7860fM26154h, "type.googleapis.com/google.protobuf.FloatValue");
        INT64_VALUE = C7872r.m26169w(abstractC7871qM26157k, "type.googleapis.com/google.protobuf.Int64Value");
        UINT64_VALUE = C7872r.m26169w(abstractC7871qM26168v, "type.googleapis.com/google.protobuf.UInt64Value");
        INT32_VALUE = C7872r.m26169w(abstractC7871qM26156j, "type.googleapis.com/google.protobuf.Int32Value");
        UINT32_VALUE = C7872r.m26169w(abstractC7871qM26167u, "type.googleapis.com/google.protobuf.UInt32Value");
        BOOL_VALUE = C7872r.m26169w(abstractC7871qM26147a, "type.googleapis.com/google.protobuf.BoolValue");
        STRING_VALUE = C7872r.m26169w(abstractC7871qM26162p, "type.googleapis.com/google.protobuf.StringValue");
        BYTES_VALUE = C7872r.m26169w(abstractC7871qM26148b, "type.googleapis.com/google.protobuf.BytesValue");
        try {
            c11556a = C7872r.m26150d();
        } catch (NoClassDefFoundError unused) {
            c11556a = new Companion.C11556a();
        }
        DURATION = c11556a;
        try {
            c11556a2 = C7872r.m26155i();
        } catch (NoClassDefFoundError unused2) {
            c11556a2 = new Companion.C11556a();
        }
        INSTANT = c11556a2;
    }

    public AbstractC7871q(FieldEncoding fieldEncoding, KClass<?> kClass, String str, Syntax syntax, E e10, String str2) {
        C7870p c7870p;
        FieldEncoding fieldEncoding2;
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        Intrinsics3.m34267g(syntax, "syntax");
        this.fieldEncoding = fieldEncoding;
        this.type = kClass;
        this.typeUrl = str;
        this.syntax = syntax;
        this.identity = e10;
        this.sourceFile = str2;
        boolean z9 = this instanceof C7870p;
        C7876v c7876v = null;
        if (z9 || (this instanceof C7876v) || fieldEncoding == (fieldEncoding2 = FieldEncoding.LENGTH_DELIMITED)) {
            c7870p = null;
        } else {
            if (getFieldEncoding() == fieldEncoding2) {
                throw new IllegalArgumentException("Unable to pack a length-delimited type.".toString());
            }
            c7870p = new C7870p(this);
        }
        this.packedAdapter = c7870p;
        if (!(this instanceof C7876v) && !z9) {
            c7876v = new C7876v(this);
        }
        this.repeatedAdapter = c7876v;
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<?, ?>> AbstractC7871q<M> get(M m10) {
        return INSTANCE.m26132a(m10);
    }

    @JvmPlatformAnnotations
    public static final <E extends WireEnum> EnumAdapter<E> newEnumAdapter(Class<E> cls) {
        return INSTANCE.m26136e(cls);
    }

    @JvmPlatformAnnotations
    public static final <K, V> AbstractC7871q<Map<K, V>> newMapAdapter(AbstractC7871q<K> abstractC7871q, AbstractC7871q<V> abstractC7871q2) {
        return INSTANCE.m26137f(abstractC7871q, abstractC7871q2);
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC7871q<M> newMessageAdapter(Class<M> cls) {
        return INSTANCE.m26138g(cls);
    }

    public final AbstractC7871q<List<E>> asPacked() {
        if (this.fieldEncoding == FieldEncoding.LENGTH_DELIMITED) {
            throw new IllegalArgumentException("Unable to pack a length-delimited type.".toString());
        }
        AbstractC7871q<List<E>> abstractC7871q = this.packedAdapter;
        if (abstractC7871q != null) {
            return abstractC7871q;
        }
        throw new UnsupportedOperationException("Can't create a packed adapter from a packed or repeated adapter.");
    }

    public final AbstractC7871q<List<E>> asRepeated() {
        AbstractC7871q<List<E>> abstractC7871q = this.repeatedAdapter;
        if (abstractC7871q != null) {
            return abstractC7871q;
        }
        throw new UnsupportedOperationException("Can't create a repeated adapter from a repeated or packed adapter.");
    }

    public abstract E decode(ProtoReader reader);

    public final E decode(InputStream stream) {
        Intrinsics3.m34267g(stream, "stream");
        return decode(C2707g.m14185b(C2707g.m14188e(stream)));
    }

    public abstract void encode(ProtoWriter writer, E value);

    public final void encode(OutputStream stream, E value) {
        Intrinsics3.m34267g(stream, "stream");
        BufferedSink bufferedSinkM14184a = C2707g.m14184a(C2707g.m14187d(stream));
        encode(bufferedSinkM14184a, value);
        bufferedSinkM14184a.mo14159w();
    }

    public final ByteString encodeByteString(E value) {
        Buffer buffer = new Buffer();
        encode(buffer, value);
        return buffer.m14115I0();
    }

    public void encodeWithTag(ProtoWriter writer, int tag, E value) {
        Intrinsics3.m34267g(writer, "writer");
        if (value != null) {
            writer.m26286f(tag, getFieldEncoding());
            if (getFieldEncoding() == FieldEncoding.LENGTH_DELIMITED) {
                writer.m26287g(encodedSize(value));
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
            iEncodedSize += ProtoWriter.INSTANCE.m26296h(iEncodedSize);
        }
        return ProtoWriter.INSTANCE.m26295g(tag) + iEncodedSize;
    }

    /* JADX INFO: renamed from: getFieldEncoding$wire_runtime, reason: from getter */
    public final FieldEncoding getFieldEncoding() {
        return this.fieldEncoding;
    }

    public final E getIdentity() {
        return this.identity;
    }

    public final AbstractC7871q<List<E>> getPackedAdapter$wire_runtime() {
        return this.packedAdapter;
    }

    public final AbstractC7871q<List<E>> getRepeatedAdapter$wire_runtime() {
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
        return Intrinsics3.m34262b(this, STRUCT_MAP) || Intrinsics3.m34262b(this, STRUCT_LIST) || Intrinsics3.m34262b(this, STRUCT_VALUE) || Intrinsics3.m34262b(this, STRUCT_NULL);
    }

    public abstract E redact(E value);

    public String toString(E value) {
        return String.valueOf(value);
    }

    public final void tryDecode(ProtoReader reader, List<E> destination) {
        Intrinsics3.m34267g(reader, "reader");
        Intrinsics3.m34267g(destination, "destination");
        if (reader.m26264d()) {
            destination.add(decode(reader));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC7871q<?> withLabel$wire_runtime(WireField.a label) {
        Intrinsics3.m34267g(label, "label");
        if (label.isRepeated()) {
            return label.isPacked() ? asPacked() : asRepeated();
        }
        return this;
    }

    @JvmPlatformAnnotations
    public static final <M> AbstractC7871q<M> get(Class<M> cls) {
        return INSTANCE.m26133b(cls);
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC7871q<M> newMessageAdapter(Class<M> cls, String str) {
        return INSTANCE.m26139h(cls, str);
    }

    public final E decode(byte[] bytes) {
        Intrinsics3.m34267g(bytes, "bytes");
        return decode(new Buffer().m14133a1(bytes));
    }

    @JvmPlatformAnnotations
    public static final AbstractC7871q<?> get(String str) {
        return INSTANCE.m26134c(str);
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC7871q<M> newMessageAdapter(Class<M> cls, String str, Syntax syntax) {
        return INSTANCE.m26140i(cls, str, syntax);
    }

    public final E decode(ByteString bytes) {
        Intrinsics3.m34267g(bytes, "bytes");
        return decode(new Buffer().mo14118K0(bytes));
    }

    @JvmPlatformAnnotations
    public static final AbstractC7871q<?> get(String str, ClassLoader classLoader) {
        return INSTANCE.m26135d(str, classLoader);
    }

    @JvmPlatformAnnotations
    public static final <M extends Message2<M, B>, B extends Message2.a<M, B>> AbstractC7871q<M> newMessageAdapter(Class<M> cls, String str, Syntax syntax, ClassLoader classLoader) {
        return INSTANCE.m26141j(cls, str, syntax, classLoader);
    }

    public final E decode(BufferedSource source) {
        Intrinsics3.m34267g(source, "source");
        return decode(new ProtoReader(source));
    }

    public void encode(ReverseProtoWriter writer, E value) {
        Intrinsics3.m34267g(writer, "writer");
        writer.m26315j(new C7873s(this, value));
    }

    public final void encode(BufferedSink sink, E value) {
        Intrinsics3.m34267g(sink, "sink");
        ReverseProtoWriter reverseProtoWriter = new ReverseProtoWriter();
        encode(reverseProtoWriter, value);
        reverseProtoWriter.m26319n(sink);
    }

    public void encodeWithTag(ReverseProtoWriter writer, int tag, E value) {
        Intrinsics3.m34267g(writer, "writer");
        if (value != null) {
            if (getFieldEncoding() == FieldEncoding.LENGTH_DELIMITED) {
                int iM26308c = writer.m26308c();
                encode(writer, value);
                writer.m26320o(writer.m26308c() - iM26308c);
            } else {
                encode(writer, value);
            }
            writer.m26318m(tag, getFieldEncoding());
        }
    }

    public final byte[] encode(E value) {
        Buffer buffer = new Buffer();
        encode(buffer, value);
        return buffer.m14160x0();
    }

    public /* synthetic */ AbstractC7871q(FieldEncoding fieldEncoding, KClass kClass, String str, Syntax syntax, Object obj, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fieldEncoding, (KClass<?>) kClass, str, syntax, (i10 & 16) != 0 ? null : obj, (i10 & 32) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, Class<?> type) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m37986e(type));
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        Intrinsics3.m34267g(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, Class<?> type, String str) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m37986e(type), str, Syntax.PROTO_2);
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        Intrinsics3.m34267g(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, Class<?> type, String str, Syntax syntax) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m37986e(type), str, syntax);
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(syntax, "syntax");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, Class<?> type, String str, Syntax syntax, E e10) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m37986e(type), str, syntax, e10, (String) null);
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(syntax, "syntax");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, KClass<?> kClass) {
        this(fieldEncoding, kClass, (String) null, Syntax.PROTO_2);
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, KClass<?> kClass, String str) {
        this(fieldEncoding, kClass, str, Syntax.PROTO_2);
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, KClass<?> kClass, String str, Syntax syntax) {
        this(fieldEncoding, kClass, str, syntax, (Object) null);
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        Intrinsics3.m34267g(syntax, "syntax");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, KClass<?> kClass, String str, Syntax syntax, E e10) {
        this(fieldEncoding, kClass, str, syntax, e10, (String) null);
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        Intrinsics3.m34267g(syntax, "syntax");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC7871q(FieldEncoding fieldEncoding, Class<?> type, String str, Syntax syntax, E e10, String str2) {
        this(fieldEncoding, (KClass<?>) JvmClassMapping.m37986e(type), str, syntax, e10, str2);
        Intrinsics3.m34267g(fieldEncoding, "fieldEncoding");
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(syntax, "syntax");
    }
}
