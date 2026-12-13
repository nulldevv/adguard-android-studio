.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->R0(LK2/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LU3/e;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LU3/e;",
        "Le7/E;",
        "a",
        "(LU3/e;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

.field public final synthetic i:LK2/b;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;LK2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->i:LK2/b;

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


# virtual methods
.method public final a(LU3/e;)V
    .locals 2

    .line 1
    const-string v0, "$this$tablePrinter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "Browser Protection Configurations"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LU3/d;->h(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, LU3/d;->e()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->l(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LU0/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->i:LK2/b;

    .line 21
    .line 22
    invoke-virtual {v1}, LK2/b;->c()Lcom/adguard/android/management/filtering/a$c;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, p1, v1}, LU0/a;->g(LU3/e;Lcom/adguard/android/management/filtering/a$c;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1}, LU3/d;->e()V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 33
    .line 34
    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->l(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LU0/a;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->i:LK2/b;

    .line 39
    .line 40
    invoke-virtual {v1}, LK2/b;->b()LC/d$d;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, p1, v1}, LU0/a;->e(LU3/e;LC/d$d;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, LU3/d;->e()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 51
    .line 52
    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->s(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)LU0/b;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->i:LK2/b;

    .line 57
    .line 58
    invoke-virtual {v1}, LK2/b;->d()LI0/d$b$a;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, p1, v1}, LU0/b;->b(LU3/e;LI0/d$b$a;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, LU3/d;->e()V

    .line 66
    .line 67
    .line 68
    new-instance v0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G$a;

    .line 69
    .line 70
    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->i:LK2/b;

    .line 71
    .line 72
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G$a;-><init>(LK2/b;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, v0}, LU3/e;->i(Lt7/a;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LU3/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$G;->a(LU3/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
