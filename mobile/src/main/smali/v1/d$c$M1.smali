.class public final Lv1/d$c$M1;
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
        "Lr0/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lr0/a;",
        "a",
        "()Lr0/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lv3/e;

.field public final synthetic i:Lv3/g;


# direct methods
.method public constructor <init>(Lv3/e;Lv3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$c$M1;->e:Lv3/e;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$M1;->i:Lv3/g;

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
.method public final a()Lr0/a;
    .locals 8

    .line 1
    new-instance v6, Lr0/h;

    .line 2
    .line 3
    iget-object v0, p0, Lv1/d$c$M1;->e:Lv3/e;

    .line 4
    .line 5
    const-class v1, Ln4/g;

    .line 6
    .line 7
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {v0, v1, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    move-object v1, v0

    .line 17
    check-cast v1, Ln4/g;

    .line 18
    .line 19
    iget-object v0, p0, Lv1/d$c$M1;->i:Lv3/g;

    .line 20
    .line 21
    invoke-virtual {v0}, Lv3/g;->a()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    iget-object v0, p0, Lv1/d$c$M1;->e:Lv3/e;

    .line 26
    .line 27
    const-class v4, Lf3/f;

    .line 28
    .line 29
    invoke-static {v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-virtual {v0, v4, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    move-object v4, v0

    .line 38
    check-cast v4, Lf3/f;

    .line 39
    .line 40
    iget-object v0, p0, Lv1/d$c$M1;->e:Lv3/e;

    .line 41
    .line 42
    const-class v5, Lr0/g;

    .line 43
    .line 44
    invoke-static {v5}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    invoke-virtual {v0, v5, v2}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    move-object v5, v0

    .line 53
    check-cast v5, Lr0/g;

    .line 54
    .line 55
    sget-object v7, Lv1/d$c$M1$a;->e:Lv1/d$c$M1$a;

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
    invoke-direct/range {v0 .. v5}, Lr0/h;-><init>(Ln4/g;Landroid/content/Context;Lf3/f;Lr0/g;Lkotlin/jvm/functions/Function1;)V

    .line 63
    .line 64
    .line 65
    return-object v6
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/d$c$M1;->a()Lr0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
