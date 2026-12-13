.class public final LV2/l$q;
.super Lkotlin/jvm/internal/r;
.source "RecentActivityViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV2/l;->d0(LG/n$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV2/l$q$c;
    }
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
.field public final synthetic e:LG/n$d;

.field public final synthetic i:LV2/l;


# direct methods
.method public constructor <init>(LG/n$d;LV2/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV2/l$q;->e:LG/n$d;

    .line 2
    .line 3
    iput-object p2, p0, LV2/l$q;->i:LV2/l;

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
    invoke-virtual {p0}, LV2/l$q;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LV2/l$q;->e:LG/n$d;

    sget-object v1, LV2/l$q$c;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, LV2/l$q;->i:LV2/l;

    invoke-static {v0}, LV2/l;->v(LV2/l;)Lf5/a;

    move-result-object v0

    sget-object v1, LV2/l$q$b;->e:LV2/l$q$b;

    .line 4
    iget-object v2, p0, LV2/l$q;->i:LV2/l;

    invoke-static {v2}, LV2/l;->q(LV2/l;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, LV2/l;->o(LV2/l;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;

    move-result-object v2

    .line 5
    invoke-virtual {v0, v1, v2}, Lf5/a;->e(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    .line 6
    :cond_1
    new-instance v0, LV2/l$h$d;

    .line 7
    iget-object v1, p0, LV2/l$q;->e:LG/n$d;

    invoke-virtual {v1}, LG/n$d;->getFileName()Ljava/lang/String;

    move-result-object v1

    .line 8
    iget-object v2, p0, LV2/l$q;->e:LG/n$d;

    invoke-virtual {v2}, LG/n$d;->getUri()Landroid/net/Uri;

    move-result-object v2

    .line 9
    invoke-direct {v0, v1, v2}, LV2/l$h$d;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 10
    iget-object v1, p0, LV2/l$q;->i:LV2/l;

    invoke-static {v1}, LV2/l;->v(LV2/l;)Lf5/a;

    move-result-object v1

    new-instance v2, LV2/l$q$a;

    invoke-direct {v2, v0}, LV2/l$q$a;-><init>(LV2/l$h$d;)V

    .line 11
    iget-object v0, p0, LV2/l$q;->i:LV2/l;

    invoke-static {v0}, LV2/l;->q(LV2/l;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, LV2/l;->o(LV2/l;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;

    move-result-object v0

    .line 12
    invoke-virtual {v1, v2, v0}, Lf5/a;->e(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V

    :goto_0
    return-void
.end method
