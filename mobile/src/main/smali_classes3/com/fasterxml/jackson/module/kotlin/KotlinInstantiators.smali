.class public final Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;
.super Ljava/lang/Object;
.source "KotlinValueInstantiator.kt"

# interfaces
.implements Lcom/fasterxml/jackson/databind/deser/ValueInstantiators;


# annotations
.annotation runtime Lkotlin/Metadata;
    bv = {
        0x1,
        0x0,
        0x3
    }
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\tJ \u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;",
        "Lcom/fasterxml/jackson/databind/deser/ValueInstantiators;",
        "cache",
        "Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;",
        "nullToEmptyCollection",
        "",
        "nullToEmptyMap",
        "nullIsSameAsDefault",
        "strictNullChecks",
        "(Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZZ)V",
        "findValueInstantiator",
        "Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;",
        "deserConfig",
        "Lcom/fasterxml/jackson/databind/DeserializationConfig;",
        "beanDescriptor",
        "Lcom/fasterxml/jackson/databind/BeanDescription;",
        "defaultInstantiator",
        "jackson-module-kotlin"
    }
    k = 0x1
    mv = {
        0x1,
        0x4,
        0x0
    }
.end annotation


# instance fields
.field private final cache:Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;

.field private final nullIsSameAsDefault:Z

.field private final nullToEmptyCollection:Z

.field private final nullToEmptyMap:Z

.field private final strictNullChecks:Z


# direct methods
.method public constructor <init>(Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZZ)V
    .locals 1

    .line 1
    const-string v0, "cache"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->cache:Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;

    .line 10
    .line 11
    iput-boolean p2, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->nullToEmptyCollection:Z

    .line 12
    .line 13
    iput-boolean p3, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->nullToEmptyMap:Z

    .line 14
    .line 15
    iput-boolean p4, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->nullIsSameAsDefault:Z

    .line 16
    .line 17
    iput-boolean p5, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->strictNullChecks:Z

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public findValueInstantiator(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;)Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;
    .locals 7

    .line 1
    const-string v0, "deserConfig"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "beanDescriptor"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "defaultInstantiator"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/fasterxml/jackson/databind/BeanDescription;->getBeanClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string p2, "beanDescriptor.beanClass"

    .line 21
    .line 22
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p1}, Lcom/fasterxml/jackson/module/kotlin/KotlinModuleKt;->isKotlinClass(Ljava/lang/Class;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    instance-of p1, p3, Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    new-instance p1, Lcom/fasterxml/jackson/module/kotlin/KotlinValueInstantiator;

    .line 36
    .line 37
    move-object v1, p3

    .line 38
    check-cast v1, Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;

    .line 39
    .line 40
    iget-object v2, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->cache:Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;

    .line 41
    .line 42
    iget-boolean v3, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->nullToEmptyCollection:Z

    .line 43
    .line 44
    iget-boolean v4, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->nullToEmptyMap:Z

    .line 45
    .line 46
    iget-boolean v5, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->nullIsSameAsDefault:Z

    .line 47
    .line 48
    iget-boolean v6, p0, Lcom/fasterxml/jackson/module/kotlin/KotlinInstantiators;->strictNullChecks:Z

    .line 49
    .line 50
    move-object v0, p1

    .line 51
    invoke-direct/range {v0 .. v6}, Lcom/fasterxml/jackson/module/kotlin/KotlinValueInstantiator;-><init>(Lcom/fasterxml/jackson/databind/deser/std/StdValueInstantiator;Lcom/fasterxml/jackson/module/kotlin/ReflectionCache;ZZZZ)V

    .line 52
    .line 53
    .line 54
    move-object p3, p1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    const-string p2, "KotlinValueInstantiator requires that the default ValueInstantiator is StdValueInstantiator"

    .line 59
    .line 60
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    throw p1

    .line 64
    :cond_1
    :goto_0
    return-object p3
.end method
