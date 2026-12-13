.class Lch/qos/logback/core/util/CharSequenceState;
.super Ljava/lang/Object;


# instance fields
.field final c:C

.field occurrences:I


# direct methods
.method public constructor <init>(C)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-char p1, p0, Lch/qos/logback/core/util/CharSequenceState;->c:C

    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    iput p1, p0, Lch/qos/logback/core/util/CharSequenceState;->occurrences:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public incrementOccurrences()V
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/core/util/CharSequenceState;->occurrences:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lch/qos/logback/core/util/CharSequenceState;->occurrences:I

    .line 6
    .line 7
    return-void
.end method
