.class public final Lf2/L$r$a$a;
.super Lkotlin/jvm/internal/r;
.source "TabFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/L$r$a;->a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "checked",
        "Le7/E;",
        "a",
        "(Z)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Z

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

.field public final synthetic j:Lf2/L;

.field public final synthetic k:LM4/e;

.field public final synthetic l:Ljava/lang/String;


# direct methods
.method public constructor <init>(ZLcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lf2/L;LM4/e;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lf2/L$r$a$a;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lf2/L$r$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 4
    .line 5
    iput-object p3, p0, Lf2/L$r$a$a;->j:Lf2/L;

    .line 6
    .line 7
    iput-object p4, p0, Lf2/L$r$a$a;->k:LM4/e;

    .line 8
    .line 9
    iput-object p5, p0, Lf2/L$r$a$a;->l:Ljava/lang/String;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lf2/L$r$a$a;->e:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lf2/L$r$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 7
    .line 8
    invoke-virtual {p1, v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;->setCheckedQuietly(Z)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lf2/L$r$a$a;->j:Lf2/L;

    .line 13
    .line 14
    invoke-static {v0}, Lf2/L;->n0(Lf2/L;)Lcom/adguard/android/ui/view/BrowserWebView;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object v2, p0, Lf2/L$r$a$a;->k:LM4/e;

    .line 22
    .line 23
    invoke-virtual {v2}, LM4/e;->e()V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lf2/L$r$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;

    .line 27
    .line 28
    iget-object v3, p0, Lf2/L$r$a$a;->j:Lf2/L;

    .line 29
    .line 30
    invoke-static {v3, p1, v1}, Lf2/L;->r0(Lf2/L;ZZ)I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x0

    .line 36
    invoke-static {v2, v3, v1, v4, v5}, Lp5/l$a;->a(Lp5/l;IZILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object v1, p0, Lf2/L$r$a$a;->j:Lf2/L;

    .line 40
    .line 41
    invoke-virtual {v1}, Lf2/l;->I()Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    iget-object v2, p0, Lf2/L$r$a$a;->l:Ljava/lang/String;

    .line 46
    .line 47
    invoke-virtual {v1, v2, v0, p1}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->h1(Ljava/lang/String;Landroid/webkit/WebView;Z)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lf2/L$r$a$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
