.class public final LP2/c$g;
.super Lkotlin/jvm/internal/r;
.source "LowLevelPreferencesFallbackUpstreamsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP2/c;->o(Ljava/lang/String;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LP2/c;


# direct methods
.method public constructor <init>(Ljava/lang/String;LP2/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP2/c$g;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LP2/c$g;->i:LP2/c;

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
    invoke-virtual {p0}, LP2/c$g;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LP2/c$g;->e:Ljava/lang/String;

    if-eqz v0, :cond_1

    iget-object v1, p0, LP2/c$g;->i:LP2/c;

    invoke-static {v1, v0}, LP2/c;->e(LP2/c;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    .line 4
    iget-object v2, p0, LP2/c$g;->i:LP2/c;

    invoke-static {v2}, LP2/c;->a(LP2/c;)Ly/c;

    move-result-object v2

    invoke-interface {v2}, Ly/c;->X1()Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    move-result-object v2

    sget-object v3, Lcom/adguard/android/storage/DnsFallbackUpstreamsType;->CustomDns:Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    if-ne v2, v3, :cond_0

    if-eqz v1, :cond_0

    .line 5
    iget-object v1, p0, LP2/c$g;->i:LP2/c;

    invoke-static {v1}, LP2/c;->a(LP2/c;)Ly/c;

    move-result-object v1

    sget-object v2, Lcom/adguard/android/storage/DnsFallbackUpstreamsType;->Automatic:Lcom/adguard/android/storage/DnsFallbackUpstreamsType;

    invoke-interface {v1, v2}, Ly/c;->F3(Lcom/adguard/android/storage/DnsFallbackUpstreamsType;)V

    .line 6
    :cond_0
    iget-object v1, p0, LP2/c$g;->i:LP2/c;

    invoke-static {v1}, LP2/c;->a(LP2/c;)Ly/c;

    move-result-object v1

    invoke-interface {v1, v0}, Ly/c;->D4(Ljava/util/List;)Z

    :cond_1
    return-void
.end method
