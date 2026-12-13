.class public final Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$b;
.super Lkotlin/jvm/internal/r;
.source "FilterRequestsFragment.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e;->a(LN4/J;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LN4/H;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LN4/H;",
        "Le7/E;",
        "a",
        "(LN4/H;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$b;->e:Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(LN4/H;)V
    .locals 8

    .line 1
    const-string v0, "$this$divider"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LN4/H;->d()LN4/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-class v1, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$l;

    .line 11
    .line 12
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-class v3, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$c;

    .line 17
    .line 18
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    const/4 v5, 0x2

    .line 23
    new-array v6, v5, [Lkotlin/reflect/KClass;

    .line 24
    .line 25
    const/4 v7, 0x0

    .line 26
    aput-object v2, v6, v7

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    aput-object v4, v6, v2

    .line 30
    .line 31
    invoke-static {v6}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v0, v4}, LN4/d;->g(Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, LN4/H;->c()LN4/d;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    new-array v3, v5, [Lkotlin/reflect/KClass;

    .line 51
    .line 52
    aput-object v0, v3, v7

    .line 53
    .line 54
    aput-object v1, v3, v2

    .line 55
    .line 56
    invoke-static {v3}, Lf7/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {p1, v0}, LN4/d;->g(Ljava/util/List;)V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LN4/H;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/statistics/FilterRequestsFragment$e$b;->a(LN4/H;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
