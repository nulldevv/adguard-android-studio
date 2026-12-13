.class public final Lv1/d$c$j0;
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
        "Lr0/i;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lr0/i;",
        "a",
        "()Lr0/i;"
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

.field public final synthetic i:Lv1/d;

.field public final synthetic j:Lv3/g;


# direct methods
.method public constructor <init>(Lv3/e;Lv1/d;Lv3/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv1/d$c$j0;->e:Lv3/e;

    .line 2
    .line 3
    iput-object p2, p0, Lv1/d$c$j0;->i:Lv1/d;

    .line 4
    .line 5
    iput-object p3, p0, Lv1/d$c$j0;->j:Lv3/g;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lr0/i;
    .locals 5

    .line 1
    new-instance v0, Lr0/j;

    .line 2
    .line 3
    iget-object v1, p0, Lv1/d$c$j0;->e:Lv3/e;

    .line 4
    .line 5
    const-class v2, Ln4/g;

    .line 6
    .line 7
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, v3}, Lv3/e;->b(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ln4/g;

    .line 17
    .line 18
    new-instance v2, Lo4/c$a;

    .line 19
    .line 20
    iget-object v3, p0, Lv1/d$c$j0;->i:Lv1/d;

    .line 21
    .line 22
    invoke-virtual {v3}, LW3/c;->u()Lv3/g;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    invoke-virtual {v3}, Lv3/g;->b()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    iget-object v4, p0, Lv1/d$c$j0;->j:Lv3/g;

    .line 31
    .line 32
    invoke-virtual {v4}, Lv3/g;->a()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object v4

    .line 36
    invoke-direct {v2, v3, v4}, Lo4/c$a;-><init>(Ljava/lang/String;Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v1, v2}, Ln4/g;->e(Lo4/c;)Lo4/b;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-direct {v0, v1}, Lr0/j;-><init>(Lo4/b;)V

    .line 44
    .line 45
    .line 46
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lv1/d$c$j0;->a()Lr0/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
