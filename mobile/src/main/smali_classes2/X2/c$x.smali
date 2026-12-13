.class public final LX2/c$x;
.super Lkotlin/jvm/internal/r;
.source "UserRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX2/c;->L(LX2/a;Landroid/net/Uri;)LX2/c$g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LX2/c$g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LX2/c$g;",
        "a",
        "()LX2/c$g;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX2/c;

.field public final synthetic i:LX2/a;

.field public final synthetic j:Landroid/net/Uri;


# direct methods
.method public constructor <init>(LX2/c;LX2/a;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX2/c$x;->e:LX2/c;

    .line 2
    .line 3
    iput-object p2, p0, LX2/c$x;->i:LX2/a;

    .line 4
    .line 5
    iput-object p3, p0, LX2/c$x;->j:Landroid/net/Uri;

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
.method public final a()LX2/c$g;
    .locals 5

    .line 1
    iget-object v0, p0, LX2/c$x;->e:LX2/c;

    .line 2
    .line 3
    invoke-static {v0}, LX2/c;->k(LX2/c;)LX2/c$f;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LX2/c$x;->i:LX2/a;

    .line 8
    .line 9
    iget-object v2, p0, LX2/c$x;->j:Landroid/net/Uri;

    .line 10
    .line 11
    invoke-virtual {v0, v1, v2}, LX2/c$f;->e(LX2/a;Landroid/net/Uri;)LX2/c$g;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, LX2/c$x;->e:LX2/c;

    .line 16
    .line 17
    iget-object v2, p0, LX2/c$x;->i:LX2/a;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x2

    .line 21
    invoke-static {v1, v2, v3, v4, v3}, LX2/c;->Q(LX2/c;LX2/a;Lw3/c;ILjava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX2/c$x;->a()LX2/c$g;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
