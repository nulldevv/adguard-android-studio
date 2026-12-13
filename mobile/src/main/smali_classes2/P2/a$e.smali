.class public final LP2/a$e;
.super Lkotlin/jvm/internal/r;
.source "LowLevelPreferencesBlockingModeViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP2/a;->h(Lw3/e;)V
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
.field public final synthetic e:LP2/a;

.field public final synthetic i:Lw3/e;


# direct methods
.method public constructor <init>(LP2/a;Lw3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP2/a$e;->e:LP2/a;

    .line 2
    .line 3
    iput-object p2, p0, LP2/a$e;->i:Lw3/e;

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
    invoke-virtual {p0}, LP2/a$e;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LP2/a$e;->e:LP2/a;

    invoke-static {v0}, LP2/a;->a(LP2/a;)Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v1, p0, LP2/a$e;->e:LP2/a;

    iget-object v2, p0, LP2/a$e;->i:Lw3/e;

    invoke-virtual {v2}, Lw3/e;->a()Lw3/c;

    move-result-object v2

    invoke-static {v1, v0, v2}, LP2/a;->d(LP2/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;)V

    return-void
.end method
