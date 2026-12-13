.class public Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Module;
.super Lcom/fasterxml/jackson/databind/Module;
.source "Jdk8Module.java"


# instance fields
.field protected _cfgHandleAbsentAsNull:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/fasterxml/jackson/databind/Module;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Module;->_cfgHandleAbsentAsNull:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public configureAbsentsAsNulls(Z)Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Module;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Module;->_cfgHandleAbsentAsNull:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    return p1
.end method

.method public getModuleName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Jdk8Module"

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public setupModule(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Serializers;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Serializers;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lcom/fasterxml/jackson/databind/Module$SetupContext;->addSerializers(Lcom/fasterxml/jackson/databind/ser/Serializers;)V

    .line 7
    .line 8
    .line 9
    new-instance v0, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Deserializers;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Deserializers;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, v0}, Lcom/fasterxml/jackson/databind/Module$SetupContext;->addDeserializers(Lcom/fasterxml/jackson/databind/deser/Deserializers;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8TypeModifier;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8TypeModifier;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v0}, Lcom/fasterxml/jackson/databind/Module$SetupContext;->addTypeModifier(Lcom/fasterxml/jackson/databind/type/TypeModifier;)V

    .line 23
    .line 24
    .line 25
    iget-boolean v0, p0, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8Module;->_cfgHandleAbsentAsNull:Z

    .line 26
    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    new-instance v0, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8BeanSerializerModifier;

    .line 30
    .line 31
    invoke-direct {v0}, Lcom/fasterxml/jackson/datatype/jdk8/Jdk8BeanSerializerModifier;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Lcom/fasterxml/jackson/databind/Module$SetupContext;->addBeanSerializerModifier(Lcom/fasterxml/jackson/databind/ser/BeanSerializerModifier;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public version()Lcom/fasterxml/jackson/core/Version;
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/datatype/jdk8/PackageVersion;->VERSION:Lcom/fasterxml/jackson/core/Version;

    .line 2
    .line 3
    return-object v0
.end method
