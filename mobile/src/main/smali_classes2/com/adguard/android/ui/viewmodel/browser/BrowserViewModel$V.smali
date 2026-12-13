.class public final Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;
.super Lkotlin/jvm/internal/r;
.source "BrowserViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->l1(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lv2/p;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lv2/l;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lv2/p;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lv2/l;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->j:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->k:Lv2/l;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->e:Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;

    invoke-static {v0}, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;->i(Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel;)Lv2/c;

    move-result-object v0

    iget-object v1, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->i:Ljava/lang/String;

    iget-object v2, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->j:Lkotlin/jvm/functions/Function1;

    iget-object v3, p0, Lcom/adguard/android/ui/viewmodel/browser/BrowserViewModel$V;->k:Lv2/l;

    invoke-virtual {v0, v1, v2, v3}, Lv2/c;->m(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lv2/l;)V

    return-void
.end method
