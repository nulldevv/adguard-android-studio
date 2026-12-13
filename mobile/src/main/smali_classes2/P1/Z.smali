.class public final synthetic LP1/Z;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:Lcom/adguard/android/model/Card;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;Lcom/adguard/android/model/Card;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP1/Z;->e:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    iput-object p2, p0, LP1/Z;->i:Lcom/adguard/android/model/Card;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, LP1/Z;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iget-object v1, p0, LP1/Z;->i:Lcom/adguard/android/model/Card;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/fragment/HomeFragment$m$a;->a(Lkotlin/jvm/functions/Function1;Lcom/adguard/android/model/Card;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
