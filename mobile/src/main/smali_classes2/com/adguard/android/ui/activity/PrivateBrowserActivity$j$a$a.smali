.class public final Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a$a;
.super Lkotlin/jvm/internal/r;
.source "PrivateBrowserActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a;->a(LD4/g;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

.field public final synthetic i:Lz/e;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a$a;->e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a$a;->i:Lz/e;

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

.method public static synthetic a(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;LD4/j;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a$a;->c(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;Ly4/b;LD4/j;)V
    .locals 1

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
    const-string v0, "progress"

    .line 17
    .line 18
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p0, p2}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->R(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Ly4/b;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p3}, LD4/j;->start()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->d0()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    sget-object p3, Lz/d;->BrowserClearDataClick:Lz/d;

    .line 32
    .line 33
    invoke-virtual {p2, p3, p1}, LM5/a;->a(LJ3/g;LJ3/k;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->d0()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->U()V

    .line 41
    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final b(LD4/e;)V
    .locals 3

    .line 1
    const-string v0, "$this$negative"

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
    sget v1, Le/l;->Mz:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LD4/e;->c()Li5/d;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget v1, Le/l;->Nz:I

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a$a;->e:Lcom/adguard/android/ui/activity/PrivateBrowserActivity;

    .line 25
    .line 26
    iget-object v1, p0, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a$a;->i:Lz/e;

    .line 27
    .line 28
    new-instance v2, LN1/s;

    .line 29
    .line 30
    invoke-direct {v2, v0, v1}, LN1/s;-><init>(Lcom/adguard/android/ui/activity/PrivateBrowserActivity;Lz/e;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v2}, LD4/e;->e(Ly4/d$b;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity$j$a$a;->b(LD4/e;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
