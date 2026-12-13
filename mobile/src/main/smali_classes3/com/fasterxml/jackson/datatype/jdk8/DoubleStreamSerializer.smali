.class public Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;
.super Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;
.source "DoubleStreamSerializer.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fasterxml/jackson/databind/ser/std/StdSerializer<",
        "Ljava/util/stream/DoubleStream;",
        ">;"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;

.field private static final serialVersionUID:J = 0x1L


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;->INSTANCE:Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    const-class v0, Ljava/util/stream/DoubleStream;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;-><init>(Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a(Lcom/fasterxml/jackson/core/JsonGenerator;D)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;->lambda$serialize$0(Lcom/fasterxml/jackson/core/JsonGenerator;D)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static synthetic lambda$serialize$0(Lcom/fasterxml/jackson/core/JsonGenerator;D)V
    .locals 0

    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/fasterxml/jackson/core/JsonGenerator;->writeNumber(D)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catch_0
    move-exception p0

    .line 6
    new-instance p1, Lcom/fasterxml/jackson/datatype/jdk8/WrappedIOException;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Lcom/fasterxml/jackson/datatype/jdk8/WrappedIOException;-><init>(Ljava/io/IOException;)V

    .line 9
    .line 10
    .line 11
    throw p1
.end method


# virtual methods
.method public bridge synthetic serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/util/stream/DoubleStream;

    invoke-virtual {p0, p1, p2, p3}, Lcom/fasterxml/jackson/datatype/jdk8/DoubleStreamSerializer;->serialize(Ljava/util/stream/DoubleStream;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V

    return-void
.end method

.method public serialize(Ljava/util/stream/DoubleStream;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V
    .locals 0

    .line 2
    :try_start_0
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/JsonGenerator;->writeStartArray()V

    .line 3
    new-instance p3, Lcom/fasterxml/jackson/datatype/jdk8/a;

    invoke-direct {p3, p2}, Lcom/fasterxml/jackson/datatype/jdk8/a;-><init>(Lcom/fasterxml/jackson/core/JsonGenerator;)V

    invoke-interface {p1, p3}, Ljava/util/stream/DoubleStream;->forEachOrdered(Ljava/util/function/DoubleConsumer;)V

    .line 4
    invoke-virtual {p2}, Lcom/fasterxml/jackson/core/JsonGenerator;->writeEndArray()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :try_start_1
    invoke-interface {p1}, Ljava/util/stream/BaseStream;->close()V
    :try_end_1
    .catch Lcom/fasterxml/jackson/datatype/jdk8/WrappedIOException; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception p1

    goto :goto_1

    :catchall_0
    move-exception p2

    .line 6
    :try_start_2
    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception p3

    if-eqz p1, :cond_0

    .line 7
    :try_start_3
    invoke-interface {p1}, Ljava/util/stream/BaseStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception p1

    :try_start_4
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    throw p3
    :try_end_4
    .catch Lcom/fasterxml/jackson/datatype/jdk8/WrappedIOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 8
    :goto_1
    invoke-virtual {p1}, Lcom/fasterxml/jackson/datatype/jdk8/WrappedIOException;->getCause()Ljava/io/IOException;

    move-result-object p1

    throw p1
.end method
