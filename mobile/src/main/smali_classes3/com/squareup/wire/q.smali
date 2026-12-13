.class public abstract Lcom/squareup/wire/q;
.super Ljava/lang/Object;
.source "ProtoAdapter.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/squareup/wire/q$a;,
        Lcom/squareup/wire/q$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010!\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0018\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008&\u0018\u0000 k*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0002lmBG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eB\u001d\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u000f\u00a2\u0006\u0004\u0008\r\u0010\u0010B\'\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u000f\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\r\u0010\u0011B/\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u000f\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\r\u0010\u0012B9\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u000f\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\u0008\r\u0010\u0013B\u001f\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\r\u0010\u0014B)\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\r\u0010\u0015B1\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\r\u0010\u0016B;\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\u0008\r\u0010\u0017BC\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\u0008\u00030\u000f\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00018\u0000\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\r\u0010\u0018J\u0017\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00028\u0000H&\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00028\u0000H&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0008\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00028\u0000H&\u00a2\u0006\u0004\u0008%\u0010&J\u001f\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\'2\u0006\u0010\u0019\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008%\u0010(J)\u0010)\u001a\u00020$2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001c2\u0008\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\u0008)\u0010*J)\u0010)\u001a\u00020$2\u0006\u0010#\u001a\u00020\'2\u0006\u0010\u001f\u001a\u00020\u001c2\u0008\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0016\u00a2\u0006\u0004\u0008)\u0010+J\u001d\u0010%\u001a\u00020$2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0019\u001a\u00028\u0000\u00a2\u0006\u0004\u0008%\u0010.J\u0015\u0010%\u001a\u00020/2\u0006\u0010\u0019\u001a\u00028\u0000\u00a2\u0006\u0004\u0008%\u00100J\u0015\u00102\u001a\u0002012\u0006\u0010\u0019\u001a\u00028\u0000\u00a2\u0006\u0004\u00082\u00103J\u001d\u0010%\u001a\u00020$2\u0006\u00105\u001a\u0002042\u0006\u0010\u0019\u001a\u00028\u0000\u00a2\u0006\u0004\u0008%\u00106J\u0017\u00109\u001a\u00028\u00002\u0006\u00108\u001a\u000207H&\u00a2\u0006\u0004\u00089\u0010:J\u0015\u00109\u001a\u00028\u00002\u0006\u0010;\u001a\u00020/\u00a2\u0006\u0004\u00089\u0010<J\u0015\u00109\u001a\u00028\u00002\u0006\u0010;\u001a\u000201\u00a2\u0006\u0004\u00089\u0010=J\u0015\u00109\u001a\u00028\u00002\u0006\u0010?\u001a\u00020>\u00a2\u0006\u0004\u00089\u0010@J#\u0010C\u001a\u00020$2\u0006\u00108\u001a\u0002072\u000c\u0010B\u001a\u0008\u0012\u0004\u0012\u00028\u00000A\u00a2\u0006\u0004\u0008C\u0010DJ\u0015\u00109\u001a\u00028\u00002\u0006\u00105\u001a\u00020E\u00a2\u0006\u0004\u00089\u0010FJ\u0017\u0010G\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008G\u0010HJ\u001b\u0010M\u001a\u0006\u0012\u0002\u0008\u00030\u00002\u0006\u0010J\u001a\u00020IH\u0000\u00a2\u0006\u0004\u0008K\u0010LJ\u0019\u0010O\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000N0\u0000\u00a2\u0006\u0004\u0008O\u0010PJ\u0019\u0010Q\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000N0\u0000\u00a2\u0006\u0004\u0008Q\u0010PR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010R\u001a\u0004\u0008S\u0010TR\u001d\u0010\u0006\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010U\u001a\u0004\u0008V\u0010WR\u0019\u0010\u0008\u001a\u0004\u0018\u00010\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010X\u001a\u0004\u0008Y\u0010ZR\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010[\u001a\u0004\u0008\\\u0010]R\u0019\u0010\u000b\u001a\u0004\u0018\u00018\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010^\u001a\u0004\u0008_\u0010`R\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010X\u001a\u0004\u0008a\u0010ZR(\u0010b\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000N\u0018\u00010\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008b\u0010c\u001a\u0004\u0008d\u0010PR(\u0010e\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000N\u0018\u00010\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008e\u0010c\u001a\u0004\u0008f\u0010PR\u0014\u0010j\u001a\u00020g8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008h\u0010i\u00a8\u0006n"
    }
    d2 = {
        "Lcom/squareup/wire/q;",
        "E",
        "",
        "Lcom/squareup/wire/d;",
        "fieldEncoding",
        "Lkotlin/reflect/KClass;",
        "type",
        "",
        "typeUrl",
        "Lcom/squareup/wire/y;",
        "syntax",
        "identity",
        "sourceFile",
        "<init>",
        "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V",
        "Ljava/lang/Class;",
        "(Lcom/squareup/wire/d;Ljava/lang/Class;)V",
        "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;)V",
        "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)V",
        "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V",
        "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;)V",
        "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;)V",
        "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V",
        "(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V",
        "(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V",
        "value",
        "redact",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "",
        "encodedSize",
        "(Ljava/lang/Object;)I",
        "tag",
        "encodedSizeWithTag",
        "(ILjava/lang/Object;)I",
        "Lcom/squareup/wire/u;",
        "writer",
        "Le7/E;",
        "encode",
        "(Lcom/squareup/wire/u;Ljava/lang/Object;)V",
        "Lcom/squareup/wire/w;",
        "(Lcom/squareup/wire/w;Ljava/lang/Object;)V",
        "encodeWithTag",
        "(Lcom/squareup/wire/u;ILjava/lang/Object;)V",
        "(Lcom/squareup/wire/w;ILjava/lang/Object;)V",
        "LZ8/c;",
        "sink",
        "(LZ8/c;Ljava/lang/Object;)V",
        "",
        "(Ljava/lang/Object;)[B",
        "LZ8/e;",
        "encodeByteString",
        "(Ljava/lang/Object;)LZ8/e;",
        "Ljava/io/OutputStream;",
        "stream",
        "(Ljava/io/OutputStream;Ljava/lang/Object;)V",
        "Lcom/squareup/wire/t;",
        "reader",
        "decode",
        "(Lcom/squareup/wire/t;)Ljava/lang/Object;",
        "bytes",
        "([B)Ljava/lang/Object;",
        "(LZ8/e;)Ljava/lang/Object;",
        "LZ8/d;",
        "source",
        "(LZ8/d;)Ljava/lang/Object;",
        "",
        "destination",
        "tryDecode",
        "(Lcom/squareup/wire/t;Ljava/util/List;)V",
        "Ljava/io/InputStream;",
        "(Ljava/io/InputStream;)Ljava/lang/Object;",
        "toString",
        "(Ljava/lang/Object;)Ljava/lang/String;",
        "Lcom/squareup/wire/A$a;",
        "label",
        "withLabel$wire_runtime",
        "(Lcom/squareup/wire/A$a;)Lcom/squareup/wire/q;",
        "withLabel",
        "",
        "asPacked",
        "()Lcom/squareup/wire/q;",
        "asRepeated",
        "Lcom/squareup/wire/d;",
        "getFieldEncoding$wire_runtime",
        "()Lcom/squareup/wire/d;",
        "Lkotlin/reflect/KClass;",
        "getType",
        "()Lkotlin/reflect/KClass;",
        "Ljava/lang/String;",
        "getTypeUrl",
        "()Ljava/lang/String;",
        "Lcom/squareup/wire/y;",
        "getSyntax",
        "()Lcom/squareup/wire/y;",
        "Ljava/lang/Object;",
        "getIdentity",
        "()Ljava/lang/Object;",
        "getSourceFile",
        "packedAdapter",
        "Lcom/squareup/wire/q;",
        "getPackedAdapter$wire_runtime",
        "repeatedAdapter",
        "getRepeatedAdapter$wire_runtime",
        "",
        "isStruct$wire_runtime",
        "()Z",
        "isStruct",
        "Companion",
        "a",
        "b",
        "wire-runtime"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final BOOL:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final BOOL_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final BYTES:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "LZ8/e;",
            ">;"
        }
    .end annotation
.end field

.field public static final BYTES_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "LZ8/e;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/squareup/wire/q$a;

.field public static final DOUBLE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field public static final DOUBLE_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[D>;"
        }
    .end annotation
.end field

.field public static final DOUBLE_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field public static final DURATION:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/time/Duration;",
            ">;"
        }
    .end annotation
.end field

.field public static final EMPTY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public static final FIXED32:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final FIXED32_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[I>;"
        }
    .end annotation
.end field

.field public static final FIXED64:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final FIXED64_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[J>;"
        }
    .end annotation
.end field

.field public static final FLOAT:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final FLOAT_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[F>;"
        }
    .end annotation
.end field

.field public static final FLOAT_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public static final INSTANT:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/time/Instant;",
            ">;"
        }
    .end annotation
.end field

.field public static final INT32:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final INT32_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[I>;"
        }
    .end annotation
.end field

.field public static final INT32_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final INT64:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final INT64_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[J>;"
        }
    .end annotation
.end field

.field public static final INT64_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final SFIXED32:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final SFIXED32_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[I>;"
        }
    .end annotation
.end field

.field public static final SFIXED64:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final SFIXED64_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[J>;"
        }
    .end annotation
.end field

.field public static final SINT32:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final SINT32_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[I>;"
        }
    .end annotation
.end field

.field public static final SINT64:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final SINT64_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[J>;"
        }
    .end annotation
.end field

.field public static final STRING:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final STRING_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final STRUCT_LIST:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/util/List<",
            "*>;>;"
        }
    .end annotation
.end field

.field public static final STRUCT_MAP:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;>;"
        }
    .end annotation
.end field

.field public static final STRUCT_NULL:Lcom/squareup/wire/q;

.field public static final STRUCT_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final UINT32:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final UINT32_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[I>;"
        }
    .end annotation
.end field

.field public static final UINT32_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final UINT64:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final UINT64_ARRAY:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "[J>;"
        }
    .end annotation
.end field

.field public static final UINT64_VALUE:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final fieldEncoding:Lcom/squareup/wire/d;

.field private final identity:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field private final packedAdapter:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/util/List<",
            "TE;>;>;"
        }
    .end annotation
.end field

.field private final repeatedAdapter:Lcom/squareup/wire/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/squareup/wire/q<",
            "Ljava/util/List<",
            "TE;>;>;"
        }
    .end annotation
.end field

.field private final sourceFile:Ljava/lang/String;

.field private final syntax:Lcom/squareup/wire/y;

.field private final type:Lkotlin/reflect/KClass;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/reflect/KClass<",
            "*>;"
        }
    .end annotation
.end field

.field private final typeUrl:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    new-instance v0, Lcom/squareup/wire/q$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/squareup/wire/q$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    .line 8
    .line 9
    invoke-static {}, Lcom/squareup/wire/r;->a()Lcom/squareup/wire/q;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lcom/squareup/wire/q;->BOOL:Lcom/squareup/wire/q;

    .line 14
    .line 15
    invoke-static {}, Lcom/squareup/wire/r;->j()Lcom/squareup/wire/q;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sput-object v1, Lcom/squareup/wire/q;->INT32:Lcom/squareup/wire/q;

    .line 20
    .line 21
    new-instance v2, Lcom/squareup/wire/g;

    .line 22
    .line 23
    invoke-direct {v2, v1}, Lcom/squareup/wire/g;-><init>(Lcom/squareup/wire/q;)V

    .line 24
    .line 25
    .line 26
    sput-object v2, Lcom/squareup/wire/q;->INT32_ARRAY:Lcom/squareup/wire/q;

    .line 27
    .line 28
    invoke-static {}, Lcom/squareup/wire/r;->u()Lcom/squareup/wire/q;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    sput-object v2, Lcom/squareup/wire/q;->UINT32:Lcom/squareup/wire/q;

    .line 33
    .line 34
    new-instance v3, Lcom/squareup/wire/g;

    .line 35
    .line 36
    invoke-direct {v3, v2}, Lcom/squareup/wire/g;-><init>(Lcom/squareup/wire/q;)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Lcom/squareup/wire/q;->UINT32_ARRAY:Lcom/squareup/wire/q;

    .line 40
    .line 41
    invoke-static {}, Lcom/squareup/wire/r;->n()Lcom/squareup/wire/q;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    sput-object v3, Lcom/squareup/wire/q;->SINT32:Lcom/squareup/wire/q;

    .line 46
    .line 47
    new-instance v4, Lcom/squareup/wire/g;

    .line 48
    .line 49
    invoke-direct {v4, v3}, Lcom/squareup/wire/g;-><init>(Lcom/squareup/wire/q;)V

    .line 50
    .line 51
    .line 52
    sput-object v4, Lcom/squareup/wire/q;->SINT32_ARRAY:Lcom/squareup/wire/q;

    .line 53
    .line 54
    invoke-static {}, Lcom/squareup/wire/r;->f()Lcom/squareup/wire/q;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    sput-object v3, Lcom/squareup/wire/q;->FIXED32:Lcom/squareup/wire/q;

    .line 59
    .line 60
    new-instance v4, Lcom/squareup/wire/g;

    .line 61
    .line 62
    invoke-direct {v4, v3}, Lcom/squareup/wire/g;-><init>(Lcom/squareup/wire/q;)V

    .line 63
    .line 64
    .line 65
    sput-object v4, Lcom/squareup/wire/q;->FIXED32_ARRAY:Lcom/squareup/wire/q;

    .line 66
    .line 67
    invoke-static {}, Lcom/squareup/wire/r;->l()Lcom/squareup/wire/q;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    sput-object v3, Lcom/squareup/wire/q;->SFIXED32:Lcom/squareup/wire/q;

    .line 72
    .line 73
    new-instance v4, Lcom/squareup/wire/g;

    .line 74
    .line 75
    invoke-direct {v4, v3}, Lcom/squareup/wire/g;-><init>(Lcom/squareup/wire/q;)V

    .line 76
    .line 77
    .line 78
    sput-object v4, Lcom/squareup/wire/q;->SFIXED32_ARRAY:Lcom/squareup/wire/q;

    .line 79
    .line 80
    invoke-static {}, Lcom/squareup/wire/r;->k()Lcom/squareup/wire/q;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    sput-object v3, Lcom/squareup/wire/q;->INT64:Lcom/squareup/wire/q;

    .line 85
    .line 86
    new-instance v4, Lcom/squareup/wire/j;

    .line 87
    .line 88
    invoke-direct {v4, v3}, Lcom/squareup/wire/j;-><init>(Lcom/squareup/wire/q;)V

    .line 89
    .line 90
    .line 91
    sput-object v4, Lcom/squareup/wire/q;->INT64_ARRAY:Lcom/squareup/wire/q;

    .line 92
    .line 93
    invoke-static {}, Lcom/squareup/wire/r;->v()Lcom/squareup/wire/q;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    sput-object v4, Lcom/squareup/wire/q;->UINT64:Lcom/squareup/wire/q;

    .line 98
    .line 99
    new-instance v5, Lcom/squareup/wire/j;

    .line 100
    .line 101
    invoke-direct {v5, v4}, Lcom/squareup/wire/j;-><init>(Lcom/squareup/wire/q;)V

    .line 102
    .line 103
    .line 104
    sput-object v5, Lcom/squareup/wire/q;->UINT64_ARRAY:Lcom/squareup/wire/q;

    .line 105
    .line 106
    invoke-static {}, Lcom/squareup/wire/r;->o()Lcom/squareup/wire/q;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    sput-object v5, Lcom/squareup/wire/q;->SINT64:Lcom/squareup/wire/q;

    .line 111
    .line 112
    new-instance v6, Lcom/squareup/wire/j;

    .line 113
    .line 114
    invoke-direct {v6, v5}, Lcom/squareup/wire/j;-><init>(Lcom/squareup/wire/q;)V

    .line 115
    .line 116
    .line 117
    sput-object v6, Lcom/squareup/wire/q;->SINT64_ARRAY:Lcom/squareup/wire/q;

    .line 118
    .line 119
    invoke-static {}, Lcom/squareup/wire/r;->g()Lcom/squareup/wire/q;

    .line 120
    .line 121
    .line 122
    move-result-object v5

    .line 123
    sput-object v5, Lcom/squareup/wire/q;->FIXED64:Lcom/squareup/wire/q;

    .line 124
    .line 125
    new-instance v6, Lcom/squareup/wire/j;

    .line 126
    .line 127
    invoke-direct {v6, v5}, Lcom/squareup/wire/j;-><init>(Lcom/squareup/wire/q;)V

    .line 128
    .line 129
    .line 130
    sput-object v6, Lcom/squareup/wire/q;->FIXED64_ARRAY:Lcom/squareup/wire/q;

    .line 131
    .line 132
    invoke-static {}, Lcom/squareup/wire/r;->m()Lcom/squareup/wire/q;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    sput-object v5, Lcom/squareup/wire/q;->SFIXED64:Lcom/squareup/wire/q;

    .line 137
    .line 138
    new-instance v6, Lcom/squareup/wire/j;

    .line 139
    .line 140
    invoke-direct {v6, v5}, Lcom/squareup/wire/j;-><init>(Lcom/squareup/wire/q;)V

    .line 141
    .line 142
    .line 143
    sput-object v6, Lcom/squareup/wire/q;->SFIXED64_ARRAY:Lcom/squareup/wire/q;

    .line 144
    .line 145
    invoke-static {}, Lcom/squareup/wire/r;->h()Lcom/squareup/wire/f;

    .line 146
    .line 147
    .line 148
    move-result-object v5

    .line 149
    sput-object v5, Lcom/squareup/wire/q;->FLOAT:Lcom/squareup/wire/q;

    .line 150
    .line 151
    new-instance v6, Lcom/squareup/wire/e;

    .line 152
    .line 153
    invoke-direct {v6, v5}, Lcom/squareup/wire/e;-><init>(Lcom/squareup/wire/q;)V

    .line 154
    .line 155
    .line 156
    sput-object v6, Lcom/squareup/wire/q;->FLOAT_ARRAY:Lcom/squareup/wire/q;

    .line 157
    .line 158
    invoke-static {}, Lcom/squareup/wire/r;->c()Lcom/squareup/wire/b;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    sput-object v6, Lcom/squareup/wire/q;->DOUBLE:Lcom/squareup/wire/q;

    .line 163
    .line 164
    new-instance v7, Lcom/squareup/wire/a;

    .line 165
    .line 166
    invoke-direct {v7, v6}, Lcom/squareup/wire/a;-><init>(Lcom/squareup/wire/q;)V

    .line 167
    .line 168
    .line 169
    sput-object v7, Lcom/squareup/wire/q;->DOUBLE_ARRAY:Lcom/squareup/wire/q;

    .line 170
    .line 171
    invoke-static {}, Lcom/squareup/wire/r;->b()Lcom/squareup/wire/q;

    .line 172
    .line 173
    .line 174
    move-result-object v7

    .line 175
    sput-object v7, Lcom/squareup/wire/q;->BYTES:Lcom/squareup/wire/q;

    .line 176
    .line 177
    invoke-static {}, Lcom/squareup/wire/r;->p()Lcom/squareup/wire/q;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    sput-object v8, Lcom/squareup/wire/q;->STRING:Lcom/squareup/wire/q;

    .line 182
    .line 183
    invoke-static {}, Lcom/squareup/wire/r;->e()Lcom/squareup/wire/q;

    .line 184
    .line 185
    .line 186
    move-result-object v9

    .line 187
    sput-object v9, Lcom/squareup/wire/q;->EMPTY:Lcom/squareup/wire/q;

    .line 188
    .line 189
    invoke-static {}, Lcom/squareup/wire/r;->r()Lcom/squareup/wire/q;

    .line 190
    .line 191
    .line 192
    move-result-object v9

    .line 193
    sput-object v9, Lcom/squareup/wire/q;->STRUCT_MAP:Lcom/squareup/wire/q;

    .line 194
    .line 195
    invoke-static {}, Lcom/squareup/wire/r;->q()Lcom/squareup/wire/q;

    .line 196
    .line 197
    .line 198
    move-result-object v9

    .line 199
    sput-object v9, Lcom/squareup/wire/q;->STRUCT_LIST:Lcom/squareup/wire/q;

    .line 200
    .line 201
    invoke-static {}, Lcom/squareup/wire/r;->s()Lcom/squareup/wire/q;

    .line 202
    .line 203
    .line 204
    move-result-object v9

    .line 205
    sput-object v9, Lcom/squareup/wire/q;->STRUCT_NULL:Lcom/squareup/wire/q;

    .line 206
    .line 207
    invoke-static {}, Lcom/squareup/wire/r;->t()Lcom/squareup/wire/q;

    .line 208
    .line 209
    .line 210
    move-result-object v9

    .line 211
    sput-object v9, Lcom/squareup/wire/q;->STRUCT_VALUE:Lcom/squareup/wire/q;

    .line 212
    .line 213
    const-string v9, "type.googleapis.com/google.protobuf.DoubleValue"

    .line 214
    .line 215
    invoke-static {v6, v9}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 216
    .line 217
    .line 218
    move-result-object v6

    .line 219
    sput-object v6, Lcom/squareup/wire/q;->DOUBLE_VALUE:Lcom/squareup/wire/q;

    .line 220
    .line 221
    const-string v6, "type.googleapis.com/google.protobuf.FloatValue"

    .line 222
    .line 223
    invoke-static {v5, v6}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    sput-object v5, Lcom/squareup/wire/q;->FLOAT_VALUE:Lcom/squareup/wire/q;

    .line 228
    .line 229
    const-string v5, "type.googleapis.com/google.protobuf.Int64Value"

    .line 230
    .line 231
    invoke-static {v3, v5}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    sput-object v3, Lcom/squareup/wire/q;->INT64_VALUE:Lcom/squareup/wire/q;

    .line 236
    .line 237
    const-string v3, "type.googleapis.com/google.protobuf.UInt64Value"

    .line 238
    .line 239
    invoke-static {v4, v3}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    sput-object v3, Lcom/squareup/wire/q;->UINT64_VALUE:Lcom/squareup/wire/q;

    .line 244
    .line 245
    const-string v3, "type.googleapis.com/google.protobuf.Int32Value"

    .line 246
    .line 247
    invoke-static {v1, v3}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 248
    .line 249
    .line 250
    move-result-object v1

    .line 251
    sput-object v1, Lcom/squareup/wire/q;->INT32_VALUE:Lcom/squareup/wire/q;

    .line 252
    .line 253
    const-string v1, "type.googleapis.com/google.protobuf.UInt32Value"

    .line 254
    .line 255
    invoke-static {v2, v1}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    sput-object v1, Lcom/squareup/wire/q;->UINT32_VALUE:Lcom/squareup/wire/q;

    .line 260
    .line 261
    const-string v1, "type.googleapis.com/google.protobuf.BoolValue"

    .line 262
    .line 263
    invoke-static {v0, v1}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    sput-object v0, Lcom/squareup/wire/q;->BOOL_VALUE:Lcom/squareup/wire/q;

    .line 268
    .line 269
    const-string v0, "type.googleapis.com/google.protobuf.StringValue"

    .line 270
    .line 271
    invoke-static {v8, v0}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 272
    .line 273
    .line 274
    move-result-object v0

    .line 275
    sput-object v0, Lcom/squareup/wire/q;->STRING_VALUE:Lcom/squareup/wire/q;

    .line 276
    .line 277
    const-string v0, "type.googleapis.com/google.protobuf.BytesValue"

    .line 278
    .line 279
    invoke-static {v7, v0}, Lcom/squareup/wire/r;->w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    sput-object v0, Lcom/squareup/wire/q;->BYTES_VALUE:Lcom/squareup/wire/q;

    .line 284
    .line 285
    :try_start_0
    invoke-static {}, Lcom/squareup/wire/r;->d()Lcom/squareup/wire/q;

    .line 286
    .line 287
    .line 288
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    .line 289
    goto :goto_0

    .line 290
    :catch_0
    new-instance v0, Lcom/squareup/wire/q$a$a;

    .line 291
    .line 292
    invoke-direct {v0}, Lcom/squareup/wire/q$a$a;-><init>()V

    .line 293
    .line 294
    .line 295
    :goto_0
    sput-object v0, Lcom/squareup/wire/q;->DURATION:Lcom/squareup/wire/q;

    .line 296
    .line 297
    :try_start_1
    invoke-static {}, Lcom/squareup/wire/r;->i()Lcom/squareup/wire/q;

    .line 298
    .line 299
    .line 300
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_1 .. :try_end_1} :catch_1

    .line 301
    goto :goto_1

    .line 302
    :catch_1
    new-instance v0, Lcom/squareup/wire/q$a$a;

    .line 303
    .line 304
    invoke-direct {v0}, Lcom/squareup/wire/q$a$a;-><init>()V

    .line 305
    .line 306
    .line 307
    :goto_1
    sput-object v0, Lcom/squareup/wire/q;->INSTANT:Lcom/squareup/wire/q;

    .line 308
    .line 309
    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-static {p2}, Ls7/a;->e(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    invoke-static {p2}, Ls7/a;->e(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object p2

    sget-object v0, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Lcom/squareup/wire/y;",
            ")V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntax"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    invoke-static {p2}, Ls7/a;->e(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Lcom/squareup/wire/y;",
            "TE;)V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntax"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-static {p2}, Ls7/a;->e(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v7}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/String;",
            "Lcom/squareup/wire/y;",
            "TE;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "type"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntax"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-static {p2}, Ls7/a;->e(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v3

    move-object v1, p0

    move-object v2, p1

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object v7, p6

    invoke-direct/range {v1 .. v7}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Lkotlin/reflect/KClass<",
            "*>;)V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 22
    sget-object v1, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    sget-object v0, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/lang/String;",
            "Lcom/squareup/wire/y;",
            ")V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntax"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    .line 24
    invoke-direct/range {v1 .. v6}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/lang/String;",
            "Lcom/squareup/wire/y;",
            "TE;)V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntax"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    .line 25
    invoke-direct/range {v1 .. v7}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/d;",
            "Lkotlin/reflect/KClass<",
            "*>;",
            "Ljava/lang/String;",
            "Lcom/squareup/wire/y;",
            "TE;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "fieldEncoding"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "syntax"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/squareup/wire/q;->fieldEncoding:Lcom/squareup/wire/d;

    .line 3
    iput-object p2, p0, Lcom/squareup/wire/q;->type:Lkotlin/reflect/KClass;

    .line 4
    iput-object p3, p0, Lcom/squareup/wire/q;->typeUrl:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/squareup/wire/q;->syntax:Lcom/squareup/wire/y;

    .line 6
    iput-object p5, p0, Lcom/squareup/wire/q;->identity:Ljava/lang/Object;

    .line 7
    iput-object p6, p0, Lcom/squareup/wire/q;->sourceFile:Ljava/lang/String;

    .line 8
    instance-of p2, p0, Lcom/squareup/wire/p;

    const/4 p3, 0x0

    if-nez p2, :cond_1

    instance-of p4, p0, Lcom/squareup/wire/v;

    if-eqz p4, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    sget-object p4, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    if-ne p1, p4, :cond_2

    :cond_1
    :goto_0
    move-object p1, p3

    goto :goto_1

    .line 10
    :cond_2
    invoke-virtual {p0}, Lcom/squareup/wire/q;->getFieldEncoding$wire_runtime()Lcom/squareup/wire/d;

    move-result-object p1

    if-eq p1, p4, :cond_3

    .line 11
    new-instance p1, Lcom/squareup/wire/p;

    invoke-direct {p1, p0}, Lcom/squareup/wire/p;-><init>(Lcom/squareup/wire/q;)V

    goto :goto_1

    .line 12
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Unable to pack a length-delimited type."

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 13
    :goto_1
    iput-object p1, p0, Lcom/squareup/wire/q;->packedAdapter:Lcom/squareup/wire/q;

    .line 14
    instance-of p1, p0, Lcom/squareup/wire/v;

    if-nez p1, :cond_5

    if-eqz p2, :cond_4

    goto :goto_2

    .line 15
    :cond_4
    new-instance p3, Lcom/squareup/wire/v;

    invoke-direct {p3, p0}, Lcom/squareup/wire/v;-><init>(Lcom/squareup/wire/q;)V

    .line 16
    :cond_5
    :goto_2
    iput-object p3, p0, Lcom/squareup/wire/q;->repeatedAdapter:Lcom/squareup/wire/q;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/h;)V
    .locals 9

    and-int/lit8 v0, p7, 0x10

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v7, v1

    goto :goto_0

    :cond_0
    move-object v7, p5

    :goto_0
    and-int/lit8 v0, p7, 0x20

    if-eqz v0, :cond_1

    move-object v8, v1

    goto :goto_1

    :cond_1
    move-object v8, p6

    :goto_1
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    .line 17
    invoke-direct/range {v2 .. v8}, Lcom/squareup/wire/q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public static final get(Lcom/squareup/wire/m;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<M:",
            "Lcom/squareup/wire/m<",
            "**>;>(TM;)",
            "Lcom/squareup/wire/q<",
            "TM;>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    invoke-virtual {v0, p0}, Lcom/squareup/wire/q$a;->a(Lcom/squareup/wire/m;)Lcom/squareup/wire/q;

    move-result-object p0

    return-object p0
.end method

.method public static final get(Ljava/lang/Class;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<M:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TM;>;)",
            "Lcom/squareup/wire/q<",
            "TM;>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 2
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    invoke-virtual {v0, p0}, Lcom/squareup/wire/q$a;->b(Ljava/lang/Class;)Lcom/squareup/wire/q;

    move-result-object p0

    return-object p0
.end method

.method public static final get(Ljava/lang/String;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/squareup/wire/q<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 3
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    invoke-virtual {v0, p0}, Lcom/squareup/wire/q$a;->c(Ljava/lang/String;)Lcom/squareup/wire/q;

    move-result-object p0

    return-object p0
.end method

.method public static final get(Ljava/lang/String;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/ClassLoader;",
            ")",
            "Lcom/squareup/wire/q<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 4
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    invoke-virtual {v0, p0, p1}, Lcom/squareup/wire/q$a;->d(Ljava/lang/String;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q;

    move-result-object p0

    return-object p0
.end method

.method public static final newEnumAdapter(Ljava/lang/Class;)Lcom/squareup/wire/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lcom/squareup/wire/z;",
            ">(",
            "Ljava/lang/Class<",
            "TE;>;)",
            "Lcom/squareup/wire/c<",
            "TE;>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lcom/squareup/wire/q$a;->e(Ljava/lang/Class;)Lcom/squareup/wire/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final newMapAdapter(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/squareup/wire/q<",
            "TK;>;",
            "Lcom/squareup/wire/q<",
            "TV;>;)",
            "Lcom/squareup/wire/q<",
            "Ljava/util/Map<",
            "TK;TV;>;>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0, p1}, Lcom/squareup/wire/q$a;->f(Lcom/squareup/wire/q;Lcom/squareup/wire/q;)Lcom/squareup/wire/q;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final newMessageAdapter(Ljava/lang/Class;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<M:",
            "Lcom/squareup/wire/m<",
            "TM;TB;>;B:",
            "Lcom/squareup/wire/m$a<",
            "TM;TB;>;>(",
            "Ljava/lang/Class<",
            "TM;>;)",
            "Lcom/squareup/wire/q<",
            "TM;>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    invoke-virtual {v0, p0}, Lcom/squareup/wire/q$a;->g(Ljava/lang/Class;)Lcom/squareup/wire/q;

    move-result-object p0

    return-object p0
.end method

.method public static final newMessageAdapter(Ljava/lang/Class;Ljava/lang/String;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<M:",
            "Lcom/squareup/wire/m<",
            "TM;TB;>;B:",
            "Lcom/squareup/wire/m$a<",
            "TM;TB;>;>(",
            "Ljava/lang/Class<",
            "TM;>;",
            "Ljava/lang/String;",
            ")",
            "Lcom/squareup/wire/q<",
            "TM;>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 2
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    invoke-virtual {v0, p0, p1}, Lcom/squareup/wire/q$a;->h(Ljava/lang/Class;Ljava/lang/String;)Lcom/squareup/wire/q;

    move-result-object p0

    return-object p0
.end method

.method public static final newMessageAdapter(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<M:",
            "Lcom/squareup/wire/m<",
            "TM;TB;>;B:",
            "Lcom/squareup/wire/m$a<",
            "TM;TB;>;>(",
            "Ljava/lang/Class<",
            "TM;>;",
            "Ljava/lang/String;",
            "Lcom/squareup/wire/y;",
            ")",
            "Lcom/squareup/wire/q<",
            "TM;>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 3
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    invoke-virtual {v0, p0, p1, p2}, Lcom/squareup/wire/q$a;->i(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;)Lcom/squareup/wire/q;

    move-result-object p0

    return-object p0
.end method

.method public static final newMessageAdapter(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<M:",
            "Lcom/squareup/wire/m<",
            "TM;TB;>;B:",
            "Lcom/squareup/wire/m$a<",
            "TM;TB;>;>(",
            "Ljava/lang/Class<",
            "TM;>;",
            "Ljava/lang/String;",
            "Lcom/squareup/wire/y;",
            "Ljava/lang/ClassLoader;",
            ")",
            "Lcom/squareup/wire/q<",
            "TM;>;"
        }
    .end annotation

    .annotation runtime Ls7/b;
    .end annotation

    .line 4
    sget-object v0, Lcom/squareup/wire/q;->Companion:Lcom/squareup/wire/q$a;

    invoke-virtual {v0, p0, p1, p2, p3}, Lcom/squareup/wire/q$a;->j(Ljava/lang/Class;Ljava/lang/String;Lcom/squareup/wire/y;Ljava/lang/ClassLoader;)Lcom/squareup/wire/q;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final asPacked()Lcom/squareup/wire/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/util/List<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->fieldEncoding:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/squareup/wire/q;->packedAdapter:Lcom/squareup/wire/q;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 13
    .line 14
    const-string v1, "Can\'t create a packed adapter from a packed or repeated adapter."

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw v0

    .line 20
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 21
    .line 22
    const-string v1, "Unable to pack a length-delimited type."

    .line 23
    .line 24
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw v0
.end method

.method public final asRepeated()Lcom/squareup/wire/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/util/List<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->repeatedAdapter:Lcom/squareup/wire/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 7
    .line 8
    const-string v1, "Can\'t create a repeated adapter from a repeated or packed adapter."

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final decode(LZ8/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ8/d;",
            ")TE;"
        }
    .end annotation

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lcom/squareup/wire/t;

    invoke-direct {v0, p1}, Lcom/squareup/wire/t;-><init>(LZ8/d;)V

    invoke-virtual {p0, v0}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final decode(LZ8/e;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ8/e;",
            ")TE;"
        }
    .end annotation

    const-string v0, "bytes"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, LZ8/b;

    invoke-direct {v0}, LZ8/b;-><init>()V

    invoke-virtual {v0, p1}, LZ8/b;->Z0(LZ8/e;)LZ8/b;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/squareup/wire/q;->decode(LZ8/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public abstract decode(Lcom/squareup/wire/t;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/t;",
            ")TE;"
        }
    .end annotation
.end method

.method public final decode(Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            ")TE;"
        }
    .end annotation

    const-string v0, "stream"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, LZ8/g;->e(Ljava/io/InputStream;)LZ8/s;

    move-result-object p1

    invoke-static {p1}, LZ8/g;->b(LZ8/s;)LZ8/d;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/squareup/wire/q;->decode(LZ8/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final decode([B)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)TE;"
        }
    .end annotation

    const-string v0, "bytes"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, LZ8/b;

    invoke-direct {v0}, LZ8/b;-><init>()V

    invoke-virtual {v0, p1}, LZ8/b;->a1([B)LZ8/b;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/squareup/wire/q;->decode(LZ8/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final encode(LZ8/c;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZ8/c;",
            "TE;)V"
        }
    .end annotation

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Lcom/squareup/wire/w;

    invoke-direct {v0}, Lcom/squareup/wire/w;-><init>()V

    .line 6
    invoke-virtual {p0, v0, p2}, Lcom/squareup/wire/q;->encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V

    .line 7
    invoke-virtual {v0, p1}, Lcom/squareup/wire/w;->n(LZ8/c;)V

    return-void
.end method

.method public abstract encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/u;",
            "TE;)V"
        }
    .end annotation
.end method

.method public encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/w;",
            "TE;)V"
        }
    .end annotation

    const-string v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lcom/squareup/wire/s;

    invoke-direct {v0, p0, p2}, Lcom/squareup/wire/s;-><init>(Lcom/squareup/wire/q;Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Lcom/squareup/wire/w;->j(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public final encode(Ljava/io/OutputStream;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/OutputStream;",
            "TE;)V"
        }
    .end annotation

    const-string v0, "stream"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, LZ8/g;->d(Ljava/io/OutputStream;)LZ8/r;

    move-result-object p1

    invoke-static {p1}, LZ8/g;->a(LZ8/r;)LZ8/c;

    move-result-object p1

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/squareup/wire/q;->encode(LZ8/c;Ljava/lang/Object;)V

    .line 3
    invoke-interface {p1}, LZ8/c;->w()LZ8/c;

    return-void
.end method

.method public final encode(Ljava/lang/Object;)[B
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)[B"
        }
    .end annotation

    .line 8
    new-instance v0, LZ8/b;

    invoke-direct {v0}, LZ8/b;-><init>()V

    .line 9
    invoke-virtual {p0, v0, p1}, Lcom/squareup/wire/q;->encode(LZ8/c;Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v0}, LZ8/b;->x0()[B

    move-result-object p1

    return-object p1
.end method

.method public final encodeByteString(Ljava/lang/Object;)LZ8/e;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "LZ8/e;"
        }
    .end annotation

    .line 1
    new-instance v0, LZ8/b;

    .line 2
    .line 3
    invoke-direct {v0}, LZ8/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0, p1}, Lcom/squareup/wire/q;->encode(LZ8/c;Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, LZ8/b;->I0()LZ8/e;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public encodeWithTag(Lcom/squareup/wire/u;ILjava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/u;",
            "ITE;)V"
        }
    .end annotation

    const-string v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p3, :cond_1

    .line 1
    invoke-virtual {p0}, Lcom/squareup/wire/q;->getFieldEncoding$wire_runtime()Lcom/squareup/wire/d;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Lcom/squareup/wire/u;->f(ILcom/squareup/wire/d;)V

    .line 2
    invoke-virtual {p0}, Lcom/squareup/wire/q;->getFieldEncoding$wire_runtime()Lcom/squareup/wire/d;

    move-result-object p2

    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    if-ne p2, v0, :cond_0

    .line 3
    invoke-virtual {p0, p3}, Lcom/squareup/wire/q;->encodedSize(Ljava/lang/Object;)I

    move-result p2

    invoke-virtual {p1, p2}, Lcom/squareup/wire/u;->g(I)V

    .line 4
    :cond_0
    invoke-virtual {p0, p1, p3}, Lcom/squareup/wire/q;->encode(Lcom/squareup/wire/u;Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public encodeWithTag(Lcom/squareup/wire/w;ILjava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/w;",
            "ITE;)V"
        }
    .end annotation

    const-string v0, "writer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p3, :cond_1

    .line 5
    invoke-virtual {p0}, Lcom/squareup/wire/q;->getFieldEncoding$wire_runtime()Lcom/squareup/wire/d;

    move-result-object v0

    sget-object v1, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    if-ne v0, v1, :cond_0

    .line 6
    invoke-virtual {p1}, Lcom/squareup/wire/w;->c()I

    move-result v0

    .line 7
    invoke-virtual {p0, p1, p3}, Lcom/squareup/wire/q;->encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V

    .line 8
    invoke-virtual {p1}, Lcom/squareup/wire/w;->c()I

    move-result p3

    sub-int/2addr p3, v0

    invoke-virtual {p1, p3}, Lcom/squareup/wire/w;->o(I)V

    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p3}, Lcom/squareup/wire/q;->encode(Lcom/squareup/wire/w;Ljava/lang/Object;)V

    .line 10
    :goto_0
    invoke-virtual {p0}, Lcom/squareup/wire/q;->getFieldEncoding$wire_runtime()Lcom/squareup/wire/d;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/squareup/wire/w;->m(ILcom/squareup/wire/d;)V

    :cond_1
    return-void
.end method

.method public abstract encodedSize(Ljava/lang/Object;)I
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)I"
        }
    .end annotation
.end method

.method public encodedSizeWithTag(ILjava/lang/Object;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITE;)I"
        }
    .end annotation

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0, p2}, Lcom/squareup/wire/q;->encodedSize(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0}, Lcom/squareup/wire/q;->getFieldEncoding$wire_runtime()Lcom/squareup/wire/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sget-object v1, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 14
    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    sget-object v0, Lcom/squareup/wire/u;->b:Lcom/squareup/wire/u$a;

    .line 18
    .line 19
    invoke-virtual {v0, p2}, Lcom/squareup/wire/u$a;->h(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    add-int/2addr p2, v0

    .line 24
    :cond_1
    sget-object v0, Lcom/squareup/wire/u;->b:Lcom/squareup/wire/u$a;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Lcom/squareup/wire/u$a;->g(I)I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    add-int/2addr p1, p2

    .line 31
    :goto_0
    return p1
.end method

.method public final getFieldEncoding$wire_runtime()Lcom/squareup/wire/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->fieldEncoding:Lcom/squareup/wire/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getIdentity()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->identity:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getPackedAdapter$wire_runtime()Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/util/List<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->packedAdapter:Lcom/squareup/wire/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRepeatedAdapter$wire_runtime()Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/util/List<",
            "TE;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->repeatedAdapter:Lcom/squareup/wire/q;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSourceFile()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->sourceFile:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getSyntax()Lcom/squareup/wire/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->syntax:Lcom/squareup/wire/y;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getType()Lkotlin/reflect/KClass;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/reflect/KClass<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->type:Lkotlin/reflect/KClass;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getTypeUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/squareup/wire/q;->typeUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final isStruct$wire_runtime()Z
    .locals 1

    .line 1
    sget-object v0, Lcom/squareup/wire/q;->STRUCT_MAP:Lcom/squareup/wire/q;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, Lcom/squareup/wire/q;->STRUCT_LIST:Lcom/squareup/wire/q;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    sget-object v0, Lcom/squareup/wire/q;->STRUCT_VALUE:Lcom/squareup/wire/q;

    .line 18
    .line 19
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    sget-object v0, Lcom/squareup/wire/q;->STRUCT_NULL:Lcom/squareup/wire/q;

    .line 26
    .line 27
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 37
    :goto_1
    return v0
.end method

.method public abstract redact(Ljava/lang/Object;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)TE;"
        }
    .end annotation
.end method

.method public toString(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final tryDecode(Lcom/squareup/wire/t;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/t;",
            "Ljava/util/List<",
            "TE;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "reader"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "destination"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/squareup/wire/t;->d()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/squareup/wire/q;->decode(Lcom/squareup/wire/t;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final withLabel$wire_runtime(Lcom/squareup/wire/A$a;)Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/squareup/wire/A$a;",
            ")",
            "Lcom/squareup/wire/q<",
            "*>;"
        }
    .end annotation

    .line 1
    const-string v0, "label"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/squareup/wire/A$a;->isRepeated()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/squareup/wire/A$a;->isPacked()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/squareup/wire/q;->asPacked()Lcom/squareup/wire/q;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/squareup/wire/q;->asRepeated()Lcom/squareup/wire/q;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object p1, p0

    .line 29
    :goto_0
    return-object p1
.end method
