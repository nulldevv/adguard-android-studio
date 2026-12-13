.class public Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Deserializers;
.super Lcom/fasterxml/jackson/databind/deser/Deserializers$Base;
.source "Jdk8Deserializers.java"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x1L


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/fasterxml/jackson/databind/deser/Deserializers$Base;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public findReferenceDeserializer(Lcom/fasterxml/jackson/databind/type/ReferenceType;Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fasterxml/jackson/databind/type/ReferenceType;",
            "Lcom/fasterxml/jackson/databind/DeserializationConfig;",
            "Lcom/fasterxml/jackson/databind/BeanDescription;",
            "Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;",
            "Lcom/fasterxml/jackson/databind/JsonDeserializer<",
            "*>;)",
            "Lcom/fasterxml/jackson/databind/JsonDeserializer<",
            "*>;"
        }
    .end annotation

    .line 1
    const-class p2, Ljava/util/Optional;

    .line 2
    .line 3
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/databind/JavaType;->hasRawClass(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    const/4 p3, 0x0

    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    new-instance p2, Lcom/fasterxml/jackson/datatype/jdk8/OptionalDeserializer;

    .line 11
    .line 12
    invoke-direct {p2, p1, p3, p4, p5}, Lcom/fasterxml/jackson/datatype/jdk8/OptionalDeserializer;-><init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V

    .line 13
    .line 14
    .line 15
    return-object p2

    .line 16
    :cond_0
    const-class p2, Ljava/util/OptionalInt;

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/databind/JavaType;->hasRawClass(Ljava/lang/Class;)Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    sget-object p1, Lcom/fasterxml/jackson/datatype/jdk8/OptionalIntDeserializer;->INSTANCE:Lcom/fasterxml/jackson/datatype/jdk8/OptionalIntDeserializer;

    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_1
    const-class p2, Ljava/util/OptionalLong;

    .line 28
    .line 29
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/databind/JavaType;->hasRawClass(Ljava/lang/Class;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-eqz p2, :cond_2

    .line 34
    .line 35
    sget-object p1, Lcom/fasterxml/jackson/datatype/jdk8/OptionalLongDeserializer;->INSTANCE:Lcom/fasterxml/jackson/datatype/jdk8/OptionalLongDeserializer;

    .line 36
    .line 37
    return-object p1

    .line 38
    :cond_2
    const-class p2, Ljava/util/OptionalDouble;

    .line 39
    .line 40
    invoke-virtual {p1, p2}, Lcom/fasterxml/jackson/databind/JavaType;->hasRawClass(Ljava/lang/Class;)Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-eqz p1, :cond_3

    .line 45
    .line 46
    sget-object p1, Lcom/fasterxml/jackson/datatype/jdk8/OptionalDoubleDeserializer;->INSTANCE:Lcom/fasterxml/jackson/datatype/jdk8/OptionalDoubleDeserializer;

    .line 47
    .line 48
    return-object p1

    .line 49
    :cond_3
    return-object p3
.end method
