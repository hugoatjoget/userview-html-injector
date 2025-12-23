package org.joget.marketplace;

import javax.servlet.http.HttpServletRequest;
import org.joget.apps.app.model.UiHtmlInjectorPluginAbstract;
import org.joget.apps.app.service.AppUtil;
import org.joget.plugin.base.SystemConfigurablePlugin;
import org.joget.plugin.property.model.PropertyEditable;

public class UserviewHTMLInjector extends UiHtmlInjectorPluginAbstract implements PropertyEditable, SystemConfigurablePlugin {

    @Override
    public String getName() {
        return "Userview HTML Injector";
    }

    @Override
    public String getVersion() {
        return "8.2.0";
    }

    @Override
    public String getDescription() {
        return "Appends HTML into userview runtime pages";
    }

    @Override
    public String[] getInjectUrlPatterns() {
        return new String[]{"/web/userview/**", "/web/embed/userview/**"};
    }

    @Override
    public String getHtml(HttpServletRequest request) {
        // Read property from system plugin configuration
        String customHtml = getPropertyString("customHtml");

        // Return raw HTML as-is to be prepended
        return customHtml;
    }

    @Override
    public boolean isIncludeForAjaxThemePageSwitching() {
        String isIncludeForAjaxThemePageSwitching = getPropertyString("isIncludeForAjaxThemePageSwitching");
        if(isIncludeForAjaxThemePageSwitching != null && isIncludeForAjaxThemePageSwitching.equals("true")){
            return true;
        }else{
            return false;
        }
    }
    
    @Override
    public String getPropertyOptions() {
        return AppUtil.readPluginResource(getClass().getName(), "/properties/UserviewHTMLInjector.json", null, true, "messages/UserviewHTMLInjector");
    }

    @Override
    public String getLabel() {
        return "Userview HTML Injector";
    }

}
