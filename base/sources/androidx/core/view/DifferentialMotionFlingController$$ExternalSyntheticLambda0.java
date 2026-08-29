package androidx.core.view;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.SuperNotCalledException;
import androidx.startup.StartupException;
import com.termux.app.api.ResultReturner$ResultWriter;
import com.termux.app.api.SAFAPI;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DifferentialMotionFlingController$$ExternalSyntheticLambda0 implements OnApplyWindowInsetsListener, ResultReturner$ResultWriter {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DifferentialMotionFlingController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    public static /* synthetic */ void m(String str, int i, Object obj, int i2) {
        throw new IndexOutOfBoundsException(str + i + obj + i2);
    }

    public static /* synthetic */ void m$1(String str, Object obj, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        int[] iArr = DrawerLayout.THEME_ATTRS;
        DrawerLayout drawerLayout = (DrawerLayout) view;
        WindowInsetsCompat.Impl impl = windowInsetsCompat.mImpl;
        boolean z = false;
        boolean z2 = impl.getSystemWindowInsets().top > 0;
        drawerLayout.mLastInsets = windowInsetsCompat;
        drawerLayout.mDrawStatusBarBackground = z2;
        if (!z2 && drawerLayout.getBackground() == null) {
            z = true;
        }
        drawerLayout.setWillNotDraw(z);
        drawerLayout.requestLayout();
        return impl.consumeSystemWindowInsets();
    }

    @Override // com.termux.app.api.ResultReturner$ResultWriter
    public void writeResult(PrintWriter printWriter) {
        switch (this.$r8$classId) {
            case 9:
                printWriter.println("Cancelling all jobs");
                break;
            case 10:
                printWriter.println("No script path given");
                break;
            case 11:
                printWriter.println("No pending jobs");
                break;
            case 12:
                printWriter.println("Channel id not specified.");
                break;
            case 13:
                printWriter.println("Cannot create a channel without a name.");
                break;
            case 14:
                printWriter.println("Could not create/delete channel.");
                break;
            case 15:
                int i = SAFAPI.SAFActivity.$r8$clinit;
                printWriter.write("");
                break;
            case 16:
                printWriter.append("Missing action\n");
                break;
            case 17:
                printWriter.append("Invalid action\n");
                break;
            default:
                printWriter.append("No such device\n");
                break;
        }
    }

    public static /* synthetic */ void m$1(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void m(Object obj, Object obj2) {
        throw new SuperNotCalledException("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void m(Object obj, Object obj2, Throwable th) {
        throw new StartupException("Unable to instantiate fragment " + obj + obj2, th);
    }

    public static /* synthetic */ void m(String str) {
        throw new IllegalArgumentException(str);
    }

    public static /* synthetic */ void m() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }
}
