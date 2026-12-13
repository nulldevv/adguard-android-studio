.class public final synthetic Landroidx/fragment/app/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/fragment/app/SpecialEffectsController$Operation;

.field public final synthetic i:Landroidx/fragment/app/SpecialEffectsController$Operation;

.field public final synthetic j:Z

.field public final synthetic k:Landroidx/collection/ArrayMap;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;ZLandroidx/collection/ArrayMap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/d;->e:Landroidx/fragment/app/SpecialEffectsController$Operation;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/d;->i:Landroidx/fragment/app/SpecialEffectsController$Operation;

    .line 7
    .line 8
    iput-boolean p3, p0, Landroidx/fragment/app/d;->j:Z

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/fragment/app/d;->k:Landroidx/collection/ArrayMap;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/d;->e:Landroidx/fragment/app/SpecialEffectsController$Operation;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/fragment/app/d;->i:Landroidx/fragment/app/SpecialEffectsController$Operation;

    .line 4
    .line 5
    iget-boolean v2, p0, Landroidx/fragment/app/d;->j:Z

    .line 6
    .line 7
    iget-object v3, p0, Landroidx/fragment/app/d;->k:Landroidx/collection/ArrayMap;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/fragment/app/DefaultSpecialEffectsController;->d(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/fragment/app/SpecialEffectsController$Operation;ZLandroidx/collection/ArrayMap;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
