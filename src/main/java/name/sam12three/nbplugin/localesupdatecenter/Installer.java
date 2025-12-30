package name.sam12three.nbplugin.localesupdatecenter;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import org.netbeans.api.autoupdate.UpdateUnitProvider;
import org.netbeans.api.autoupdate.UpdateUnitProviderFactory;
import org.openide.modules.ModuleInstall;

public class Installer extends ModuleInstall {

    private static final String NB_LOCALES_UPDATE_CENTER_NAME = "NB locales update center";

    @Override
    public void restored() {
        try {
            UpdateUnitProviderFactory unitProviderFactory = UpdateUnitProviderFactory.getDefault();
            remove_plugin_NB_LOCALES_UPDATE_CENTER_NAME(unitProviderFactory);
            System.out.println("--------------> Install locales center plugin <--------------");
            UpdateUnitProvider created = unitProviderFactory
                    //    .create(NB_LOCALES_UPDATE_CENTER_NAME, NB_LOCALES_UPDATE_CENTER_NAME, new URL("file:/Users/samsharaf/Library/CloudStorage/GoogleDrive-sharaf.husam@gmail.com/My%20Drive/PROJECTS-upgarde-nbm/nb-ide-locales/fragments-kit/target/netbeans_site/updates.xml"));
                    //    .create("NB locales update center", "Netbeans locales update center plugin from GitHub", new URL("https://raw.githubusercontent.com/SamSharaf/nb-locales-try/refs/heads/main/netbeans_site/updates.xml"));
                    .create(NB_LOCALES_UPDATE_CENTER_NAME, NB_LOCALES_UPDATE_CENTER_NAME, new URL("https://raw.githubusercontent.com/SamSharaf/nb-locales-try/refs/heads/main/netbeans_site/updates.xml"));
            created.setEnable(true);
            created.setTrusted(true);
            created.refresh(null, true);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    private void remove_plugin_NB_LOCALES_UPDATE_CENTER_NAME(UpdateUnitProviderFactory unitProviderFactory) {
        List<UpdateUnitProvider> updateUnitProviders = unitProviderFactory.getUpdateUnitProviders(false);
        boolean empty = updateUnitProviders.stream().filter(p -> p.getName().equalsIgnoreCase(NB_LOCALES_UPDATE_CENTER_NAME)).findAny().isEmpty();
        if (!empty) {
            System.out.println("--------------> REMOVE locales center plugin <--------------");
            UpdateUnitProvider providerToRemove = updateUnitProviders.stream().filter(p -> p.getName().equalsIgnoreCase(NB_LOCALES_UPDATE_CENTER_NAME)).findFirst().orElseThrow();
            unitProviderFactory.remove(providerToRemove);
            try {
                unitProviderFactory.refreshProviders(null, true);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    @Override
    public void uninstalled() {
        System.out.println("--------------> Uninstall locales center plugin <--------------");
        UpdateUnitProviderFactory unitProviderFactory = UpdateUnitProviderFactory.getDefault();
        remove_plugin_NB_LOCALES_UPDATE_CENTER_NAME(unitProviderFactory);
    }
}
