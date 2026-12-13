.class public final LV1/e$c;
.super Lkotlin/jvm/internal/r;
.source "BasePaywallFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV1/e;->y()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/T$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LI2/T$b;",
        "it",
        "Le7/E;",
        "a",
        "(LI2/T$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LV1/e;


# direct methods
.method public constructor <init>(LV1/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV1/e$c;->e:LV1/e;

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
.method public final a(LI2/T$b;)V
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, LI2/T$b$b;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object p1, p0, LV1/e$c;->e:LV1/e;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    iget-object v1, p0, LV1/e$c;->e:LV1/e;

    .line 20
    .line 21
    invoke-virtual {v1}, LV1/e;->u()Lz/e;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, LV1/e$c$a;

    .line 26
    .line 27
    iget-object v3, p0, LV1/e$c;->e:LV1/e;

    .line 28
    .line 29
    invoke-direct {v2, v3}, LV1/e$c$a;-><init>(LV1/e;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1, v0, v1, v2}, Lw2/i;->b(Lw2/d;Landroid/app/Activity;Lz/e;Lt7/a;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    instance-of v0, p1, LI2/T$b$a;

    .line 37
    .line 38
    if-eqz v0, :cond_2

    .line 39
    .line 40
    iget-object v0, p0, LV1/e$c;->e:LV1/e;

    .line 41
    .line 42
    check-cast p1, LI2/T$b$a;

    .line 43
    .line 44
    invoke-static {v0, p1}, LV1/e;->p(LV1/e;LI2/T$b$a;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LV1/e$c;->e:LV1/e;

    .line 48
    .line 49
    invoke-virtual {p1}, LI2/T$b$a;->g()LI2/T$d;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-static {v0, p1}, LV1/e;->s(LV1/e;LI2/T$d;)LV1/e$a;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-static {v0, p1}, LV1/e;->q(LV1/e;LV1/e$a;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, LV1/e$c;->e:LV1/e;

    .line 61
    .line 62
    invoke-static {p1}, LV1/e;->l(LV1/e;)LV1/e$a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-virtual {p1, v0}, LV1/e;->D(LV1/e$a;)Le7/E;

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, LV1/e$c;->e:LV1/e;

    .line 70
    .line 71
    invoke-static {p1}, LV1/e;->o(LV1/e;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/T$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LV1/e$c;->a(LI2/T$b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
