.class public final LS7/l$b;
.super Lkotlin/jvm/internal/r;
.source "ErasedOverridabilityCondition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS7/l;->b(LJ7/a;LJ7/a;LJ7/e;)Lm8/g$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LJ7/k0;",
        "LA8/G;",
        ">;"
    }
.end annotation


# static fields
.field public static final e:LS7/l$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LS7/l$b;

    .line 2
    .line 3
    invoke-direct {v0}, LS7/l$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS7/l$b;->e:LS7/l$b;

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
.method public final a(LJ7/k0;)LA8/G;
    .locals 0

    .line 1
    invoke-interface {p1}, LJ7/j0;->getType()LA8/G;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LJ7/k0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS7/l$b;->a(LJ7/k0;)LA8/G;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
