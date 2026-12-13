.class public final Lo4/j;
.super Lo4/f;
.source "HybridCheckBoxWrapper.kt"

# interfaces
.implements Landroid/widget/Checkable;
.implements Lj4/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo4/j$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo4/f<",
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;",
        ">;",
        "Landroid/widget/Checkable;",
        "Lj4/e;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u0000 \u001d2\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001eB=\u0008\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u0006\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0006H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001b\u00a8\u0006\u001f"
    }
    d2 = {
        "Lo4/j;",
        "Lo4/f;",
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;",
        "",
        "Landroid/content/res/TypedArray;",
        "attrs",
        "Lkotlin/Function1;",
        "",
        "Landroid/view/View;",
        "findViewById",
        "drawableIdRes",
        "Lkotlin/Function0;",
        "",
        "getParentEnabled",
        "<init>",
        "(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;)V",
        "state",
        "Lm6/E;",
        "D",
        "(Z)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;",
        "block",
        "E",
        "(Lkotlin/jvm/functions/Function1;)V",
        "C",
        "()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;",
        "F",
        "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V",
        "G",
        "z",
        "a",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final A:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

.field public static final z:Lo4/j$a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lo4/j$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lo4/j$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lo4/j;->z:Lo4/j$a;

    .line 8
    .line 9
    sget-object v0, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;->Unchecked:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 10
    .line 11
    sput-object v0, Lo4/j;->A:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;)V
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/TypedArray;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Landroid/view/View;",
            ">;I",
            "LB6/a<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p1

    .line 2
    sget v1, Ll2/i;->W4:I

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v5

    .line 3
    sget v6, Ll2/e;->g:I

    .line 4
    sget v1, Ll2/i;->T4:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 5
    sget v7, Ll2/e;->h:I

    .line 6
    sget v1, Ll2/i;->Q4:I

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v9

    .line 7
    sget v1, Ll2/i;->R4:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v10

    .line 8
    sget v1, Ll2/i;->P4:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v11

    .line 9
    sget v1, Ll2/i;->O4:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v12

    .line 10
    sget v1, Ll2/i;->V4:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v13

    .line 11
    sget v1, Ll2/i;->N4:I

    invoke-virtual {v0, v1}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v14

    .line 12
    sget v1, Ll2/i;->N4:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v15

    .line 13
    sget v1, Ll2/i;->S4:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    move-result v16

    move-object/from16 v3, p0

    move/from16 v4, p3

    move-object/from16 v17, p2

    move-object/from16 v18, p4

    .line 14
    invoke-direct/range {v3 .. v18}, Lo4/f;-><init>(IZIILjava/lang/String;IIIIILandroid/graphics/drawable/Drawable;IILkotlin/jvm/functions/Function1;LB6/a;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lo4/j;-><init>(Landroid/content/res/TypedArray;Lkotlin/jvm/functions/Function1;ILB6/a;)V

    return-void
.end method

.method public static final synthetic B()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;
    .locals 1

    .line 1
    sget-object v0, Lo4/j;->A:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public C()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo4/f;->i()Landroid/widget/CompoundButton;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;->getState()Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    :cond_0
    sget-object v0, Lo4/j;->A:Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;

    .line 16
    .line 17
    :cond_1
    return-object v0
.end method

.method public D(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo4/f;->i()Landroid/widget/CompoundButton;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;->setIndeterminate(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public E(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lo4/f;->i()Landroid/widget/CompoundButton;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;->setOnStateChangedListener(Lkotlin/jvm/functions/Function1;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public F(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lo4/f;->i()Landroid/widget/CompoundButton;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;->setState(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public G(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V
    .locals 1

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lo4/f;->i()Landroid/widget/CompoundButton;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox;->setStateQuietly(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
