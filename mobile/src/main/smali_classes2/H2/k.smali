.class public final synthetic LH2/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:LH2/l;

.field public final synthetic i:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(LH2/l;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH2/k;->e:LH2/l;

    .line 5
    .line 6
    iput-object p2, p0, LH2/k;->i:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, LH2/k;->e:LH2/l;

    .line 2
    .line 3
    iget-object v1, p0, LH2/k;->i:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, LH2/l;->a(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
