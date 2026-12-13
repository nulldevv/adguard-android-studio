.class public final Lb2/l0$b$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLoggingLevelExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/l0$b;->a(LC4/k;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/q<",
        "Lcom/adguard/android/storage/LogLevel;",
        ">;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LD4/q;",
        "Lcom/adguard/android/storage/LogLevel;",
        "Le7/E;",
        "a",
        "(LD4/q;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/storage/LogLevel;

.field public final synthetic i:Landroid/app/Activity;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lcom/adguard/android/storage/LogLevel;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/storage/LogLevel;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/storage/LogLevel;",
            "Landroid/app/Activity;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/adguard/android/storage/LogLevel;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lb2/l0$b$a;->e:Lcom/adguard/android/storage/LogLevel;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/l0$b$a;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/l0$b$a;->j:Lkotlin/jvm/functions/Function1;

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
.method public final a(LD4/q;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/q<",
            "Lcom/adguard/android/storage/LogLevel;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$recycler"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/adguard/android/storage/LogLevel;->getEntries()Lm7/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lf7/q;->Z0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, LD4/q;->f(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lb2/l0$b$a;->e:Lcom/adguard/android/storage/LogLevel;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, LD4/q;->e(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, Lb2/l0$b$a$a;

    .line 23
    .line 24
    iget-object v1, p0, Lb2/l0$b$a;->i:Landroid/app/Activity;

    .line 25
    .line 26
    invoke-direct {v0, v1}, Lb2/l0$b$a$a;-><init>(Landroid/app/Activity;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, LD4/q;->c(Lkotlin/jvm/functions/Function2;)V

    .line 30
    .line 31
    .line 32
    new-instance v0, Lb2/l0$b$a$b;

    .line 33
    .line 34
    iget-object v1, p0, Lb2/l0$b$a;->e:Lcom/adguard/android/storage/LogLevel;

    .line 35
    .line 36
    iget-object v2, p0, Lb2/l0$b$a;->j:Lkotlin/jvm/functions/Function1;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, Lb2/l0$b$a$b;-><init>(Lcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0}, LD4/q;->d(Lkotlin/jvm/functions/Function2;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/l0$b$a;->a(LD4/q;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
