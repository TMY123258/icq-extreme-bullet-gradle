package com.icq.wd.service;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.icq.wd.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatingPanelUi.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$FloatingPanelUiKt {
    public static final ComposableSingletons$FloatingPanelUiKt INSTANCE = new ComposableSingletons$FloatingPanelUiKt();

    /* renamed from: lambda$-98842564, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f127lambda$98842564 = ComposableLambdaKt.composableLambdaInstance(-98842564, false, new Function3() { // from class: com.icq.wd.service.ComposableSingletons$FloatingPanelUiKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$FloatingPanelUiKt.lambda__98842564$lambda$0((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: getLambda$-98842564$app, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m8341getLambda$98842564$app() {
        return f127lambda$98842564;
    }

    static final Unit lambda__98842564$lambda$0(BoxScope AvatarFrameBox, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AvatarFrameBox, "$this$AvatarFrameBox");
        ComposerKt.sourceInformation(composer, "C449@18328L39,448@18291L322:FloatingPanelUi.kt#fkiab5");
        if ((i & 6) == 0) {
            i |= composer.changed(AvatarFrameBox) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-98842564, i, -1, "com.icq.wd.service.ComposableSingletons$FloatingPanelUiKt.lambda$-98842564.<anonymous> (FloatingPanelUi.kt:448)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ball_avatar, composer, 0), (String) null, ClipKt.clip(AvatarFrameBox.matchParentSize(Modifier.INSTANCE), RoundedCornerShapeKt.getCircleShape()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composer, Painter.$stable | 24624, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
