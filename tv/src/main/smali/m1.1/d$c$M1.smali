.class public final Lm1/d$c$M1;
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
        "Lm0/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm0/a;",
        "a",
        "()Lm0/a;"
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

.field public final synthetic i:Ly2/g;


# direct methods
.method public constructor <init>(Ly2/e;Ly2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm1/d$c$M1;->e:Ly2/e;

    .line 2
    .line 3
    iput-object p2, p0, Lm1/d$c$M1;->i:Ly2/g;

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
.method public final a()Lm0/a;
    .locals 8

    .line 1
    new-instance v6, Lm0/h;

    .line 2
    .line 3
    iget-object v0, p0, Lm1/d$c$M1;->e:Ly2/e;

    .line 4
    .line 5
    const-class v1, Lq3/g;

    .line 6
    .line 7
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Lq3/g;

    .line 18
    .line 19
    iget-object v0, p0, Lm1/d$c$M1;->i:Ly2/g;

    .line 20
    .line 21
    invoke-virtual {v0}, Ly2/g;->a()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v0, p0, Lm1/d$c$M1;->e:Ly2/e;

    .line 26
    .line 27
    const-class v4, Lk2/f;

    .line 28
    .line 29
    invoke-static {v4}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v0, v4, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v4, v0

    .line 38
    check-cast v4, Lk2/f;

    .line 39
    .line 40
    iget-object v0, p0, Lm1/d$c$M1;->e:Ly2/e;

    .line 41
    .line 42
    const-class v5, Lm0/g;

    .line 43
    .line 44
    invoke-static {v5}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v0, v5, v2}, Ly2/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v5, v0

    .line 53
    check-cast v5, Lm0/g;

    .line 54
    .line 55
    sget-object v7, Lm1/d$c$M1$a;->e:Lm1/d$c$M1$a;

    .line 56
    .line 57
    move-object v0, v6

    .line 58
    move-object v2, v3

    .line 59
    move-object v3, v4

    .line 60
    move-object v4, v5

    .line 61
    move-object v5, v7

    .line 62
    invoke-direct/range {v0 .. v5}, Lm0/h;-><init>(Lq3/g;Landroid/content/Context;Lk2/f;Lm0/g;Lkotlin/jvm/functions/Function1;)V

    .line 63
    .line 64
    .line 65
    return-object v6
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lm1/d$c$M1;->a()Lm0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
