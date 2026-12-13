.class public final Lm1/d$c$P0;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm1/d$c;->a(Ly2/e;Ly2/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lt1/B;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lt1/B;",
        "a",
        "()Lt1/B;"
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

.field public final synthetic i:Lm1/d;


# direct methods
.method public constructor <init>(Ly2/e;Lm1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/d$c$P0;->e:Ly2/e;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/d$c$P0;->i:Lm1/d;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()Lt1/B;
    .locals 6

    .line 1
    new-instance v0, Lt1/C;

    .line 2
    .line 3
    iget-object v1, p0, Lm1/d$c$P0;->e:Ly2/e;

    .line 4
    .line 5
    const-class v2, Lr3/b;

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
    check-cast v1, Lr3/b;

    .line 17
    .line 18
    iget-object v2, p0, Lm1/d$c$P0;->i:Lm1/d;

    .line 19
    .line 20
    iget-object v4, p0, Lm1/d$c$P0;->e:Ly2/e;

    .line 21
    .line 22
    const-string v5, "encrypted-certificates"

    .line 23
    .line 24
    invoke-static {v2, v4, v5}, Lm1/d;->D(Lm1/d;Ly2/e;Ljava/lang/String;)Lr3/b;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v4, p0, Lm1/d$c$P0;->e:Ly2/e;

    .line 29
    .line 30
    const-class v5, La3/c;

    .line 31
    .line 32
    invoke-static {v5}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v4, v5, v3}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    check-cast v3, La3/c;

    .line 41
    .line 42
    invoke-direct {v0, v1, v2, v3}, Lt1/C;-><init>(Lr3/b;Lr3/b;La3/c;)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/d$c$P0;->a()Lt1/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
