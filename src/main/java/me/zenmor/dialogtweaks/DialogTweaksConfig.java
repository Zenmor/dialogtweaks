package me.zenmor.dialogtweaks;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class DialogTweaksConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	private static DialogTweaksConfig instance = new DialogTweaksConfig();

	public boolean hideFocusHighlight = true;
	public boolean hideWarningButton = true;
	public boolean closeWithInventoryKey = true;
	public boolean alwaysAllowEscape = false;

	public static DialogTweaksConfig get() {
		return instance;
	}

	public static void load() {
		Path path = path();
		if (Files.exists(path)) {
			try {
				DialogTweaksConfig loaded = GSON.fromJson(Files.readString(path), DialogTweaksConfig.class);
				if (loaded != null) {
					instance = loaded;
				}
			} catch (IOException | JsonParseException e) {
				DialogTweaks.LOGGER.warn("Couldn't read {}, using defaults", path, e);
			}
		}
		save();
	}

	public static void save() {
		Path path = path();
		try {
			Files.createDirectories(path.getParent());
			Files.writeString(path, GSON.toJson(instance));
		} catch (IOException e) {
			DialogTweaks.LOGGER.warn("Couldn't save {}", path, e);
		}
	}

	private static Path path() {
		return DialogTweaks.xplat().configDir().resolve(DialogTweaks.MOD_ID + ".json");
	}
}
