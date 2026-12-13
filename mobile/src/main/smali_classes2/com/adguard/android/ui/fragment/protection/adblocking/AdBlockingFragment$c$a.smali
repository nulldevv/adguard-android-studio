.class public final Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;
.super Lkotlin/jvm/internal/r;
.source "AdBlockingFragment.kt"

# interfaces
.implements Lt7/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;ZLX4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/o<",
        "LN4/e0$a;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;",
        "LN4/P$b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0008\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n\u00a2\u0006\u0004\u0008\u0008\u0010\t"
    }
    d2 = {
        "LN4/e0$a;",
        "LN4/e0;",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;",
        "view",
        "LN4/P$b;",
        "LN4/P;",
        "<anonymous parameter 1>",
        "Le7/E;",
        "b",
        "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX4/a;

.field public final synthetic i:Z

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;


# direct methods
.method public constructor <init>(LX4/a;ZLcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->e:LX4/a;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->c(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final c(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;Landroid/view/View;)V
    .locals 2

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p1, Le/f;->d:I

    .line 7
    .line 8
    new-instance v0, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;->K()Lz/e;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v0, v1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {p0, p1, v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;->E(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;ILandroid/os/Bundle;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V
    .locals 1

    .line 1
    const-string v0, "$this$null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "view"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "<anonymous parameter 1>"

    .line 12
    .line 13
    invoke-static {p3, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->e:LX4/a;

    .line 17
    .line 18
    sget p3, Le/e;->z1:I

    .line 19
    .line 20
    sget v0, Le/e;->A1:I

    .line 21
    .line 22
    invoke-static {p2, p1, p3, v0}, LX4/b;->i(Lp5/a;LX4/a;II)V

    .line 23
    .line 24
    .line 25
    sget p1, Le/l;->v0:I

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleTitle(I)V

    .line 28
    .line 29
    .line 30
    sget p1, Le/l;->r0:I

    .line 31
    .line 32
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setMiddleSummary(I)V

    .line 33
    .line 34
    .line 35
    sget p1, Le/l;->v0:I

    .line 36
    .line 37
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->setSwitchTalkback(I)V

    .line 38
    .line 39
    .line 40
    iget-boolean p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->i:Z

    .line 41
    .line 42
    new-instance p3, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a$a;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

    .line 45
    .line 46
    invoke-direct {p3, v0}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a$a;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p1, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;->u(ZLkotlin/jvm/functions/Function1;)V

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->e:LX4/a;

    .line 53
    .line 54
    invoke-static {p2, p1}, LX4/b;->h(Lp5/m;LX4/a;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->j:Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;

    .line 58
    .line 59
    new-instance p3, Le2/b;

    .line 60
    .line 61
    invoke-direct {p3, p1}, Le2/b;-><init>(Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructBase;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/e0$a;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;

    .line 4
    .line 5
    check-cast p3, LN4/P$b;

    .line 6
    .line 7
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment$c$a;->b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
