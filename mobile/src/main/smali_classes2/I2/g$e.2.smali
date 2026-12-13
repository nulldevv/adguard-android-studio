.class public final LI2/g$e;
.super Lkotlin/jvm/internal/r;
.source "AllowListViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/g;->k()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke",
        "()Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:LI2/g;


# direct methods
.method public constructor <init>(LI2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/g$e;->e:LI2/g;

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
.method public final invoke()Ljava/lang/Boolean;
    .locals 2

    .line 2
    iget-object v0, p0, LI2/g$e;->e:LI2/g;

    invoke-static {v0}, LI2/g;->e(LI2/g;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    invoke-interface {v0}, Lcom/adguard/android/management/filtering/a;->x3()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LI2/g$e;->e:LI2/g;

    invoke-static {v1}, LI2/g;->e(LI2/g;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    invoke-interface {v1}, Lcom/adguard/android/management/filtering/a;->D8()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    .line 3
    :cond_0
    iget-object v0, p0, LI2/g$e;->e:LI2/g;

    invoke-static {v0}, LI2/g;->e(LI2/g;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, LI2/g$e;->e:LI2/g;

    invoke-static {v1}, LI2/g;->e(LI2/g;)Lcom/adguard/android/management/filtering/a;

    move-result-object v1

    invoke-interface {v1}, Lcom/adguard/android/management/filtering/a;->D8()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->R1(Ljava/lang/String;)V

    .line 4
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI2/g$e;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
