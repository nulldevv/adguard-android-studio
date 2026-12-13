.class public final LG/h$i$A;
.super Lkotlin/jvm/internal/r;
.source "FilteringLogEvents.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG/h$i;->G(Lc4/b;Ljava/lang/String;[Lcom/adguard/filter/NativeFilterRule;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "Lc4/b;",
        "Lcom/adguard/filter/NativeFilterRule;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lc4/b;",
        "arrayView",
        "Lcom/adguard/filter/NativeFilterRule;",
        "item",
        "Le7/E;",
        "a",
        "(Lc4/b;Lcom/adguard/filter/NativeFilterRule;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LG/h$i$A;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG/h$i$A;

    .line 2
    .line 3
    invoke-direct {v0}, LG/h$i$A;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/h$i$A;->e:LG/h$i$A;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public final a(Lc4/b;Lcom/adguard/filter/NativeFilterRule;)V
    .locals 1

    .line 1
    const-string v0, "arrayView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "item"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, LG/h$i$A$a;

    .line 12
    .line 13
    invoke-direct {v0, p2}, LG/h$i$A$a;-><init>(Lcom/adguard/filter/NativeFilterRule;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0}, Lc4/b;->n(Lkotlin/jvm/functions/Function1;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lc4/b;

    .line 2
    .line 3
    check-cast p2, Lcom/adguard/filter/NativeFilterRule;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LG/h$i$A;->a(Lc4/b;Lcom/adguard/filter/NativeFilterRule;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Le7/E;->a:Le7/E;

    .line 9
    .line 10
    return-object p1
.end method
