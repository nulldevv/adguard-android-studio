.class public final LZ2/b$c$m;
.super Lkotlin/jvm/internal/r;
.source "AndroidRespawnConfigurator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LZ2/b$c;->a(Ly2/e;Ly2/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "LZ3/o;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LZ3/o;",
        "a",
        "()LZ3/o;"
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
    iput-object p1, p0, LZ2/b$c$m;->e:Ly2/e;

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
.method public final a()LZ3/o;
    .locals 4

    .line 1
    new-instance v0, LZ3/o;

    .line 2
    .line 3
    iget-object v1, p0, LZ2/b$c$m;->e:Ly2/e;

    .line 4
    .line 5
    const-class v2, LZ3/n;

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
    check-cast v1, LZ3/n;

    .line 17
    .line 18
    new-instance v2, LZ3/b;

    .line 19
    .line 20
    invoke-direct {v2}, LZ3/b;-><init>()V

    .line 21
    .line 22
    .line 23
    sget-object v3, LZ2/b$c$m$a;->e:LZ2/b$c$m$a;

    .line 24
    .line 25
    invoke-direct {v0, v1, v2, v3}, LZ3/o;-><init>(LZ3/n;LZ3/j;LB6/a;)V

    .line 26
    .line 27
    .line 28
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LZ2/b$c$m;->a()LZ3/o;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
