package androidx.core.view.inputmethod;

import android.app.job.JobInfo;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.core.view.insets.ProtectionGroup;
import androidx.core.view.insets.SystemBarStateMonitor;
import androidx.drawerlayout.widget.DrawerLayout;
import com.termux.app.TermuxFileReceiverActivity;
import com.termux.app.TermuxMessageDialogUtils$TextSetListener;
import com.termux.app.TermuxTerminalSessionActivityClient;
import com.termux.app.api.DialogAPI$DialogActivity;
import com.termux.app.api.MediaPlayerAPI$MediaCommandResult;
import com.termux.app.api.MediaPlayerAPI$MediaPlayerService;
import com.termux.app.api.MicRecorderAPI$MicRecorderService;
import com.termux.app.api.ResultReturner$ResultWriter;
import com.termux.app.api.SAFAPI;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class InputConnectionCompat$$ExternalSyntheticLambda0 implements OnApplyWindowInsetsListener, AccessibilityViewCommand, TermuxMessageDialogUtils$TextSetListener, DialogAPI$DialogActivity.InputResultListener, ResultReturner$ResultWriter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ InputConnectionCompat$$ExternalSyntheticLambda0(DialogAPI$DialogActivity dialogAPI$DialogActivity, DialogAPI$DialogActivity dialogAPI$DialogActivity2) {
        this.$r8$classId = 5;
        this.f$0 = dialogAPI$DialogActivity;
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        SystemBarStateMonitor systemBarStateMonitor = (SystemBarStateMonitor) this.f$0;
        ArrayList arrayList = systemBarStateMonitor.mCallbacks;
        WindowInsetsCompat.Impl impl = windowInsetsCompat.mImpl;
        Insets insetsMin = Insets.min(impl.getInsets(519), impl.getInsets(64));
        Insets insetsMin2 = Insets.min(impl.getInsetsIgnoringVisibility(519), impl.getInsetsIgnoringVisibility(64));
        if (!insetsMin.equals(systemBarStateMonitor.mInsets) || !insetsMin2.equals(systemBarStateMonitor.mInsetsIgnoringVisibility)) {
            systemBarStateMonitor.mInsets = insetsMin;
            systemBarStateMonitor.mInsetsIgnoringVisibility = insetsMin2;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ArrayList arrayList2 = ((ProtectionGroup) arrayList.get(size)).mProtections;
                int size2 = arrayList2.size() - 1;
                if (size2 >= 0) {
                    arrayList2.get(size2).getClass();
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m();
                    return null;
                }
            }
        }
        return windowInsetsCompat;
    }

    @Override // com.termux.app.api.DialogAPI$DialogActivity.InputResultListener
    public void onResult(TermuxTerminalSessionActivityClient termuxTerminalSessionActivityClient) {
        DialogAPI$DialogActivity dialogAPI$DialogActivity = (DialogAPI$DialogActivity) this.f$0;
        int i = DialogAPI$DialogActivity.$r8$clinit;
        dialogAPI$DialogActivity.postResult(termuxTerminalSessionActivityClient);
        dialogAPI$DialogActivity.finish();
    }

    @Override // com.termux.app.TermuxMessageDialogUtils$TextSetListener
    public void onTextSet(String str) {
        TermuxFileReceiverActivity termuxFileReceiverActivity = (TermuxFileReceiverActivity) this.f$0;
        int i = TermuxFileReceiverActivity.$r8$clinit;
        termuxFileReceiverActivity.finish();
    }

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public boolean perform(View view) {
        DrawerLayout drawerLayout = (DrawerLayout) this.f$0;
        if (!DrawerLayout.isDrawerOpen(view) || drawerLayout.getDrawerLockMode(view) == 2) {
            return false;
        }
        drawerLayout.closeDrawer(view);
        return true;
    }

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public void writeResult(PrintWriter printWriter) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 6:
                printWriter.println((StringBuilder) obj);
                break;
            case 7:
                Locale locale = Locale.ENGLISH;
                printWriter.println("Cancelling ".concat(SAFAPI.formatJobInfo((JobInfo) obj)));
                break;
            case 8:
                MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult = (MediaPlayerAPI$MediaCommandResult) obj;
                MediaPlayer mediaPlayer = MediaPlayerAPI$MediaPlayerService.mediaPlayer;
                printWriter.append((CharSequence) mediaPlayerAPI$MediaCommandResult.message).append("\n");
                String str = mediaPlayerAPI$MediaCommandResult.error;
                if (str != null) {
                    printWriter.append((CharSequence) str).append("\n");
                }
                printWriter.flush();
                printWriter.close();
                break;
            default:
                MediaPlayerAPI$MediaCommandResult mediaPlayerAPI$MediaCommandResult2 = (MediaPlayerAPI$MediaCommandResult) obj;
                MediaRecorder mediaRecorder = MicRecorderAPI$MicRecorderService.mediaRecorder;
                printWriter.append((CharSequence) mediaPlayerAPI$MediaCommandResult2.message).append("\n");
                String str2 = mediaPlayerAPI$MediaCommandResult2.error;
                if (str2 != null) {
                    printWriter.append((CharSequence) str2).append("\n");
                }
                printWriter.flush();
                printWriter.close();
                break;
        }
    }

    public /* synthetic */ InputConnectionCompat$$ExternalSyntheticLambda0(int i, Object obj) {
        this.$r8$classId = i;
        this.f$0 = obj;
    }
}
