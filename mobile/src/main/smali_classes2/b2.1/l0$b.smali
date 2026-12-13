.class public final Lb2/l0$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLoggingLevelExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/l0;->b(Lb2/k0;Landroid/app/Activity;Lcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LC4/k<",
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
        "LC4/k;",
        "Lcom/adguard/android/storage/LogLevel;",
        "Le7/E;",
        "a",
        "(LC4/k;)V"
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
    iput-object p1, p0, Lb2/l0$b;->e:Lcom/adguard/android/storage/LogLevel;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/l0$b;->i:Landroid/app/Activity;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/l0$b;->j:Lkotlin/jvm/functions/Function1;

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
.method public final a(LC4/k;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC4/k<",
            "Lcom/adguard/android/storage/LogLevel;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "$this$singleChoiceDialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LC4/a;->v()Li5/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v1, Le/l;->sh:I

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Li5/d;->h(I)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lb2/l0$b$a;

    .line 16
    .line 17
    iget-object v1, p0, Lb2/l0$b;->e:Lcom/adguard/android/storage/LogLevel;

    .line 18
    .line 19
    iget-object v2, p0, Lb2/l0$b;->i:Landroid/app/Activity;

    .line 20
    .line 21
    iget-object v3, p0, Lb2/l0$b;->j:Lkotlin/jvm/functions/Function1;

    .line 22
    .line 23
    invoke-direct {v0, v1, v2, v3}, Lb2/l0$b$a;-><init>(Lcom/adguard/android/storage/LogLevel;Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, LC4/k;->A(Lkotlin/jvm/functions/Function1;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LC4/k;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lb2/l0$b;->a(LC4/k;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
