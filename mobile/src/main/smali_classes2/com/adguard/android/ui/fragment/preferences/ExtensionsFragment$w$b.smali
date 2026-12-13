.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w;->c(LC4/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LF4/c;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LF4/c;",
        "Le7/E;",
        "a",
        "(LF4/c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

.field public final synthetic i:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/net/Uri;",
            "Le7/E;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "LC/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/internal/G;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;",
            "Lkotlin/jvm/internal/G<",
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/net/Uri;",
            "Le7/E;",
            ">;>;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/internal/G<",
            "LC/a;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->i:Lkotlin/jvm/internal/G;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->k:Lkotlin/jvm/internal/G;

    .line 8
    .line 9
    iput p5, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->l:I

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
.method public final a(LF4/c;)V
    .locals 5

    .line 1
    const-string v0, "$this$defaultAct"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LF4/c;->j()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->Zh:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, LF4/c;->h()LC4/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b$a;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 22
    .line 23
    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b$a;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, LC4/f;->i(Lkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lkotlin/jvm/internal/G;

    .line 30
    .line 31
    invoke-direct {v0}, Lkotlin/jvm/internal/G;-><init>()V

    .line 32
    .line 33
    .line 34
    sget v1, Le/g;->o:I

    .line 35
    .line 36
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b$b;

    .line 37
    .line 38
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->i:Lkotlin/jvm/internal/G;

    .line 39
    .line 40
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->j:Ljava/lang/String;

    .line 41
    .line 42
    invoke-direct {v2, v0, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b$b;-><init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1, v2}, LF4/c;->e(ILkotlin/jvm/functions/Function1;)V

    .line 46
    .line 47
    .line 48
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b$c;

    .line 49
    .line 50
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 51
    .line 52
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->k:Lkotlin/jvm/internal/G;

    .line 53
    .line 54
    iget v4, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->l:I

    .line 55
    .line 56
    invoke-direct {v1, v0, v2, v3, v4}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b$c;-><init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/G;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v1}, LF4/c;->d(Lkotlin/jvm/functions/Function1;)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LF4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$b;->a(LF4/c;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
