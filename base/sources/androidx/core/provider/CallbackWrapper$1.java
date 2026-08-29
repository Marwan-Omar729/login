package androidx.core.provider;

import android.graphics.Typeface;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextHelper;
import androidx.core.provider.FontRequestWorker;
import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.termux.app.TermuxService;
import com.termux.app.extrakeys.ExtraKeysView;
import com.termux.app.extrakeys.SpecialButtonState;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class CallbackWrapper$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final Object val$callback;
    public final /* synthetic */ Object val$typeface;

    public CallbackWrapper$1(SwipeDismissBehavior swipeDismissBehavior, View view, boolean z) {
        this.$r8$classId = 2;
        this.val$typeface = swipeDismissBehavior;
        this.val$callback = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.val$typeface;
        Object obj2 = this.val$callback;
        switch (i) {
            case 0:
                ((AppCompatTextHelper.AnonymousClass1) ((TermuxService.AnonymousClass1) obj2).this$0).onFontRetrieved((Typeface) obj);
                break;
            case 1:
                ((FontRequestWorker.AnonymousClass2) obj2).accept(obj);
                break;
            case 2:
                ViewDragHelper viewDragHelper = ((SwipeDismissBehavior) obj).viewDragHelper;
                if (viewDragHelper != null && viewDragHelper.continueSettling()) {
                    ((View) obj2).postOnAnimation(this);
                    break;
                }
                break;
            default:
                SpecialButtonState specialButtonState = (SpecialButtonState) obj2;
                boolean z = !specialButtonState.isActive;
                specialButtonState.isLocked = z;
                specialButtonState.setIsActive(z);
                ((ExtraKeysView) obj).mLongPressCount++;
                break;
        }
    }

    public /* synthetic */ CallbackWrapper$1(Object obj, int i, Object obj2) {
        this.$r8$classId = i;
        this.val$callback = obj;
        this.val$typeface = obj2;
    }

    public CallbackWrapper$1(ExtraKeysView extraKeysView, SpecialButtonState specialButtonState) {
        this.$r8$classId = 3;
        this.val$typeface = extraKeysView;
        this.val$callback = specialButtonState;
    }
}
