.class public final Lv2/q$a$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToCreateShorcutXiaomiExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv2/q$a;->a(LF4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LE4/b;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LE4/b;",
        "Le7/E;",
        "a",
        "(LE4/b;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic i:I

.field public final synthetic j:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/app/Activity;ILt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "I",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lv2/q$a$b;->e:Landroid/app/Activity;

    .line 2
    .line 3
    iput p2, p0, Lv2/q$a$b;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lv2/q$a$b;->j:Lt7/a;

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
.method public final a(LE4/b;)V
    .locals 3

    .line 1
    const-string v0, "$this$buttons"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lv2/q$a$b$a;

    .line 7
    .line 8
    iget-object v1, p0, Lv2/q$a$b;->e:Landroid/app/Activity;

    .line 9
    .line 10
    iget v2, p0, Lv2/q$a$b;->i:I

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lv2/q$a$b$a;-><init>(Landroid/app/Activity;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, LE4/b;->q(Lkotlin/jvm/functions/Function1;)Z

    .line 16
    .line 17
    .line 18
    new-instance v0, Lv2/q$a$b$b;

    .line 19
    .line 20
    iget-object v1, p0, Lv2/q$a$b;->j:Lt7/a;

    .line 21
    .line 22
    iget v2, p0, Lv2/q$a$b;->i:I

    .line 23
    .line 24
    invoke-direct {v0, v1, v2}, Lv2/q$a$b$b;-><init>(Lt7/a;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, LE4/b;->o(Lkotlin/jvm/functions/Function1;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LE4/b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lv2/q$a$b;->a(LE4/b;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
