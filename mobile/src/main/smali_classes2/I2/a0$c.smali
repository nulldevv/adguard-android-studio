.class public final LI2/a0$c;
.super Lkotlin/jvm/internal/r;
.source "TrackingProtectionProtectAgainstDpiViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/a0;->e()V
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
.field public final synthetic e:LI2/a0;


# direct methods
.method public constructor <init>(LI2/a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/a0$c;->e:LI2/a0;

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
    invoke-virtual {p0}, LI2/a0$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/a0$c;->e:LI2/a0;

    invoke-static {v0}, LI2/a0;->b(LI2/a0;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 3
    iget-object v2, p0, LI2/a0$c;->e:LI2/a0;

    const/4 v3, 0x0

    invoke-static {v2, v3}, LI2/a0;->d(LI2/a0;Ljava/lang/Integer;)V

    .line 4
    iget-object v2, p0, LI2/a0$c;->e:LI2/a0;

    invoke-static {v2}, LI2/a0;->a(LI2/a0;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    invoke-interface {v2}, Lcom/adguard/android/management/filtering/a;->Q0()I

    move-result v2

    if-ne v2, v1, :cond_0

    return-void

    .line 5
    :cond_0
    iget-object v1, p0, LI2/a0$c;->e:LI2/a0;

    invoke-static {v1}, LI2/a0;->a(LI2/a0;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/adguard/android/management/filtering/a;->qa(Ljava/lang/Integer;)V

    :cond_1
    return-void
.end method
