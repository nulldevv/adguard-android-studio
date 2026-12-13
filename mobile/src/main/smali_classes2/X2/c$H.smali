.class public final LX2/c$H;
.super Lkotlin/jvm/internal/r;
.source "UserRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX2/c;->d0(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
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

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(LX2/c;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LX2/c$H;->e:LX2/c;

    .line 2
    .line 3
    iput-boolean p2, p0, LX2/c$H;->i:Z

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX2/c$H;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LX2/c$H;->e:LX2/c;

    invoke-static {v0}, LX2/c;->f(LX2/c;)Ly/c;

    move-result-object v0

    iget-boolean v1, p0, LX2/c$H;->i:Z

    invoke-interface {v0, v1}, Ly/c;->j2(Z)V

    .line 3
    iget-object v0, p0, LX2/c$H;->e:LX2/c;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-static {v0, v1, v2, v1}, LX2/c;->S(LX2/c;Lw3/c;ILjava/lang/Object;)V

    return-void
.end method
