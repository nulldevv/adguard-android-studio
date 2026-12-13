.class public final Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b;->a(LE4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/i;",
        "Le7/E;",
        "b",
        "(LE4/i;)V"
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
            "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:I

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/G;ILcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/G<",
            "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;",
            ">;I",
            "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;->e:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iput p2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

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

.method public static synthetic a(Lkotlin/jvm/internal/G;ILcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ly4/p;LD4/j;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;->c(Lkotlin/jvm/internal/G;ILcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ly4/p;LD4/j;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lkotlin/jvm/internal/G;ILcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Ly4/p;LD4/j;)V
    .locals 1

    .line 1
    const-string v0, "$selectedType"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "this$0"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "dialog"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "<anonymous parameter 1>"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;

    .line 24
    .line 25
    sget-object p4, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a$a;->a:[I

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    aget p0, p4, p0

    .line 32
    .line 33
    const/4 p4, 0x1

    .line 34
    if-eq p0, p4, :cond_2

    .line 35
    .line 36
    const/4 p1, 0x2

    .line 37
    if-eq p0, p1, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x3

    .line 40
    if-eq p0, p1, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;->Userstyle:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;

    .line 44
    .line 45
    invoke-static {p2, p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->O(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V

    .line 46
    .line 47
    .line 48
    invoke-interface {p3}, Ly4/d;->dismiss()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    sget-object p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;->Userscript:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;

    .line 53
    .line 54
    invoke-static {p2, p0}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;->O(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {p3}, Ly4/d;->dismiss()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-interface {p3, p1}, Ly4/p;->e(I)V

    .line 62
    .line 63
    .line 64
    :goto_0
    return-void
.end method


# virtual methods
.method public final b(LE4/i;)V
    .locals 4

    .line 1
    const-string v0, "$this$positive"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LE4/i;->c()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->St:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;->e:Lkotlin/jvm/internal/G;

    .line 16
    .line 17
    iget v1, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;->i:I

    .line 18
    .line 19
    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;->j:Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;

    .line 20
    .line 21
    new-instance v3, LW1/F0;

    .line 22
    .line 23
    invoke-direct {v3, v0, v1, v2}, LW1/F0;-><init>(Lkotlin/jvm/internal/G;ILcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v3}, LE4/i;->d(Ly4/d$b;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$w$a$b$a;->b(LE4/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
