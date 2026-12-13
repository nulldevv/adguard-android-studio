.class public final Lm5/d$c;
.super Lkotlin/jvm/internal/r;
.source "ChartAdapter.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm5/d;->l(Landroid/graphics/Rect;Ljava/util/List;Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function2<",
        "TP;TP;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0010\u0004\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0010\t\u001a\u00020\u0008\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0000\"\u0014\u0008\u0002\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00018\u00028\u00022\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00018\u00028\u0002H\n\u00a2\u0006\u0004\u0008\t\u0010\n"
    }
    d2 = {
        "",
        "X",
        "Y",
        "Lm5/a;",
        "P",
        "kotlin.jvm.PlatformType",
        "p1",
        "p2",
        "",
        "a",
        "(Lm5/a;Lm5/a;)Ljava/lang/Integer;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:Lm5/d$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lm5/d$c;

    .line 2
    .line 3
    invoke-direct {v0}, Lm5/d$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lm5/d$c;->e:Lm5/d$c;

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
.method public final a(Lm5/a;Lm5/a;)Ljava/lang/Integer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TP;TP;)",
            "Ljava/lang/Integer;"
        }
    .end annotation

    .line 1
    new-instance v0, Lm5/d$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lm5/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lm5/a;->a()Ljava/lang/Number;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p2}, Lm5/a;->a()Ljava/lang/Number;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    invoke-virtual {v0, p1, p2}, Lm5/d$a;->a(Ljava/lang/Number;Ljava/lang/Number;)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lm5/a;

    .line 2
    .line 3
    check-cast p2, Lm5/a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lm5/d$c;->a(Lm5/a;Lm5/a;)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
