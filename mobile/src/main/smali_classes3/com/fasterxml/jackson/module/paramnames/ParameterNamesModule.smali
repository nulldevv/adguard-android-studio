.class public Lcom/fasterxml/jackson/module/paramnames/ParameterNamesModule;
.super Lcom/fasterxml/jackson/databind/module/SimpleModule;
.source "ParameterNamesModule.java"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private final creatorBinding:Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 3
    sget-object v0, Lcom/fasterxml/jackson/module/paramnames/PackageVersion;->VERSION:Lcom/fasterxml/jackson/core/Version;

    invoke-direct {p0, v0}, Lcom/fasterxml/jackson/databind/module/SimpleModule;-><init>(Lcom/fasterxml/jackson/core/Version;)V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/fasterxml/jackson/module/paramnames/ParameterNamesModule;->creatorBinding:Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;

    return-void
.end method

.method public constructor <init>(Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/fasterxml/jackson/module/paramnames/PackageVersion;->VERSION:Lcom/fasterxml/jackson/core/Version;

    invoke-direct {p0, v0}, Lcom/fasterxml/jackson/databind/module/SimpleModule;-><init>(Lcom/fasterxml/jackson/core/Version;)V

    .line 2
    iput-object p1, p0, Lcom/fasterxml/jackson/module/paramnames/ParameterNamesModule;->creatorBinding:Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;

    return-void
.end method


# virtual methods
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
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/fasterxml/jackson/databind/module/SimpleModule;->setupModule(Lcom/fasterxml/jackson/databind/Module$SetupContext;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/fasterxml/jackson/module/paramnames/ParameterNamesAnnotationIntrospector;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/fasterxml/jackson/module/paramnames/ParameterNamesModule;->creatorBinding:Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;

    .line 7
    .line 8
    new-instance v2, Lcom/fasterxml/jackson/module/paramnames/ParameterExtractor;

    .line 9
    .line 10
    invoke-direct {v2}, Lcom/fasterxml/jackson/module/paramnames/ParameterExtractor;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1, v2}, Lcom/fasterxml/jackson/module/paramnames/ParameterNamesAnnotationIntrospector;-><init>(Lcom/fasterxml/jackson/annotation/JsonCreator$Mode;Lcom/fasterxml/jackson/module/paramnames/ParameterExtractor;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0}, Lcom/fasterxml/jackson/databind/Module$SetupContext;->insertAnnotationIntrospector(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
