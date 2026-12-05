package me.zenmor.dialogtweaks.platform.fabric;

//? fabric {

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.zenmor.dialogtweaks.DialogTweaks;
import me.zenmor.dialogtweaks.DialogTweaksConfigScreen;

public class ModMenuIntegration implements ModMenuApi {

	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		if (!DialogTweaks.xplat().isModLoaded("cloth-config")) {
			return parent -> null;
		}
		return DialogTweaksConfigScreen::create;
	}
}
//?}
