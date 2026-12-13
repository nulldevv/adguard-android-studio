.class public final enum Ll7/c$c;
.super Ljava/lang/Enum;
.source "ProtoBuf.java"

# interfaces
.implements Ls7/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll7/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ll7/c$c;",
        ">;",
        "Ls7/j$a;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Ll7/c$c;

.field public static final enum ANNOTATION_CLASS:Ll7/c$c;

.field public static final enum CLASS:Ll7/c$c;

.field public static final enum COMPANION_OBJECT:Ll7/c$c;

.field public static final enum ENUM_CLASS:Ll7/c$c;

.field public static final enum ENUM_ENTRY:Ll7/c$c;

.field public static final enum INTERFACE:Ll7/c$c;

.field public static final enum OBJECT:Ll7/c$c;

.field private static internalValueMap:Ls7/j$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls7/j$b<",
            "Ll7/c$c;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Ll7/c$c;

    .line 2
    .line 3
    const-string v1, "CLASS"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2, v2}, Ll7/c$c;-><init>(Ljava/lang/String;III)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Ll7/c$c;->CLASS:Ll7/c$c;

    .line 10
    .line 11
    new-instance v1, Ll7/c$c;

    .line 12
    .line 13
    const-string v2, "INTERFACE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3, v3}, Ll7/c$c;-><init>(Ljava/lang/String;III)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Ll7/c$c;->INTERFACE:Ll7/c$c;

    .line 20
    .line 21
    new-instance v2, Ll7/c$c;

    .line 22
    .line 23
    const-string v3, "ENUM_CLASS"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4, v4}, Ll7/c$c;-><init>(Ljava/lang/String;III)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Ll7/c$c;->ENUM_CLASS:Ll7/c$c;

    .line 30
    .line 31
    new-instance v3, Ll7/c$c;

    .line 32
    .line 33
    const-string v4, "ENUM_ENTRY"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5, v5}, Ll7/c$c;-><init>(Ljava/lang/String;III)V

    .line 37
    .line 38
    .line 39
    sput-object v3, Ll7/c$c;->ENUM_ENTRY:Ll7/c$c;

    .line 40
    .line 41
    new-instance v4, Ll7/c$c;

    .line 42
    .line 43
    const-string v5, "ANNOTATION_CLASS"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6, v6}, Ll7/c$c;-><init>(Ljava/lang/String;III)V

    .line 47
    .line 48
    .line 49
    sput-object v4, Ll7/c$c;->ANNOTATION_CLASS:Ll7/c$c;

    .line 50
    .line 51
    new-instance v5, Ll7/c$c;

    .line 52
    .line 53
    const-string v6, "OBJECT"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7, v7}, Ll7/c$c;-><init>(Ljava/lang/String;III)V

    .line 57
    .line 58
    .line 59
    sput-object v5, Ll7/c$c;->OBJECT:Ll7/c$c;

    .line 60
    .line 61
    new-instance v6, Ll7/c$c;

    .line 62
    .line 63
    const-string v7, "COMPANION_OBJECT"

    .line 64
    .line 65
    const/4 v8, 0x6

    .line 66
    invoke-direct {v6, v7, v8, v8, v8}, Ll7/c$c;-><init>(Ljava/lang/String;III)V

    .line 67
    .line 68
    .line 69
    sput-object v6, Ll7/c$c;->COMPANION_OBJECT:Ll7/c$c;

    .line 70
    .line 71
    filled-new-array/range {v0 .. v6}, [Ll7/c$c;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Ll7/c$c;->$VALUES:[Ll7/c$c;

    .line 76
    .line 77
    new-instance v0, Ll7/c$c$a;

    .line 78
    .line 79
    invoke-direct {v0}, Ll7/c$c$a;-><init>()V

    .line 80
    .line 81
    .line 82
    sput-object v0, Ll7/c$c;->internalValueMap:Ls7/j$b;

    .line 83
    .line 84
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;III)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p4, p0, Ll7/c$c;->value:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(I)Ll7/c$c;
    .locals 0

    packed-switch p0, :pswitch_data_0

    const/4 p0, 0x0

    return-object p0

    .line 2
    :pswitch_0
    sget-object p0, Ll7/c$c;->COMPANION_OBJECT:Ll7/c$c;

    return-object p0

    .line 3
    :pswitch_1
    sget-object p0, Ll7/c$c;->OBJECT:Ll7/c$c;

    return-object p0

    .line 4
    :pswitch_2
    sget-object p0, Ll7/c$c;->ANNOTATION_CLASS:Ll7/c$c;

    return-object p0

    .line 5
    :pswitch_3
    sget-object p0, Ll7/c$c;->ENUM_ENTRY:Ll7/c$c;

    return-object p0

    .line 6
    :pswitch_4
    sget-object p0, Ll7/c$c;->ENUM_CLASS:Ll7/c$c;

    return-object p0

    .line 7
    :pswitch_5
    sget-object p0, Ll7/c$c;->INTERFACE:Ll7/c$c;

    return-object p0

    .line 8
    :pswitch_6
    sget-object p0, Ll7/c$c;->CLASS:Ll7/c$c;

    return-object p0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static valueOf(Ljava/lang/String;)Ll7/c$c;
    .locals 1

    .line 1
    const-class v0, Ll7/c$c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ll7/c$c;

    return-object p0
.end method

.method public static values()[Ll7/c$c;
    .locals 1

    .line 1
    sget-object v0, Ll7/c$c;->$VALUES:[Ll7/c$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ll7/c$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Ll7/c$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getNumber()I
    .locals 1

    .line 1
    iget v0, p0, Ll7/c$c;->value:I

    .line 2
    .line 3
    return v0
.end method
