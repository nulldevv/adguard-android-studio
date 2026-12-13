.class public final Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b$a;
.super Lkotlin/jvm/internal/r;
.source "RoutingModeFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b;->a(LD4/g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/e;",
        "Le7/E;",
        "b",
        "(LD4/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b$a;->i:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;Ly4/b;LD4/j;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b$a;->c(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;Ly4/b;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;Ly4/b;LD4/j;)V
    .locals 6

    .line 1
    const-string v0, "$input"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$0"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dialog"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 1>"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p3, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p3, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 24
    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    invoke-virtual {p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    if-eqz p3, :cond_0

    .line 32
    .line 33
    invoke-static {p3}, LN8/o;->m(Ljava/lang/String;)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 p3, 0x0

    .line 39
    :goto_0
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;->D(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)LS2/h;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0, p3}, LS2/h;->c(Ljava/lang/Integer;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_2

    .line 48
    .line 49
    iget-object p0, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 52
    .line 53
    if-eqz p0, :cond_1

    .line 54
    .line 55
    sget v1, Le/l;->Sg:I

    .line 56
    .line 57
    const-wide/16 p2, 0x51

    .line 58
    .line 59
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    const-wide/32 v2, 0xffff

    .line 64
    .line 65
    .line 66
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    filled-new-array {p2, p3}, [Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    const/4 v4, 0x4

    .line 75
    const/4 v5, 0x0

    .line 76
    const/4 v3, 0x0

    .line 77
    move-object v0, p1

    .line 78
    invoke-static/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->e(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    const/4 p2, 0x1

    .line 83
    invoke-virtual {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->z(Ljava/lang/CharSequence;I)V

    .line 84
    .line 85
    .line 86
    :cond_1
    return-void

    .line 87
    :cond_2
    if-eqz p3, :cond_3

    .line 88
    .line 89
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;->D(Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)LS2/h;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1, p0}, LS2/h;->f(I)V

    .line 98
    .line 99
    .line 100
    :cond_3
    invoke-interface {p2}, Ly4/d;->dismiss()V

    .line 101
    .line 102
    .line 103
    return-void
.end method


# virtual methods
.method public final b(LD4/e;)V
    .locals 3

    .line 1
    const-string v0, "$this$positive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LD4/e;->d()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->Tg:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b$a;->e:Lkotlin/jvm/internal/G;

    .line 16
    .line 17
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b$a;->i:Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;

    .line 18
    .line 19
    new-instance v2, LY1/e;

    .line 20
    .line 21
    invoke-direct {v2, v0, v1}, LY1/e;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v2}, LD4/e;->e(Ly4/d$b;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/network/RoutingModeFragment$f$b$a;->b(LD4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
