.class public final Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;
.super Lkotlin/jvm/internal/r;
.source "AppLanguageFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a;->a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V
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
        "it",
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:LJ2/a$a;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;


# direct methods
.method public constructor <init>(Ljava/lang/String;LJ2/a$a;Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;->i:LJ2/a$a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;->j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;->e:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;->i:LJ2/a$a;

    .line 4
    .line 5
    invoke-virtual {v0}, LJ2/a$a;->c()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;->j:Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;->H(Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment;)LJ2/a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;->e:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, LJ2/a;->p(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/AppLanguageFragment$b$a$a;->a(Z)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Le7/E;->a:Le7/E;

    .line 11
    .line 12
    return-object p1
.end method
