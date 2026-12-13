.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b;->a(LN4/b0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/d0;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/d0;",
        "Le7/E;",
        "a",
        "(LN4/d0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LI2/w$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;


# direct methods
.method public constructor <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/b<",
            "LI2/w$b;",
            ">;",
            "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a;->e:LC5/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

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
.method public final a(LN4/d0;)V
    .locals 4

    .line 1
    const-string v0, "$this$remove"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lkotlin/jvm/internal/E;

    .line 7
    .line 8
    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 9
    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    iput v1, v0, Lkotlin/jvm/internal/E;->e:I

    .line 13
    .line 14
    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$a;->e:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$a;

    .line 15
    .line 16
    invoke-virtual {p1, v1}, LN4/a0;->i(Lkotlin/jvm/functions/Function1;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a;->e:LC5/b;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 24
    .line 25
    invoke-direct {v1, v2, v3, v0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$b;-><init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/E;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v1}, LN4/a0;->a(Lkotlin/jvm/functions/Function1;)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$c;

    .line 32
    .line 33
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a;->i:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 34
    .line 35
    invoke-direct {v1, v2, v0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a$c;-><init>(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lkotlin/jvm/internal/E;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v1}, LN4/a0;->j(Lkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, LN4/a0;->f()Li5/d;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    sget v0, Le/l;->vi:I

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Li5/d;->h(I)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/d0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$o$b$a;->a(LN4/d0;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
