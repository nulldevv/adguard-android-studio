.class public final LI2/c0$e;
.super Lkotlin/jvm/internal/r;
.source "UpdateChannelViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/c0;->k(Lcom/adguard/android/storage/UpdateChannel;)V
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
.field public final synthetic e:LI2/c0;

.field public final synthetic i:Lcom/adguard/android/storage/UpdateChannel;


# direct methods
.method public constructor <init>(LI2/c0;Lcom/adguard/android/storage/UpdateChannel;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/c0$e;->e:LI2/c0;

    .line 2
    .line 3
    iput-object p2, p0, LI2/c0$e;->i:Lcom/adguard/android/storage/UpdateChannel;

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
    invoke-virtual {p0}, LI2/c0$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LI2/c0$e;->e:LI2/c0;

    invoke-static {v0}, LI2/c0;->a(LI2/c0;)La1/a;

    move-result-object v0

    invoke-interface {v0}, La1/a;->k2()Lcom/adguard/android/storage/UpdateChannel;

    move-result-object v0

    .line 3
    iget-object v1, p0, LI2/c0$e;->i:Lcom/adguard/android/storage/UpdateChannel;

    if-ne v1, v0, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, LI2/c0$e;->e:LI2/c0;

    invoke-static {v1}, LI2/c0;->a(LI2/c0;)La1/a;

    move-result-object v1

    iget-object v2, p0, LI2/c0$e;->i:Lcom/adguard/android/storage/UpdateChannel;

    invoke-interface {v1, v2}, La1/a;->q3(Lcom/adguard/android/storage/UpdateChannel;)V

    .line 5
    iget-object v1, p0, LI2/c0$e;->e:LI2/c0;

    iget-object v2, p0, LI2/c0$e;->i:Lcom/adguard/android/storage/UpdateChannel;

    invoke-static {v1, v2}, LI2/c0;->b(LI2/c0;Lcom/adguard/android/storage/UpdateChannel;)I

    move-result v2

    iget-object v3, p0, LI2/c0$e;->e:LI2/c0;

    invoke-static {v3, v0}, LI2/c0;->b(LI2/c0;Lcom/adguard/android/storage/UpdateChannel;)I

    move-result v0

    if-ge v2, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-static {v1, v0}, LI2/c0;->d(LI2/c0;Z)V

    .line 6
    iget-object v0, p0, LI2/c0$e;->e:LI2/c0;

    invoke-static {v0}, LI2/c0;->c(LI2/c0;)V

    return-void
.end method
