package top.littlew.dlsp;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class XposedInit implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        XposedHelpers.findAndHookMethod(
                XposedHelpers.findClass("com.android.systemui.keyguard.ui.view.layout.sections.DefaultSettingsPopupMenuSection", lpparam.classLoader),
                "bindData",
                XposedHelpers.findClass("androidx.constraintlayout.widget.ConstraintLayout", lpparam.classLoader),
                new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam param) {
                        param.setResult(null);
                    }
                }
        );
    }
}
