package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import androidx.emoji2.text.MetadataRepo;
import androidx.fragment.R$styleable;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {
    public final FragmentManagerImpl mFragmentManager;

    public FragmentLayoutInflaterFactory(FragmentManagerImpl fragmentManagerImpl) {
        this.mFragmentManager = fragmentManagerImpl;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        FragmentStateManager fragmentStateManagerCreateOrGetFragmentStateManager;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        FragmentManagerImpl fragmentManagerImpl = this.mFragmentManager;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, fragmentManagerImpl);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(FragmentManager$3.loadClass(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentFindFragmentById = resourceId != -1 ? fragmentManagerImpl.findFragmentById(resourceId) : null;
                    if (fragmentFindFragmentById == null && string != null) {
                        MetadataRepo metadataRepo = fragmentManagerImpl.mFragmentStore;
                        ArrayList arrayList = (ArrayList) metadataRepo.mMetadataList;
                        int size = arrayList.size() - 1;
                        while (true) {
                            if (size >= 0) {
                                Fragment fragment = (Fragment) arrayList.get(size);
                                if (fragment != null && string.equals(fragment.mTag)) {
                                    fragmentFindFragmentById = fragment;
                                    break;
                                }
                                size--;
                            } else {
                                Iterator it = ((HashMap) metadataRepo.mEmojiCharArray).values().iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        fragmentFindFragmentById = null;
                                        break;
                                    }
                                    FragmentStateManager fragmentStateManager = (FragmentStateManager) it.next();
                                    if (fragmentStateManager != null) {
                                        Fragment fragment2 = fragmentStateManager.mFragment;
                                        if (string.equals(fragment2.mTag)) {
                                            fragmentFindFragmentById = fragment2;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (fragmentFindFragmentById == null && id != -1) {
                        fragmentFindFragmentById = fragmentManagerImpl.findFragmentById(id);
                    }
                    if (fragmentFindFragmentById == null) {
                        FragmentManager$3 fragmentFactory = fragmentManagerImpl.getFragmentFactory();
                        context.getClassLoader();
                        fragmentFindFragmentById = fragmentFactory.instantiate(attributeValue);
                        fragmentFindFragmentById.mFromLayout = true;
                        fragmentFindFragmentById.mFragmentId = resourceId != 0 ? resourceId : id;
                        fragmentFindFragmentById.mContainerId = id;
                        fragmentFindFragmentById.mTag = string;
                        fragmentFindFragmentById.mInLayout = true;
                        fragmentFindFragmentById.mFragmentManager = fragmentManagerImpl;
                        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks = fragmentManagerImpl.mHost;
                        fragmentFindFragmentById.mHost = fragmentActivity$HostCallbacks;
                        AppCompatActivity appCompatActivity = fragmentActivity$HostCallbacks.mContext;
                        fragmentFindFragmentById.mCalled = true;
                        if ((fragmentActivity$HostCallbacks == null ? null : fragmentActivity$HostCallbacks.mActivity) != null) {
                            fragmentFindFragmentById.mCalled = true;
                        }
                        fragmentStateManagerCreateOrGetFragmentStateManager = fragmentManagerImpl.addFragment(fragmentFindFragmentById);
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            Log.v("FragmentManager", "Fragment " + fragmentFindFragmentById + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (fragmentFindFragmentById.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentFindFragmentById.mInLayout = true;
                        fragmentFindFragmentById.mFragmentManager = fragmentManagerImpl;
                        FragmentActivity$HostCallbacks fragmentActivity$HostCallbacks2 = fragmentManagerImpl.mHost;
                        fragmentFindFragmentById.mHost = fragmentActivity$HostCallbacks2;
                        AppCompatActivity appCompatActivity2 = fragmentActivity$HostCallbacks2.mContext;
                        fragmentFindFragmentById.mCalled = true;
                        if ((fragmentActivity$HostCallbacks2 == null ? null : fragmentActivity$HostCallbacks2.mActivity) != null) {
                            fragmentFindFragmentById.mCalled = true;
                        }
                        fragmentStateManagerCreateOrGetFragmentStateManager = fragmentManagerImpl.createOrGetFragmentStateManager(fragmentFindFragmentById);
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + fragmentFindFragmentById + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    FragmentStrictMode.Policy policy = FragmentStrictMode.defaultPolicy;
                    FragmentStrictMode.logIfDebuggingEnabled(new FragmentReuseViolation(fragmentFindFragmentById, "Attempting to use <fragment> tag to add fragment " + fragmentFindFragmentById + " to container " + viewGroup));
                    FragmentStrictMode.getNearestPolicy(fragmentFindFragmentById).getClass();
                    fragmentFindFragmentById.mContainer = viewGroup;
                    fragmentStateManagerCreateOrGetFragmentStateManager.moveToExpectedState();
                    fragmentStateManagerCreateOrGetFragmentStateManager.ensureInflatedView();
                    DifferentialMotionFlingController$$ExternalSyntheticLambda0.m("Fragment ", attributeValue, " did not create a view.");
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
