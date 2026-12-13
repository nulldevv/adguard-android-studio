.class public final LI2/Z$c;
.super Lkotlin/jvm/internal/r;
.source "TrackingProtectionClientHelloViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/Z;->e()V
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
.field public final synthetic e:LI2/Z;


# direct methods
.method public constructor <init>(LI2/Z;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/Z$c;->e:LI2/Z;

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
    invoke-virtual {p0}, LI2/Z$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LI2/Z$c;->e:LI2/Z;

    invoke-static {v0}, LI2/Z;->b(LI2/Z;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    .line 3
    iget-object v2, p0, LI2/Z$c;->e:LI2/Z;

    invoke-static {v2}, LI2/Z;->a(LI2/Z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v2

    invoke-interface {v2}, Lcom/adguard/android/management/filtering/a;->p1()I

    move-result v2

    if-ne v2, v1, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, LI2/Z$c;->e:LI2/Z;

    invoke-static {v1}, LI2/Z;->a(LI2/Z;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/adguard/android/management/filtering/a;->i8(Ljava/lang/Integer;)V

    :cond_1
    return-void
.end method
