.class public final LW3/c$c$n;
.super Lkotlin/jvm/internal/r;
.source "CommonRespawnConfigurator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW3/c$c;->a(Lv3/e;Lv3/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LJ3/v;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LJ3/v;",
        "a",
        "()LJ3/v;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LW3/c;

.field public final synthetic i:Lv3/e;


# direct methods
.method public constructor <init>(LW3/c;Lv3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW3/c$c$n;->e:LW3/c;

    .line 2
    .line 3
    iput-object p2, p0, LW3/c$c$n;->i:Lv3/e;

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
.method public final a()LJ3/v;
    .locals 3

    .line 1
    iget-object v0, p0, LW3/c$c$n;->e:LW3/c;

    .line 2
    .line 3
    iget-object v1, p0, LW3/c$c$n;->i:Lv3/e;

    .line 4
    .line 5
    invoke-virtual {v0}, LW3/c;->u()Lv3/g;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v0, v1, v2}, LW3/c;->h(Lv3/e;Lv3/g;)LJ3/v;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LW3/c$c$n;->a()LJ3/v;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
