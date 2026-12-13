.class public final Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;
.super Lkotlin/jvm/internal/r;
.source "TvAdBlockingFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a;->b(Lb2/b$a;)V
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
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Lm6/E;",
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;

.field public final synthetic i:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

.field public final synthetic j:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

.field public final synthetic k:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->e:Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;->n(Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment;)Lb2/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lb2/b;->d(Z)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->i:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 11
    .line 12
    const-string v1, "$basicProtectionSwitch"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, LU3/b;->d(Z)LU3/a;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-static {v0, v1}, LU3/b;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LU3/a;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->j:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 25
    .line 26
    const-string v1, "$allowListSwitch"

    .line 27
    .line 28
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-static {p1}, LU3/b;->d(Z)LU3/a;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v0, v1}, LU3/b;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LU3/a;)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->k:Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;

    .line 39
    .line 40
    const-string v1, "$userRulesSwitch"

    .line 41
    .line 42
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p1}, LU3/b;->d(Z)LU3/a;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {v0, p1}, LU3/b;->b(Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;LU3/a;)V

    .line 50
    .line 51
    .line 52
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/tv/protection/adblocking/TvAdBlockingFragment$a$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 11
    .line 12
    return-object p1
.end method
