.class public final synthetic Lcom/adguard/mobile/multikit/common/ui/extension/n;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnScrollChangeListener;


# instance fields
.field public final synthetic a:Landroid/widget/ScrollView;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/ScrollView;Landroid/view/View;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/extension/n;->a:Landroid/widget/ScrollView;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/extension/n;->b:Landroid/view/View;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/extension/n;->c:Landroid/view/View;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onScrollChange(Landroid/view/View;IIII)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/extension/n;->a:Landroid/widget/ScrollView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/extension/n;->b:Landroid/view/View;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/extension/n;->c:Landroid/view/View;

    .line 6
    .line 7
    move-object v3, p1

    .line 8
    move v4, p2

    .line 9
    move v5, p3

    .line 10
    move v6, p4

    .line 11
    move v7, p5

    .line 12
    invoke-static/range {v0 .. v7}, Lcom/adguard/mobile/multikit/common/ui/extension/o;->c(Landroid/widget/ScrollView;Landroid/view/View;Landroid/view/View;Landroid/view/View;IIII)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
