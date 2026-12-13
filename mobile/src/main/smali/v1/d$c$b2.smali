.class public final Lv1/d$c$b2;
.super Lkotlin/jvm/internal/r;
.source "BaseRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv1/d$c;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LF3/e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LF3/e;",
        "a",
        "()LF3/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/g;

.field public final synthetic i:Lv3/e;


# direct methods
.method public constructor <init>(Lv3/g;Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$c$b2;->e:Lv3/g;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$b2;->i:Lv3/e;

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
.method public final a()LF3/e;
    .locals 8

    .line 1
    new-instance v7, LF3/e;

    .line 2
    .line 3
    iget-object v0, p0, Lv1/d$c$b2;->e:Lv3/g;

    .line 4
    .line 5
    invoke-virtual {v0}, Lv3/g;->a()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v0, p0, Lv1/d$c$b2;->i:Lv3/e;

    .line 10
    .line 11
    const-class v2, Lm3/e;

    .line 12
    .line 13
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-virtual {v0, v2, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    move-object v2, v0

    .line 23
    check-cast v2, Lm3/e;

    .line 24
    .line 25
    iget-object v0, p0, Lv1/d$c$b2;->i:Lv3/e;

    .line 26
    .line 27
    const-class v4, Lm3/N;

    .line 28
    .line 29
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v0, v4, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v3, v0

    .line 38
    check-cast v3, Lm3/N;

    .line 39
    .line 40
    const/16 v5, 0x8

    .line 41
    .line 42
    const/4 v6, 0x0

    .line 43
    const/4 v4, 0x0

    .line 44
    move-object v0, v7

    .line 45
    invoke-direct/range {v0 .. v6}, LF3/e;-><init>(Landroid/content/Context;Lm3/e;Lm3/N;LF3/i;ILkotlin/jvm/internal/h;)V

    .line 46
    .line 47
    .line 48
    return-object v7
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/d$c$b2;->a()LF3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
