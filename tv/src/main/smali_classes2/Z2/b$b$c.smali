.class public final LZ2/b$b$c;
.super Lkotlin/jvm/internal/r;
.source "AndroidRespawnConfigurator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ2/b$b;->a(Ly2/e;Ly2/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lz4/c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lz4/c;",
        "a",
        "()Lz4/c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Ly2/e;


# direct methods
.method public constructor <init>(Ly2/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LZ2/b$b$c;->e:Ly2/e;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Lz4/c;
    .locals 6

    .line 1
    new-instance v0, Lz4/c;

    .line 2
    .line 3
    iget-object v1, p0, LZ2/b$b$c;->e:Ly2/e;

    .line 4
    .line 5
    const-class v2, Lz4/a;

    .line 6
    .line 7
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lz4/a;

    .line 17
    .line 18
    iget-object v2, p0, LZ2/b$b$c;->e:Ly2/e;

    .line 19
    .line 20
    const-class v4, Lz4/d;

    .line 21
    .line 22
    invoke-static {v4}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v2, v4, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lz4/d;

    .line 31
    .line 32
    new-instance v3, Lt4/h;

    .line 33
    .line 34
    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 35
    .line 36
    const-string v5, "US"

    .line 37
    .line 38
    invoke-static {v4, v5}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-direct {v3, v4}, Lt4/h;-><init>(Ljava/util/Locale;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v0, v1, v2, v3}, Lz4/c;-><init>(Lz4/a;Lz4/d;Lt4/g;)V

    .line 45
    .line 46
    .line 47
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ2/b$b$c;->a()Lz4/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
