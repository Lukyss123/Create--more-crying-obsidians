package net.mcreator.createmorecryingobsidian;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.netty.buffer.ByteBuf;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;

import net.neoforged.neoforge.fluids.FluidStack;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WindProcessingRecipe implements Recipe<WindProcessingRecipe.WindProcessingInput> {

	private final List<Input> inputs;
	private final List<FluidInput> fluidInputs;
	private final List<Result> results;
	private final List<FluidResult> fluidResults;
	private final Optional<ResourceLocation> requiredWindType;
	private final int processingTime;
	private final List<String> replaces;

	public WindProcessingRecipe(List<Input> inputs, List<FluidInput> fluidInputs, List<Result> results, List<FluidResult> fluidResults,
								Optional<ResourceLocation> requiredWindType, int processingTime, List<String> replaces) {
		this.inputs = inputs;
		this.fluidInputs = fluidInputs;
		this.results = results;
		this.fluidResults = fluidResults;
		this.requiredWindType = requiredWindType;
		this.processingTime = processingTime;
		this.replaces = replaces;
	}

	public WindProcessingRecipe(List<Input> inputs, List<FluidInput> fluidInputs, List<Result> results, List<FluidResult> fluidResults,
								Optional<ResourceLocation> requiredWindType, int processingTime) {
		this(inputs, fluidInputs, results, fluidResults, requiredWindType, processingTime, List.of());
	}

	public record WindProcessingInput(List<ItemStack> items, List<FluidStack> fluids) implements RecipeInput {
		@Override
		public ItemStack getItem(int index) {
			return index >= 0 && index < items.size() ? items.get(index) : ItemStack.EMPTY;
		}

		@Override
		public int size() {
			return items.size();
		}
	}

	public record Assignment(List<Integer> itemSlots, List<Integer> fluidTanks) {}

	public Optional<Assignment> resolveAssignment(WindProcessingInput input) {
		if (inputs.isEmpty() && fluidInputs.isEmpty())
			return Optional.empty();

		List<Integer> usedSlots = new ArrayList<>();
		List<Integer> itemSlots = new ArrayList<>();
		for (Input req : inputs) {
			int found = -1;
			for (int i = 0; i < input.items().size(); i++) {
				if (usedSlots.contains(i)) continue;
				ItemStack stack = input.items().get(i);
				if (stack.isEmpty()) continue;
				if (req.ingredient().test(stack) && stack.getCount() >= req.count()) {
					found = i;
					break;
				}
			}
			if (found == -1) return Optional.empty();
			usedSlots.add(found);
			itemSlots.add(found);
		}

		List<Integer> usedTanks = new ArrayList<>();
		List<Integer> fluidTanks = new ArrayList<>();
		for (FluidInput req : fluidInputs) {
			int found = -1;
			for (int i = 0; i < input.fluids().size(); i++) {
				if (usedTanks.contains(i)) continue;
				FluidStack fs = input.fluids().get(i);
				if (fs.isEmpty()) continue;
				if (fs.getFluid().isSame(req.fluid()) && fs.getAmount() >= req.amount()) {
					found = i;
					break;
				}
			}
			if (found == -1) return Optional.empty();
			usedTanks.add(found);
			fluidTanks.add(found);
		}

		return Optional.of(new Assignment(itemSlots, fluidTanks));
	}

	@Override
	public boolean matches(WindProcessingInput input, Level level) {
		return resolveAssignment(input).isPresent();
	}

	@Override
	public ItemStack assemble(WindProcessingInput input, HolderLookup.Provider registries) {
		return results.isEmpty() ? ItemStack.EMPTY : results.get(0).item().copy();
	}

	public List<Input> getInputs() {
		return inputs;
	}

	public List<FluidInput> getFluidInputs() {
		return fluidInputs;
	}

	public List<Result> getResults() {
		return results;
	}

	public List<FluidResult> getFluidResults() {
		return fluidResults;
	}

	public Optional<ResourceLocation> getRequiredWindType() {
		return requiredWindType;
	}

	public int getProcessingTime() {
		return processingTime;
	}

	public List<String> getReplaces() {
		return replaces;
	}

	@Override
	public boolean canCraftInDimensions(int width, int height) {
		return true;
	}

	@Override
	public ItemStack getResultItem(HolderLookup.Provider registries) {
		return results.isEmpty() ? ItemStack.EMPTY : results.get(0).item().copy();
	}

	@Override
	public net.minecraft.core.NonNullList<Ingredient> getIngredients() {
		net.minecraft.core.NonNullList<Ingredient> list = net.minecraft.core.NonNullList.create();
		for (Input input : inputs) list.add(input.ingredient());
		return list;
	}

	@Override
	public RecipeSerializer<?> getSerializer() {
		return WindProcessingRecipes.WIND_PROCESSING_SERIALIZER;
	}

	@Override
	public RecipeType<?> getType() {
		return WindProcessingRecipes.WIND_PROCESSING;
	}

	public record Input(Ingredient ingredient, int count, float consumeChance) {

		public static final Codec<Input> CODEC = new Codec<Input>() {
			@Override
			public <T> com.mojang.serialization.DataResult<com.mojang.datafixers.util.Pair<Input, T>> decode(com.mojang.serialization.DynamicOps<T> ops, T input) {
				return Ingredient.CODEC.decode(ops, input).flatMap(ingredientPair -> {
					Ingredient ingredient = ingredientPair.getFirst();
					com.mojang.serialization.Dynamic<T> dynamic = new com.mojang.serialization.Dynamic<>(ops, input);
					int count = dynamic.get("count").asInt(1);
					float consumeChance = dynamic.get("consume_chance").asFloat(1.0f);
					return com.mojang.serialization.DataResult.success(
						com.mojang.datafixers.util.Pair.of(new Input(ingredient, count, consumeChance), ingredientPair.getSecond()));
				});
			}

			@Override
			public <T> com.mojang.serialization.DataResult<T> encode(Input input, com.mojang.serialization.DynamicOps<T> ops, T prefix) {
				return Ingredient.CODEC.encode(input.ingredient(), ops, prefix).flatMap(encoded ->
					ops.mergeToMap(encoded, ops.createString("count"), ops.createInt(input.count()))
						.flatMap(withCount -> ops.mergeToMap(withCount, ops.createString("consume_chance"), ops.createFloat(input.consumeChance()))));
			}
		};

		public static final StreamCodec<RegistryFriendlyByteBuf, Input> STREAM_CODEC = StreamCodec.composite(
			Ingredient.CONTENTS_STREAM_CODEC, Input::ingredient,
			ByteBufCodecs.INT, Input::count,
			ByteBufCodecs.FLOAT, Input::consumeChance,
			Input::new
		);
	}

	public record FluidInput(Fluid fluid, int amount, float consumeChance) {
		public static final Codec<FluidInput> CODEC = RecordCodecBuilder.create(inst -> inst.group(
			BuiltInRegistries.FLUID.byNameCodec().fieldOf("fluid").forGetter(FluidInput::fluid),
			Codec.intRange(1, Integer.MAX_VALUE).fieldOf("amount").forGetter(FluidInput::amount),
			Codec.FLOAT.optionalFieldOf("consume_chance", 1.0f).forGetter(FluidInput::consumeChance)
		).apply(inst, FluidInput::new));

		public static final StreamCodec<RegistryFriendlyByteBuf, FluidInput> STREAM_CODEC = StreamCodec.composite(
			ByteBufCodecs.registry(Registries.FLUID), FluidInput::fluid,
			ByteBufCodecs.INT, FluidInput::amount,
			ByteBufCodecs.FLOAT, FluidInput::consumeChance,
			FluidInput::new
		);
	}

	public record IngredientEntry(Optional<Input> itemEntry, Optional<FluidInput> fluidEntry) {
		public static IngredientEntry ofItem(Input i) { return new IngredientEntry(Optional.of(i), Optional.empty()); }
		public static IngredientEntry ofFluid(FluidInput f) { return new IngredientEntry(Optional.empty(), Optional.of(f)); }
		public boolean isFluid() { return fluidEntry.isPresent(); }
		public Input itemInput() { return itemEntry.get(); }
		public FluidInput fluidInput() { return fluidEntry.get(); }

		public static final Codec<IngredientEntry> CODEC = new Codec<IngredientEntry>() {
			@Override
			public <T> com.mojang.serialization.DataResult<com.mojang.datafixers.util.Pair<IngredientEntry, T>> decode(com.mojang.serialization.DynamicOps<T> ops, T input) {
				com.mojang.serialization.Dynamic<T> dynamic = new com.mojang.serialization.Dynamic<>(ops, input);
				boolean isFluid = dynamic.get("type").asString("").equals("fluid_stack")
					|| dynamic.get("fluid").result().isPresent();
				if (isFluid) {
					return FluidInput.CODEC.decode(ops, input)
						.map(p -> com.mojang.datafixers.util.Pair.of(IngredientEntry.ofFluid(p.getFirst()), p.getSecond()));
				}
				return Input.CODEC.decode(ops, input)
					.map(p -> com.mojang.datafixers.util.Pair.of(IngredientEntry.ofItem(p.getFirst()), p.getSecond()));
			}

			@Override
			public <T> com.mojang.serialization.DataResult<T> encode(IngredientEntry entry, com.mojang.serialization.DynamicOps<T> ops, T prefix) {
				if (entry.isFluid()) return FluidInput.CODEC.encode(entry.fluidInput(), ops, prefix);
				return Input.CODEC.encode(entry.itemInput(), ops, prefix);
			}
		};
	}

	public record Result(ItemStack item, float chance) {
		public static final Codec<Result> CODEC = RecordCodecBuilder.create(inst -> inst.group(
			BuiltInRegistries.ITEM.byNameCodec().fieldOf("id").forGetter(r -> r.item().getItem()),
			Codec.intRange(1, 99).optionalFieldOf("count", 1).forGetter(r -> r.item().getCount()),
			Codec.FLOAT.optionalFieldOf("chance", 1.0f).forGetter(Result::chance)
		).apply(inst, (item, count, chance) -> new Result(new ItemStack(item, count), chance)));

		public static final StreamCodec<RegistryFriendlyByteBuf, Result> STREAM_CODEC = StreamCodec.composite(
			ItemStack.STREAM_CODEC, Result::item,
			ByteBufCodecs.FLOAT, Result::chance,
			Result::new
		);
	}

	public record FluidResult(FluidStack fluid, float chance) {
		public static final Codec<FluidResult> CODEC = RecordCodecBuilder.create(inst -> inst.group(
			BuiltInRegistries.FLUID.byNameCodec().fieldOf("fluid").forGetter(r -> r.fluid().getFluid()),
			Codec.intRange(1, Integer.MAX_VALUE).fieldOf("amount").forGetter(r -> r.fluid().getAmount()),
			Codec.FLOAT.optionalFieldOf("chance", 1.0f).forGetter(FluidResult::chance)
		).apply(inst, (fluid, amount, chance) -> new FluidResult(new FluidStack(fluid, amount), chance)));

		public static final StreamCodec<RegistryFriendlyByteBuf, FluidResult> STREAM_CODEC = StreamCodec.composite(
			FluidStack.STREAM_CODEC, FluidResult::fluid,
			ByteBufCodecs.FLOAT, FluidResult::chance,
			FluidResult::new
		);
	}

	public static class Serializer implements RecipeSerializer<WindProcessingRecipe> {
		public static final Serializer INSTANCE = new Serializer();

		private record RawData(List<IngredientEntry> ingredients, List<Result> results, List<FluidResult> fluidResults,
								Optional<ResourceLocation> windType, int processingTime, List<String> replaces) {
			static final MapCodec<RawData> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
				IngredientEntry.CODEC.listOf().optionalFieldOf("ingredients", List.of()).forGetter(RawData::ingredients),
				Result.CODEC.listOf().optionalFieldOf("results", List.of()).forGetter(RawData::results),
				FluidResult.CODEC.listOf().optionalFieldOf("fluid_results", List.of()).forGetter(RawData::fluidResults),
				ResourceLocation.CODEC.optionalFieldOf("wind_type").forGetter(RawData::windType),
				Codec.INT.optionalFieldOf("processing_time", 100).forGetter(RawData::processingTime),
				Codec.STRING.listOf().optionalFieldOf("replaces", List.of()).forGetter(RawData::replaces)
			).apply(inst, RawData::new));
		}

		public static final MapCodec<WindProcessingRecipe> CODEC = RawData.CODEC.xmap(
			raw -> {
				List<Input> items = new ArrayList<>();
				List<FluidInput> fluids = new ArrayList<>();
				for (IngredientEntry e : raw.ingredients()) {
					if (e.isFluid()) fluids.add(e.fluidInput());
					else items.add(e.itemInput());
				}
				return new WindProcessingRecipe(items, fluids, raw.results(), raw.fluidResults(), raw.windType(), raw.processingTime(), raw.replaces());
			},
			recipe -> {
				List<IngredientEntry> combined = new ArrayList<>();
				for (Input i : recipe.getInputs()) combined.add(IngredientEntry.ofItem(i));
				for (FluidInput f : recipe.getFluidInputs()) combined.add(IngredientEntry.ofFluid(f));
				return new RawData(combined, recipe.getResults(), recipe.getFluidResults(), recipe.getRequiredWindType(), recipe.getProcessingTime(), recipe.getReplaces());
			}
		);

		private static final StreamCodec<RegistryFriendlyByteBuf, List<Input>> INPUTS = Input.STREAM_CODEC.apply(ByteBufCodecs.list());
		private static final StreamCodec<RegistryFriendlyByteBuf, List<FluidInput>> FLUID_INPUTS = FluidInput.STREAM_CODEC.apply(ByteBufCodecs.list());
		private static final StreamCodec<RegistryFriendlyByteBuf, List<Result>> RESULTS = Result.STREAM_CODEC.apply(ByteBufCodecs.list());
		private static final StreamCodec<RegistryFriendlyByteBuf, List<FluidResult>> FLUID_RESULTS = FluidResult.STREAM_CODEC.apply(ByteBufCodecs.list());
		private static final StreamCodec<ByteBuf, Optional<ResourceLocation>> WIND_TYPE = ByteBufCodecs.optional(ResourceLocation.STREAM_CODEC);
		private static final StreamCodec<ByteBuf, List<String>> REPLACES = ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list());

		public static final StreamCodec<RegistryFriendlyByteBuf, WindProcessingRecipe> STREAM_CODEC = new StreamCodec<>() {
			@Override
			public WindProcessingRecipe decode(RegistryFriendlyByteBuf buf) {
				List<Input> inputs = INPUTS.decode(buf);
				List<FluidInput> fluidInputs = FLUID_INPUTS.decode(buf);
				List<Result> results = RESULTS.decode(buf);
				List<FluidResult> fluidResults = FLUID_RESULTS.decode(buf);
				Optional<ResourceLocation> windType = WIND_TYPE.decode(buf);
				int time = ByteBufCodecs.INT.decode(buf);
				List<String> replaces = REPLACES.decode(buf);
				return new WindProcessingRecipe(inputs, fluidInputs, results, fluidResults, windType, time, replaces);
			}

			@Override
			public void encode(RegistryFriendlyByteBuf buf, WindProcessingRecipe r) {
				INPUTS.encode(buf, r.getInputs());
				FLUID_INPUTS.encode(buf, r.getFluidInputs());
				RESULTS.encode(buf, r.getResults());
				FLUID_RESULTS.encode(buf, r.getFluidResults());
				WIND_TYPE.encode(buf, r.getRequiredWindType());
				ByteBufCodecs.INT.encode(buf, r.getProcessingTime());
				REPLACES.encode(buf, r.getReplaces());
			}
		};

		@Override
		public MapCodec<WindProcessingRecipe> codec() {
			return CODEC;
		}

		@Override
		public StreamCodec<RegistryFriendlyByteBuf, WindProcessingRecipe> streamCodec() {
			return STREAM_CODEC;
		}
	}
}