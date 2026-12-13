.class public final Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;
.super LP1/j;
.source "FeedbackFragment.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$a;,
        Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;,
        Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u0000 M2\u00020\u0001:\u0002NOB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u0014H\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u001c*\u00020\u0014H\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u0013\u0010 \u001a\u00020\u001c*\u00020\u0014H\u0003\u00a2\u0006\u0004\u0008 \u0010\u001eJ\u0013\u0010!\u001a\u00020\u001c*\u00020\u0014H\u0003\u00a2\u0006\u0004\u0008!\u0010\u001eJ\u0013\u0010\"\u001a\u00020\u001c*\u00020\u0014H\u0003\u00a2\u0006\u0004\u0008\"\u0010\u001eR\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008*\u0010%\u001a\u0004\u0008+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008/\u0010%\u001a\u0004\u00080\u00101R$\u00108\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u0001038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0016\u0010>\u001a\u0002098\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008=\u0010;R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR$\u0010H\u001a\u0012\u0012\u0004\u0012\u00020D0Cj\u0008\u0012\u0004\u0012\u00020D`E8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008J\u0010K\u00a8\u0006P"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;",
        "LP1/j;",
        "<init>",
        "()V",
        "Landroid/view/LayoutInflater;",
        "inflater",
        "Landroid/view/ViewGroup;",
        "container",
        "Landroid/os/Bundle;",
        "savedInstanceState",
        "Landroid/view/View;",
        "onCreateView",
        "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;",
        "view",
        "Le7/E;",
        "onViewCreated",
        "(Landroid/view/View;Landroid/os/Bundle;)V",
        "onResume",
        "onPause",
        "onDestroyView",
        "Lcom/adguard/android/management/SupportManager$FeedbackType;",
        "feedbackType",
        "Q",
        "(Lcom/adguard/android/management/SupportManager$FeedbackType;)V",
        "Lcom/adguard/android/management/SupportManager$b;",
        "event",
        "O",
        "(Lcom/adguard/android/management/SupportManager$b;)V",
        "",
        "N",
        "(Lcom/adguard/android/management/SupportManager$FeedbackType;)I",
        "K",
        "H",
        "M",
        "I",
        "Lm3/e;",
        "m",
        "Le7/g;",
        "A",
        "()Lm3/e;",
        "bus",
        "Lcom/adguard/android/management/SupportManager;",
        "n",
        "L",
        "()Lcom/adguard/android/management/SupportManager;",
        "supportManager",
        "La1/a;",
        "o",
        "J",
        "()La1/a;",
        "settingsManager",
        "LJ5/a;",
        "",
        "Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;",
        "p",
        "LJ5/a;",
        "stateBox",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "q",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
        "emailInput",
        "r",
        "messageInput",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;",
        "s",
        "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;",
        "sendLogs",
        "Ljava/util/ArrayList;",
        "Lp3/a;",
        "Lkotlin/collections/ArrayList;",
        "t",
        "Ljava/util/ArrayList;",
        "subscriptions",
        "Lg5/q;",
        "u",
        "Lg5/q;",
        "softInputModeAssistant",
        "v",
        "a",
        "b",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final v:Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$a;


# instance fields
.field public final m:Le7/g;

.field public final n:Le7/g;

.field public final o:Le7/g;

.field public p:LJ5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LJ5/a<",
            "Ljava/lang/Object;",
            "Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;",
            ">;"
        }
    .end annotation
.end field

.field public q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

.field public s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

.field public final t:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lp3/a;",
            ">;"
        }
    .end annotation
.end field

.field public final u:Lg5/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->v:Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, LP1/j;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lv3/d;->a:Lv3/d;

    .line 5
    .line 6
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$i;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$i;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->m:Le7/g;

    .line 17
    .line 18
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$j;

    .line 19
    .line 20
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$j;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->n:Le7/g;

    .line 28
    .line 29
    new-instance v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$k;

    .line 30
    .line 31
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$k;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Le7/h;->b(Lt7/a;)Le7/g;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->o:Le7/g;

    .line 39
    .line 40
    new-instance v0, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->t:Ljava/util/ArrayList;

    .line 46
    .line 47
    new-instance v0, Lg5/q;

    .line 48
    .line 49
    invoke-direct {v0, p0}, Lg5/q;-><init>(Landroidx/fragment/app/Fragment;)V

    .line 50
    .line 51
    .line 52
    iput-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->u:Lg5/q;

    .line 53
    .line 54
    return-void
.end method

.method private final A()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->m:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lm3/e;

    .line 8
    .line 9
    return-object v0
.end method

.method public static synthetic B(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Lcom/adguard/android/management/SupportManager$FeedbackType;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->P(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Lcom/adguard/android/management/SupportManager$FeedbackType;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic C(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic D(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic E(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic F(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)Lcom/adguard/android/management/SupportManager;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->L()Lcom/adguard/android/management/SupportManager;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic G(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Lcom/adguard/android/management/SupportManager$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->O(Lcom/adguard/android/management/SupportManager$b;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final J()La1/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->o:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, La1/a;

    .line 8
    .line 9
    return-object v0
.end method

.method public static final P(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Lcom/adguard/android/management/SupportManager$FeedbackType;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p2, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p2, "$feedbackType"

    .line 7
    .line 8
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->Q(Lcom/adguard/android/management/SupportManager$FeedbackType;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final H(Lcom/adguard/android/management/SupportManager$FeedbackType;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$c;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget p1, Le/l;->gs:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Le7/l;

    .line 19
    .line 20
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget p1, Le/l;->Zr:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final I(Lcom/adguard/android/management/SupportManager$FeedbackType;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$c;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget p1, Le/l;->hs:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Le7/l;

    .line 19
    .line 20
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget p1, Le/l;->as:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final K(Lcom/adguard/android/management/SupportManager$FeedbackType;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$c;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget p1, Le/l;->is:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Le7/l;

    .line 19
    .line 20
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget p1, Le/l;->bs:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final L()Lcom/adguard/android/management/SupportManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->n:Le7/g;

    .line 2
    .line 3
    invoke-interface {v0}, Le7/g;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/adguard/android/management/SupportManager;

    .line 8
    .line 9
    return-object v0
.end method

.method public final M(Lcom/adguard/android/management/SupportManager$FeedbackType;)I
    .locals 1
    .annotation build Landroidx/annotation/DrawableRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$c;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget p1, Le/e;->s0:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Le7/l;

    .line 19
    .line 20
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget p1, Le/e;->r2:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final N(Lcom/adguard/android/management/SupportManager$FeedbackType;)I
    .locals 1
    .annotation build Landroidx/annotation/StringRes;
    .end annotation

    .line 1
    sget-object v0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$c;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p1, v0, p1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p1, v0, :cond_1

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_0

    .line 14
    .line 15
    sget p1, Le/l;->js:I

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Le7/l;

    .line 19
    .line 20
    invoke-direct {p1}, Le7/l;-><init>()V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    sget p1, Le/l;->cs:I

    .line 25
    .line 26
    :goto_0
    return p1
.end method

.method public final O(Lcom/adguard/android/management/SupportManager$b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->p:LJ5/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;->StandBy:Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LJ5/a;->a(Lu3/c;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    sget-object v0, Lcom/adguard/android/management/SupportManager$b$c;->a:Lcom/adguard/android/management/SupportManager$b$c;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x0

    .line 17
    const-string v2, "messageInput"

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 22
    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object v1, p1

    .line 30
    :goto_0
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->v()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->t()Ljava/lang/Boolean;

    .line 34
    .line 35
    .line 36
    new-instance p1, La5/h;

    .line 37
    .line 38
    invoke-direct {p1, v1}, La5/h;-><init>(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    sget v0, Le/l;->fs:I

    .line 42
    .line 43
    invoke-virtual {p1, v0}, La5/b;->r(I)La5/b;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    check-cast p1, La5/h;

    .line 48
    .line 49
    invoke-virtual {p1}, La5/b;->y()V

    .line 50
    .line 51
    .line 52
    goto :goto_3

    .line 53
    :cond_2
    sget-object v0, Lcom/adguard/android/management/SupportManager$b$a;->a:Lcom/adguard/android/management/SupportManager$b$a;

    .line 54
    .line 55
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    sget-object v0, Lcom/adguard/android/management/SupportManager$b$b;->a:Lcom/adguard/android/management/SupportManager$b$b;

    .line 63
    .line 64
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-eqz p1, :cond_5

    .line 69
    .line 70
    :goto_1
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 71
    .line 72
    if-nez p1, :cond_4

    .line 73
    .line 74
    invoke-static {v2}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_4
    move-object v1, p1

    .line 79
    :goto_2
    sget p1, Le/l;->zf:I

    .line 80
    .line 81
    const/4 v0, 0x1

    .line 82
    invoke-virtual {v1, p1, v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 83
    .line 84
    .line 85
    :cond_5
    :goto_3
    return-void
.end method

.method public final Q(Lcom/adguard/android/management/SupportManager$FeedbackType;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 2
    .line 3
    const-string v1, "messageInput"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    move-object v0, v2

    .line 12
    :cond_0
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->v()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 16
    .line 17
    const-string v3, "emailInput"

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    move-object v0, v2

    .line 25
    :cond_1
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-nez v0, :cond_2

    .line 30
    .line 31
    const-string v0, ""

    .line 32
    .line 33
    :cond_2
    invoke-static {v0}, Lx3/v;->f(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    const/4 v5, 0x1

    .line 38
    if-nez v4, :cond_4

    .line 39
    .line 40
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 41
    .line 42
    if-nez p1, :cond_3

    .line 43
    .line 44
    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    move-object v2, p1

    .line 49
    :goto_0
    sget p1, Le/l;->ds:I

    .line 50
    .line 51
    invoke-virtual {v2, p1, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_4
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 56
    .line 57
    if-nez v4, :cond_5

    .line 58
    .line 59
    invoke-static {v3}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    move-object v4, v2

    .line 63
    :cond_5
    invoke-virtual {v4}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->v()V

    .line 64
    .line 65
    .line 66
    iget-object v3, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 67
    .line 68
    if-nez v3, :cond_6

    .line 69
    .line 70
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    move-object v3, v2

    .line 74
    :cond_6
    invoke-virtual {v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v3

    .line 78
    if-eqz v3, :cond_a

    .line 79
    .line 80
    invoke-static {v3}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 81
    .line 82
    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_7

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_7
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->p:LJ5/a;

    .line 88
    .line 89
    if-eqz v1, :cond_8

    .line 90
    .line 91
    sget-object v4, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;->ActivationInProgress:Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;

    .line 92
    .line 93
    invoke-virtual {v1, v4}, LJ5/a;->a(Lu3/c;)V

    .line 94
    .line 95
    .line 96
    :cond_8
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->L()Lcom/adguard/android/management/SupportManager;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 101
    .line 102
    if-nez v4, :cond_9

    .line 103
    .line 104
    const-string v4, "sendLogs"

    .line 105
    .line 106
    invoke-static {v4}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_9
    move-object v2, v4

    .line 111
    :goto_1
    invoke-virtual {v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->isChecked()Z

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    invoke-virtual {v1, v0, v3, v2, p1}, Lcom/adguard/android/management/SupportManager;->l(Ljava/lang/String;Ljava/lang/String;ZLcom/adguard/android/management/SupportManager$FeedbackType;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_a
    :goto_2
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 120
    .line 121
    if-nez p1, :cond_b

    .line 122
    .line 123
    invoke-static {v1}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    goto :goto_3

    .line 127
    :cond_b
    move-object v2, p1

    .line 128
    :goto_3
    sget p1, Le/l;->es:I

    .line 129
    .line 130
    invoke-virtual {v2, p1, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->y(II)V

    .line 131
    .line 132
    .line 133
    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Le/g;->P1:I

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public onDestroyView()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->A()Lm3/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->t:Ljava/util/ArrayList;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-static {v0, v1, v4, v2, v3}, Lm3/e$a;->c(Lm3/e;Ljava/util/List;ZILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onDestroyView()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->u:Lg5/q;

    .line 5
    .line 6
    invoke-virtual {v0}, Lg5/q;->p()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onResume()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->u:Lg5/q;

    .line 5
    .line 6
    invoke-virtual {v0}, Lg5/q;->k()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 8

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, LP1/j;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p2, :cond_6

    .line 15
    .line 16
    const-string v1, "feedback_type_key"

    .line 17
    .line 18
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    sget-object v1, Lcom/adguard/android/management/SupportManager$FeedbackType;->Companion:Lcom/adguard/android/management/SupportManager$FeedbackType$Companion;

    .line 23
    .line 24
    const/4 v2, 0x2

    .line 25
    invoke-static {v1, p2, v0, v2, v0}, Lx5/e$a;->ofOrNull$default(Lx5/e$a;ILjava/lang/String;ILjava/lang/Object;)Lx5/e;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Lcom/adguard/android/management/SupportManager$FeedbackType;

    .line 30
    .line 31
    if-nez p2, :cond_0

    .line 32
    .line 33
    goto/16 :goto_1

    .line 34
    .line 35
    :cond_0
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->u:Lg5/q;

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-static {v1, v0, v3, v0}, Lg5/q;->r(Lg5/q;Landroid/view/View;ILjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    sget v0, Le/f;->V5:I

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/ImageView;

    .line 48
    .line 49
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->M(Lcom/adguard/android/management/SupportManager$FeedbackType;)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 54
    .line 55
    .line 56
    sget v0, Le/f;->z9:I

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/TextView;

    .line 63
    .line 64
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->N(Lcom/adguard/android/management/SupportManager$FeedbackType;)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 69
    .line 70
    .line 71
    sget v0, Le/f;->m9:I

    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/TextView;

    .line 78
    .line 79
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->K(Lcom/adguard/android/management/SupportManager$FeedbackType;)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 84
    .line 85
    .line 86
    sget v0, Le/f;->x7:I

    .line 87
    .line 88
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 93
    .line 94
    sget v1, Le/f;->n3:I

    .line 95
    .line 96
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    move-object v4, v1

    .line 101
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 102
    .line 103
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->J()La1/a;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-interface {v5}, La1/a;->P1()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    if-eqz v5, :cond_1

    .line 112
    .line 113
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 114
    .line 115
    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    const-string v6, "toLowerCase(...)"

    .line 120
    .line 121
    invoke-static {v5, v6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    if-eqz v5, :cond_1

    .line 125
    .line 126
    invoke-virtual {v4, v5}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    :cond_1
    const-string v5, "apply(...)"

    .line 130
    .line 131
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iput-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->q:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 135
    .line 136
    sget v1, Le/f;->E6:I

    .line 137
    .line 138
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    move-object v4, v1

    .line 143
    check-cast v4, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 144
    .line 145
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->I(Lcom/adguard/android/management/SupportManager$FeedbackType;)I

    .line 146
    .line 147
    .line 148
    move-result v6

    .line 149
    invoke-virtual {v4, v6}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setHint(I)V

    .line 150
    .line 151
    .line 152
    sget-object v6, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$c;->a:[I

    .line 153
    .line 154
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 155
    .line 156
    .line 157
    move-result v7

    .line 158
    aget v6, v6, v7

    .line 159
    .line 160
    if-eq v6, v3, :cond_4

    .line 161
    .line 162
    if-eq v6, v2, :cond_2

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_2
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->L()Lcom/adguard/android/management/SupportManager;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {v2}, Lcom/adguard/android/management/SupportManager;->i()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v2

    .line 173
    if-eqz v2, :cond_3

    .line 174
    .line 175
    invoke-virtual {v4, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 176
    .line 177
    .line 178
    :cond_3
    invoke-static {v4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$h;

    .line 182
    .line 183
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$h;-><init>(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v4, v2}, Lp5/c;->k(Landroid/text/TextWatcher;)V

    .line 187
    .line 188
    .line 189
    goto :goto_0

    .line 190
    :cond_4
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->L()Lcom/adguard/android/management/SupportManager;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v2}, Lcom/adguard/android/management/SupportManager;->k()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    if-eqz v2, :cond_5

    .line 199
    .line 200
    invoke-virtual {v4, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->setText(Ljava/lang/CharSequence;)V

    .line 201
    .line 202
    .line 203
    :cond_5
    invoke-static {v4}, Lkotlin/jvm/internal/p;->d(Ljava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$g;

    .line 207
    .line 208
    invoke-direct {v2, p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$g;-><init>(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;)V

    .line 209
    .line 210
    .line 211
    invoke-interface {v4, v2}, Lp5/c;->k(Landroid/text/TextWatcher;)V

    .line 212
    .line 213
    .line 214
    :goto_0
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 215
    .line 216
    .line 217
    iput-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->r:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    .line 218
    .line 219
    sget v1, Le/f;->H8:I

    .line 220
    .line 221
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    move-object v2, v1

    .line 226
    check-cast v2, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 227
    .line 228
    invoke-virtual {v2, v3}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;->setCheckedQuietly(Z)V

    .line 229
    .line 230
    .line 231
    invoke-static {v1, v5}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    iput-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->s:Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;

    .line 235
    .line 236
    sget v1, Le/f;->G1:I

    .line 237
    .line 238
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    check-cast p1, Landroid/widget/Button;

    .line 243
    .line 244
    invoke-virtual {p0, p2}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->H(Lcom/adguard/android/management/SupportManager$FeedbackType;)I

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    .line 249
    .line 250
    .line 251
    new-instance v1, LW1/P0;

    .line 252
    .line 253
    invoke-direct {v1, p0, p2}, LW1/P0;-><init>(Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Lcom/adguard/android/management/SupportManager$FeedbackType;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 257
    .line 258
    .line 259
    new-instance p2, LJ5/b;

    .line 260
    .line 261
    new-instance v1, Ljava/lang/Object;

    .line 262
    .line 263
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 264
    .line 265
    .line 266
    invoke-direct {p2, v1}, LJ5/b;-><init>(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    sget-object v1, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;->StandBy:Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;

    .line 270
    .line 271
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$d;

    .line 272
    .line 273
    invoke-direct {v2, v0, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$d;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Landroid/widget/Button;)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {p2, v1, v2}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 277
    .line 278
    .line 279
    move-result-object p2

    .line 280
    sget-object v2, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;->ActivationInProgress:Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;

    .line 281
    .line 282
    new-instance v3, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$e;

    .line 283
    .line 284
    invoke-direct {v3, v0, p0, p1}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$e;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Landroid/widget/Button;)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {p2, v2, v3}, LJ5/b;->a(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    invoke-virtual {p1, v1}, LJ5/b;->c(Lu3/c;)LJ5/a;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->p:LJ5/a;

    .line 296
    .line 297
    iget-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->t:Ljava/util/ArrayList;

    .line 298
    .line 299
    invoke-direct {p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;->A()Lm3/e;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$f;

    .line 304
    .line 305
    invoke-direct {v5, p0}, Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$f;-><init>(Ljava/lang/Object;)V

    .line 306
    .line 307
    .line 308
    const-class p2, Lcom/adguard/android/management/SupportManager$b;

    .line 309
    .line 310
    invoke-static {p2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 311
    .line 312
    .line 313
    move-result-object v1

    .line 314
    const/4 v2, 0x1

    .line 315
    const/4 v3, 0x0

    .line 316
    const/4 v4, 0x1

    .line 317
    invoke-interface/range {v0 .. v5}, Lm3/e;->b(Ljava/lang/Object;ZZZLkotlin/jvm/functions/Function1;)Lp3/a;

    .line 318
    .line 319
    .line 320
    move-result-object p2

    .line 321
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    return-void

    .line 325
    :cond_6
    :goto_1
    const/4 p1, 0x0

    .line 326
    const/4 p2, 0x3

    .line 327
    invoke-static {p0, p1, v0, p2, v0}, Lcom/adguard/mobile/multikit/common/ui/extension/i;->b(Landroidx/fragment/app/Fragment;ZLt7/a;ILjava/lang/Object;)V

    .line 328
    .line 329
    .line 330
    return-void
.end method
