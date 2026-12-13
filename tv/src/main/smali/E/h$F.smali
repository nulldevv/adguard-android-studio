.class public final LE/h$F;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE/h;->serialize(Lf3/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lf3/b;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lf3/b;",
        "view",
        "Lm6/E;",
        "a",
        "(Lf3/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LE/h;


# direct methods
.method public constructor <init>(LE/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE/h$F;->e:LE/h;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Lf3/b;)V
    .locals 3

    .line 1
    const-string/jumbo v0, "view"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LE/h;->e:LE/h$i;

    .line 8
    .line 9
    iget-object v1, p0, LE/h$F;->e:LE/h;

    .line 10
    .line 11
    check-cast v1, LE/h$g;

    .line 12
    .line 13
    invoke-virtual {v1}, LE/h$g;->c()LE/n;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, p1, v1}, LE/h$i;->m(LE/h$i;Lf3/b;LE/n;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, LE/h$F;->e:LE/h;

    .line 21
    .line 22
    check-cast v0, LE/h$g;

    .line 23
    .line 24
    invoke-virtual {v0}, LE/h$g;->b()Ljava/util/EnumSet;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {v0}, Ln6/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, LE/h$F$a;->e:LE/h$F$a;

    .line 36
    .line 37
    const-string v2, "requestBlockedReason"

    .line 38
    .line 39
    invoke-interface {p1, v2, v0, v1}, Lf3/b;->e(Ljava/lang/String;Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-object v0, p0, LE/h$F;->e:LE/h;

    .line 43
    .line 44
    check-cast v0, LE/h$g;

    .line 45
    .line 46
    invoke-virtual {v0}, LE/h$g;->a()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    const-string v1, "requestBlockedByBrowsingSecurityModule"

    .line 55
    .line 56
    invoke-interface {p1, v1, v0}, Lf3/b;->l(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 57
    .line 58
    .line 59
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lf3/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LE/h$F;->a(Lf3/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
