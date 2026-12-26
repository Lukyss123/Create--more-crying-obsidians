package net.mcreator.createmorecryingobsidian;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import net.neoforged.fml.loading.FMLPaths;

import org.slf4j.Logger;

import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public class FanProcessingBridge {

	private static final Logger LOGGER = LogUtils.getLogger();
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	public static final TagKey<Item> BLOCKED_TAG =
		TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("create_more_crying_obsidian", "wind_chamber_blocked"));

	public static class Settings {
		@SerializedName("_help")
		public List<String> help = List.of(
			"enabled: false = komora nezpracovava originalni fan recepty (zustanou jen tvoje wind_processing recepty)",
			"base_fan_ticks: kolik ticku trva normalni fan (Create default 150)",
			"speed_factor: 1.0 = stejne jako fan pri 64 RPM a az 3x rychleji pri 256 RPM, 2.0 = dvakrat rychleji nez to",
			"max_batch: kolik kusu se zpracuje najednou (kazdy dalsi kus pridava 5 procent casu), 1 = po jednom",
			"blocked_recipes: ID konkretnich receptu, ktere komora NEZPRACUJE. ID = cesta souboru receptu, napr. create:splashing/gravel . * = libovolny text. Plati pro vitr splashing, haunting, smoking, blasting",
			"blocked_inputs: ID itemu, ktere komora v originalnich fan receptech NEZPRACUJE (vsude). Priklady: minecraft:gravel , somemod:*",
			"disabled_wind_types: typy vetru, pro ktere se originalni recepty nepouzivaji. Priklad: create:smoking",
			"Dalsi zpusob blokovani itemu pres datapack: item tag create_more_crying_obsidian:wind_chamber_blocked"
		);
		public boolean enabled = true;
		@SerializedName("base_fan_ticks")
		public int baseFanTicks = 150;
		@SerializedName("speed_factor")
		public double speedFactor = 1.0;
		@SerializedName("max_batch")
		public int maxBatch = 64;
		@SerializedName("blocked_recipes")
		public List<String> blockedRecipes = new ArrayList<>();
		@SerializedName("blocked_inputs")
		public List<String> blockedInputs = new ArrayList<>();
		@SerializedName("disabled_wind_types")
		public List<String> disabledWindTypes = new ArrayList<>();
	}

	private static Settings settings = new Settings();
	private static List<Pattern> blockedRecipePatterns = List.of();
	private static List<Pattern> blocked = List.of();
	private static Set<String> disabledTypes = Set.of();
	private static boolean loaded = false;
	private static long knownModified = 0;
	private static long lastCheckMs = 0;
	private static int version = 0;

	private static Path configPath() {
		return FMLPaths.CONFIGDIR.get().resolve("create_more_crying_obsidian").resolve("wind_chamber_fan_processing.json");
	}

	private static long configModified() {
		try {
			Path p = configPath();
			return Files.exists(p) ? Files.getLastModifiedTime(p).toMillis() : 0;
		} catch (Exception e) {
			return 0;
		}
	}

	private static Settings load() {
		Path path = configPath();
		try {
			if (!Files.exists(path)) {
				Files.createDirectories(path.getParent());
				Settings defaults = new Settings();
				try (Writer w = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
					GSON.toJson(defaults, w);
				}
				return defaults;
			}
			try (Reader r = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
				Settings s = GSON.fromJson(r, Settings.class);
				if (s == null) s = new Settings();
				if (s.baseFanTicks <= 0) s.baseFanTicks = 150;
				if (s.speedFactor <= 0) s.speedFactor = 1.0;
				if (s.maxBatch <= 0) s.maxBatch = 1;
				if (s.blockedRecipes == null) s.blockedRecipes = new ArrayList<>();
				if (s.blockedInputs == null) s.blockedInputs = new ArrayList<>();
				if (s.disabledWindTypes == null) s.disabledWindTypes = new ArrayList<>();
				return s;
			}
		} catch (Exception e) {
			LOGGER.error("[WindChamber] Nepodarilo se nacist {} - pouzivam vychozi nastaveni", path, e);
			return new Settings();
		}
	}

	private static List<Pattern> compile(List<String> globs) {
		List<Pattern> list = new ArrayList<>();
		for (String g : globs) {
			if (g == null || g.isBlank()) continue;
			String[] parts = g.trim().split("\\*", -1);
			StringBuilder sb = new StringBuilder();
			for (int i = 0; i < parts.length; i++) {
				if (i > 0) sb.append(".*");
				sb.append(Pattern.quote(parts[i]));
			}
			list.add(Pattern.compile(sb.toString()));
		}
		return list;
	}

	public static synchronized Settings get() {
		long now = System.currentTimeMillis();
		if (!loaded || now - lastCheckMs > 2000) {
			lastCheckMs = now;
			long modified = configModified();
			if (!loaded || modified != knownModified) {
				settings = load();
				blockedRecipePatterns = compile(settings.blockedRecipes);
				blocked = compile(settings.blockedInputs);
				disabledTypes = new HashSet<>(settings.disabledWindTypes);
				knownModified = configModified();
				version++;
				loaded = true;
			}
		}
		return settings;
	}

	public static synchronized int getVersion() {
		get();
		return version;
	}

	public static synchronized boolean isRecipeBlocked(String recipeId) {
		get();
		for (Pattern p : blockedRecipePatterns)
			if (p.matcher(recipeId).matches()) return true;
		return false;
	}

	public static synchronized boolean isInputBlocked(ItemStack stack) {
		get();
		if (stack.is(BLOCKED_TAG)) return true;
		String id = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
		for (Pattern p : blocked)
			if (p.matcher(id).matches()) return true;
		return false;
	}

	public static synchronized boolean isWindTypeDisabled(ResourceLocation id) {
		get();
		return disabledTypes.contains(id.toString());
	}
}