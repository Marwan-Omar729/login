package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.ActivityResult;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentManager$8 {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ FragmentManagerImpl this$0;

    public /* synthetic */ FragmentManager$8(FragmentManagerImpl fragmentManagerImpl, int i) {
        this.$r8$classId = i;
        this.this$0 = fragmentManagerImpl;
    }

    public final void onActivityResult(Object obj) {
        int i = this.$r8$classId;
        FragmentManagerImpl fragmentManagerImpl = this.this$0;
        switch (i) {
            case 0:
                ActivityResult activityResult = (ActivityResult) obj;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl.mLaunchedFragments.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    String str = fragmentManager$LaunchedFragmentInfo.mWho;
                    int i2 = fragmentManager$LaunchedFragmentInfo.mRequestCode;
                    Fragment fragmentFindFragmentByWho = fragmentManagerImpl.mFragmentStore.findFragmentByWho(str);
                    if (fragmentFindFragmentByWho == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
                    } else {
                        fragmentFindFragmentByWho.onActivityResult(i2, activityResult.mResultCode, activityResult.mData);
                    }
                }
                break;
            case 1:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    iArr[i3] = ((Boolean) arrayList.get(i3)).booleanValue() ? 0 : -1;
                }
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl.mLaunchedFragments.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str2 = fragmentManager$LaunchedFragmentInfo2.mWho;
                    if (fragmentManagerImpl.mFragmentStore.findFragmentByWho(str2) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str2);
                    }
                }
                break;
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl.mLaunchedFragments.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    String str3 = fragmentManager$LaunchedFragmentInfo3.mWho;
                    int i4 = fragmentManager$LaunchedFragmentInfo3.mRequestCode;
                    Fragment fragmentFindFragmentByWho2 = fragmentManagerImpl.mFragmentStore.findFragmentByWho(str3);
                    if (fragmentFindFragmentByWho2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    } else {
                        fragmentFindFragmentByWho2.onActivityResult(i4, activityResult2.mResultCode, activityResult2.mData);
                    }
                }
                break;
        }
    }
}
