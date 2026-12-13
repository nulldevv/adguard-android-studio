.class public final LI2/D$n;
.super Lkotlin/jvm/internal/r;
.source "FirewallNotificationsSettingsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/D;->p(IZ)V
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
.field public final synthetic e:LI2/D;

.field public final synthetic i:I

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LI2/D;IZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/D$n;->e:LI2/D;

    .line 2
    .line 3
    iput p2, p0, LI2/D$n;->i:I

    .line 4
    .line 5
    iput-boolean p3, p0, LI2/D$n;->j:Z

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
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/D$n;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/D$n;->e:LI2/D;

    invoke-static {v0}, LI2/D;->c(LI2/D;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/D$n;->i:I

    iget-boolean v2, p0, LI2/D$n;->j:Z

    invoke-interface {v0, v1, v2}, LH/x;->M6(IZ)Lm3/s;

    move-result-object v0

    invoke-virtual {v0}, Lm3/s;->c()Ljava/lang/Object;

    .line 3
    iget-object v0, p0, LI2/D$n;->e:LI2/D;

    invoke-static {v0}, LI2/D;->c(LI2/D;)LH/x;

    move-result-object v0

    iget v1, p0, LI2/D$n;->i:I

    invoke-interface {v0, v1}, LH/x;->P7(I)V

    .line 4
    iget-object v0, p0, LI2/D$n;->e:LI2/D;

    invoke-static {v0}, LI2/D;->d(LI2/D;)V

    return-void
.end method
