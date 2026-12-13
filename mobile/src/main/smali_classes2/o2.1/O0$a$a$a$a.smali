.class public final Lo2/O0$a$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "UpdatesSettingsCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O0$a$a$a;->a(LC4/k;)V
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
        "Lcom/adguard/android/storage/AutoUpdatePeriod;",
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
        "Lcom/adguard/android/storage/AutoUpdatePeriod;",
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
.field public final synthetic e:Lcom/adguard/android/storage/AutoUpdatePeriod;

.field public final synthetic i:La1/a;


# direct methods
.method public constructor <init>(Lcom/adguard/android/storage/AutoUpdatePeriod;La1/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/O0$a$a$a$a;->e:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O0$a$a$a$a;->i:La1/a;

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
.method public final a(LD4/q;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/q<",
            "Lcom/adguard/android/storage/AutoUpdatePeriod;",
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
    invoke-static {}, Lcom/adguard/android/storage/AutoUpdatePeriod;->getEntries()Lm7/a;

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
    iget-object v0, p0, Lo2/O0$a$a$a$a;->e:Lcom/adguard/android/storage/AutoUpdatePeriod;

    .line 18
    .line 19
    invoke-virtual {p1, v0}, LD4/q;->e(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    sget-object v0, Lo2/O0$a$a$a$a$a;->e:Lo2/O0$a$a$a$a$a;

    .line 23
    .line 24
    invoke-virtual {p1, v0}, LD4/q;->c(Lkotlin/jvm/functions/Function2;)V

    .line 25
    .line 26
    .line 27
    new-instance v0, Lo2/O0$a$a$a$a$b;

    .line 28
    .line 29
    iget-object v1, p0, Lo2/O0$a$a$a$a;->i:La1/a;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lo2/O0$a$a$a$a$b;-><init>(La1/a;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0}, LD4/q;->d(Lkotlin/jvm/functions/Function2;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/O0$a$a$a$a;->a(LD4/q;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
