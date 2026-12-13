.class public final LI2/M$g;
.super Lkotlin/jvm/internal/r;
.source "LicenseOrTrialExpiredViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/M;->s()V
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
.field public final synthetic e:LI2/M;


# direct methods
.method public constructor <init>(LI2/M;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/M$g;->e:LI2/M;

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/M$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/M$g;->e:LI2/M;

    invoke-static {v0}, LI2/M;->f(LI2/M;)LR0/c;

    move-result-object v0

    invoke-interface {v0}, LR0/c;->a()LR0/a;

    move-result-object v0

    .line 3
    iget-object v1, p0, LI2/M$g;->e:LI2/M;

    invoke-static {v1}, LI2/M;->h(LI2/M;)Lm3/L;

    move-result-object v1

    new-instance v2, LI2/M$g$a;

    iget-object v3, p0, LI2/M$g;->e:LI2/M;

    invoke-direct {v2, v3, v0}, LI2/M$g$a;-><init>(LI2/M;LR0/a;)V

    invoke-interface {v1, v2}, Lm3/P;->d(Lt7/a;)V

    return-void
.end method
