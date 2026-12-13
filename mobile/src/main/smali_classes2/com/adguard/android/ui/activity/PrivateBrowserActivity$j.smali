.class public final Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j;
.super Lkotlin/jvm/internal/r;
.source "PrivateBrowserActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->t0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LC4/b;",
        "Le7/E;",
        "c",
        "(LC4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j;->e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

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

.method public static synthetic a(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j;->e(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j;->d(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;)V
    .locals 2

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$privateBrowserClearDataScreenPage"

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->d0()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lz/e;->PrivateBrowserScreen:Lz/e;

    .line 21
    .line 22
    invoke-virtual {v0, p1, v1}, LM5/a;->b(LJ3/k;LJ3/k;)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0, p2}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->P(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public static final e(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "it"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->N(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;)Lcom/adguard/android/ui/viewmodel/browser/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lcom/adguard/android/ui/viewmodel/browser/a$n;->a:Lcom/adguard/android/ui/viewmodel/browser/a$n;

    .line 16
    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-static {p0, p1}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->S(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lcom/adguard/android/ui/viewmodel/browser/a;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method


# virtual methods
.method public final c(LC4/b;)V
    .locals 4

    .line 1
    const-string v0, "$this$defaultDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lz/e;->PrivateBrowserClearDataScreen:Lz/e;

    .line 7
    .line 8
    sget v1, Le/g;->K:I

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x2

    .line 12
    invoke-static {p1, v1, v2, v3, v2}, LC4/b;->E(LC4/b;ILkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sget v2, Le/l;->Pz:I

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Li5/d;->h(I)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, LC4/a;->o()LC4/f;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    sget v2, Le/l;->Oz:I

    .line 29
    .line 30
    invoke-virtual {v1, v2}, LC4/f;->g(I)V

    .line 31
    .line 32
    .line 33
    new-instance v1, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j;->e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

    .line 36
    .line 37
    invoke-direct {v1, v2, v0}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a;-><init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1}, LC4/b;->A(Lkotlin/jvm/functions/Function1;)V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j;->e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

    .line 44
    .line 45
    new-instance v2, LN1/q;

    .line 46
    .line 47
    invoke-direct {v2, v1, v0}, LN1/q;-><init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v2}, LC4/a;->x(Ly4/d$f;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j;->e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

    .line 54
    .line 55
    new-instance v1, LN1/r;

    .line 56
    .line 57
    invoke-direct {v1, v0}, LN1/r;-><init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v1}, LC4/a;->w(Ly4/d$c;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j;->c(LC4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
