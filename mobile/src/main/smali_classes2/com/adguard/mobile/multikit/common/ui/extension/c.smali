.class public final synthetic Lcom/adguard/mobile/multikit/common/ui/extension/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroid/widget/CompoundButton;

.field public final synthetic i:Z

.field public final synthetic j:Z

.field public final synthetic k:Landroid/widget/CompoundButton$OnCheckedChangeListener;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/CompoundButton;ZZLandroid/widget/CompoundButton$OnCheckedChangeListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/extension/c;->e:Landroid/widget/CompoundButton;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/adguard/mobile/multikit/common/ui/extension/c;->i:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/adguard/mobile/multikit/common/ui/extension/c;->j:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/adguard/mobile/multikit/common/ui/extension/c;->k:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/extension/c;->e:Landroid/widget/CompoundButton;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/extension/c;->i:Z

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/adguard/mobile/multikit/common/ui/extension/c;->j:Z

    .line 6
    .line 7
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/extension/c;->k:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Lcom/adguard/mobile/multikit/common/ui/extension/d;->a(Landroid/widget/CompoundButton;ZZLandroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
